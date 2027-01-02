package dev.nonlog.colorosnative.nativeui

import android.app.Application
import android.app.Dialog
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.SharedPreferences
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PixelFormat
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.Xfermode
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable
import android.graphics.drawable.RippleDrawable
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.PowerManager
import android.os.SystemClock
import android.os.Trace
import android.provider.Settings
import android.text.format.DateFormat
import android.view.MotionEvent
import android.view.Surface
import android.view.SurfaceControl
import android.view.View
import android.view.ViewConfiguration
import android.view.ViewGroup
import android.view.ViewTreeObserver
import android.view.WindowManager
import android.widget.TextClock
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModule
import java.lang.ref.WeakReference
import java.lang.reflect.Constructor
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.util.Collections
import java.util.Locale
import java.util.WeakHashMap
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.roundToInt

/**
 * Bridge, Android 17 M3 Expressive visual policy, and crash-hardening layer for the integrated
 * AOSP Panels engine (`dev.nonlog.colorosnative.panels.*`):
 * - AOSP Quick Settings (`QSFragmentCompose` + combined header, brightness, media, footer & detail sheets)
 * - AOSP Notification Cards (Shade + Lockscreen + Heads-Up Banner, 1:1 `marble` `NotificationBackgroundView`
 *   `SRC_OVER` `25dp` `BackgroundBlurDrawable` frosted glass with 1px-inset uniform-corner `BlurRegion`
 *   decomposition, touch ripple & magnetic swipe corner sync)
 * - AOSP Status Bar Battery (`HomeBatteryHook` + `HomeStatusBattery` neighbor-aware non-overlapping slot geometry)
 * - AOSP Notification Channels long-press sheet & Optional Host Hooks (Bluetooth details, Permissions)
 */
object AospPanelsBridge {
    private const val TAG = "ColorOSNative-Panels"
    private val loggedWarnings = ConcurrentHashMap.newKeySet<String>()

    // Fallback surface effect constants used ONLY if dynamic android:color/system_surface_effect_* resources are absent:
    private const val FALLBACK_SURFACE_EFFECT_1_DARK = -0x75F0ECEC  // 0x8A0F1414
    private const val FALLBACK_SURFACE_EFFECT_1_LIGHT = -0x75090506 // 0x8AF6FAFA
    private const val FALLBACK_SURFACE_EFFECT_2_LIGHT = 0x52FFFFFF

    private val PRESSED_ENABLED_STATE = intArrayOf(
        android.R.attr.state_enabled,
        android.R.attr.state_pressed,
    )
    private val IDLE_ENABLED_STATE = intArrayOf(
        android.R.attr.state_enabled,
    )

    internal data class CardTouchState(
        var localX: Float = 0f,
        var localY: Float = 0f,
        var downX: Float = 0f,
        var downY: Float = 0f,
        var downRawX: Float = 0f,
        var downRawY: Float = 0f,
        var downUptimeMs: Long = 0L,
        var lastCancelOrScrollUptimeMs: Long = 0L,
        var pressed: Boolean = false,
        var suppressed: Boolean = false,
        var pendingPress: Runnable? = null,
    )

    @Volatile private var statusBarPortraitStartPx: Int = 0
    @Volatile private var statusBarPortraitEndPx: Int = 0
    @Volatile private var sbContentsId: Int = -1
    @Volatile private var sbEndContainerId: Int = -1
    @Volatile private var sbClockId: Int = -1

    /**
     * Composite drawable placed at layer 0 of `NotificationCards$Card.art` when frosted blur is active:
     * 1. Renders a single native 4-corner hardware `BackgroundBlurDrawable` (`color = TRANSPARENT`,
     *    `radius = 25dp`, `xfermode = null` [`SRC_OVER`], `OplusBlurParam(BLUR_TYPE_FAST_KAWASE = 2,
     *    smoothCornerWeight = 2.0f)`), matching `marble` `NotificationBackgroundView` while activating
     *    ColorOS 17 SurfaceFlinger's `KawaseDualFilterV2` hardware blur on Lockscreen & Shade.
     * 2. Caches geometry & radii so steady 120 Hz scroll/pull frames issue zero redundant reflection calls.
     * 3. Clamps `RenderNode` blur positions strictly to `Canvas.clipRect` (`updateClipBounds`) inset by `1px`.
     * 4. Draws `base` (`GradientDrawable`) once on top with `marble` `surfaceEffect1` frosted glass tint.
     */
    private class CardBlurCompositeDrawable(
        viewRootObj: Any,
        val blurDrawable: Drawable,
        val isOplusPostEffect: Boolean,
        var base: GradientDrawable,
        val attachListener: View.OnAttachStateChangeListener,
    ) : GradientDrawable() {
        private val viewRootRef = WeakReference(viewRootObj)
        val viewRoot: Any? get() = viewRootRef.get()
        var hostViewRef: WeakReference<View>? = null
        var canvasOffsetLeft: Float = 0f
        var canvasOffsetTop: Float = 0f
        private var targetRadiusPx: Int = 0
        private var fillTintColor: Int = Color.TRANSPARENT
        private var blurOpacityScale: Float = 1f
        private var tlRadius: Float = 0f
        private var trRadius: Float = 0f
        private var blRadius: Float = 0f
        private var brRadius: Float = 0f
        private var drawableAlpha: Int = 255
        private var hasExplicitClip: Boolean = false
        private val clipBoundsRect = Rect()
        private var blurActive: Boolean = false
        private var lastLeft: Int = Int.MIN_VALUE
        private var lastTop: Int = Int.MIN_VALUE
        private var lastRight: Int = Int.MIN_VALUE
        private var lastBottom: Int = Int.MIN_VALUE
        private var lastScaledBlur: Int = -1
        private var lastBlurAlpha: Int = -1
        private var lastTl: Float = -1f
        private var lastTr: Float = -1f
        private var lastBl: Float = -1f
        private var lastBr: Float = -1f

        override fun mutate(): Drawable {
            super.mutate()
            return this
        }

        fun configure(
            baseDrawable: GradientDrawable,
            radiusPx: Int,
            surfaceEffectColor: Int,
            radii: FloatArray?,
            blurLayerOpacity: Float,
        ) {
            base = baseDrawable
            targetRadiusPx = radiusPx
            fillTintColor = surfaceEffectColor
            blurOpacityScale = blurLayerOpacity.coerceIn(0f, 1f)
            if (radii != null && radii.size >= 8) {
                tlRadius = radii[0].coerceAtLeast(0f)
                trRadius = radii[2].coerceAtLeast(0f)
                brRadius = radii[4].coerceAtLeast(0f)
                blRadius = radii[6].coerceAtLeast(0f)
                setGradientRadiiIfChanged(base, radii)
            }
            applyBaseTint()
            syncGeometry()
        }

        fun updateClipBounds(left: Int, top: Int, right: Int, bottom: Int) {
            hasExplicitClip = true
            if ((bounds.width() <= 0 || bounds.height() <= 0) && right > left && bottom > 0) {
                setBounds(left, 0, right, maxOf(bottom, base.bounds.bottom))
            }
            if (clipBoundsRect.left != left ||
                clipBoundsRect.top != top ||
                clipBoundsRect.right != right ||
                clipBoundsRect.bottom != bottom
            ) {
                clipBoundsRect.set(left, top, right, bottom)
                syncGeometry()
            }
        }

        private fun applyBaseTint() {
            val baseAlpha = Color.alpha(fillTintColor)
            val scaledAlpha = ((baseAlpha * drawableAlpha) / 255).coerceIn(0, 255)
            val c = Color.argb(
                scaledAlpha,
                Color.red(fillTintColor),
                Color.green(fillTintColor),
                Color.blue(fillTintColor),
            )
            if (base.color?.defaultColor != c) {
                base.setColor(c)
            }
        }

        override fun onBoundsChange(bounds: Rect) {
            super.onBoundsChange(bounds)
            base.bounds = bounds
            if (!hasExplicitClip) {
                clipBoundsRect.set(bounds)
            }
            syncGeometry()
        }

        private fun syncGeometry() {
            val b = bounds
            if (base.bounds != b) {
                base.bounds = b
            }
            val l = if (hasExplicitClip) maxOf(b.left, clipBoundsRect.left) else b.left
            val t = if (hasExplicitClip) maxOf(b.top, clipBoundsRect.top) else b.top
            val r = if (hasExplicitClip) minOf(b.right, clipBoundsRect.right) else b.right
            val bot = if (hasExplicitClip) minOf(b.bottom, clipBoundsRect.bottom) else b.bottom
            val inset = if (isOplusPostEffect) 0 else 1
            val bl = l + inset
            val bt = t + inset
            val br = r - inset
            val bbot = bot - inset
            val bw = br - bl
            val bh = bbot - bt
            val effBlurAlpha = (drawableAlpha * blurOpacityScale).roundToInt().coerceIn(0, 255)
            // Keep canonical radius constant on OPlus PostEffect so all cards share 1 HardwareBuffer in BlurService
            val effRadius = if (isOplusPostEffect) {
                if (effBlurAlpha > 2) targetRadiusPx else 0
            } else {
                ((targetRadiusPx * effBlurAlpha) / 255).coerceAtLeast(0)
            }

            if (bw <= 2 || bh <= 2 || effRadius <= 0 || effBlurAlpha <= 2) {
                if (blurActive || lastScaledBlur != 0) {
                    disableBlur(blurDrawable, isOplusPostEffect)
                    blurActive = false
                    lastScaledBlur = 0
                    lastBlurAlpha = 0
                }
                return
            }

            val topCut = (t - b.top).coerceAtLeast(0).toFloat()
            val botCut = (b.bottom - bot).coerceAtLeast(0).toFloat()
            val insetF = inset.toFloat()
            val maxAllowedR = minOf(bw, bh) / 2f
            val effTl = (tlRadius - topCut - insetF).coerceIn(0f, maxAllowedR)
            val effTr = (trRadius - topCut - insetF).coerceIn(0f, maxAllowedR)
            val effBl = (blRadius - botCut - insetF).coerceIn(0f, maxAllowedR)
            val effBr = (brRadius - botCut - insetF).coerceIn(0f, maxAllowedR)

            if (!blurActive ||
                lastLeft != bl ||
                lastTop != bt ||
                lastRight != br ||
                lastBottom != bbot ||
                lastScaledBlur != effRadius ||
                lastBlurAlpha != effBlurAlpha ||
                abs(lastTl - effTl) > 0.25f ||
                abs(lastTr - effTr) > 0.25f ||
                abs(lastBl - effBl) > 0.25f ||
                abs(lastBr - effBr) > 0.25f
            ) {
                configureFourCornerBlur(
                    blurDrawable,
                    isOplusPostEffect,
                    effRadius,
                    effBlurAlpha,
                    effTl,
                    effTr,
                    effBl,
                    effBr,
                    bl,
                    bt,
                    br,
                    bbot,
                )
                lastLeft = bl
                lastTop = bt
                lastRight = br
                lastBottom = bbot
                lastScaledBlur = effRadius
                lastBlurAlpha = effBlurAlpha
                lastTl = effTl
                lastTr = effTr
                lastBl = effBl
                lastBr = effBr
                blurActive = true
            }
            hostViewRef?.get()?.let { hv ->
                seedBlurDrawableWindowRectIfNeeded(
                    blurDrawable = blurDrawable,
                    isOplusPostEffect = isOplusPostEffect,
                    hostView = hv,
                    offsetX = canvasOffsetLeft,
                    offsetY = canvasOffsetTop,
                    bl = bl,
                    bt = bt,
                    br = br,
                    bbot = bbot,
                )
            }
        }

        fun release() {
            blurActive = false
            targetRadiusPx = 0
            lastScaledBlur = 0
            lastBlurAlpha = 0
            disableBlur(blurDrawable, isOplusPostEffect)
        }

        override fun draw(canvas: Canvas) {
            hostViewRef?.get()?.let { hv ->
                val liveAlpha = effectiveWindowAlpha(hv).coerceIn(0f, 1f)
                if (abs(liveAlpha - blurOpacityScale) > 0.02f) {
                    blurOpacityScale = liveAlpha
                    syncGeometry()
                }
            }
            if (!blurActive && targetRadiusPx > 0 && drawableAlpha > 2 && blurOpacityScale > 0.02f) {
                syncGeometry()
            }
            if (blurActive) {
                hostViewRef?.get()?.let { hv ->
                    seedBlurDrawableWindowRectIfNeeded(
                        blurDrawable = blurDrawable,
                        isOplusPostEffect = isOplusPostEffect,
                        hostView = hv,
                        offsetX = canvasOffsetLeft,
                        offsetY = canvasOffsetTop,
                        bl = lastLeft,
                        bt = lastTop,
                        br = lastRight,
                        bbot = lastBottom,
                    )
                }
                blurDrawable.draw(canvas)
            }
            base.draw(canvas)
        }

        override fun setAlpha(alpha: Int) {
            val clamped = alpha.coerceIn(0, 255)
            if (drawableAlpha != clamped) {
                drawableAlpha = clamped
                applyBaseTint()
                syncGeometry()
            }
        }

        override fun getAlpha(): Int = drawableAlpha

        override fun setColorFilter(colorFilter: ColorFilter?) {
            base.colorFilter = colorFilter
        }

        @Deprecated("Deprecated in Java")
        override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
    }

    /**
     * `GradientDrawable` subclass used on `NotificationBackgroundView` (`NotificationShelf` and
     * `Heads-Up Notification Banner`) so `NotificationBackgroundView.updateBackgroundRadii()` and
     * `setExpandAnimationRunning()` casting `((GradientDrawable) layerDrawable.getDrawable(i))`
     * always succeed with zero `ClassCastException`, while rendering `SRC_OVER` Kawase hardware
     * `BackgroundBlurDrawable` underneath the M3 frosted tonal fill and locking out ColorOS's
     * `#FFFFFFFF` `setDrawableMaterialColor()` overwrites.
     */
    private class FrostedBlurGradientDrawable(
        viewRootObj: Any,
        val blurDrawable: Drawable,
        val isOplusPostEffect: Boolean,
        val originalBase: GradientDrawable,
        val attachListener: View.OnAttachStateChangeListener,
    ) : GradientDrawable() {
        private val viewRootRef = WeakReference(viewRootObj)
        val viewRoot: Any? get() = viewRootRef.get()
        var hostViewRef: WeakReference<View>? = null
        var capsuleShape: Boolean = false
        private val capsulePath = Path()
        private val capsuleStartOval = RectF()
        private val capsuleEndOval = RectF()
        private val capsuleFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
        }
        private var targetBlurRadiusPx: Int = 0
        private var managedFillColor: Int = Color.TRANSPARENT
        private var blurOpacityScale: Float = 1f
        private var tlRadius: Float = 0f
        private var trRadius: Float = 0f
        private var blRadius: Float = 0f
        private var brRadius: Float = 0f
        private var drawableAlpha: Int = 255
        private var applyingManagedStyle: Boolean = false
        private var lockManagedFill: Boolean = false
        private var blurActive: Boolean = false
        private var lastLeft: Int = Int.MIN_VALUE
        private var lastTop: Int = Int.MIN_VALUE
        private var lastRight: Int = Int.MIN_VALUE
        private var lastBottom: Int = Int.MIN_VALUE
        private var lastScaledBlur: Int = -1
        private var lastBlurAlpha: Int = -1
        private var lastTl: Float = -1f
        private var lastTr: Float = -1f
        private var lastBl: Float = -1f
        private var lastBr: Float = -1f

        init {
            shape = RECTANGLE
        }

        override fun mutate(): Drawable {
            super.mutate()
            return this
        }

        fun applyManagedStyle(
            blurRadiusPx: Int,
            fillColor: Int,
            radiusPx: Float,
            blurLayerOpacity: Float = 1f,
            strokeWidthPx: Int = 0,
            strokeColor: Int = Color.TRANSPARENT,
        ) {
            targetBlurRadiusPx = blurRadiusPx
            managedFillColor = fillColor
            blurOpacityScale = blurLayerOpacity.coerceIn(0f, 1f)
            lockManagedFill = true
            applyingManagedStyle = true
            try {
                clearColorFilter()
                setTintList(null)
                super.setCornerRadii(null)
                super.setCornerRadius(radiusPx)
                appliedGradientRadii.remove(this)
                tlRadius = radiusPx.coerceAtLeast(0f)
                trRadius = radiusPx.coerceAtLeast(0f)
                blRadius = radiusPx.coerceAtLeast(0f)
                brRadius = radiusPx.coerceAtLeast(0f)
                setStroke(strokeWidthPx, strokeColor)
                applyScaledManagedFill()
            } finally {
                applyingManagedStyle = false
            }
            syncBlurGeometry()
        }

        private fun applyScaledManagedFill() {
            val baseAlpha = Color.alpha(managedFillColor)
            val scaledAlpha = ((baseAlpha * drawableAlpha) / 255).coerceIn(0, 255)
            val c = Color.argb(
                scaledAlpha,
                Color.red(managedFillColor),
                Color.green(managedFillColor),
                Color.blue(managedFillColor),
            )
            val prev = applyingManagedStyle
            applyingManagedStyle = true
            try {
                super.setColor(c)
            } finally {
                applyingManagedStyle = prev
            }
        }

        override fun setColor(argb: Int) {
            if (applyingManagedStyle || !lockManagedFill) {
                super.setColor(argb)
            }
        }

        override fun setColor(colorStateList: ColorStateList?) {
            if (applyingManagedStyle || !lockManagedFill) {
                super.setColor(colorStateList)
            }
        }

        override fun setCornerRadius(radius: Float) {
            super.setCornerRadius(radius)
            val r = radius.coerceAtLeast(0f)
            tlRadius = r
            trRadius = r
            blRadius = r
            brRadius = r
            syncBlurGeometry()
        }

        override fun setCornerRadii(radii: FloatArray?) {
            super.setCornerRadii(radii)
            if (radii != null && radii.size >= 8) {
                tlRadius = radii[0].coerceAtLeast(0f)
                trRadius = radii[2].coerceAtLeast(0f)
                brRadius = radii[4].coerceAtLeast(0f)
                blRadius = radii[6].coerceAtLeast(0f)
                syncBlurGeometry()
            }
        }

        override fun onBoundsChange(r: Rect) {
            super.onBoundsChange(r)
            syncBlurGeometry()
        }

        override fun setAlpha(alpha: Int) {
            val clamped = alpha.coerceIn(0, 255)
            if (drawableAlpha != clamped) {
                drawableAlpha = clamped
                applyScaledManagedFill()
                syncBlurGeometry()
            }
        }

        override fun getAlpha(): Int = drawableAlpha

        private fun syncBlurGeometry() {
            val b = bounds
            val inset = if (isOplusPostEffect) 0 else 1
            val bl = b.left + inset
            val bt = b.top + inset
            val br = b.right - inset
            val bbot = b.bottom - inset
            val bw = br - bl
            val bh = bbot - bt
            val effBlurAlpha = (drawableAlpha * blurOpacityScale).roundToInt().coerceIn(0, 255)
            val effRadius = if (isOplusPostEffect) {
                if (effBlurAlpha > 2) targetBlurRadiusPx else 0
            } else {
                ((targetBlurRadiusPx * drawableAlpha) / 255).coerceAtLeast(0)
            }

            if (bw <= 2 || bh <= 2 || effRadius <= 0 || effBlurAlpha <= 2) {
                if (blurActive || lastScaledBlur != 0) {
                    disableBlur(blurDrawable, isOplusPostEffect)
                    blurActive = false
                    lastScaledBlur = 0
                    lastBlurAlpha = 0
                }
                return
            }

            val insetF = inset.toFloat()
            val maxAllowedR = minOf(bw, bh) / 2f
            val effTl = (tlRadius - insetF).coerceIn(0f, maxAllowedR)
            val effTr = (trRadius - insetF).coerceIn(0f, maxAllowedR)
            val effBl = (blRadius - insetF).coerceIn(0f, maxAllowedR)
            val effBr = (brRadius - insetF).coerceIn(0f, maxAllowedR)

            if (!blurActive ||
                lastLeft != bl ||
                lastTop != bt ||
                lastRight != br ||
                lastBottom != bbot ||
                lastScaledBlur != effRadius ||
                lastBlurAlpha != effBlurAlpha ||
                abs(lastTl - effTl) > 0.25f ||
                abs(lastTr - effTr) > 0.25f ||
                abs(lastBl - effBl) > 0.25f ||
                abs(lastBr - effBr) > 0.25f
            ) {
                configureFourCornerBlur(
                    blurDrawable,
                    isOplusPostEffect,
                    effRadius,
                    effBlurAlpha,
                    effTl,
                    effTr,
                    effBl,
                    effBr,
                    bl,
                    bt,
                    br,
                    bbot,
                )
                lastLeft = bl
                lastTop = bt
                lastRight = br
                lastBottom = bbot
                lastScaledBlur = effRadius
                lastBlurAlpha = effBlurAlpha
                lastTl = effTl
                lastTr = effTr
                lastBl = effBl
                lastBr = effBr
                blurActive = true
            }
            hostViewRef?.get()?.let { hv ->
                seedBlurDrawableWindowRectIfNeeded(
                    blurDrawable = blurDrawable,
                    isOplusPostEffect = isOplusPostEffect,
                    hostView = hv,
                    offsetX = 0f,
                    offsetY = 0f,
                    bl = bl,
                    bt = bt,
                    br = br,
                    bbot = bbot,
                )
            }
        }

        override fun draw(canvas: Canvas) {
            if (!blurActive && targetBlurRadiusPx > 0 && drawableAlpha > 2) {
                syncBlurGeometry()
            }
            if (capsuleShape) {
                val b = bounds
                val bw = b.width().toFloat()
                val bh = b.height().toFloat()
                if (bw <= 1f || bh <= 1f) return
                val l = b.left.toFloat()
                val t = b.top.toFloat()
                val r = b.right.toFloat()
                val bot = b.bottom.toFloat()
                capsulePath.reset()
                if (bw >= bh) {
                    val d = bh
                    capsuleStartOval.set(l, t, l + d, bot)
                    capsuleEndOval.set(r - d, t, r, bot)
                    capsulePath.arcTo(capsuleStartOval, 90f, 180f, true)
                    capsulePath.arcTo(capsuleEndOval, 270f, 180f, false)
                    capsulePath.close()
                } else {
                    val d = bw
                    capsuleStartOval.set(l, t, r, t + d)
                    capsuleEndOval.set(l, bot - d, r, bot)
                    capsulePath.arcTo(capsuleStartOval, 180f, 180f, true)
                    capsulePath.arcTo(capsuleEndOval, 0f, 180f, false)
                    capsulePath.close()
                }
                val saveCount = canvas.save()
                try {
                    canvas.clipPath(capsulePath)
                    if (blurActive) {
                        hostViewRef?.get()?.let { hv ->
                            seedBlurDrawableWindowRectIfNeeded(
                                blurDrawable = blurDrawable,
                                isOplusPostEffect = isOplusPostEffect,
                                hostView = hv,
                                offsetX = 0f,
                                offsetY = 0f,
                                bl = lastLeft,
                                bt = lastTop,
                                br = lastRight,
                                bbot = lastBottom,
                            )
                        }
                        blurDrawable.draw(canvas)
                    }
                    val baseAlpha = Color.alpha(managedFillColor)
                    val effAlpha = ((baseAlpha * drawableAlpha) / 255).coerceIn(0, 255)
                    if (effAlpha > 0) {
                        capsuleFillPaint.color = (managedFillColor and 0x00FFFFFF) or (effAlpha shl 24)
                        canvas.drawPath(capsulePath, capsuleFillPaint)
                    }
                } finally {
                    canvas.restoreToCount(saveCount)
                }
                return
            }
            if (blurActive) {
                hostViewRef?.get()?.let { hv ->
                    seedBlurDrawableWindowRectIfNeeded(
                        blurDrawable = blurDrawable,
                        isOplusPostEffect = isOplusPostEffect,
                        hostView = hv,
                        offsetX = 0f,
                        offsetY = 0f,
                        bl = lastLeft,
                        bt = lastTop,
                        br = lastRight,
                        bbot = lastBottom,
                    )
                }
                blurDrawable.draw(canvas)
            }
            super.draw(canvas)
        }

        fun release() {
            blurActive = false
            targetBlurRadiusPx = 0
            lastScaledBlur = 0
            lastBlurAlpha = 0
            disableBlur(blurDrawable, isOplusPostEffect)
        }
    }

    private class ShadeBackdropBlurEntry(
        viewRootObj: Any,
        val blurDrawable: Drawable,
        val isOplusPostEffect: Boolean,
        val attachListener: View.OnAttachStateChangeListener,
    ) {
        private val viewRootRef = WeakReference(viewRootObj)
        val viewRoot: Any? get() = viewRootRef.get()
        var blurActive: Boolean = false
        var lastW: Int = -1
        var lastH: Int = -1
        var lastRadius: Int = -1
        var lastAlpha: Int = -1

        fun release() {
            blurActive = false
            lastRadius = 0
            lastAlpha = 0
            disableBlur(blurDrawable, isOplusPostEffect)
        }
    }

    private data class CachedPalette(
        val key: Long,
        val shadeBackdropBlur: Int,
        val shadeBackdropOpaque: Int,
        val notifScrim: Int,
        val opaqueSurface: Int,
        val hunOpaqueSurface: Int,
        val qsEffect1: Int,
        val qsEffect2: Int,
        val frostedShade: Int,
        val frostedKeyguard: Int,
        val frostedHun: Int,
    )

    private data class OwnedCardShape(
        var left: Int = 0,
        var top: Int = 0,
        var right: Int = 0,
        var bottom: Int = 0,
        var topRadius: Float = -1f,
        var bottomRadius: Float = -1f,
        var updatedAtMs: Long = 0L,
    )

    private val cardTouchStates = Collections.synchronizedMap(WeakHashMap<View, CardTouchState>())
    private val rowCardRipples = Collections.synchronizedMap(WeakHashMap<View, RippleDrawable>())
    private val rowRippleSuppressUntilMs = Collections.synchronizedMap(WeakHashMap<View, Long>())
    private val ownedCardShapes = Collections.synchronizedMap(WeakHashMap<View, OwnedCardShape>())
    private val rippleMaskCache = WeakHashMap<RippleDrawable, GradientDrawable>()
    private val configuredRipples = Collections.synchronizedMap(WeakHashMap<RippleDrawable, Int>())
    private val blurCardEntries = Collections.synchronizedMap(WeakHashMap<View, CardBlurCompositeDrawable>())
    private val shelfBlurEntries = Collections.synchronizedMap(WeakHashMap<View, FrostedBlurGradientDrawable>())
    private val expandedHeaderBlurEntries = Collections.synchronizedMap(WeakHashMap<View, FrostedBlurGradientDrawable>())
    private val customRowBlurEntries = Collections.synchronizedMap(WeakHashMap<View, FrostedBlurGradientDrawable>())
    private val hunBlurEntries = Collections.synchronizedMap(WeakHashMap<View, FrostedBlurGradientDrawable>())
    private val backdropBlurEntries = Collections.synchronizedMap(WeakHashMap<View, ShadeBackdropBlurEntry>())
    @Volatile private var hunBgCornerRadiiField: Field? = null
    @Volatile private var hunBgBottomRoundedField: Field? = null
    private class ShadeWindowRate(window: View) {
        val view = WeakReference(window)
        @Volatile var root: WeakReference<Any>? = null
        var enabled = false
        var surfaceVoted = false
        var nextCheckMs = 0L
        var lastAssertMs = 0L
    }

    // Only window attachment/detachment changes the snapshot on main. VRI hooks also
    // run for unrelated windows, so keep their identity check lock- and allocation-free.
    @Volatile private var shadeWindows = emptyArray<ShadeWindowRate>()
    private val shadeWindowLpModified = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    @Volatile private var cachedDozingState: Boolean = false
    @Volatile private var lastResolved120ModeId: Int = 0
    private var shadeRateChecks = 0L
    private var shadeRateVotes = 0L
    private var shadeRateReasserts = 0L
    private class ShadeController(controller: Any, val lpChanged: Field) {
        val owner = WeakReference(controller)
    }
    // A null key is only used on ROMs where the controller exposes no window root.
    private val shadeControllers = Collections.synchronizedMap(WeakHashMap<View?, ShadeController>())
    private val trackedCardRows = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))
    private val trackedShelves = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))
    private val lastRowKeyguardStates = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val pendingBatteryRelayout = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))
    @Volatile private var forceBlurRectSyncUntilMs: Long = 0L
    @Volatile private var screenWakeReceiverRegistered: Boolean = false

    @Volatile private var blurHandlesResolved = false
    @Volatile private var getViewRootImplMethod: Method? = null
    @Volatile private var vriGetSurfaceControlMethod: Method? = null
    @Volatile private var vriPrefRateField: Field? = null
    @Volatile private var vriLastPrefRateField: Field? = null
    @Volatile private var vriPrefCatField: Field? = null
    @Volatile private var vriLastPrefCatField: Field? = null
    @Volatile private var vriCatHighCountField: Field? = null
    @Volatile private var vriCatHighHintCountField: Field? = null
    @Volatile private var vriCatNormalCountField: Field? = null
    @Volatile private var vriCatLowCountField: Field? = null
    @Volatile private var vriConflictedField: Field? = null
    @Volatile private var vriSetPrefRateMethod: Method? = null
    @Volatile private var vriSetPrefCatMethod: Method? = null
    @Volatile private var viewSetRequestedFrameRateMethod: Method? = null
    @Volatile private var lpSetPowerSavingsBalancedMethod: Method? = null
    @Volatile private var lpIsPowerSavingsBalancedMethod: Method? = null
    @Volatile private var lpMinRefreshRateField: Field? = null
    @Volatile private var lpMaxRefreshRateField: Field? = null
    @Volatile private var createBlurDrawableMethod: Method? = null
    @Volatile private var blurSetRadiusMethod: Method? = null
    @Volatile private var blurSetColorMethod: Method? = null
    @Volatile private var blurSetAlphaMethod: Method? = null
    @Volatile private var blurSetCornerRadiusMethod: Method? = null
    @Volatile private var blurSetXfermodeMethod: Method? = null
    @Volatile private var blurPaintField: Field? = null
    @Volatile private var blurRectField: Field? = null
    @Volatile private var blurAggregatorField: Field? = null
    @Volatile private var blurAggregatorOnUpdatedMethod: Method? = null
    @Volatile private var blurExtField: Field? = null
    @Volatile private var shadeBackdropBlurCurrentlyActive: Boolean = false
    @Volatile private var blurGetWrapperMethod: Method? = null
    @Volatile private var blurWrapperGetExtMethod: Method? = null
    @Volatile private var blurExtSetParamsMethod: Method? = null
    @Volatile private var cachedKawaseBlurParam: Any? = null

    @Volatile private var oplusPostEffectResolved = false
    @Volatile private var oplusPostEffectAvailable = false
    @Volatile private var oplusBlurCtor2: Constructor<*>? = null
    @Volatile private var oplusBlurCtor4: Constructor<*>? = null
    @Volatile private var oplusBlurSetThresholdMethod: Method? = null
    @Volatile private var oplusBlurSetPlaceholderMethod: Method? = null
    @Volatile private var oplusBlurGetParamsMethod: Method? = null
    @Volatile private var oplusBlurSetParamsSyncMethod: Method? = null
    @Volatile private var oplusBlurSetCornerRadiiMethod: Method? = null
    @Volatile private var oplusBlurSetCornerFloatMethod: Method? = null
    @Volatile private var oplusBlurSetAlphaMethod: Method? = null
    @Volatile private var oplusBlurRemoveMethod: Method? = null
    @Volatile private var oplusBlurIsRegisteredField: Field? = null
    @Volatile private var oplusParamGetRadiusMethod: Method? = null
    @Volatile private var oplusParamSetRadiusMethod: Method? = null
    @Volatile private var cachedNsslId: Int = 0
    @Volatile private var cachedNsslRef: WeakReference<View>? = null
    @Volatile private var cachedSurfaceLowestLightId: Int = -1
    @Volatile private var cachedSurfaceContainerLightId: Int = -1
    @Volatile private var cachedSurfaceHighLightId: Int = -1
    @Volatile private var cachedSurfaceHighDarkId: Int = -1
    @Volatile private var cachedEffect1DarkId: Int = -1
    @Volatile private var cachedEffect1LightId: Int = -1
    @Volatile private var cachedEffect2DarkId: Int = -1
    @Volatile private var cachedEffect2LightId: Int = -1
    @Volatile private var cachedPalette: CachedPalette? = null
    @Volatile private var cachedCrossBlurCheckMs: Long = 0L
    @Volatile private var cachedCrossBlurValue: Boolean = true
    @Volatile private var sysPropGetBooleanMethod: Method? = null
    @Volatile private var oplusBlurCapabilityResolved: Boolean = false
    @Volatile private var hasOplusBlurFramework: Boolean = false
    @Volatile private var headerMediumTypeface: Typeface? = null
    @Volatile private var activeSwipedRowRef: WeakReference<View>? = null
    @Volatile private var magneticDetachedRowRef: WeakReference<View>? = null
    @Volatile private var magneticManagerBound: Boolean = false
    private val outerCornerLatchedRows = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))
    @Volatile private var statBatteryTransXMethod: Method? = null
    @Volatile private var statBatteryTransXResolved = false

    @Volatile private var hostAppRef: WeakReference<Application>? = null
    @Volatile private var cardsRef: WeakReference<Any>? = null
    @Volatile private var cardsSetEnabled: Method? = null
    @Volatile private var cardsUpdate: Method? = null
    @Volatile private var cardsClear: Method? = null
    @Volatile private var lastStandaloneDriveUptimeMs: Long = 0L
    @Volatile private var lastShadeDecorDriveUptimeMs: Long = 0L
    @Volatile private var shadeDecorCurrentlyOpen: Boolean = false
    @Volatile private var shadeFullQsOrEditing: Boolean = false
    @Volatile private var shadeSplitLayoutActive: Boolean = false
    @Volatile private var currentQsExpansion: Float = 0f
    @Volatile private var fullQsExitActive: Boolean = false
    @Volatile private var fullQsCollapseSuppressUntilMs: Long = 0L
    private val activeQsDetailDialogs = Collections.synchronizedMap(WeakHashMap<Dialog, Boolean>())
    @Volatile private var qsDialogHoldShadeOpenUntilMs: Long = 0L
    @Volatile private var qsDialogLaunchingActivityUntilMs: Long = 0L
    @Volatile private var lastPaletteSeedPollMs: Long = 0L
    @Volatile private var lastPaletteNightBits: Int = -1
    @Volatile private var cachedInteractiveState: Boolean = true
    @Volatile private var lastInteractiveCheckMs: Long = 0L
    @Volatile private var lastSyncedCardsEnabled: Boolean? = null

    @Volatile private var rowClassCache: Class<*>? = null
    @Volatile private var getShowingLayoutMethod: Method? = null
    @Volatile private var getTranslationMethod: Method? = null
    @Volatile private var publicLayoutField: Field? = null
    @Volatile private var privateLayoutField: Field? = null
    @Volatile private var childrenContainerField: Field? = null
    @Volatile private var onKeyguardField: Field? = null
    @Volatile private var stackStatusBarStateField: Field? = null
    @Volatile private var rowHandlesResolved = false
    @Volatile private var statusIconGetSlotMethod: Method? = null
    @Volatile private var statusIconGetVisibleStateMethod: Method? = null
    @Volatile private var statusIconSlotResolved = false
    @Volatile private var transparencyPrefListener: SharedPreferences.OnSharedPreferenceChangeListener? = null

    @Volatile private var prefBoolCacheReady: Boolean = false
    @Volatile private var cachedCombinedQs: Boolean = false
    @Volatile private var cachedStatusBarBattery: Boolean = false
    @Volatile private var cachedNotificationCards: Boolean = false
    @Volatile private var cachedShadeTransparency: Boolean = true
    @Volatile private var cachedLockscreenTransparency: Boolean = true
    @Volatile private var cachedMediaWaveform: Boolean = true
    @Volatile private var cachedNotificationChannels: Boolean = false
    @Volatile private var cachedQsDetailPanels: Boolean = true

    private fun refreshPrefBoolCache() {
        ModuleRuntime.onPrefsChanged = { prefBoolCacheReady = false }
        cachedCombinedQs = ModuleRuntime.getBool(PrefKeys.AOSP_QS_PANEL, false)
        cachedStatusBarBattery = ModuleRuntime.getBool(PrefKeys.AOSP_STATUS_BAR_ICONS, false)
        cachedNotificationCards = ModuleRuntime.getBool(PrefKeys.AOSP_NOTIFICATION_CARDS, false)
        cachedShadeTransparency = ModuleRuntime.getBool(PrefKeys.AOSP_NOTIF_TRANSPARENCY_SHADE, true)
        cachedLockscreenTransparency = ModuleRuntime.getBool(PrefKeys.AOSP_NOTIF_TRANSPARENCY_LOCKSCREEN, true)
        cachedMediaWaveform = ModuleRuntime.getBool(PrefKeys.AOSP_MEDIA_WAVEFORM, true)
        cachedNotificationChannels = ModuleRuntime.getBool(PrefKeys.AOSP_NOTIFICATION_CHANNELS, false)
        cachedQsDetailPanels = ModuleRuntime.getBool(PrefKeys.AOSP_QS_DETAIL_PANELS, true)
        prefBoolCacheReady = true
    }

    @JvmStatic
    fun isCombinedQsEnabled(): Boolean {
        if (!prefBoolCacheReady) refreshPrefBoolCache()
        return cachedCombinedQs
    }

    @JvmStatic
    fun isStatusBarBatteryEnabled(): Boolean {
        if (!prefBoolCacheReady) refreshPrefBoolCache()
        return cachedStatusBarBattery
    }

    @JvmStatic
    fun isNotificationCardsEnabled(): Boolean {
        if (!prefBoolCacheReady) refreshPrefBoolCache()
        return cachedNotificationCards
    }

    @JvmStatic
    fun isLockscreenNotificationCardsEnabled(): Boolean {
        if (!prefBoolCacheReady) refreshPrefBoolCache()
        return cachedNotificationCards
    }

    @JvmStatic
    fun isShadeCardTransparencyEnabled(): Boolean {
        if (!prefBoolCacheReady) refreshPrefBoolCache()
        return cachedShadeTransparency
    }

    @JvmStatic
    fun isLockscreenCardTransparencyEnabled(): Boolean {
        if (!prefBoolCacheReady) refreshPrefBoolCache()
        return cachedLockscreenTransparency
    }

    @JvmStatic
    fun isMediaWaveformEnabled(): Boolean {
        if (!prefBoolCacheReady) refreshPrefBoolCache()
        return cachedMediaWaveform
    }

    @Volatile private var bridgedMediaActive: Boolean = false
    @Volatile private var lockscreenMediaRefreshCallback: (() -> Unit)? = null
    @Volatile private var mediaBridgeStarter: Runnable? = null

    @JvmStatic
    fun hasActiveBridgedMedia(): Boolean = bridgedMediaActive

    @JvmStatic
    fun setMediaBridgeStarter(starter: Runnable?) {
        mediaBridgeStarter = starter
    }

    @JvmStatic
    fun ensureMediaBridgeStarted() {
        val starter = mediaBridgeStarter ?: return
        runCatching { starter.run() }
    }

    internal fun setLockscreenMediaRefreshCallback(cb: (() -> Unit)?) {
        lockscreenMediaRefreshCallback = cb
    }

    private val mainHandler = Handler(Looper.getMainLooper())
    @Volatile
    private var cachedCompleteDeferredDetachMethod: Method? = null

    @JvmStatic
    fun onBridgedMediaUpdated(hasActive: Boolean) {
        val changed = bridgedMediaActive != hasActive
        bridgedMediaActive = hasActive
        if (changed || hasActive) {
            val cb = lockscreenMediaRefreshCallback ?: return
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runCatching { cb() }
            } else {
                mainHandler.post { runCatching { cb() } }
            }
        }
    }

    const val GROUP_JOIN_TOP = 1
    const val GROUP_JOIN_BOTTOM = 2
    private val groupSummaryJoinFlags = Collections.synchronizedMap(WeakHashMap<View, Int>())
    private val collapsingExpandedCardGroups = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val pendingExpandedCardGroups = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val activeExpandedGroupHeaders = Collections.synchronizedMap(WeakHashMap<View, Pair<WeakReference<View>, WeakReference<GradientDrawable>>>())
    private val pendingRowGeometrySync = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))

    @JvmStatic
    fun setGroupCollapsingWithCards(summaryRow: View?, collapsing: Boolean) {
        if (summaryRow == null) return
        if (collapsing) {
            collapsingExpandedCardGroups[summaryRow] = true
        } else {
            collapsingExpandedCardGroups.remove(summaryRow)
        }
    }

    @JvmStatic
    fun isGroupCollapsingWithCards(summaryRow: View?): Boolean =
        summaryRow != null && collapsingExpandedCardGroups[summaryRow] == true

    @JvmStatic
    fun setGroupPendingExpandedHandoff(summaryRow: View?, pending: Boolean) {
        if (summaryRow == null) return
        if (pending) {
            pendingExpandedCardGroups[summaryRow] = true
        } else {
            pendingExpandedCardGroups.remove(summaryRow)
        }
    }

    @JvmStatic
    fun isGroupPendingExpandedHandoff(summaryRow: View?): Boolean =
        summaryRow != null && pendingExpandedCardGroups[summaryRow] == true

    @JvmStatic
    fun clearAllCollapsingGroups() {
        collapsingExpandedCardGroups.clear()
        pendingExpandedCardGroups.clear()
    }

    @JvmStatic
    fun setGroupSummaryJoinFlags(summaryRow: View?, joinTop: Boolean, joinBottom: Boolean) {
        if (summaryRow == null) return
        val mask = (if (joinTop) GROUP_JOIN_TOP else 0) or (if (joinBottom) GROUP_JOIN_BOTTOM else 0)
        val prevMask = groupSummaryJoinFlags[summaryRow] ?: 0
        if (prevMask != mask) {
            if (mask == 0) {
                groupSummaryJoinFlags.remove(summaryRow)
            } else {
                groupSummaryJoinFlags[summaryRow] = mask
            }
        }
        val active = activeExpandedGroupHeaders[summaryRow]
        if (active != null) {
            val hdr = active.first.get()
            val dr = active.second.get()
            if (hdr != null && dr != null && hdr.isAttachedToWindow) {
                val density = hdr.resources.displayMetrics.density
                val outerR = 24f * density
                val innerR = 4f * density
                val topR = if (joinTop) innerR else outerR
                applyExpandedGroupHeaderTopRadius(summaryRow, hdr, dr, topR, innerR)
            }
        }
    }

    @JvmStatic
    fun syncExpandedGroupHeaderTopRadius(summaryRow: View?, topRadiusPx: Float) {
        if (summaryRow == null || !topRadiusPx.isFinite()) return
        val active = activeExpandedGroupHeaders[summaryRow] ?: return
        val hdr = active.first.get() ?: return
        val dr = active.second.get() ?: return
        if (!hdr.isAttachedToWindow) return
        val density = hdr.resources.displayMetrics.density
        val innerR = 4f * density
        val clampedTop = topRadiusPx.coerceIn(innerR, 28f * density)
        applyExpandedGroupHeaderTopRadius(summaryRow, hdr, dr, clampedTop, innerR)
    }

    private fun applyExpandedGroupHeaderTopRadius(
        summaryRow: View,
        hdr: View,
        dr: GradientDrawable,
        topR: Float,
        innerR: Float,
    ) {
        val cur = dr.cornerRadii
        if (cur == null || cur.size < 8 || abs(cur[0] - topR) > 0.25f || abs(cur[4] - innerR) > 0.25f) {
            if (dr is FrostedBlurGradientDrawable) {
                dr.applyManagedStyle(
                    blurRadiusPx = cardBlurRadiusPx(hdr.context),
                    fillColor = resolveFrostedCardTintColor(hdr.context, onKeyguard = isRowOnKeyguard(summaryRow)),
                    radiusPx = topR,
                    blurLayerOpacity = 1.0f,
                )
            }
            setSplitGradientRadiiIfChanged(dr, topR, innerR)
            dr.invalidateSelf()
            hdr.invalidate()
        }
    }

    @JvmStatic
    fun getGroupSummaryJoinFlags(summaryRow: View?): Int =
        if (summaryRow == null) 0 else (groupSummaryJoinFlags[summaryRow] ?: 0)

    private val sectionRowGetEntryCache = Collections.synchronizedMap(WeakHashMap<Class<*>, Method>())
    private val sectionEntryGetBucketCache = Collections.synchronizedMap(WeakHashMap<Class<*>, Method>())
    private val sectionEntryGetSbnCache = Collections.synchronizedMap(WeakHashMap<Class<*>, Method>())
    private class CachedRowBucket(var entryId: Int, var notifFlags: Int, var bucket: Int)
    private val sectionRowBucketCache = Collections.synchronizedMap(WeakHashMap<View, CachedRowBucket>())

    @JvmStatic
    fun notificationSectionBucket(row: View?): Int {
        if (row == null) return 2
        return runCatching {
            val cls = row.javaClass
            val getEntry = sectionRowGetEntryCache.getOrPut(cls) {
                cls.methods.firstOrNull { it.name == "getEntry" && it.parameterCount == 0 }
                    ?: cls.methods.firstOrNull { it.name == "getEntryAdapter" && it.parameterCount == 0 }
                    ?: return@runCatching 2
            }
            val entry = getEntry.invoke(row) ?: return@runCatching 2
            val entryId = System.identityHashCode(entry)
            val eCls = entry.javaClass
            val sbn = runCatching {
                val getSbn = sectionEntryGetSbnCache.getOrPut(eCls) {
                    eCls.methods.firstOrNull { it.name == "getSbn" && it.parameterCount == 0 } ?: throw NoSuchMethodException()
                }
                getSbn.invoke(entry) as? android.service.notification.StatusBarNotification
            }.getOrNull()
            val notif = sbn?.notification
            val flags = notif?.flags ?: 0
            val cached = sectionRowBucketCache[row]
            if (cached != null && cached.entryId == entryId && cached.notifFlags == flags) {
                return@runCatching cached.bucket
            }
            val pkg = sbn?.packageName.orEmpty()
            val template = notif?.extras?.getString(android.app.Notification.EXTRA_TEMPLATE).orEmpty()
            val cat = notif?.category.orEmpty()
            val isOngoing = notif != null && (flags and android.app.Notification.FLAG_ONGOING_EVENT) != 0

            val computed = when {
                // Bucket -1: Standalone Ongoing Call (always detached by 10dp/14dp gap, never joined to FGS or regular cards)
                cat == android.app.Notification.CATEGORY_CALL ||
                    template.contains("CallStyle") ||
                    (isOngoing && (pkg == "com.android.incallui" || pkg == "com.google.android.dialer" || pkg == "com.android.dialer" || pkg == "com.android.server.telecom")) -> -1
                // Bucket 0: TopOngoing / Colorized FGS (always separate from regular cards)
                notif?.extras?.getBoolean(android.app.Notification.EXTRA_COLORIZED) == true -> 0
                // Bucket 1: People / Conversations (Messages, Missed call / Dialer, MessagingStyle, CATEGORY_MESSAGE)
                template.contains("MessagingStyle") ||
                    cat == android.app.Notification.CATEGORY_MESSAGE ||
                    pkg == "com.google.android.apps.messaging" ||
                    pkg == "com.android.mms" ||
                    pkg == "com.google.android.dialer" ||
                    pkg == "com.android.dialer" ||
                    pkg == "com.android.incallui" -> 1
                else -> {
                    val rawBucket = runCatching {
                        val getBucket = sectionEntryGetBucketCache.getOrPut(eCls) {
                            eCls.methods.firstOrNull { it.name == "getBucket" && it.parameterCount == 0 } ?: throw NoSuchMethodException()
                        }
                        (getBucket.invoke(entry) as? Number)?.toInt()
                    }.getOrNull()
                    if (rawBucket != null) {
                        when {
                            rawBucket <= 4 -> 0 // BUCKET_TOP_ONGOING / MEDIA / HEADS_UP / FGS
                            rawBucket == 5 -> 1 // BUCKET_PEOPLE
                            rawBucket == 6 -> 2 // BUCKET_ALERTING
                            else -> 3           // BUCKET_SILENT / UNKNOWN
                        }
                    } else 2
                }
            }
            if (cached != null) {
                cached.entryId = entryId
                cached.notifFlags = flags
                cached.bucket = computed
            } else {
                sectionRowBucketCache[row] = CachedRowBucket(entryId, flags, computed)
            }
            computed
        }.getOrDefault(2)
    }

    @JvmStatic
    fun sameNotificationSection(rowA: View?, rowB: View?): Boolean {
        if (rowA == null || rowB == null) return false
        val bucketA = notificationSectionBucket(rowA)
        if (bucketA < 0) return false
        return bucketA == notificationSectionBucket(rowB)
    }

    @JvmStatic
    fun requestImmediateCardsFrame(anchorView: View?) {
        if (anchorView == null || !isNotificationCardsEnabled()) return
        val root = anchorView.rootView ?: anchorView
        if (!root.isAttachedToWindow) return
        // When ShadeDecor is open, ShadeDecor.onPreDraw already runs NotificationCards.update(frame)
        // on every traversal; avoid scheduling a duplicate CALLBACK_ANIMATION cardsUpdate pass!
        if (shadeDecorCurrentlyOpen && isCombinedQsEnabled()) {
            root.postInvalidateOnAnimation()
            return
        }
        lastStandaloneDriveUptimeMs = 0L
        if (!pendingRowGeometrySync.add(root)) return
        root.postOnAnimation {
            pendingRowGeometrySync.remove(root)
            if (root.isAttachedToWindow && isNotificationCardsEnabled()) {
                if (shadeDecorCurrentlyOpen && isCombinedQsEnabled()) {
                    return@postOnAnimation
                }
                val nssl = resolveNsslInWindow(root)
                if (nssl != null && (nssl.visibility != View.VISIBLE || nssl.alpha <= 0.01f)) {
                    return@postOnAnimation
                }
                val cards = cardsRef?.get() ?: return@postOnAnimation
                lastStandaloneDriveUptimeMs = SystemClock.uptimeMillis()
                runCatching { cardsUpdate?.invoke(cards, root) }
            }
        }
    }

    @JvmStatic
    fun driveCardsImmediateNow(anchorView: View?) {
        if (anchorView == null || !isNotificationCardsEnabled()) return
        val now = SystemClock.uptimeMillis()
        forceBlurRectSyncUntilMs = maxOf(forceBlurRectSyncUntilMs, now + 650L)
        // With an open combined shade the upcoming pre-draw sees the final row
        // geometry. Do not bind the entire stack inside each intermediate callback.
        if (shadeDecorCurrentlyOpen && isCombinedQsEnabled() && !isNsslView(anchorView) && !isRowOnKeyguard(anchorView)) {
            requestImmediateCardsFrame(anchorView)
            return
        }
        lastStandaloneDriveUptimeMs = 0L
        val root = anchorView.rootView ?: anchorView
        if (root.isAttachedToWindow) {
            driveNotificationCardsInternal(root, allowWhenCombinedQsEnabled = true)
        }
        requestImmediateCardsFrame(anchorView)
    }

    @JvmStatic
    fun onRowGeometryChanged(row: View?) {
        if (row == null || !isNotificationCardsEnabled()) return
        forceBlurRectSyncUntilMs = SystemClock.uptimeMillis() + 650L
        requestImmediateCardsFrame(row)
    }

    @JvmStatic
    fun portraitQsPullAlpha(progress: Float): Float {
        if (!progress.isFinite()) return 1f
        // Keep exact 0.24..0.64 linear lockstep with ShadeBackdrop & NotificationStackScrim
        // so neither early/lingering blur scrim nor ghostly unblurred tiles ever appear.
        return ((progress - 0.24f) / 0.40f).coerceIn(0f, 1f)
    }

    @JvmStatic
    fun isInteractiveNow(): Boolean = cachedInteractiveState && !cachedDozingState

    @JvmStatic
    fun resolveStockPaneQsPullAlpha(stockAlpha: Float, progress: Float): Float {
        val safeStock = if (stockAlpha.isFinite()) stockAlpha else 0f
        return maxOf(safeStock, portraitQsPullAlpha(progress)).coerceIn(0f, 1f)
    }

    @JvmStatic
    fun resolveFullShadeQsAlpha(stockAlpha: Float, progress: Float): Float {
        if (!progress.isFinite() || progress >= 0.98f) return 1f
        val safeStock = if (stockAlpha.isFinite()) stockAlpha else 0f
        return maxOf(safeStock, portraitQsPullAlpha(progress)).coerceIn(0f, 1f)
    }

    @JvmStatic
    fun styleShadeHeaderViews(
        clock: TextView?,
        expandedClock: TextView?,
        date: TextClock?,
        battery: TextView?,
        locale: Locale?,
    ) {
        NativeStatusBarClockFontHooker.applyToShadeHeaderViews(
            clock = clock,
            expandedClock = expandedClock,
            date = date,
            battery = battery,
        )
        if (date != null && locale != null) {
            val pattern = if (locale.language.equals("en", ignoreCase = true)) {
                "EEE, MMM d"
            } else {
                DateFormat.getBestDateTimePattern(locale, "MMMEd")
            }
            if (date.format12Hour?.toString() != pattern) {
                date.format12Hour = pattern
            }
            if (date.format24Hour?.toString() != pattern) {
                date.format24Hour = pattern
            }
        }
    }

    @JvmStatic
    fun isNotificationExpandPillEnabled(): Boolean =
        isNotificationCardsEnabled()

    @JvmStatic
    fun isQsHideBuildTextEnabled(): Boolean =
        isCombinedQsEnabled()

    @JvmStatic
    fun isRestrictedNotificationSurface(onKeyguard: Boolean, isHeadsUp: Boolean): Boolean {
        if (isHeadsUp) return true
        if (onKeyguard && !isNotificationCardsEnabled()) return true
        return false
    }

    @JvmStatic
    fun setMagneticManagerActive(active: Boolean) {
        magneticManagerBound = active
        if (!active) {
            magneticDetachedRowRef = null
        }
    }

    @JvmStatic
    fun setMagneticDetachedRow(row: View?) {
        val prev = magneticDetachedRowRef?.get()
        if (prev === row) return
        magneticDetachedRowRef = if (row != null) WeakReference(row) else null
        prev?.let {
            it.invalidate()
            (it.parent as? View)?.invalidate()
        }
        row?.let {
            it.invalidate()
            (it.parent as? View)?.invalidate()
        }
    }

    @JvmStatic
    fun isRowSwiping(row: View?): Boolean {
        if (row == null) return false
        val absTx = maxOf(abs(computeInnerContentSwipeTx(row)), abs(row.translationX))
        if (absTx < 1f) return false
        return absTx > 6f * row.resources.displayMetrics.density
    }

    /**
     * True whenever a row has any non-trivial horizontal swipe / magnetic translation (including
     * magnetic spring settling and inner-layout translation that bypasses ENR.setTranslation).
     * Used by group-sync alpha recovery branches so they never fight a swiping row's alpha/ViewState.
     */
    @JvmStatic
    fun isRowHorizMoving(row: View?): Boolean {
        if (row == null) return false
        return abs(row.translationX) > 0.5f || abs(computeInnerContentSwipeTx(row)) > 0.5f
    }

    /** Visual horizontal offset of the row surface (row translationX when dismissing by row tx, else inner swipe tx). */
    @JvmStatic
    fun getRowVisualTranslationX(row: View?): Float {
        if (row == null) return 0f
        val rowTx = row.translationX
        return if (abs(rowTx) > 0.01f) rowTx else computeInnerContentSwipeTx(row)
    }

    @JvmStatic
    fun shouldForceSwipedOuterCorners(row: View?): Boolean {
        if (row == null) return false
        val density = row.resources.displayMetrics.density
        val absTx = maxOf(abs(computeInnerContentSwipeTx(row)), abs(row.translationX))
        val isDetached = row === magneticDetachedRowRef?.get() || absTx >= 72f * density
        if (isDetached) {
            outerCornerLatchedRows.add(row)
            return true
        }
        // Hysteresis matching native magnetic re-attach threshold (56dp): once detached, keep outer
        // rounded corners throughout spring-back until translation drops below 56dp. Prevents 4dp <-> 24dp
        // corner flips while the magnetic state flips DETACHED -> PULLING during the return animation.
        if (outerCornerLatchedRows.contains(row)) {
            if (absTx >= 56f * density) return true
            outerCornerLatchedRows.remove(row)
        }
        return false
    }

    @Volatile
    private var nsslClassCache: Class<*>? = null

    private fun isNsslView(view: View): Boolean {
        val cached = nsslClassCache
        if (cached != null) return cached.isInstance(view)
        val cls = view.javaClass
        if (cls.name.endsWith("NotificationStackScrollLayout")) {
            nsslClassCache = cls
            return true
        }
        return false
    }

    @JvmStatic
    fun effectiveWindowAlpha(view: View?): Float {
        var cur: Any? = view ?: return 0f
        var alpha = 1f
        var steps = 0
        while (cur is View && steps < 12) {
            if (cur.visibility != View.VISIBLE) return 0f
            alpha *= cur.alpha
            if (alpha <= 0.01f) return 0f
            if (isNsslView(cur)) break
            cur = cur.parent
            steps++
        }
        return alpha
    }

    private val ignoredStackChildClassCache = ConcurrentHashMap<Class<*>, Boolean>()
    private val sortedVisibleScratch = ArrayList<View>(16)
    private val stackChildYComparator = Comparator<View> { a, b ->
        (a.top + a.translationY).compareTo(b.top + b.translationY)
    }

    @JvmStatic
    fun sortedVisibleStackChildren(parent: ViewGroup): List<View> {
        val count = parent.childCount
        if (count == 0) return emptyList()
        val parentAlpha = effectiveWindowAlpha(parent)
        if (parentAlpha <= 0.01f) return emptyList()
        val visible = sortedVisibleScratch
        visible.clear()
        if (count > 16) visible.ensureCapacity(count)
        for (i in 0 until count) {
            val child = parent.getChildAt(i) ?: continue
            if (child.visibility != View.VISIBLE || child.alpha * parentAlpha <= 0.01f || child.height == 0) continue
            val cls = child.javaClass
            val ignored = ignoredStackChildClassCache[cls] ?: run {
                val simple = cls.simpleName
                val v = simple.contains("EmptyShade") ||
                    simple.contains("Ambient") ||
                    simple.endsWith("NotificationShelf") ||
                    simple.contains("SectionHeader") ||
                    simple.endsWith("FooterView")
                ignoredStackChildClassCache[cls] = v
                v
            }
            if (ignored) continue
            visible.add(child)
        }
        if (visible.size > 1) {
            // TimSort is stable, so equal-Y ties naturally preserve parent child order without O(N) indexOfChild!
            visible.sortWith(stackChildYComparator)
        }
        return visible
    }

    @JvmStatic
    fun isNativeSettingsThemeEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.NATIVE_SETTINGS_THEME, true)

    @JvmStatic
    fun isPanelFeatureEnabled(feature: String?): Boolean {
        if (!prefBoolCacheReady) refreshPrefBoolCache()
        return when (feature) {
            "notification_cards" -> cachedNotificationCards
            "channels" -> cachedNotificationChannels
            "internet", "bluetooth", "media", "modes", "flashlight", "privacy", "users" ->
                cachedCombinedQs && cachedQsDetailPanels
            else -> false
        }
    }

    @JvmStatic
    fun hostApplicationContext(): Context? = hostAppRef?.get()?.applicationContext

    @JvmStatic
    fun onPanelWarning(feature: String?, error: Throwable?) {
        val key = "${feature ?: "panel"}:${error?.javaClass?.name}:${error?.message}"
        if (loggedWarnings.add(key)) {
            HookLog.w(TAG, "AOSP panel fallback [$feature]", error)
        }
    }

    @JvmStatic
    fun ensureWindowBlurSupported(supportedField: Field?, interactor: Any?): Boolean {
        if (supportedField == null || interactor == null) return false
        return runCatching {
            supportedField.isAccessible = true
            if (!supportedField.getBoolean(interactor)) {
                supportedField.setBoolean(interactor, true)
            }
            true
        }.getOrDefault(true)
    }

    private fun ensureMinDarkLuma(rgb: Int, minLuma: Int): Int {
        val r = Color.red(rgb)
        val g = Color.green(rgb)
        val b = Color.blue(rgb)
        val luma = (0.2126f * r + 0.7152f * g + 0.0722f * b).roundToInt()
        if (luma >= minLuma) return Color.rgb(r, g, b)
        val lift = (minLuma - luma).coerceIn(1, 64)
        return Color.rgb(
            (r + lift).coerceIn(0, 255),
            (g + lift).coerceIn(0, 255),
            (b + lift).coerceIn(0, 255),
        )
    }

    private fun blendRgb(c1: Int, c2: Int, ratioC1: Float): Int {
        val r1 = ratioC1.coerceIn(0f, 1f)
        val r2 = 1f - r1
        val r = (Color.red(c1) * r1 + Color.red(c2) * r2).roundToInt().coerceIn(0, 255)
        val g = (Color.green(c1) * r1 + Color.green(c2) * r2).roundToInt().coerceIn(0, 255)
        val b = (Color.blue(c1) * r1 + Color.blue(c2) * r2).roundToInt().coerceIn(0, 255)
        return Color.rgb(r, g, b)
    }

    @JvmStatic
    internal fun isOplusHardwareBlurSupported(): Boolean {
        if (!oplusBlurCapabilityResolved) {
            synchronized(this) {
                if (!oplusBlurCapabilityResolved) {
                    sysPropGetBooleanMethod = runCatching {
                        Class.forName("android.os.SystemProperties").getMethod(
                            "getBoolean",
                            String::class.java,
                            Boolean::class.javaPrimitiveType,
                        ).apply { isAccessible = true }
                    }.getOrNull()
                    val mfr = Build.MANUFACTURER.orEmpty()
                    hasOplusBlurFramework = runCatching {
                        Class.forName("com.oplus.graphics.OplusBlurParam") != null
                    }.getOrDefault(false) ||
                        mfr.equals("OnePlus", ignoreCase = true) ||
                        mfr.equals("OPPO", ignoreCase = true) ||
                        mfr.equals("realme", ignoreCase = true)
                    oplusBlurCapabilityResolved = true
                }
            }
        }
        if (!hasOplusBlurFramework) return false
        val getBool = sysPropGetBooleanMethod ?: return true
        val materialSwitch = runCatching {
            getBool.invoke(null, "persist.sys.oplus.material_blur_switch", true) as? Boolean
        }.getOrNull() ?: true
        val sysuiDisabled = runCatching {
            getBool.invoke(null, "persist.sysui.disableBlur", false) as? Boolean
        }.getOrNull() ?: false
        return materialSwitch && !sysuiDisabled
    }

    @JvmStatic
    internal fun isCrossWindowBlurActive(context: Context): Boolean {
        val now = SystemClock.uptimeMillis()
        if (now - cachedCrossBlurCheckMs < 500L) {
            return cachedCrossBlurValue
        }
        val active = runCatching {
            val blursDisabled = Settings.Global.getInt(context.contentResolver, "disable_window_blurs", 0) == 1
            if (blursDisabled) return@runCatching false
            val powerSave = context.getSystemService(PowerManager::class.java)?.isPowerSaveMode == true
            if (powerSave) return@runCatching false
            val aospCrossBlur = context.getSystemService(WindowManager::class.java)?.isCrossWindowBlurEnabled == true
            aospCrossBlur || isOplusHardwareBlurSupported()
        }.getOrDefault(isOplusHardwareBlurSupported())
        cachedCrossBlurValue = active
        cachedCrossBlurCheckMs = now
        return active
    }

    private fun resolveSystemColorOrZero(context: Context, name: String, cacheGetter: () -> Int, cacheSetter: (Int) -> Unit): Int {
        var id = cacheGetter()
        if (id == -1) {
            id = context.resources.getIdentifier(name, "color", "android")
            cacheSetter(id)
        }
        return if (id != 0) runCatching { context.getColor(id) }.getOrDefault(0) else 0
    }

    private fun resolvePalette(context: Context): CachedPalette {
        val nightBits = context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        val now = SystemClock.uptimeMillis()
        val existing = cachedPalette
        if (existing != null && nightBits == lastPaletteNightBits && now - lastPaletteSeedPollMs < 1500L) {
            return existing
        }
        lastPaletteNightBits = nightBits
        lastPaletteSeedPollMs = now
        val isDark = nightBits == Configuration.UI_MODE_NIGHT_YES
        val seedN1 = context.getColor(
            if (isDark) android.R.color.system_neutral1_900 else android.R.color.system_neutral1_50
        )
        val seedA1 = context.getColor(android.R.color.system_accent1_500)
        val seedA2 = context.getColor(android.R.color.system_accent2_700)
        // Hash all 3 dynamic Monet seeds so wallpaper/palette switches invalidate immediately
        val seedHash = ((seedN1 and 0xFFFFFF) * 31 + (seedA1 and 0xFFFFFF)) * 31 + (seedA2 and 0xFFFFFF)
        val key = (nightBits.toLong() shl 48) or (seedHash.toLong() and 0xFFFFFFFFFFFFL)
        if (existing != null && existing.key == key) return existing

        // Read Android 17's live dynamic surface_effect tokens (present identically on both marble & ColorOS 17 Android 17!)
        val eff1Dark = resolveSystemColorOrZero(
            context,
            "system_surface_effect_1_dark",
            { cachedEffect1DarkId },
            { cachedEffect1DarkId = it },
        ).takeIf { it != 0 } ?: run {
            val n1 = context.getColor(android.R.color.system_neutral1_900)
            val rgb = blendRgb(n1, Color.BLACK, 0.70f)
            Color.argb(0x8A, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
        }.takeIf { it != 0 } ?: FALLBACK_SURFACE_EFFECT_1_DARK

        val eff1Light = resolveSystemColorOrZero(
            context,
            "system_surface_effect_1_light",
            { cachedEffect1LightId },
            { cachedEffect1LightId = it },
        ).takeIf { it != 0 } ?: run {
            val n1 = context.getColor(android.R.color.system_neutral1_50)
            val rgb = blendRgb(Color.WHITE, n1, 0.55f)
            Color.argb(0x8A, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
        }.takeIf { it != 0 } ?: FALLBACK_SURFACE_EFFECT_1_LIGHT

        val eff2Dark = resolveSystemColorOrZero(
            context,
            "system_surface_effect_2_dark",
            { cachedEffect2DarkId },
            { cachedEffect2DarkId = it },
        ).takeIf { it != 0 } ?: run {
            val a1 = context.getColor(android.R.color.system_accent1_100)
            Color.argb(0x26, Color.red(a1), Color.green(a1), Color.blue(a1))
        }

        val eff2Light = resolveSystemColorOrZero(
            context,
            "system_surface_effect_2_light",
            { cachedEffect2LightId },
            { cachedEffect2LightId = it },
        ).takeIf { it != 0 } ?: FALLBACK_SURFACE_EFFECT_2_LIGHT

        // 1. ShadeBackdrop (`behindScrim`): matches live marble ShadeColors.shadePanel (`#B91E3433` Dark -> `#162625` over `#000000`, `#B9A3C4C6` Light)
        //    with a minimum dark luma floor (`>= 38`, `>= #1B1E1F` over `#000`) so monochrome/dark wallpapers never collapse to `#030909`.
        val backdropRgb = if (isDark) {
            val a2_800 = context.getColor(android.R.color.system_accent2_800)
            val n1_800 = context.getColor(android.R.color.system_neutral1_800)
            val a1_700 = context.getColor(android.R.color.system_accent1_700)
            val raw = blendRgb(blendRgb(a2_800, a1_700, 0.84f), n1_800, 0.86f)
            ensureMinDarkLuma(raw, 42)
        } else {
            val a2_300 = context.getColor(android.R.color.system_accent2_300)
            val a1_300 = context.getColor(android.R.color.system_accent1_300)
            blendRgb(a2_300, a1_300, 0.85f)
        }
        val shadeBackdropBlur = Color.argb(
            0xB9,
            Color.red(backdropRgb),
            Color.green(backdropRgb),
            Color.blue(backdropRgb),
        )
        val shadeBackdropOpaque = backdropRgb or -0x1000000

        // 2. NotificationStackScrim (`notificationsScrim`, drawn at surfaceAlpha = 128 = 50%):
        //    matches live marble over `#000` (`#1C3230` Dark = 50% `#223E3C` over `#162625`; `#9CCFD0` Light)
        val scrimBase = if (isDark) {
            val a2_800 = context.getColor(android.R.color.system_accent2_800)
            val a1_600 = context.getColor(android.R.color.system_accent1_600)
            val rawScrim = blendRgb(a2_800, a1_600, 0.70f)
            ensureMinDarkLuma(rawScrim, 54)
        } else {
            val a1_200 = context.getColor(android.R.color.system_accent1_200)
            val a2_200 = context.getColor(android.R.color.system_accent2_200)
            blendRgb(a1_200, a2_200, 0.55f)
        }
        val notifScrim = scrimBase or -0x1000000

        // 3. Opaque fallback surface (never read system_neutral2_900 which ColorOS tints blue #171b27)
        val opaqueSurface = if (isDark) {
            val raw = resolveSystemColorOrZero(
                context,
                "system_surface_container_high_dark",
                { cachedSurfaceHighDarkId },
                { cachedSurfaceHighDarkId = it },
            )
            (if (raw != 0) raw else blendRgb(seedN1, context.getColor(android.R.color.system_accent2_800), 0.75f)) or -0x1000000
        } else {
            val raw = resolveSystemColorOrZero(
                context,
                "system_surface_container_light",
                { cachedSurfaceContainerLightId },
                { cachedSurfaceContainerLightId = it },
            )
            (if (raw != 0) raw else blendRgb(Color.WHITE, seedN1, 0.65f)) or -0x1000000
        }

        val hunOpaqueSurface = if (isDark) {
            val raw = resolveSystemColorOrZero(
                context,
                "system_surface_container_high_dark",
                { cachedSurfaceHighDarkId },
                { cachedSurfaceHighDarkId = it },
            )
            (if (raw != 0) {
                raw
            } else {
                val n1 = context.getColor(android.R.color.system_neutral1_800)
                val a2 = context.getColor(android.R.color.system_accent2_800)
                blendRgb(n1, a2, 0.72f)
            }) or -0x1000000
        } else {
            val raw = resolveSystemColorOrZero(
                context,
                "system_surface_container_high_light",
                { cachedSurfaceHighLightId },
                { cachedSurfaceHighLightId = it },
            ).let { r ->
                if (r != 0) r else blendRgb(
                    context.getColor(android.R.color.system_neutral1_100),
                    context.getColor(android.R.color.system_accent2_100),
                    0.72f,
                )
            }
            val a1Soft = context.getColor(android.R.color.system_accent2_100)
            val n2Soft = context.getColor(android.R.color.system_neutral2_100)
            blendRgb(blendRgb(raw, a1Soft, 0.72f), n2Soft, 0.84f) or -0x1000000
        }

        // 4. QS Tiles (`AndroidColorScheme.surfaceEffect1` & `surfaceEffect2`): 1:1 dynamic system_surface_effect_1/2
        val qsEffect1 = if (isDark) eff1Dark else eff1Light
        val qsEffect2 = if (isDark) eff2Dark else eff2Light

        // 5. Unlocked Shade notification cards, NotificationShelf & FooterView pills:
        //    1:1 marble AndroidColorScheme.surfaceEffect1 translucent tonal fill drawn SRC_OVER
        //    on top of the already-blurred ShadeBackdrop + NotificationStackScrim (zero per-card BlurDrawable).
        val frostedShade = if (isDark) {
            eff1Dark
        } else {
            Color.argb(0x96, Color.red(eff1Light), Color.green(eff1Light), Color.blue(eff1Light))
        }

        // 6. Lockscreen notification cards over 260px hardware BlurDrawable:
        //    Match live marble Android 17 Lockscreen (normal night mode, no Bedtime DND wallpaper dim)
        //    using dynamic system_surface_effect_1_dark (~52% translucency) without artificial black crush.
        val frostedKeyguard = if (isDark) {
            val kgRgb = blendRgb(eff1Dark, opaqueSurface, 0.65f)
            Color.argb(0x84, Color.red(kgRgb), Color.green(kgRgb), Color.blue(kgRgb))
        } else {
            Color.argb(0xD0, Color.red(eff1Light), Color.green(eff1Light), Color.blue(eff1Light))
        }

        val frostedHun = if (isDark) {
            Color.argb(
                0xDC,
                Color.red(hunOpaqueSurface),
                Color.green(hunOpaqueSurface),
                Color.blue(hunOpaqueSurface),
            )
        } else {
            Color.argb(
                0xDA,
                Color.red(hunOpaqueSurface),
                Color.green(hunOpaqueSurface),
                Color.blue(hunOpaqueSurface),
            )
        }

        return CachedPalette(
            key = key,
            shadeBackdropBlur = shadeBackdropBlur,
            shadeBackdropOpaque = shadeBackdropOpaque,
            notifScrim = notifScrim,
            opaqueSurface = opaqueSurface,
            hunOpaqueSurface = hunOpaqueSurface,
            qsEffect1 = qsEffect1,
            qsEffect2 = qsEffect2,
            frostedShade = frostedShade,
            frostedKeyguard = frostedKeyguard,
            frostedHun = frostedHun,
        ).also { cachedPalette = it }
    }

    @JvmStatic
    fun resolveShadeBackdropColor(context: Context, blurSupported: Boolean): Int {
        val p = resolvePalette(context)
        return if (blurSupported) p.shadeBackdropBlur else p.shadeBackdropOpaque
    }

    @JvmStatic
    fun resolveNotificationScrimColor(context: Context): Int =
        resolvePalette(context).notifScrim

    @JvmStatic
    fun resolveOpaqueNotificationSurfaceColor(context: Context, colorResId: Int = 0): Int =
        resolvePalette(context).opaqueSurface

    @JvmStatic
    fun resolveHunOpaqueSurfaceColor(context: Context): Int =
        resolvePalette(context).hunOpaqueSurface

    @JvmStatic
    fun resolveHunFallbackSurfaceColor(context: Context): Int {
        val p = resolvePalette(context)
        return if (isShadeCardTransparencyEnabled() && isCrossWindowBlurActive(context)) {
            p.frostedHun
        } else {
            p.hunOpaqueSurface
        }
    }

    @JvmStatic
    fun resolveMarbleQsSurfaceEffect1(context: Context): Int =
        resolvePalette(context).qsEffect1

    @JvmStatic
    fun resolveMarbleQsSurfaceEffect2(context: Context): Int =
        resolvePalette(context).qsEffect2

    internal fun resolveFrostedCardTintColor(context: Context, onKeyguard: Boolean): Int {
        val p = resolvePalette(context)
        return if (onKeyguard) p.frostedKeyguard else p.frostedShade
    }

    @JvmStatic
    fun resolveCardColorForSurface(context: Context, onKeyguard: Boolean, colorResId: Int = 0): Int {
        val p = resolvePalette(context)
        val wantTranslucent = if (onKeyguard) {
            isLockscreenCardTransparencyEnabled()
        } else {
            isShadeCardTransparencyEnabled()
        }
        if (!wantTranslucent) {
            return p.opaqueSurface
        }
        if (isCrossWindowBlurActive(context)) {
            if (onKeyguard) return p.frostedKeyguard
            val baseShade = p.frostedShade
            if (lsNotificationCenterActive && !lsNotificationCenterClosing && currentQsExpansion < 0.02f && lsNotificationCenterFraction < 0.40f) {
                val t = (lsNotificationCenterFraction / 0.40f).coerceIn(0f, 1f)
                val shadeA = Color.alpha(baseShade)
                val startA = maxOf(shadeA, 242)
                val effA = (startA + (shadeA - startA) * t).roundToInt().coerceIn(shadeA, 255)
                return Color.argb(effA, Color.red(baseShade), Color.green(baseShade), Color.blue(baseShade))
            }
            return baseShade
        }
        val isDark = (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val fallbackAlpha = if (isDark) 0xCC else 0xD8
        val raw = p.opaqueSurface
        return Color.argb(fallbackAlpha, Color.red(raw), Color.green(raw), Color.blue(raw))
    }

    @Volatile
    private var lsNotificationCenterActive: Boolean = false

    @Volatile
    private var lsNotificationCenterClosing: Boolean = false

    @Volatile
    private var lsNotificationCenterFraction: Float = 0f

    @Volatile
    private var shadeBackdropRefreshListener: Runnable? = null

    @Volatile
    private var notificationScrimRefreshListener: Runnable? = null

    @JvmStatic
    fun setShadeBackdropRefreshListener(listener: Runnable?) {
        shadeBackdropRefreshListener = listener
    }

    @JvmStatic
    fun setNotificationScrimRefreshListener(listener: Runnable?) {
        notificationScrimRefreshListener = listener
    }

    @JvmStatic
    fun updateLockscreenCenterTransition(active: Boolean, closing: Boolean) {
        lsNotificationCenterActive = active
        lsNotificationCenterClosing = closing
        if (!active && !closing) {
            lsNotificationCenterFraction = 0f
        } else if (active && !closing) {
            if (lsNotificationCenterFraction >= 0.99f) {
                lsNotificationCenterFraction = 1f
            } else if (lsNotificationCenterFraction < 0.02f) {
                lsNotificationCenterFraction = 0.02f
            }
        }
        runCatching { shadeBackdropRefreshListener?.run() }
        runCatching { notificationScrimRefreshListener?.run() }
    }

    @JvmStatic
    fun updateLockscreenCenterFraction(fraction: Float) {
        lsNotificationCenterFraction = fraction.coerceIn(0f, 1f)
        runCatching { shadeBackdropRefreshListener?.run() }
        runCatching { notificationScrimRefreshListener?.run() }
    }

    @JvmStatic
    fun currentLockscreenCenterFraction(): Float = lsNotificationCenterFraction

    @JvmStatic
    fun isLockscreenCenterTransitionActive(): Boolean = lsNotificationCenterActive

    @JvmStatic
    fun isLockscreenCenterClosing(): Boolean = lsNotificationCenterClosing

    @JvmStatic
    fun isRowOnKeyguard(row: View): Boolean {
        var p = row.parent
        while (p is View) {
            if (isNsslView(p)) {
                val sf = stackStatusBarStateField ?: runCatching {
                    generateSequence<Class<*>>(p.javaClass) { it.superclass }
                        .mapNotNull { c -> runCatching { c.getDeclaredField("mStatusBarState") }.getOrNull() }
                        .firstOrNull()?.apply { isAccessible = true }
                }.getOrNull().also { stackStatusBarStateField = it }
                val state = runCatching { sf?.getInt(p) }.getOrNull()
                if (state != null) {
                    if (state == 2 && lsNotificationCenterClosing && currentQsExpansion < 0.02f) {
                        return lsNotificationCenterFraction < 0.55f
                    }
                    if (state == 1 && currentQsExpansion < 0.02f) {
                        if (!lsNotificationCenterActive) {
                            if (shadeDecorCurrentlyOpen || shadeFullQsOrEditing) {
                                shadeDecorCurrentlyOpen = false
                                shadeFullQsOrEditing = false
                                fullQsExitActive = false
                            }
                            return true
                        }
                        if (!shadeDecorCurrentlyOpen && !lsNotificationCenterClosing && lsNotificationCenterFraction < 0.26f) {
                            val hasWarmBlur = synchronized(blurCardEntries) { blurCardEntries.containsKey(row) }
                            if (hasWarmBlur) return true
                        }
                        return false
                    }
                    if (shadeDecorCurrentlyOpen || lsNotificationCenterActive) return false
                    return state == 1
                }
                break
            }
            p = p.parent
        }
        if (shadeDecorCurrentlyOpen) {
            return false
        }
        if (lsNotificationCenterClosing && currentQsExpansion < 0.02f) {
            return lsNotificationCenterFraction < 0.55f
        }
        if (lsNotificationCenterActive) {
            if (!lsNotificationCenterClosing && currentQsExpansion < 0.02f && lsNotificationCenterFraction < 0.26f) {
                val hasWarmBlur = synchronized(blurCardEntries) { blurCardEntries.containsKey(row) }
                if (hasWarmBlur) return true
            }
            return false
        }
        ensureRowHandles(row)
        return if (rowClassCache?.isInstance(row) == true) {
            runCatching { onKeyguardField?.getBoolean(row) == true }.getOrDefault(false)
        } else {
            false
        }
    }

    @JvmStatic
    fun resolveCardColorForRow(row: View): Int =
        resolveCardColorForSurface(hostApplicationContext() ?: row.context, isRowOnKeyguard(row))

    internal fun releaseCustomRowBlurSurface(content: View) {
        customRowBlurEntries.remove(content)?.let { old ->
            runCatching { content.removeOnAttachStateChangeListener(old.attachListener) }
            runCatching { old.release() }
        }
    }

    /**
     * Applies the exact same frosted Lockscreen `BackgroundBlurDrawable` (`preferAospBlur = true`)
     * or Shade surface used by `ExpandableNotificationRow` onto an `OplusCustomRow` content root.
     */
    internal fun applyCustomRowSurface(row: View, content: View, radiusPx: Float) {
        val ctx = hostApplicationContext() ?: row.context
        val onKg = isRowOnKeyguard(row)
        val wantKgBlur = onKg &&
            !cachedDozingState &&
            row.visibility == View.VISIBLE &&
            row.isShown &&
            isLockscreenCardTransparencyEnabled() &&
            isCrossWindowBlurActive(ctx) &&
            row.isAttachedToWindow &&
            content.isAttachedToWindow &&
            effectiveWindowAlpha(row) > 0.01f

        if (wantKgBlur) {
            ensureBlurDrawableHandles()
            val vri = runCatching { getViewRootImplMethod?.invoke(content) }.getOrNull()
                ?: runCatching { getViewRootImplMethod?.invoke(row) }.getOrNull()
            var entry = customRowBlurEntries[content]
            if (entry != null && entry.viewRoot !== vri) {
                releaseCustomRowBlurSurface(content)
                entry = null
            }
            if (entry == null && vri != null) {
                val created = createManagedBlurDrawable(content, vri, preferAospBlur = true)
                if (created != null) {
                    val listener = object : View.OnAttachStateChangeListener {
                        override fun onViewAttachedToWindow(v: View) {}
                        override fun onViewDetachedFromWindow(v: View) {
                            releaseCustomRowBlurSurface(v)
                        }
                    }
                    content.addOnAttachStateChangeListener(listener)
                    val base = GradientDrawable().apply { cornerRadius = radiusPx }
                    entry = FrostedBlurGradientDrawable(vri, created.first, created.second, base, listener)
                    customRowBlurEntries[content] = entry
                }
            }
            if (entry != null) {
                if (entry.hostViewRef?.get() !== content) {
                    entry.hostViewRef = WeakReference(content)
                }
                entry.applyManagedStyle(
                    blurRadiusPx = cardBlurRadiusPx(ctx),
                    fillColor = resolveFrostedCardTintColor(ctx, onKeyguard = true),
                    radiusPx = radiusPx,
                    blurLayerOpacity = effectiveWindowAlpha(row).coerceIn(0f, 1f),
                )
                if (content.background !== entry) {
                    content.background = entry
                }
                return
            }
        }

        releaseCustomRowBlurSurface(content)
        val surfaceColor = resolveCardColorForSurface(ctx, onKg)
        val cur = content.background as? GradientDrawable
        if (cur != null && cur !is FrostedBlurGradientDrawable) {
            cur.cornerRadius = radiusPx
            if (cur.color?.defaultColor != surfaceColor) cur.setColor(surfaceColor)
        } else {
            content.background = GradientDrawable().apply {
                cornerRadius = radiusPx
                setColor(surfaceColor)
            }
        }
    }

    @JvmStatic
    fun resolveNotificationCardColor(context: Context, colorResId: Int): Int =
        resolveCardColorForSurface(context, onKeyguard = false, colorResId = colorResId)

    private fun shadeBackdropBlurRadiusPx(context: Context): Int =
        (55f * context.resources.displayMetrics.density).roundToInt().coerceIn(100, 220)

    private fun cardBlurRadiusPx(context: Context): Int =
        (65f * context.resources.displayMetrics.density).roundToInt().coerceIn(96, 260)

    @android.annotation.SuppressLint("BlockedPrivateApi", "PrivateApi", "DiscouragedPrivateApi")
    private fun ensureBlurDrawableHandles() {
        if (blurHandlesResolved) return
        synchronized(this) {
            if (blurHandlesResolved) return
            runCatching {
                getViewRootImplMethod = View::class.java.getMethod("getViewRootImpl").apply {
                    isAccessible = true
                }
                viewSetRequestedFrameRateMethod = runCatching {
                    View::class.java.getMethod("setRequestedFrameRate", Float::class.javaPrimitiveType).apply {
                        isAccessible = true
                    }
                }.getOrNull()
                val vriClass = Class.forName("android.view.ViewRootImpl")
                vriGetSurfaceControlMethod = runCatching {
                    vriClass.getMethod("getSurfaceControl").apply { isAccessible = true }
                }.getOrNull()
                vriPrefRateField = runCatching {
                    vriClass.getDeclaredField("mPreferredFrameRate").apply { isAccessible = true }
                }.getOrNull()
                vriLastPrefRateField = runCatching {
                    vriClass.getDeclaredField("mLastPreferredFrameRate").apply { isAccessible = true }
                }.getOrNull()
                vriPrefCatField = runCatching {
                    vriClass.getDeclaredField("mPreferredFrameRateCategory").apply { isAccessible = true }
                }.getOrNull()
                vriLastPrefCatField = runCatching {
                    vriClass.getDeclaredField("mLastPreferredFrameRateCategory").apply { isAccessible = true }
                }.getOrNull()
                vriCatHighCountField = runCatching {
                    vriClass.getDeclaredField("mFrameRateCategoryHighCount").apply { isAccessible = true }
                }.getOrNull()
                vriCatHighHintCountField = runCatching {
                    vriClass.getDeclaredField("mFrameRateCategoryHighHintCount").apply { isAccessible = true }
                }.getOrNull()
                vriCatNormalCountField = runCatching {
                    vriClass.getDeclaredField("mFrameRateCategoryNormalCount").apply { isAccessible = true }
                }.getOrNull()
                vriCatLowCountField = runCatching {
                    vriClass.getDeclaredField("mFrameRateCategoryLowCount").apply { isAccessible = true }
                }.getOrNull()
                vriConflictedField = runCatching {
                    vriClass.getDeclaredField("mIsFrameRateConflicted").apply { isAccessible = true }
                }.getOrNull()
                vriSetPrefRateMethod = runCatching {
                    vriClass.getDeclaredMethod("setPreferredFrameRate", Float::class.javaPrimitiveType).apply { isAccessible = true }
                }.getOrNull()
                vriSetPrefCatMethod = runCatching {
                    vriClass.getDeclaredMethod("setPreferredFrameRateCategory", Int::class.javaPrimitiveType).apply { isAccessible = true }
                }.getOrNull()
                lpSetPowerSavingsBalancedMethod = runCatching {
                    WindowManager.LayoutParams::class.java.getMethod("setFrameRatePowerSavingsBalanced", Boolean::class.javaPrimitiveType).apply {
                        isAccessible = true
                    }
                }.getOrNull()
                lpIsPowerSavingsBalancedMethod = runCatching {
                    WindowManager.LayoutParams::class.java.getMethod("isFrameRatePowerSavingsBalanced").apply {
                        isAccessible = true
                    }
                }.getOrNull()
                lpMinRefreshRateField = runCatching {
                    WindowManager.LayoutParams::class.java.getDeclaredField("preferredMinDisplayRefreshRate").apply {
                        isAccessible = true
                    }
                }.getOrNull()
                lpMaxRefreshRateField = runCatching {
                    WindowManager.LayoutParams::class.java.getDeclaredField("preferredMaxDisplayRefreshRate").apply {
                        isAccessible = true
                    }
                }.getOrNull()
                createBlurDrawableMethod = runCatching {
                    vriClass.getDeclaredMethod("createBackgroundBlurDrawable").apply { isAccessible = true }
                }.getOrNull()
                val blurClass = Class.forName("com.android.internal.graphics.drawable.BackgroundBlurDrawable")
                blurSetRadiusMethod = blurClass.getMethod("setBlurRadius", Int::class.javaPrimitiveType).apply {
                    isAccessible = true
                }
                blurSetColorMethod = blurClass.getMethod("setColor", Int::class.javaPrimitiveType).apply {
                    isAccessible = true
                }
                blurSetAlphaMethod = runCatching {
                    blurClass.getMethod("setAlpha", Int::class.javaPrimitiveType).apply { isAccessible = true }
                }.getOrNull()
                blurSetCornerRadiusMethod = blurClass.getMethod(
                    "setCornerRadius",
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                ).apply { isAccessible = true }
                blurSetXfermodeMethod = runCatching {
                    blurClass.getMethod("setXfermode", Xfermode::class.java).apply { isAccessible = true }
                }.getOrNull()
                blurPaintField = runCatching {
                    blurClass.getDeclaredField("mPaint").apply { isAccessible = true }
                }.getOrNull()
                blurRectField = runCatching {
                    blurClass.getDeclaredField("mRect").apply { isAccessible = true }
                }.getOrNull()
                blurAggregatorField = runCatching {
                    blurClass.getDeclaredField("mAggregator").apply { isAccessible = true }
                }.getOrNull()
                blurAggregatorOnUpdatedMethod = runCatching {
                    val aggClass = Class.forName("com.android.internal.graphics.drawable.BackgroundBlurDrawable\$Aggregator")
                    aggClass.getDeclaredMethod("onBlurDrawableUpdated", blurClass).apply { isAccessible = true }
                }.getOrNull()
                blurExtField = runCatching {
                    blurClass.getDeclaredField("mBackgroundBlurDrawableExtImpl").apply { isAccessible = true }
                }.getOrNull()
                blurGetWrapperMethod = runCatching {
                    blurClass.getMethod("getWrapper").apply { isAccessible = true }
                }.getOrNull()
                runCatching {
                    val paramClass = Class.forName("com.oplus.graphics.OplusBlurParam")
                    val param = paramClass.getDeclaredConstructor().newInstance()
                    paramClass.getMethod("setBlurType", Int::class.javaPrimitiveType).invoke(param, 2)
                    paramClass.getMethod("setSmoothCornerWeight", Float::class.javaPrimitiveType).invoke(param, 2.0f)
                    cachedKawaseBlurParam = param
                }
            }.onFailure {
                onPanelWarning("background-blur-drawable", it)
            }
            blurHandlesResolved = true
        }
    }

    private fun ensureOplusPostEffectHandles(hostLoader: ClassLoader?): Boolean {
        if (oplusPostEffectResolved) return oplusPostEffectAvailable
        val loader = hostLoader ?: hostAppRef?.get()?.classLoader ?: return false
        synchronized(this) {
            if (oplusPostEffectResolved) return oplusPostEffectAvailable
            runCatching {
                val bdClass = Class.forName("com.oplus.posteffect.BlurDrawable", false, loader)
                val paramClass = Class.forName("com.oplus.posteffect.BlurParam", false, loader)
                oplusBlurCtor2 = runCatching {
                    bdClass.getConstructor(Context::class.java, SurfaceControl::class.java).apply {
                        isAccessible = true
                    }
                }.getOrNull()
                oplusBlurCtor4 = runCatching {
                    bdClass.declaredConstructors.firstOrNull {
                        it.parameterCount == 4 &&
                            it.parameterTypes[0] == SurfaceControl::class.java &&
                            Context::class.java.isAssignableFrom(it.parameterTypes[1])
                    }?.apply { isAccessible = true }
                }.getOrNull()
                oplusBlurSetThresholdMethod = runCatching {
                    bdClass.getMethod("setPositionDrawThresholdPx", Int::class.javaPrimitiveType).apply {
                        isAccessible = true
                    }
                }.getOrNull()
                oplusBlurSetPlaceholderMethod = runCatching {
                    bdClass.getMethod("setPlaceHolderColor", Int::class.javaPrimitiveType).apply {
                        isAccessible = true
                    }
                }.getOrNull()
                oplusBlurGetParamsMethod = bdClass.getMethod("getBlurParams").apply { isAccessible = true }
                oplusBlurSetParamsSyncMethod = (runCatching {
                    bdClass.getMethod("setBlurParamsSync", paramClass)
                }.getOrNull() ?: bdClass.getMethod("setBlurParams", paramClass)).apply { isAccessible = true }
                oplusBlurSetCornerRadiiMethod = bdClass.getMethod("setCornerRadius", FloatArray::class.java).apply {
                    isAccessible = true
                }
                oplusBlurSetCornerFloatMethod = bdClass.getMethod("setCornerRadius", Float::class.javaPrimitiveType).apply {
                    isAccessible = true
                }
                oplusBlurSetAlphaMethod = bdClass.getMethod("setAlpha", Int::class.javaPrimitiveType).apply {
                    isAccessible = true
                }
                oplusBlurRemoveMethod = runCatching {
                    bdClass.getMethod("removeBlurDrawable", Boolean::class.javaPrimitiveType).apply {
                        isAccessible = true
                    }
                }.getOrNull()
                oplusBlurIsRegisteredField = runCatching {
                    bdClass.getField("isRegistered").apply { isAccessible = true }
                }.getOrNull()
                oplusParamGetRadiusMethod = runCatching {
                    paramClass.getMethod("getBlurRadius").apply { isAccessible = true }
                }.getOrNull()
                oplusParamSetRadiusMethod = paramClass.getMethod("setBlurRadius", Int::class.javaPrimitiveType).apply {
                    isAccessible = true
                }
                oplusPostEffectAvailable = (oplusBlurCtor2 != null || oplusBlurCtor4 != null)
                if (oplusPostEffectAvailable) {
                    HookLog.i(TAG, "Bound ColorOS 17 com.oplus.posteffect.BlurDrawable GPU HardwareBuffer engine")
                }
            }.onFailure {
                oplusPostEffectAvailable = false
            }
            oplusPostEffectResolved = true
        }
        return oplusPostEffectAvailable
    }

    private fun attachAsyncBlurRedrawCallback(
        blurDrawable: Drawable,
        hostView: View,
        propagateToAncestors: Boolean = true,
    ) {
        val hostRef = WeakReference(hostView)
        blurDrawable.callback = object : Drawable.Callback {
            override fun invalidateDrawable(who: Drawable) {
                val v = hostRef.get() ?: return
                v.postInvalidateOnAnimation()
                if (!propagateToAncestors) return
                var p = v.parent
                var hops = 0
                while (p is View && hops < 4) {
                    p.postInvalidateOnAnimation()
                    if (isNsslView(p)) break
                    p = p.parent
                    hops++
                }
            }

            override fun scheduleDrawable(who: Drawable, what: Runnable, `when`: Long) {
                val v = hostRef.get() ?: return
                v.postDelayed(what, (`when` - SystemClock.uptimeMillis()).coerceAtLeast(0L))
            }

            override fun unscheduleDrawable(who: Drawable, what: Runnable) {
                hostRef.get()?.removeCallbacks(what)
            }
        }
    }

    private fun createManagedBlurDrawable(
        hostView: View,
        vri: Any,
        propagateToAncestors: Boolean = true,
        preferAospBlur: Boolean = false,
    ): Pair<Drawable, Boolean>? {
        ensureBlurDrawableHandles()
        val ctx = hostView.context
        if (!preferAospBlur && ensureOplusPostEffectHandles(ctx.classLoader)) {
            val sc = runCatching { vriGetSurfaceControlMethod?.invoke(vri) as? SurfaceControl }.getOrNull()
            if (sc != null && sc.isValid) {
                val appCtx = ctx.applicationContext ?: ctx
                val oplusBd = runCatching {
                    (oplusBlurCtor2?.newInstance(appCtx, sc)
                        ?: oplusBlurCtor4?.newInstance(sc, appCtx, true, null)) as? Drawable
                }.getOrNull()
                if (oplusBd != null) {
                    runCatching { oplusBlurSetThresholdMethod?.invoke(oplusBd, 2) }
                    runCatching { oplusBlurSetPlaceholderMethod?.invoke(oplusBd, Color.TRANSPARENT) }
                    attachAsyncBlurRedrawCallback(oplusBd, hostView, propagateToAncestors)
                    return oplusBd to true
                }
            }
        }
        val aospBd = runCatching { createBlurDrawableMethod?.invoke(vri) as? Drawable }.getOrNull() ?: return null
        applySrcOverAndOplusKawaseMode(aospBd)
        attachAsyncBlurRedrawCallback(aospBd, hostView, propagateToAncestors)
        return aospBd to false
    }

    private fun applySrcOverAndOplusKawaseMode(drawable: Drawable) {
        runCatching {
            val m = blurSetXfermodeMethod
            if (m != null) {
                m.invoke(drawable, *arrayOf<Any?>(null))
            } else {
                (blurPaintField?.get(drawable) as? Paint)?.xfermode = null
            }
        }
        val kawaseParam = cachedKawaseBlurParam ?: return
        runCatching {
            val ext = (blurExtField?.get(drawable)) ?: run {
                val wrapper = blurGetWrapperMethod?.invoke(drawable) ?: return@run null
                val getExt = blurWrapperGetExtMethod ?: wrapper.javaClass.getMethod("getExtImpl").apply {
                    isAccessible = true
                }.also { blurWrapperGetExtMethod = it }
                getExt.invoke(wrapper)
            } ?: return@runCatching
            val setParams = blurExtSetParamsMethod ?: ext.javaClass.methods.firstOrNull {
                it.name == "setBlurParams" && it.parameterCount == 1
            }?.apply { isAccessible = true }?.also { blurExtSetParamsMethod = it }
            setParams?.invoke(ext, kawaseParam)
        }
    }

    private fun configureFourCornerBlur(
        drawable: Drawable,
        isOplusPostEffect: Boolean,
        radiusPx: Int,
        blurAlpha: Int,
        tl: Float,
        tr: Float,
        bl: Float,
        br: Float,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int,
    ) {
        if (isOplusPostEffect) {
            runCatching {
                // Set bounds FIRST so BaseDrawable.getBounds() is non-zero before RoundRectPathProvider builds Path
                drawable.setBounds(left, top, right, bottom)
                if (tl <= 0.25f && tr <= 0.25f && bl <= 0.25f && br <= 0.25f) {
                    oplusBlurSetCornerFloatMethod?.invoke(drawable, 0f)
                } else {
                    val radii8 = blurRadiiScratch
                    radii8[0] = tl; radii8[1] = tl; radii8[2] = tr; radii8[3] = tr
                    radii8[4] = br; radii8[5] = br; radii8[6] = bl; radii8[7] = bl
                    oplusBlurSetCornerRadiiMethod?.invoke(drawable, radii8)
                }
                oplusBlurSetAlphaMethod?.invoke(drawable, blurAlpha.coerceIn(0, 255))
                val param = oplusBlurGetParamsMethod?.invoke(drawable)
                if (param != null) {
                    val curR = (oplusParamGetRadiusMethod?.invoke(param) as? Number)?.toInt() ?: -1
                    val registered = runCatching {
                        oplusBlurIsRegisteredField?.getBoolean(drawable) == true
                    }.getOrDefault(false)
                    if (curR != radiusPx || !registered) {
                        oplusParamSetRadiusMethod?.invoke(param, radiusPx)
                        oplusBlurSetParamsSyncMethod?.invoke(drawable, param)
                    }
                }
                drawable.setVisible(true, false)
            }
            return
        }
        runCatching {
            blurSetAlphaMethod?.invoke(drawable, blurAlpha.coerceIn(0, 255))
            blurSetRadiusMethod?.invoke(drawable, radiusPx)
            blurSetColorMethod?.invoke(drawable, Color.TRANSPARENT)
            blurSetCornerRadiusMethod?.invoke(drawable, tl, tr, bl, br)
            drawable.setBounds(left, top, right, bottom)
            drawable.setVisible(true, false)
        }
    }

    private val blurRadiiScratch = FloatArray(8)

    private fun disableBlur(drawable: Drawable, isOplusPostEffect: Boolean) {
        if (isOplusPostEffect) {
            runCatching {
                oplusBlurRemoveMethod?.invoke(drawable, false)
                drawable.setBounds(0, 0, 0, 0)
                drawable.setVisible(false, false)
            }
            return
        }
        runCatching {
            blurSetAlphaMethod?.invoke(drawable, 0)
            blurSetRadiusMethod?.invoke(drawable, 0)
            blurSetColorMethod?.invoke(drawable, Color.TRANSPARENT)
            (blurRectField?.get(drawable) as? RectF)?.setEmpty()
            blurAggregatorField?.get(drawable)?.let { agg ->
                blurAggregatorOnUpdatedMethod?.invoke(agg, drawable)
            }
            drawable.setBounds(0, 0, 0, 0)
            drawable.setVisible(false, false)
        }
    }

    private val tmpSeedLoc = IntArray(2)
    private val tmpCardBoundsRect = Rect()
    private val EMPTY_INT_ARRAY = IntArray(0)
    private val RIPPLE_CSL_DARK = ColorStateList.valueOf(0x33FFFFFF)
    private val RIPPLE_CSL_LIGHT = ColorStateList.valueOf(0x22000000)

    /**
     * ColorOS 17 / AOSP `BackgroundBlurDrawable$Aggregator.getBlurRegionsForFrameLocked()` clears
     * `mFrameRtUpdates` whenever `!forceUpdate` (`mHasUiUpdates == false`) and `keyAt(0) > frameNumber`,
     * leaving `BackgroundBlurDrawable.mRect` permanently empty after `positionLost` (Sleep -> Wake,
     * Unlock -> Lock, or Lockscreen cards returning from shelf overflow after collapsing a group).
     * When `mRect.isEmpty()` on a visible attached view, seed its window bounds immediately and mark
     * `Aggregator.onBlurDrawableUpdated` (`mHasUiUpdates = true`) so SurfaceFlinger receives the blur
     * region on Frame 1 while RenderThread takes over sub-pixel tracking on subsequent frames.
     */
    private fun seedBlurDrawableWindowRectIfNeeded(
        blurDrawable: Drawable,
        isOplusPostEffect: Boolean,
        hostView: View,
        offsetX: Float,
        offsetY: Float,
        bl: Int,
        bt: Int,
        br: Int,
        bbot: Int,
    ) {
        if (isOplusPostEffect) return
        val bw = br - bl
        val bh = bbot - bt
        if (bw <= 2 || bh <= 2) return
        if (!hostView.isAttachedToWindow || !hostView.isShown || effectiveWindowAlpha(hostView) <= 0.01f) {
            disableBlur(blurDrawable, isOplusPostEffect)
            return
        }
        val rectF = runCatching { blurRectField?.get(blurDrawable) as? RectF }.getOrNull() ?: return
        runCatching {
            synchronized(tmpSeedLoc) {
                hostView.getLocationInWindow(tmpSeedLoc)
                val winL = tmpSeedLoc[0].toFloat() + offsetX + bl.toFloat()
                val winT = tmpSeedLoc[1].toFloat() + offsetY + bt.toFloat()
                val winR = winL + bw.toFloat()
                val winB = winT + bh.toFloat()
                if (winR > winL + 2f && winB > winT + 2f && winB > 0f && winT < 5000f) {
                    val wasEmpty = rectF.isEmpty
                    val drifted = wasEmpty ||
                        abs(rectF.left - winL) > 3f ||
                        abs(rectF.top - winT) > 3f ||
                        abs(rectF.right - winR) > 3f ||
                        abs(rectF.bottom - winB) > 3f
                    if (drifted) {
                        rectF.set(winL, winT, winR, winB)
                        val agg = blurAggregatorField?.get(blurDrawable)
                        if (agg != null) {
                            blurAggregatorOnUpdatedMethod?.invoke(agg, blurDrawable)
                        }
                        if (hostView.willNotDraw()) {
                            hostView.setWillNotDraw(false)
                        }
                        if (wasEmpty) {
                            hostView.postInvalidateOnAnimation()
                        }
                    }
                }
            }
        }
    }

    @JvmStatic
    fun isShadeBackdropBlurActive(): Boolean = shadeBackdropBlurCurrentlyActive

    @JvmStatic
    fun releaseShadeBackdropBlur(behind: View?) {
        if (behind == null) return
        backdropBlurEntries.remove(behind)?.let { entry ->
            runCatching { behind.removeOnAttachStateChangeListener(entry.attachListener) }
            runCatching { entry.release() }
        }
        if (backdropBlurEntries.isEmpty()) {
            shadeBackdropBlurCurrentlyActive = false
        }
    }

    @JvmStatic
    fun drawShadeBackdrop(behind: View?, canvas: Canvas?, paintedColor: Int, blurSupported: Boolean) {
        if (behind == null || canvas == null) return
        val paintAlpha = paintedColor ushr 24
        if (paintAlpha == 0) {
            releaseShadeBackdropBlur(behind)
            return
        }
        val ctx = behind.context
        val w = behind.width
        val h = behind.height
        val canBlur = blurSupported && isCrossWindowBlurActive(ctx) && behind.isAttachedToWindow && w > 2 && h > 2
        if (canBlur) {
            ensureBlurDrawableHandles()
            val vri = runCatching { getViewRootImplMethod?.invoke(behind) }.getOrNull()
            if (vri != null) {
                var entry = backdropBlurEntries[behind]
                if (entry != null && entry.viewRoot !== vri) {
                    releaseShadeBackdropBlur(behind)
                    entry = null
                }
                if (entry == null) {
                    val created = createManagedBlurDrawable(
                        behind,
                        vri,
                        propagateToAncestors = false,
                        preferAospBlur = true,
                    )
                    if (created != null) {
                        val l = object : View.OnAttachStateChangeListener {
                            override fun onViewAttachedToWindow(v: View) {}
                            override fun onViewDetachedFromWindow(v: View) {
                                releaseShadeBackdropBlur(v)
                            }
                        }
                        behind.addOnAttachStateChangeListener(l)
                        entry = ShadeBackdropBlurEntry(vri, created.first, created.second, l)
                        backdropBlurEntries[behind] = entry
                    }
                }
                if (entry != null) {
                    val maxTintAlpha = Color.alpha(resolveShadeBackdropColor(ctx, true)).coerceAtLeast(1)
                    val rawBlurAlpha = ((paintAlpha.toFloat() / maxTintAlpha.toFloat()) * 255f).roundToInt().coerceIn(0, 255)
                    val blurAlpha = rawBlurAlpha
                    val maxRadiusPx = shadeBackdropBlurRadiusPx(ctx)
                    val rawScaledR = ((maxRadiusPx.toFloat() * (rawBlurAlpha.toFloat() / 255f))).roundToInt().coerceIn(0, maxRadiusPx)
                    val radiusPx = when {
                        rawBlurAlpha >= 248 -> maxRadiusPx
                        rawScaledR <= 6 -> rawScaledR
                        else -> (rawScaledR / 2) * 2
                    }
                    if (blurAlpha > 2 && radiusPx > 0) {
                        // The AOSP radius is independent of the bounds, corner path and tint.
                        // Oplus must still validate parameter registration when its radius changes.
                        val radiusChanged = entry.lastRadius != radiusPx
                        if (!entry.blurActive || entry.lastW != w || entry.lastH != h ||
                            !entry.blurDrawable.isVisible || (entry.isOplusPostEffect && radiusChanged)
                        ) {
                            configureFourCornerBlur(
                                entry.blurDrawable,
                                entry.isOplusPostEffect,
                                radiusPx,
                                blurAlpha,
                                0f,
                                0f,
                                0f,
                                0f,
                                0,
                                0,
                                w,
                                h,
                            )
                            entry.lastW = w
                            entry.lastH = h
                            entry.blurActive = true
                        } else {
                            if (entry.lastAlpha != blurAlpha) {
                                val setAlpha = if (entry.isOplusPostEffect) oplusBlurSetAlphaMethod else blurSetAlphaMethod
                                runCatching { setAlpha?.invoke(entry.blurDrawable, blurAlpha) }
                            }
                            if (radiusChanged) {
                                runCatching { blurSetRadiusMethod?.invoke(entry.blurDrawable, radiusPx) }
                            }
                        }
                        entry.lastRadius = radiusPx
                        entry.lastAlpha = blurAlpha
                        shadeBackdropBlurCurrentlyActive = true
                        seedBlurDrawableWindowRectIfNeeded(
                            blurDrawable = entry.blurDrawable,
                            isOplusPostEffect = entry.isOplusPostEffect,
                            hostView = behind,
                            offsetX = 0f,
                            offsetY = 0f,
                            bl = 0,
                            bt = 0,
                            br = w,
                            bbot = h,
                        )
                        entry.blurDrawable.draw(canvas)
                    } else if (entry.blurActive) {
                        entry.release()
                        if (backdropBlurEntries.values.none { it.blurActive }) {
                            shadeBackdropBlurCurrentlyActive = false
                        }
                    }
                }
            }
        } else {
            releaseShadeBackdropBlur(behind)
        }
        canvas.drawColor(paintedColor)
    }

    private fun releaseBlurCardEntry(row: View) {
        blurCardEntries.remove(row)?.let { entry ->
            runCatching { row.removeOnAttachStateChangeListener(entry.attachListener) }
            runCatching { entry.release() }
        }
    }

    @JvmStatic
    fun releaseCardBlur(row: View?) {
        if (row == null) return
        releaseBlurCardEntry(row)
        synchronized(activeExpandedGroupHeaders) {
            activeExpandedGroupHeaders[row]?.first?.get()
        }?.let { hdr ->
            releaseExpandedGroupHeaderSurface(hdr)
        }
    }

    @JvmStatic
    fun releaseShelfBlur(shelf: View?) {
        if (shelf == null) return
        shelfBlurEntries.remove(shelf)?.let { old ->
            runCatching { shelf.removeOnAttachStateChangeListener(old.attachListener) }
            runCatching { old.release() }
            runCatching { (shelf.parent as? View)?.invalidate() }
        }
    }

    @Volatile
    private var lastPruneHiddenBlursMs: Long = 0L

    @JvmStatic
    fun pruneHiddenSurfaceBlurs() {
        if (blurCardEntries.isEmpty() && shelfBlurEntries.isEmpty() && expandedHeaderBlurEntries.isEmpty() && customRowBlurEntries.isEmpty()) return
        val now = SystemClock.uptimeMillis()
        if (now - lastPruneHiddenBlursMs < 80L) return
        lastPruneHiddenBlursMs = now
        if (blurCardEntries.isNotEmpty()) {
            val cards = synchronized(blurCardEntries) { blurCardEntries.keys.toList() }
            for (row in cards) {
                if (!row.isAttachedToWindow || !row.isShown || row.visibility != View.VISIBLE || !isRowOnKeyguard(row) || effectiveWindowAlpha(row) <= 0.01f) {
                    releaseBlurCardEntry(row)
                }
            }
        }
        if (shelfBlurEntries.isNotEmpty()) {
            val shelves = synchronized(shelfBlurEntries) { shelfBlurEntries.keys.toList() }
            for (shelf in shelves) {
                if (!shelf.isAttachedToWindow || !shelf.isShown || shelf.visibility != View.VISIBLE || !isRowOnKeyguard(shelf) || effectiveWindowAlpha(shelf) <= 0.01f) {
                    releaseShelfBlur(shelf)
                }
            }
        }
        if (expandedHeaderBlurEntries.isNotEmpty()) {
            val headers = synchronized(expandedHeaderBlurEntries) { expandedHeaderBlurEntries.keys.toList() }
            for (hdr in headers) {
                if (!hdr.isAttachedToWindow || !hdr.isShown || hdr.visibility != View.VISIBLE || !isRowOnKeyguard(hdr) || effectiveWindowAlpha(hdr) <= 0.01f) {
                    releaseExpandedGroupHeaderSurface(hdr)
                }
            }
        }
        if (customRowBlurEntries.isNotEmpty()) {
            val customs = synchronized(customRowBlurEntries) { customRowBlurEntries.keys.toList() }
            for (c in customs) {
                if (!c.isAttachedToWindow || !c.isShown || c.visibility != View.VISIBLE || !isRowOnKeyguard(c) || effectiveWindowAlpha(c) <= 0.01f) {
                    releaseCustomRowBlurSurface(c)
                }
            }
        }
    }

    @JvmStatic
    fun releaseAllTransientRowBlurs() {
        val cards = synchronized(blurCardEntries) { blurCardEntries.keys.toList() }
        for (row in cards) {
            if (!isRowOnKeyguard(row) || effectiveWindowAlpha(row) <= 0.01f) {
                releaseBlurCardEntry(row)
            }
        }
        val shelves = synchronized(shelfBlurEntries) { shelfBlurEntries.keys.toList() }
        for (shelf in shelves) {
            if (!isRowOnKeyguard(shelf) || effectiveWindowAlpha(shelf) <= 0.01f) {
                releaseShelfBlur(shelf)
            }
        }
        val headers = synchronized(expandedHeaderBlurEntries) { expandedHeaderBlurEntries.keys.toList() }
        for (hdr in headers) {
            if (!isRowOnKeyguard(hdr) || effectiveWindowAlpha(hdr) <= 0.01f) {
                releaseExpandedGroupHeaderSurface(hdr)
            }
        }
        val customs = synchronized(customRowBlurEntries) { customRowBlurEntries.keys.toList() }
        for (c in customs) {
            if (!isRowOnKeyguard(c) || effectiveWindowAlpha(c) <= 0.01f) {
                releaseCustomRowBlurSurface(c)
            }
        }
    }

    private fun obtainConfiguredBlurComposite(
        row: View,
        base: GradientDrawable,
        radii: FloatArray?,
        onKeyguard: Boolean,
    ): CardBlurCompositeDrawable? {
        val effAlpha = effectiveWindowAlpha(row)
        if (!row.isAttachedToWindow || effAlpha <= 0.01f) {
            releaseBlurCardEntry(row)
            return null
        }
        val ctx = row.context
        if (!isCrossWindowBlurActive(ctx)) {
            releaseBlurCardEntry(row)
            return null
        }
        ensureBlurDrawableHandles()
        val getVri = getViewRootImplMethod ?: return null
        val vri = runCatching { getVri.invoke(row) }.getOrNull() ?: return null

        var entry = blurCardEntries[row]
        if (entry != null && entry.viewRoot !== vri) {
            releaseBlurCardEntry(row)
            entry = null
        }
        if (entry == null) {
            val created = createManagedBlurDrawable(row, vri, preferAospBlur = true) ?: return null
            val listener = object : View.OnAttachStateChangeListener {
                override fun onViewAttachedToWindow(v: View) {}
                override fun onViewDetachedFromWindow(v: View) {
                    releaseBlurCardEntry(v)
                }
            }
            row.addOnAttachStateChangeListener(listener)
            entry = CardBlurCompositeDrawable(vri, created.first, created.second, base, listener)
            blurCardEntries[row] = entry
        }
        if (entry.hostViewRef?.get() !== row) {
            entry.hostViewRef = WeakReference(row)
        }

        val radiusPx = cardBlurRadiusPx(ctx)
        val tintColor = resolveFrostedCardTintColor(ctx, onKeyguard)
        val blurLayerOpacity = effAlpha.coerceIn(0f, 1f)
        runCatching {
            entry.configure(base, radiusPx, tintColor, radii, blurLayerOpacity)
        }.onFailure {
            onPanelWarning("configure-blur-composite", it)
            releaseBlurCardEntry(row)
            return null
        }
        return entry
    }

    @JvmStatic
    @JvmOverloads
    fun applyCardClipBounds(
        row: View?,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int,
        offsetLeft: Float = 0f,
        offsetTop: Float = 0f,
    ) {
        if (row == null) return
        val shape = ownedCardShapes.getOrPut(row) { OwnedCardShape() }
        shape.left = left
        shape.top = top
        shape.right = right
        shape.bottom = bottom
        shape.updatedAtMs = SystemClock.uptimeMillis()
        blurCardEntries[row]?.let { entry ->
            if (entry.hostViewRef?.get() !== row) {
                entry.hostViewRef = WeakReference(row)
            }
            entry.canvasOffsetLeft = offsetLeft
            entry.canvasOffsetTop = offsetTop
            entry.updateClipBounds(left, top, right, bottom)
        }
    }

    internal fun getOwnedCardRadii(row: View): Pair<Float, Float>? {
        if (!isNotificationCardsEnabled()) return null
        val shape = ownedCardShapes[row] ?: return null
        if (shape.topRadius < 0f || shape.bottomRadius < 0f) return null
        return shape.topRadius to shape.bottomRadius
    }

    private class TrueCapsuleGradientDrawable(
        val originalBase: GradientDrawable,
    ) : GradientDrawable() {
        private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
        }
        private val capsulePath = Path()
        private val startOval = RectF()
        private val endOval = RectF()
        private var managedFillColor: Int = Color.TRANSPARENT
        private var drawAlpha: Int = 255

        override fun mutate(): Drawable = this

        override fun setColor(argb: Int) {
            managedFillColor = argb
            super.setColor(argb)
            invalidateSelf()
        }

        override fun setColor(colorStateList: ColorStateList?) {
            managedFillColor = colorStateList?.defaultColor ?: Color.TRANSPARENT
            super.setColor(colorStateList)
            invalidateSelf()
        }

        override fun setAlpha(alpha: Int) {
            drawAlpha = alpha.coerceIn(0, 255)
            super.setAlpha(drawAlpha)
            invalidateSelf()
        }

        override fun getAlpha(): Int = drawAlpha

        override fun draw(canvas: Canvas) {
            val b = bounds
            val bw = b.width().toFloat()
            val bh = b.height().toFloat()
            if (bw <= 1f || bh <= 1f) return
            val baseA = Color.alpha(managedFillColor)
            val effA = ((baseA * drawAlpha) / 255).coerceIn(0, 255)
            if (effA <= 0) return
            fillPaint.color = (managedFillColor and 0x00FFFFFF) or (effA shl 24)
            val l = b.left.toFloat()
            val t = b.top.toFloat()
            val r = b.right.toFloat()
            val bot = b.bottom.toFloat()
            capsulePath.reset()
            if (bw >= bh) {
                val d = bh
                startOval.set(l, t, l + d, bot)
                endOval.set(r - d, t, r, bot)
                capsulePath.arcTo(startOval, 90f, 180f, true)
                capsulePath.arcTo(endOval, 270f, 180f, false)
                capsulePath.close()
            } else {
                val d = bw
                startOval.set(l, t, r, t + d)
                endOval.set(l, bot - d, r, bot)
                capsulePath.arcTo(startOval, 180f, 180f, true)
                capsulePath.arcTo(endOval, 0f, 180f, false)
                capsulePath.close()
            }
            canvas.drawPath(capsulePath, fillPaint)
        }
    }

    private fun extractExistingCapsuleDrawable(rawDrawable: Drawable?): TrueCapsuleGradientDrawable? {
        return when (rawDrawable) {
            is TrueCapsuleGradientDrawable -> rawDrawable
            is LayerDrawable -> if (rawDrawable.numberOfLayers > 0) rawDrawable.getDrawable(0) as? TrueCapsuleGradientDrawable else null
            else -> null
        }
    }

    private fun extractUnderlyingBaseGradient(rawDrawable: Drawable?): GradientDrawable? {
        return when (rawDrawable) {
            is TrueCapsuleGradientDrawable -> rawDrawable.originalBase
            is FrostedBlurGradientDrawable -> rawDrawable.originalBase
            is GradientDrawable -> rawDrawable
            is LayerDrawable -> {
                val count = rawDrawable.numberOfLayers
                for (idx in 0 until count) {
                    val found = when (val d = rawDrawable.getDrawable(idx)) {
                        is TrueCapsuleGradientDrawable -> d.originalBase
                        is FrostedBlurGradientDrawable -> d.originalBase
                        is GradientDrawable -> d
                        else -> null
                    }
                    if (found != null) return found
                }
                null
            }
            else -> null
        }
    }

    private fun installGradientLayerZero(
        bgView: View,
        customBgField: Field?,
        rawDrawable: Drawable?,
        replacement: GradientDrawable,
        w: Int,
        h: Int,
    ) {
        if (rawDrawable is LayerDrawable && rawDrawable.numberOfLayers > 0) {
            if (rawDrawable.getDrawable(0) !== replacement) {
                rawDrawable.setDrawable(0, replacement)
                replacement.callback = rawDrawable
            }
            for (i in 1 until rawDrawable.numberOfLayers) {
                val upper = rawDrawable.getDrawable(i)
                if (upper is GradientDrawable && upper !== replacement) {
                    upper.mutate()
                    upper.clearColorFilter()
                    upper.setTintList(null)
                    upper.setColor(Color.TRANSPARENT)
                } else if (upper !is GradientDrawable) {
                    val safeFeedback = GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        setColor(Color.TRANSPARENT)
                    }
                    rawDrawable.setDrawable(i, safeFeedback)
                }
            }
            if (w > 2 && h > 2) {
                rawDrawable.setBounds(0, 0, w, h)
                replacement.setBounds(0, 0, w, h)
            }
        } else {
            if (rawDrawable !== replacement) {
                replacement.callback = bgView
                runCatching { customBgField?.set(bgView, replacement) }
            }
            if (w > 2 && h > 2) {
                replacement.setBounds(0, 0, w, h)
            }
        }
    }

    /**
     * Styles `NotificationShelf` (`mBackgroundNormal`) with `25dp` `SRC_OVER` uniform-pill
     * `FrostedBlurGradientDrawable` (`instanceof GradientDrawable`) + `marble` frosted glass tint
     * when Lockscreen/Shade card translucency is active, or opaque surface otherwise.
     */
    internal fun syncShelfSurface(shelf: View, bgNormal: View, customBgField: Field?) {
        val rawDrawable = runCatching { customBgField?.get(bgNormal) as? Drawable }.getOrNull()
        val baseGrad = extractUnderlyingBaseGradient(rawDrawable) ?: return

        trackedShelves.add(shelf)
        if (shelf.clipToOutline) shelf.clipToOutline = false
        if (bgNormal.clipToOutline) bgNormal.clipToOutline = false

        val ctx = shelf.context
        val onKg = isRowOnKeyguard(shelf)
        val density = ctx.resources.displayMetrics.density
        val targetH = (48f * density).roundToInt().coerceAtLeast(2)
        val h = targetH
        val w = (if (bgNormal.width > 0) bgNormal.width else shelf.width).coerceAtLeast(2)
        val pillR = minOf(w, h) / 2f
        val targetSurface = resolveCardColorForSurface(ctx, onKg)

        val wantKgBlur = onKg &&
            !cachedDozingState &&
            shelf.visibility == View.VISIBLE &&
            shelf.isShown &&
            isLockscreenCardTransparencyEnabled() &&
            isCrossWindowBlurActive(ctx) &&
            shelf.isAttachedToWindow &&
            effectiveWindowAlpha(shelf) > 0.01f

        val activeLayerZero: GradientDrawable = if (wantKgBlur) {
            ensureBlurDrawableHandles()
            val vri = runCatching { getViewRootImplMethod?.invoke(shelf) }.getOrNull()
            var entry = shelfBlurEntries[shelf]
            if (entry != null && entry.viewRoot !== vri) {
                runCatching { shelf.removeOnAttachStateChangeListener(entry.attachListener) }
                entry.release()
                shelfBlurEntries.remove(shelf)
                entry = null
            }
            if (entry == null && vri != null) {
                // Use canvas-clipped com.oplus.posteffect.BlurDrawable (matching lockscreen cards & HUNs)
                // instead of async SurfaceFlinger BackgroundBlurDrawable so compact shelf wake/resize never
                // leaks a wider blur halo beyond capsulePath.
                val created = createManagedBlurDrawable(bgNormal, vri, preferAospBlur = false)
                if (created != null) {
                    val l = object : View.OnAttachStateChangeListener {
                        override fun onViewAttachedToWindow(v: View) {}
                        override fun onViewDetachedFromWindow(v: View) {
                            shelfBlurEntries.remove(v)?.release()
                        }
                    }
                    shelf.addOnAttachStateChangeListener(l)
                    entry = FrostedBlurGradientDrawable(vri, created.first, created.second, baseGrad, l)
                    shelfBlurEntries[shelf] = entry
                }
            }
            if (entry != null) {
                entry.capsuleShape = true
                if (entry.hostViewRef?.get() !== bgNormal) {
                    entry.hostViewRef = WeakReference(bgNormal)
                }
                entry.applyManagedStyle(
                    blurRadiusPx = cardBlurRadiusPx(ctx),
                    fillColor = resolveFrostedCardTintColor(ctx, onKeyguard = true),
                    radiusPx = pillR,
                    blurLayerOpacity = 1.0f,
                )
                setSplitGradientRadiiIfChanged(entry, pillR, pillR)
                entry
            } else {
                val cap = extractExistingCapsuleDrawable(rawDrawable) ?: TrueCapsuleGradientDrawable(baseGrad)
                setSplitGradientRadiiIfChanged(cap, pillR, pillR)
                if (cap.color?.defaultColor != targetSurface) cap.setColor(targetSurface)
                cap
            }
        } else {
            releaseShelfBlur(shelf)
            val cap = extractExistingCapsuleDrawable(rawDrawable) ?: TrueCapsuleGradientDrawable(baseGrad)
            setSplitGradientRadiiIfChanged(cap, pillR, pillR)
            if (cap.color?.defaultColor != targetSurface) cap.setColor(targetSurface)
            cap
        }

        setSplitGradientRadiiIfChanged(baseGrad, pillR, pillR)
        if (baseGrad.color?.defaultColor != targetSurface) {
            baseGrad.setColor(targetSurface)
        }
        val hCache = shelfBgHandles ?: resolveShelfBgHandles(bgNormal.javaClass).also { shelfBgHandles = it }
        runCatching {
            hCache.setActualWidth?.invoke(bgNormal, w)
            hCache.setActualHeight?.invoke(bgNormal, h)
            hCache.setClipTopAmount?.invoke(bgNormal, 0)
            hCache.setClipBottomAmount?.invoke(bgNormal, 0)
            hCache.topOverlapField?.setInt(bgNormal, 0)
            hCache.bottomOverlapField?.setInt(bgNormal, 0)
            hCache.bottomIsRoundedField?.setBoolean(bgNormal, true)
            hCache.tintColorField?.setInt(bgNormal, targetSurface)
            hCache.cornerRadiiField?.let { radiiField ->
                val curRadii = radiiField.get(bgNormal) as? FloatArray
                if (curRadii != null && curRadii.size == 8) {
                    for (idx in 0 until 8) curRadii[idx] = pillR
                } else {
                    radiiField.set(bgNormal, floatArrayOf(pillR, pillR, pillR, pillR, pillR, pillR, pillR, pillR))
                }
            }
            hCache.extField?.get(bgNormal)?.let { ext ->
                val getProxy = hCache.getViewBlurProxy ?: ext.javaClass.methods.firstOrNull {
                    it.name == "getViewBlurProxy" && it.parameterCount == 0
                }?.apply { isAccessible = true }.also { hCache.getViewBlurProxy = it }
                val proxy = getProxy?.invoke(ext)
                if (proxy != null) {
                    val setEnabled = hCache.setBlurEnabled ?: proxy.javaClass.methods.firstOrNull {
                        it.name == "setBlurEnabled" && it.parameterCount == 1
                    }?.apply { isAccessible = true }.also { hCache.setBlurEnabled = it }
                    setEnabled?.invoke(proxy, false)
                }
            }
        }
        installGradientLayerZero(bgNormal, customBgField, rawDrawable, activeLayerZero, w, h)
        bgNormal.invalidate()
    }

    private class ShelfBgHandles(
        val setActualWidth: Method?,
        val setActualHeight: Method?,
        val setClipTopAmount: Method?,
        val setClipBottomAmount: Method?,
        val topOverlapField: Field?,
        val bottomOverlapField: Field?,
        val bottomIsRoundedField: Field?,
        val tintColorField: Field?,
        val cornerRadiiField: Field?,
        val extField: Field?,
    ) {
        @Volatile var getViewBlurProxy: Method? = null
        @Volatile var setBlurEnabled: Method? = null
    }

    @Volatile
    private var shelfBgHandles: ShelfBgHandles? = null

    private fun resolveShelfBgHandles(bgCls: Class<*>): ShelfBgHandles = ShelfBgHandles(
        setActualWidth = runCatching { bgCls.getMethod("setActualWidth", Int::class.javaPrimitiveType).apply { isAccessible = true } }.getOrNull(),
        setActualHeight = runCatching { bgCls.getMethod("setActualHeight", Int::class.javaPrimitiveType).apply { isAccessible = true } }.getOrNull(),
        setClipTopAmount = runCatching { bgCls.getMethod("setClipTopAmount", Int::class.javaPrimitiveType).apply { isAccessible = true } }.getOrNull(),
        setClipBottomAmount = runCatching { bgCls.getMethod("setClipBottomAmount", Int::class.javaPrimitiveType).apply { isAccessible = true } }.getOrNull(),
        topOverlapField = runCatching { bgCls.getDeclaredField("mTopOverlap").apply { isAccessible = true } }.getOrNull(),
        bottomOverlapField = runCatching { bgCls.getDeclaredField("mBottomOverlap").apply { isAccessible = true } }.getOrNull(),
        bottomIsRoundedField = runCatching { bgCls.getDeclaredField("mBottomIsRounded").apply { isAccessible = true } }.getOrNull(),
        tintColorField = runCatching { bgCls.getDeclaredField("mTintColor").apply { isAccessible = true } }.getOrNull(),
        cornerRadiiField = runCatching { bgCls.getDeclaredField("mCornerRadii").apply { isAccessible = true } }.getOrNull(),
        extField = runCatching { bgCls.getDeclaredField("mExt").apply { isAccessible = true } }.getOrNull(),
    )

    /**
     * Styles Heads-Up Notification Banners (`NotificationBackgroundView`) with real `28dp`
     * `com.oplus.posteffect.BlurDrawable` inside `FrostedBlurGradientDrawable` (`instanceof GradientDrawable`
     * — immune to `updateBackgroundRadii` `ClassCastException` and locked against ColorOS `#FFFFFFFF`
     * `setTint` overwrites) + M3 `system_surface_container_high` frosted tonal fill + crisp `1dp` M3 border.
     */
    internal fun syncHunSurface(
        row: View,
        bgView: View,
        customBgField: Field?,
        tintColorField: Field?,
        radiusPx: Float,
    ) {
        bgView.isForceDarkAllowed = false
        val rawDrawable = runCatching { customBgField?.get(bgView) as? Drawable }.getOrNull()
        val baseGrad = extractUnderlyingBaseGradient(rawDrawable) ?: return

        val ctx = row.context
        val palette = resolvePalette(ctx)
        val borderWidthPx = 0
        val borderColor = Color.TRANSPARENT
        // Aligned with AOSP Android 17 (marble): HUN banners use opaque M3 surfaceContainerHigh
        // without cross-window background blur (eliminates translucent text bleed-through).
        val wantBlur = false
        val w = (if (bgView.width > 0) bgView.width else row.width).coerceAtLeast(2)
        val h = (if (bgView.height > 0) bgView.height else row.height).coerceAtLeast(2)

        runCatching {
            val bgCls = bgView.javaClass
            val radiiField = hunBgCornerRadiiField
                ?: bgCls.getDeclaredField("mCornerRadii").apply { isAccessible = true }.also { hunBgCornerRadiiField = it }
            val curRadii = radiiField.get(bgView) as? FloatArray
            if (curRadii != null && curRadii.size == 8) {
                for (idx in 0 until 8) curRadii[idx] = radiusPx
            } else {
                radiiField.set(bgView, floatArrayOf(radiusPx, radiusPx, radiusPx, radiusPx, radiusPx, radiusPx, radiusPx, radiusPx))
            }
            val bottomRoundedF = hunBgBottomRoundedField
                ?: bgCls.getDeclaredField("mBottomIsRounded").apply { isAccessible = true }.also { hunBgBottomRoundedField = it }
            bottomRoundedF.setBoolean(bgView, true)
        }

        fun applyOpaqueFallback() {
            baseGrad.clearColorFilter()
            baseGrad.setTintList(null)
            setSplitGradientRadiiIfChanged(baseGrad, radiusPx, radiusPx)
            baseGrad.setStroke(borderWidthPx, borderColor)
            if (baseGrad.color?.defaultColor != palette.hunOpaqueSurface) {
                baseGrad.setColor(palette.hunOpaqueSurface)
            }
            installGradientLayerZero(bgView, customBgField, rawDrawable, baseGrad, w, h)
            runCatching { tintColorField?.setInt(bgView, palette.hunOpaqueSurface) }
        }

        if (!wantBlur) {
            hunBlurEntries.remove(row)?.let { old ->
                runCatching { row.removeOnAttachStateChangeListener(old.attachListener) }
                old.release()
            }
            applyOpaqueFallback()
            return
        }

        ensureBlurDrawableHandles()
        val vri = runCatching { getViewRootImplMethod?.invoke(row) }.getOrNull()
        if (vri == null) {
            applyOpaqueFallback()
            return
        }

        var entry = hunBlurEntries[row]
        if (entry != null && entry.viewRoot !== vri) {
            runCatching { row.removeOnAttachStateChangeListener(entry.attachListener) }
            entry.release()
            hunBlurEntries.remove(row)
            entry = null
        }
        if (entry == null) {
            val created = createManagedBlurDrawable(bgView, vri, preferAospBlur = true)
            if (created != null) {
                val l = object : View.OnAttachStateChangeListener {
                    override fun onViewAttachedToWindow(v: View) {}
                    override fun onViewDetachedFromWindow(v: View) {
                        hunBlurEntries.remove(v)?.release()
                    }
                }
                row.addOnAttachStateChangeListener(l)
                entry = FrostedBlurGradientDrawable(vri, created.first, created.second, baseGrad, l)
                hunBlurEntries[row] = entry
            }
        }

        val activeEntry = entry
        if (activeEntry != null) {
            val blurRadiusPx = cardBlurRadiusPx(ctx)
            activeEntry.applyManagedStyle(
                blurRadiusPx = blurRadiusPx,
                fillColor = palette.frostedHun,
                radiusPx = radiusPx,
                blurLayerOpacity = 1.0f,
                strokeWidthPx = borderWidthPx,
                strokeColor = borderColor,
            )
            installGradientLayerZero(bgView, customBgField, rawDrawable, activeEntry, w, h)
            runCatching { tintColorField?.setInt(bgView, palette.frostedHun) }
        } else {
            applyOpaqueFallback()
        }
    }

    internal fun releaseHunBlur(row: View) {
        hunBlurEntries.remove(row)?.let { old ->
            runCatching { row.removeOnAttachStateChangeListener(old.attachListener) }
            old.release()
        }
    }

    private val appliedGradientRadii = Collections.synchronizedMap(WeakHashMap<GradientDrawable, FloatArray>())

    private fun setGradientRadiiIfChanged(gd: GradientDrawable, radii: FloatArray?) {
        if (radii == null || radii.size < 8) return
        val prev = appliedGradientRadii[gd]
        if (prev != null &&
            prev[0] == radii[0] && prev[1] == radii[1] && prev[2] == radii[2] && prev[3] == radii[3] &&
            prev[4] == radii[4] && prev[5] == radii[5] && prev[6] == radii[6] && prev[7] == radii[7]
        ) {
            return
        }
        val copy = prev ?: FloatArray(8).also { appliedGradientRadii[gd] = it }
        System.arraycopy(radii, 0, copy, 0, 8)
        gd.cornerRadii = copy
    }

    private fun setSplitGradientRadiiIfChanged(gd: GradientDrawable, topR: Float, botR: Float) {
        val prev = appliedGradientRadii[gd]
        if (prev != null &&
            prev[0] == topR && prev[1] == topR && prev[2] == topR && prev[3] == topR &&
            prev[4] == botR && prev[5] == botR && prev[6] == botR && prev[7] == botR
        ) {
            return
        }
        val copy = prev ?: FloatArray(8).also { appliedGradientRadii[gd] = it }
        copy[0] = topR; copy[1] = topR; copy[2] = topR; copy[3] = topR
        copy[4] = botR; copy[5] = botR; copy[6] = botR; copy[7] = botR
        gd.cornerRadii = copy
    }

    @JvmStatic
    fun syncCardSurfaceAndRipple(ripple: RippleDrawable?, row: View?) {
        val content = ripple?.let { if (it.numberOfLayers > 0) it.getDrawable(0) else null }
        val art = content as? LayerDrawable
        val base = when (content) {
            is CardBlurCompositeDrawable -> content.base
            is GradientDrawable -> content
            is LayerDrawable -> {
                if (content.numberOfLayers > 0) {
                    when (val d0 = content.getDrawable(0)) {
                        is CardBlurCompositeDrawable -> d0.base
                        is GradientDrawable -> d0
                        else -> null
                    }
                } else null
            }
            else -> null
        }
        syncCardSurfaceAndRipple(ripple, row, art, base, base?.cornerRadii)
    }

    @JvmStatic
    fun syncCardSurfaceAndRipple(
        ripple: RippleDrawable?,
        row: View?,
        art: LayerDrawable?,
        base: GradientDrawable?,
        radii: FloatArray?,
    ) {
        if (ripple == null || row == null) return
        // CRITICAL: ExpandableNotificationRow extends FrameLayout which defaults to PFLAG_WILL_NOT_DRAW.
        // Without setWillNotDraw(false), row.invalidate() is a hardware-accelerated no-op and never
        // re-records ExpandableNotificationRow.dispatchDraw (Card.drawInRow -> BackgroundBlurDrawable)
        // on SHADE <-> KEYGUARD transitions until a child view expands & collapses!
        if (row.willNotDraw()) {
            row.setWillNotDraw(false)
        }
        ensureRowHandles(row)
        val prevKg = lastRowKeyguardStates[row]
        if (prevKg == null && !trackedCardRows.contains(row)) trackedCardRows.add(row)
        val ctx = row.context
        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val onKeyguard = isRowOnKeyguard(row)
        if (prevKg != onKeyguard) {
            lastRowKeyguardStates[row] = onKeyguard
            if (onKeyguard) {
                forceBlurRectSyncUntilMs = SystemClock.uptimeMillis() + 750L
            }
        }
        val wantTranslucent = if (onKeyguard) {
            isLockscreenCardTransparencyEnabled()
        } else {
            isShadeCardTransparencyEnabled()
        }

        if (radii != null && radii.size >= 8) {
            val shape = ownedCardShapes.getOrPut(row) { OwnedCardShape() }
            shape.topRadius = radii[0].coerceAtLeast(0f)
            shape.bottomRadius = radii[4].coerceAtLeast(0f)
            shape.updatedAtMs = SystemClock.uptimeMillis()
        }

        // Sync RippleDrawable rounded mask only when corner radii actually change so cached card RenderNodes stay valid
        val maskDrawable = rippleMaskCache[ripple]
            ?: (ripple.findDrawableByLayerId(android.R.id.mask) as? GradientDrawable)?.also {
                rippleMaskCache[ripple] = it
            }
        if (maskDrawable != null) {
            setGradientRadiiIfChanged(maskDrawable, radii)
        }

        // Per AGENTS.md §7.2: ONLY create per-card BlurDrawable on raw Lockscreen (onKeyguard == true),
        // and skip while dozing (pure-black AOD) to avoid wasted SurfaceControl blur passes on #000000.
        // Unlocked Shade already has 250px ShadeBackdrop + NotificationStackScrim; per-card BlurDrawable
        // in Shade caused 6-8 concurrent BlurService HardwareBuffer uploads (19.4% jank) & raw desktop blotches.
        val blurComposite = if (onKeyguard && !cachedDozingState && wantTranslucent && art != null && base != null) {
            obtainConfiguredBlurComposite(row, base, radii, onKeyguard = true)
        } else {
            if (blurCardEntries.isNotEmpty()) {
                releaseBlurCardEntry(row)
            }
            null
        }

        if (blurComposite != null && art != null && art.numberOfLayers > 0) {
            var swappedToBlur = false
            if (art.getDrawable(0) !== blurComposite) {
                art.setDrawable(0, blurComposite)
                blurComposite.callback = art
                swappedToBlur = true
            }
            val targetBounds = if (art.bounds.width() > 2 && art.bounds.height() > 2) {
                art.bounds
            } else if (row.width > 2 && row.height > 2) {
                tmpCardBoundsRect.set(0, 0, row.width, row.height)
                tmpCardBoundsRect
            } else {
                art.bounds
            }
            if (blurComposite.bounds != targetBounds && targetBounds.width() > 2 && targetBounds.height() > 2) {
                blurComposite.bounds = targetBounds
                swappedToBlur = true
            }
            if (prevKg != true) {
                swappedToBlur = true
            }
            if (swappedToBlur) {
                art.invalidateSelf()
                ripple.invalidateSelf()
                row.invalidate()
                (row.parent as? View)?.invalidate()
            }
        } else {
            if (art != null && base != null && art.numberOfLayers > 0 && art.getDrawable(0) !== base) {
                art.setDrawable(0, base)
                base.callback = art
                base.bounds = art.bounds
                art.invalidateSelf()
                ripple.invalidateSelf()
                row.invalidate()
            }
            val targetFillColor = resolveCardColorForSurface(ctx, onKeyguard)
            val baseFill = base ?: run {
                val content = if (ripple.numberOfLayers > 0) ripple.getDrawable(0) else null
                when (content) {
                    is GradientDrawable -> content
                    is LayerDrawable -> if (content.numberOfLayers > 0) content.getDrawable(0) as? GradientDrawable else null
                    else -> null
                }
            }
            if (baseFill != null) {
                setGradientRadiiIfChanged(baseFill, radii)
                if (baseFill.color?.defaultColor != targetFillColor) {
                    baseFill.setColor(targetFillColor)
                }
            }
        }

        val rippleColor = if (isDark) 0x33FFFFFF else 0x22000000
        if (configuredRipples[ripple] != rippleColor) {
            ripple.setColor(if (isDark) RIPPLE_CSL_DARK else RIPPLE_CSL_LIGHT)
            configuredRipples[ripple] = rippleColor
        }
        if (rowCardRipples[row] !== ripple) {
            rowCardRipples[row] = ripple
        }

        val suppressedUntil = rowRippleSuppressUntilMs[row]
        if (suppressedUntil != null) {
            if (SystemClock.uptimeMillis() < suppressedUntil) {
                if (!ripple.state.contentEquals(IDLE_ENABLED_STATE)) {
                    ripple.state = IDLE_ENABLED_STATE
                    ripple.jumpToCurrentState()
                }
                return
            } else {
                rowRippleSuppressUntilMs.remove(row)
            }
        }

        val touch = cardTouchStates[row]
        if (touch != null && touch.pressed) {
            val swiping = isRowSwiping(row)
            if (!touch.suppressed && !swiping) {
                ripple.setHotspot(touch.localX, touch.localY)
                if (!ripple.state.contentEquals(PRESSED_ENABLED_STATE)) {
                    ripple.state = PRESSED_ENABLED_STATE
                }
                return
            }
            if (swiping) {
                touch.pressed = false
            }
        }
        val rowState = row.drawableState
        var hasPressed = false
        for (st in rowState) {
            if (st == android.R.attr.state_pressed) {
                hasPressed = true
                break
            }
        }
        // AospPanelsBridge owns card pressed state via delayed touch + click-animation gates;
        // never let stale native ExpandableNotificationRow state_pressed leak into the synthetic
        // ripple while scrolling expanded notification groups.
        val targetState = if (hasPressed) {
            IDLE_ENABLED_STATE
        } else {
            rowState
        }
        if (!ripple.state.contentEquals(targetState)) {
            ripple.state = targetState
        }
    }

    /**
     * Inspects `StatusIconContainer` immediately preceding `HomeStatusBattery` (with fallback to
     * `adjacentSlot` / `mobileAdjacent`) so `OplusSingleBindableStatusBarComposeIconView` (`stacked_mobile`
     * `5G SA !!!!`), `ModernStatusBarWifiView` (`wifi`), and `StatusBarIconView` (`bluetooth`, `zen`, etc.)
     * each receive the exact leading gap needed for a uniform `4.5dp` (`18px`) visual glyph-to-battery gap.
     */
    private fun resolveBatteryLeadingAndTrailingPx(
        host: View,
        adjacentSlot: String?,
        mobileAdjacent: Boolean,
        keyguard: Boolean,
    ): Long {
        val density = host.resources.displayMetrics.density
        val trailPx = ((if (keyguard) 1.5f else 0.5f) * density).roundToInt()

        var detectedKind: String? = null
        val parent = host.parent as? ViewGroup
        if (parent != null) {
            val hostIdx = parent.indexOfChild(host)
            var iconGroup: ViewGroup? = null
            val searchStart = if (hostIdx > 0) hostIdx - 1 else parent.childCount - 1
            for (i in searchStart downTo 0) {
                val sib = parent.getChildAt(i) ?: continue
                if (sib === host || sib.visibility != View.VISIBLE) continue
                if (sib is ViewGroup && (sib.javaClass.name.endsWith("StatusIconContainer") || sib.childCount > 3)) {
                    iconGroup = sib
                    break
                }
            }
            if (iconGroup != null && iconGroup.visibility == View.VISIBLE) {
                if (!statusIconSlotResolved && iconGroup.childCount > 0) {
                    synchronized(this) {
                        if (!statusIconSlotResolved) {
                            val displayable = Reflect.findClassIfExists(
                                "com.android.systemui.statusbar.StatusIconDisplayable",
                                iconGroup.javaClass.classLoader
                            )
                            statusIconGetSlotMethod = runCatching {
                                displayable?.getMethod("getSlot")?.apply { isAccessible = true }
                            }.getOrNull()
                            statusIconGetVisibleStateMethod = runCatching {
                                displayable?.getMethod("getVisibleState")?.apply { isAccessible = true }
                            }.getOrNull()
                            statusIconSlotResolved = true
                        }
                    }
                }
                var rightmost: View? = null
                for (i in iconGroup.childCount - 1 downTo 0) {
                    val child = iconGroup.getChildAt(i) ?: continue
                    if (child.visibility != View.VISIBLE || child.alpha <= 0.05f) continue
                    val w = if (child.width > 0) child.width else child.measuredWidth
                    if (w <= 0) continue
                    val visState = runCatching {
                        (statusIconGetVisibleStateMethod?.invoke(child) as? Number)?.toInt()
                    }.getOrNull()
                    if (visState == 2) continue // STATE_HIDDEN
                    rightmost = child
                    break
                }
                if (rightmost == null) {
                    detectedKind = "none"
                } else {
                    val clsName = rightmost.javaClass.name
                    val slot = (runCatching { statusIconGetSlotMethod?.invoke(rightmost) as? String }.getOrNull())
                        ?.lowercase().orEmpty()
                    detectedKind = when {
                        clsName.contains("Wifi", ignoreCase = true) || slot == "wifi" -> "wifi"
                        clsName.contains("Mobile", ignoreCase = true) ||
                            clsName.contains("ComposeIconView", ignoreCase = true) ||
                            slot.contains("mobile") ||
                            slot == "stacked_mobile" -> "mobile"
                        else -> "standard"
                    }
                }
            }
        }

        val kind = detectedKind ?: run {
            val s = adjacentSlot?.lowercase().orEmpty()
            when {
                s.isEmpty() || s == "none" -> "none"
                mobileAdjacent || s.contains("mobile") -> "mobile"
                s == "wifi" -> "wifi"
                else -> "standard"
            }
        }

        val leadDp = when (kind) {
            "none" -> -2.25f
            "wifi" -> -2.0f     // Compensates ShadeBattery ComposeView's ~2.25dp internal left padding -> 18-19px gap
            "mobile" -> 2.0f    // stacked_mobile / mobile flush right bars + 2.0dp + 2.25dp internal -> 18px gap
            else -> 0.0f        // StatusBarIconView 2.25dp trailing + 2.25dp internal -> 18px gap
        }
        val leadPx = (leadDp * density).roundToInt()
        return (leadPx.toLong() shl 32) or (trailPx.toLong() and 0xFFFFFFFFL)
    }

    private fun detectRightmostStatusIconKind(iconGroup: ViewGroup?): String {
        if (iconGroup == null || iconGroup.visibility != View.VISIBLE || iconGroup.childCount == 0) {
            return "none"
        }
        if (!statusIconSlotResolved) {
            synchronized(this) {
                if (!statusIconSlotResolved) {
                    val displayable = Reflect.findClassIfExists(
                        "com.android.systemui.statusbar.StatusIconDisplayable",
                        iconGroup.javaClass.classLoader
                    )
                    statusIconGetSlotMethod = runCatching {
                        displayable?.getMethod("getSlot")?.apply { isAccessible = true }
                    }.getOrNull()
                    statusIconGetVisibleStateMethod = runCatching {
                        displayable?.getMethod("getVisibleState")?.apply { isAccessible = true }
                    }.getOrNull()
                    statusIconSlotResolved = true
                }
            }
        }
        var rightmost: View? = null
        for (i in iconGroup.childCount - 1 downTo 0) {
            val child = iconGroup.getChildAt(i) ?: continue
            if (child.visibility != View.VISIBLE || child.alpha <= 0.05f) continue
            val w = if (child.width > 0) child.width else child.measuredWidth
            if (w <= 0) continue
            val visState = runCatching {
                (statusIconGetVisibleStateMethod?.invoke(child) as? Number)?.toInt()
            }.getOrNull()
            if (visState == 2) continue // STATE_HIDDEN
            rightmost = child
            break
        }
        if (rightmost == null) return "none"
        val clsName = rightmost.javaClass.name
        val slot = (runCatching { statusIconGetSlotMethod?.invoke(rightmost) as? String }.getOrNull())
            ?.lowercase().orEmpty()
        return when {
            clsName.contains("Wifi", ignoreCase = true) || slot == "wifi" -> "wifi"
            clsName.contains("Mobile", ignoreCase = true) ||
                clsName.contains("ComposeIconView", ignoreCase = true) ||
                slot.contains("mobile") ||
                slot == "stacked_mobile" -> "mobile"
            else -> "standard"
        }
    }

    @JvmStatic
    fun resolveQsBatteryMarginStartPx(icons: ViewGroup?): Int {
        if (icons == null) return 0
        val density = icons.resources.displayMetrics.density
        val marginDp = when (detectRightmostStatusIconKind(icons)) {
            "wifi" -> -2.0f
            "mobile" -> 2.0f
            "none" -> 0.0f
            else -> 0.0f
        }
        return (marginDp * density).roundToInt()
    }

    @Volatile
    private var lastStatusBarInsetDensity: Float = 0f

    private fun captureLiveStatusBarSideInsets(host: View, trailPx: Int) {
        val res = host.resources
        if (res.configuration.orientation != Configuration.ORIENTATION_PORTRAIT) return
        val density = res.displayMetrics.density
        // Once portrait start/end insets are captured for this density, skip per-frame 120Hz tree walks.
        if (statusBarPortraitStartPx > 0 && statusBarPortraitEndPx > 0 && lastStatusBarInsetDensity == density) {
            return
        }
        lastStatusBarInsetDensity = density
        val minPx = (12f * density).roundToInt()
        val maxPx = (48f * density).roundToInt()
        if (sbContentsId < 0) {
            sbContentsId = res.getIdentifier("status_bar_contents", "id", "com.android.systemui")
        }
        if (sbEndContainerId < 0) {
            sbEndContainerId = res.getIdentifier("status_bar_end_side_container", "id", "com.android.systemui")
        }
        if (sbClockId < 0) {
            sbClockId = res.getIdentifier("clock", "id", "com.android.systemui")
        }
        var cur: View? = host
        var contents: View? = null
        var endContainer: View? = null
        var steps = 0
        while (cur != null && steps < 12) {
            val id = cur.id
            if (endContainer == null && sbEndContainerId != 0 && id == sbEndContainerId) {
                endContainer = cur
            }
            if (sbContentsId != 0 && id == sbContentsId) {
                contents = cur
                break
            }
            cur = cur.parent as? View
            steps++
        }
        if (endContainer != null) {
            val isRtl = endContainer.layoutDirection == View.LAYOUT_DIRECTION_RTL
            val endPad = (if (isRtl) endContainer.paddingLeft else endContainer.paddingRight) + trailPx
            if (endPad in minPx..maxPx && statusBarPortraitEndPx != endPad) {
                statusBarPortraitEndPx = endPad
            }
        }
        if (contents != null && sbClockId != 0) {
            val clockView = contents.findViewById<View>(sbClockId)
            if (clockView != null && clockView.visibility == View.VISIBLE && clockView.width > 0) {
                var relX = 0
                var v: View? = clockView
                var depth = 0
                while (v != null && v !== contents && depth < 10) {
                    relX += v.left
                    v = v.parent as? View
                    depth++
                }
                if (v === contents) {
                    val isRtl = contents.layoutDirection == View.LAYOUT_DIRECTION_RTL
                    val startInset = if (isRtl) {
                        (contents.width - (relX + clockView.width)) + clockView.paddingStart
                    } else {
                        relX + clockView.paddingStart
                    }
                    if (startInset in minPx..maxPx && statusBarPortraitStartPx != startInset) {
                        statusBarPortraitStartPx = startInset
                    }
                }
            }
        }
    }

    @JvmStatic
    fun resolveShadeHeaderSidePaddingPx(context: Context, isEnd: Boolean, splitLayout: Boolean): Int {
        val res = context.resources
        val density = res.displayMetrics.density
        val fallback16 = (16f * density).roundToInt()
        if (splitLayout || res.configuration.orientation != Configuration.ORIENTATION_PORTRAIT) {
            return fallback16
        }
        val measured = if (isEnd) statusBarPortraitEndPx else statusBarPortraitStartPx
        if (measured > 0) return measured
        val roundedId = res.getIdentifier("rounded_corner_content_padding", "dimen", "com.android.systemui")
        val sideName = if (isEnd) "status_bar_padding_end" else "status_bar_padding_start"
        val sideId = res.getIdentifier(sideName, "dimen", "com.android.systemui")
        val roundedPx = if (roundedId != 0) runCatching { res.getDimensionPixelSize(roundedId) }.getOrDefault(0) else 0
        val sidePx = if (sideId != 0) runCatching { res.getDimensionPixelSize(sideId) }.getOrDefault(0) else 0
        val combined = roundedPx + sidePx
        return if (combined >= fallback16) combined else (22f * density).roundToInt()
    }

    @JvmStatic
    fun measureStatusBatterySlotWidth(
        host: View,
        original: View,
        batteryView: View,
        adjacentSlot: String?,
        mobileAdjacent: Boolean,
        keyguard: Boolean,
        failed: Boolean,
    ): Int {
        val density = host.resources.displayMetrics.density
        val origW = original.measuredWidth
        if (failed) return origW
        val bw = batteryView.measuredWidth
        val bh = batteryView.measuredHeight
        if (bw <= 0 || bh <= 0) {
            val fallbackTrim = ((if (keyguard) 12.5f else 11.5f) * density).roundToInt()
            return (origW - fallbackTrim).coerceAtLeast(0)
        }
        val scale = ((12.8f * density) / bh.toFloat()).coerceIn(0.5f, 2.0f)
        val renderedW = ceil((bw * scale).toDouble()).toInt()
        val packed = resolveBatteryLeadingAndTrailingPx(host, adjacentSlot, mobileAdjacent, keyguard)
        val leadPx = (packed shr 32).toInt()
        val trailPx = packed.toInt()
        return (leadPx + renderedW + trailPx).coerceAtLeast(1)
    }

    @JvmStatic
    fun positionStatusBatteryArtwork(
        host: View,
        iconView: View,
        batteryView: View,
        adjacentSlot: String?,
        mobileAdjacent: Boolean,
        keyguard: Boolean,
    ): Boolean {
        val bw = batteryView.width
        val bh = batteryView.height
        if (bw <= 0 || bh <= 0) return false
        val density = host.resources.displayMetrics.density
        val scale = ((12.8f * density) / bh.toFloat()).coerceIn(0.5f, 2.0f)
        val renderedWf = bw * scale
        val renderedW = ceil(renderedWf.toDouble()).toInt()
        val packed = resolveBatteryLeadingAndTrailingPx(host, adjacentSlot, mobileAdjacent, keyguard)
        val leadPx = (packed shr 32).toInt()
        val trailPx = packed.toInt()
        val expectedW = (leadPx + renderedW + trailPx).coerceAtLeast(1)

        if (host.width > 0 && abs(host.width - expectedW) > 1) {
            if (pendingBatteryRelayout.add(host)) {
                host.post {
                    pendingBatteryRelayout.remove(host)
                    host.requestLayout()
                }
            }
        }

        val origContainer = (host as? ViewGroup)?.getChildAt(0)
        if (origContainer != null && origContainer !== batteryView && origContainer.visibility != View.VISIBLE) {
            // StatBatteryMeterView.hidden == true (Fluid Cloud covers battery): hide ShadeBattery cleanly
            if (batteryView.alpha != 0f) batteryView.alpha = 0f
        }

        val coordTx = if (origContainer != null && origContainer !== batteryView) {
            if (!statBatteryTransXResolved) {
                synchronized(this) {
                    if (!statBatteryTransXResolved) {
                        statBatteryTransXMethod = runCatching {
                            origContainer.javaClass.getMethod("getTransXForCoord").apply { isAccessible = true }
                        }.getOrNull()
                        statBatteryTransXResolved = true
                    }
                }
            }
            runCatching { (statBatteryTransXMethod?.invoke(origContainer) as? Number)?.toFloat() ?: 0f }.getOrDefault(0f)
        } else 0f

        if (batteryView.pivotX != 0f) batteryView.pivotX = 0f
        if (batteryView.pivotY != 0f) batteryView.pivotY = 0f
        if (batteryView.scaleX != scale) batteryView.scaleX = scale
        if (batteryView.scaleY != scale) batteryView.scaleY = scale

        val hostW = if (host.width > 0) host.width else expectedW
        val isRtl = host.layoutDirection == View.LAYOUT_DIRECTION_RTL
        val tx = (if (isRtl) {
            trailPx.toFloat()
        } else {
            hostW - trailPx - renderedWf
        }) + coordTx
        val hostH = when {
            host.height > 0 -> host.height.toFloat()
            iconView.height > 0 -> (iconView.top + iconView.bottom).toFloat()
            else -> bh * scale
        }
        val ty = ((hostH - bh * scale) / 2f)
        if (batteryView.translationX != tx) batteryView.translationX = tx
        if (batteryView.translationY != ty) batteryView.translationY = ty
        if (!keyguard) {
            captureLiveStatusBarSideInsets(host, trailPx)
        }
        return true
    }

    internal fun onCardTouchEvent(row: View, ev: MotionEvent, hitChildControl: Boolean) {
        val state = cardTouchStates.getOrPut(row) { CardTouchState() }
        val now = SystemClock.uptimeMillis()
        when (ev.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                state.pendingPress?.let { row.removeCallbacks(it) }
                state.pendingPress = null
                activeSwipedRowRef = WeakReference(row)
                state.downX = ev.x
                state.downY = ev.y
                state.downRawX = ev.rawX
                state.downRawY = ev.rawY
                state.localX = ev.x
                state.localY = ev.y
                state.downUptimeMs = now
                state.suppressed = hitChildControl
                state.pressed = false
                updateHunForegroundRipple(row, state)
                if (!hitChildControl) {
                    lateinit var prePress: Runnable
                    prePress = Runnable {
                        if (state.pendingPress !== prePress) return@Runnable
                        state.pendingPress = null
                        if (state.suppressed || isRowSwiping(row) || !row.isAttachedToWindow) return@Runnable
                        state.pressed = true
                        updateHunForegroundRipple(row, state)
                        row.invalidate()
                        (row.parent as? View)?.invalidate()
                    }
                    state.pendingPress = prePress
                    row.postDelayed(prePress, ViewConfiguration.getTapTimeout().toLong())
                }
            }
            MotionEvent.ACTION_MOVE -> {
                state.localX = ev.x
                state.localY = ev.y
                val slop = ViewConfiguration.get(row.context).scaledTouchSlop.toFloat()
                val moved = abs(ev.rawX - state.downRawX) > slop ||
                    abs(ev.rawY - state.downRawY) > slop ||
                    abs(ev.x - state.downX) > slop ||
                    abs(ev.y - state.downY) > slop ||
                    isRowSwiping(row)
                if (moved) {
                    state.pendingPress?.let { row.removeCallbacks(it) }
                    state.pendingPress = null
                    state.suppressed = true
                    state.lastCancelOrScrollUptimeMs = now
                    if (state.pressed) {
                        state.pressed = false
                        updateHunForegroundRipple(row, state)
                        row.invalidate()
                        (row.parent as? View)?.invalidate()
                    }
                    if (row.isPressed) {
                        row.isPressed = false
                    }
                } else if (state.pressed) {
                    updateHunForegroundRipple(row, state)
                }
            }
            MotionEvent.ACTION_CANCEL -> {
                state.pendingPress?.let { row.removeCallbacks(it) }
                state.pendingPress = null
                state.suppressed = true
                state.lastCancelOrScrollUptimeMs = now
                if (state.pressed) {
                    state.pressed = false
                    updateHunForegroundRipple(row, state)
                    row.invalidate()
                    (row.parent as? View)?.invalidate()
                }
                if (row.isPressed) {
                    row.isPressed = false
                }
            }
            MotionEvent.ACTION_UP -> {
                state.pendingPress?.let { row.removeCallbacks(it) }
                state.pendingPress = null
                if (state.pressed) {
                    state.pressed = false
                    updateHunForegroundRipple(row, state)
                    row.invalidate()
                    (row.parent as? View)?.invalidate()
                }
                if (state.suppressed && row.isPressed) {
                    row.isPressed = false
                }
                state.suppressed = false
            }
        }
    }

    internal fun onSystemClickAnimation(row: View, reverse: Boolean) {
        val state = cardTouchStates.getOrPut(row) {
            CardTouchState(
                localX = row.width / 2f,
                localY = row.height / 2f,
            )
        }
        val now = SystemClock.uptimeMillis()
        if (reverse) {
            state.pendingPress?.let { row.removeCallbacks(it) }
            state.pendingPress = null
            if (state.pressed) {
                state.pressed = false
                updateHunForegroundRipple(row, state)
                row.invalidate()
                (row.parent as? View)?.invalidate()
            }
            return
        }
        if (
            state.suppressed ||
            isRowSwiping(row) ||
            (now - state.lastCancelOrScrollUptimeMs) < 300L ||
            state.downUptimeMs == 0L ||
            (now - state.downUptimeMs) > 1500L
        ) {
            return
        }
        // Defer click-animation press until tapTimeout has elapsed so vertical scroll starts never flash
        if ((now - state.downUptimeMs) < ViewConfiguration.getTapTimeout().toLong()) {
            return
        }
        if (!state.pressed) {
            state.pressed = true
            updateHunForegroundRipple(row, state)
            row.invalidate()
            (row.parent as? View)?.invalidate()
        }
    }

    internal fun clearCardTouchState(row: View) {
        cardTouchStates.remove(row)?.let { state ->
            state.pendingPress?.let { row.removeCallbacks(it) }
            state.pendingPress = null
            state.pressed = false
            state.suppressed = false
            updateHunForegroundRipple(row, state)
        }
    }

    private fun updateHunForegroundRipple(row: View, state: CardTouchState) {
        val fg = row.foreground as? RippleDrawable ?: return
        if (state.pressed && !state.suppressed) {
            fg.setHotspot(state.localX, state.localY)
            fg.state = PRESSED_ENABLED_STATE
        } else {
            fg.state = IDLE_ENABLED_STATE
        }
        fg.invalidateSelf()
    }

    @JvmStatic
    fun resolveVisibleCardContentLayout(row: View?, candidate: View?): View? {
        if (candidate != null && candidate.isShown && candidate.alpha > 0f) {
            return candidate
        }
        if (row == null) return candidate
        ensureRowHandles(row)
        val showing = runCatching { getShowingLayoutMethod?.invoke(row) as? View }.getOrNull()
        if (showing != null && showing.isShown && showing.alpha > 0f) {
            return showing
        }
        val pub = runCatching { publicLayoutField?.get(row) as? View }.getOrNull()
        if (pub != null && pub.isShown && pub.alpha > 0f) {
            return pub
        }
        return candidate
    }

    @JvmStatic
    fun resolveCardCanvasLeft(row: View?, bgOrContent: View): Float {
        val baseLeft = bgOrContent.left.toFloat()
        if (row == null) return baseLeft
        val contentTx = computeInnerContentSwipeTx(row)
        val deltaTx = contentTx - bgOrContent.translationX
        return if (abs(deltaTx) > 0.05f) baseLeft + deltaTx else baseLeft
    }

    internal fun computeInnerContentSwipeTx(row: View): Float {
        ensureRowHandles(row)
        val rowTx = row.translationX
        if (abs(rowTx) < 0.05f) {
            val logical = try {
                (getTranslationMethod?.invoke(row) as? Number)?.toFloat()
            } catch (_: Throwable) {
                null
            }
            if (logical != null && abs(logical) > 0.05f) {
                return logical
            }
        }
        try {
            val v2 = privateLayoutField?.get(row) as? View
            if (v2 != null) {
                val tx = v2.translationX
                if (abs(tx) > 0.05f && v2.isShown) return tx
            }
        } catch (_: Throwable) {}
        try {
            val v3 = publicLayoutField?.get(row) as? View
            if (v3 != null) {
                val tx = v3.translationX
                if (abs(tx) > 0.05f && v3.isShown) return tx
            }
        } catch (_: Throwable) {}
        try {
            val v4 = childrenContainerField?.get(row) as? View
            if (v4 != null) {
                val tx = v4.translationX
                if (abs(tx) > 0.05f && v4.isShown) return tx
            }
        } catch (_: Throwable) {}
        return 0f
    }

    private fun ensureRowHandles(row: View) {
        if (rowHandlesResolved) return
        synchronized(this) {
            if (rowHandlesResolved) return
            val loader = row.javaClass.classLoader ?: return
            val rowCls = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            ) ?: return
            rowClassCache = rowCls
            getShowingLayoutMethod = runCatching {
                rowCls.getMethod("getShowingLayout").apply { isAccessible = true }
            }.getOrNull()
            getTranslationMethod = runCatching {
                rowCls.getMethod("getTranslation").apply { isAccessible = true }
            }.getOrNull()
            privateLayoutField = runCatching {
                rowCls.getDeclaredField("mPrivateLayout").apply { isAccessible = true }
            }.getOrNull()
            publicLayoutField = runCatching {
                rowCls.getDeclaredField("mPublicLayout").apply { isAccessible = true }
            }.getOrNull()
            childrenContainerField = runCatching {
                rowCls.getDeclaredField("mChildrenContainer").apply { isAccessible = true }
            }.getOrNull()
            onKeyguardField = runCatching {
                rowCls.getDeclaredField("mOnKeyguard").apply { isAccessible = true }
            }.getOrNull()
            rowHandlesResolved = true
        }
    }

    @JvmStatic
    fun scheduleDeferredStatusIconsDetach(statusIcons: Any?, handler: Handler?, iconsView: View?) {
        if (statusIcons == null) return
        val targetHandler = handler ?: mainHandler
        targetHandler.post {
            runCatching {
                if (iconsView == null || !iconsView.isAttachedToWindow) {
                    val m = cachedCompleteDeferredDetachMethod ?: statusIcons.javaClass.getDeclaredMethod("completeDeferredDetach").apply {
                        isAccessible = true
                    }.also { cachedCompleteDeferredDetachMethod = it }
                    m.invoke(statusIcons)
                }
            }.onFailure {
                onPanelWarning("status-icons-detach", it)
            }
        }
    }

    @JvmStatic
    fun resolveSysUiGraph(app: Application, loader: ClassLoader): Any? {
        return runCatching {
            // Walk actual runtime Application hierarchy (Android 17 / ColorOS 17 uses
            // com.android.systemui.application.impl.SystemUIApplicationImpl extends com.android.systemui.application.SystemUIApplication)
            var cur: Class<*>? = app.javaClass
            while (cur != null && cur != Application::class.java && cur != Any::class.java) {
                val directCompField = cur.declaredFields.firstOrNull {
                    it.name == "mSysUIComponent" || it.type.name.endsWith("SysUIComponent")
                }?.apply { isAccessible = true }
                directCompField?.get(app)?.let { return it }

                val initField = cur.declaredFields.firstOrNull {
                    it.name == "mInitializer" || it.type.name.endsWith("SystemUIInitializer")
                }?.apply { isAccessible = true }
                val initHolder = initField?.get(app)
                if (initHolder != null) {
                    initHolder.javaClass.methods.firstOrNull {
                        it.name == "getSysUIComponent" && it.parameterCount == 0
                    }?.invoke(initHolder)?.let { return it }
                }
                cur = cur.superclass
            }

            app.javaClass.methods.firstOrNull {
                it.name == "getSysUIComponent" && it.parameterCount == 0
            }?.invoke(app)?.let { return it }

            val initializerHolder = runCatching {
                val sysUiAppClass = Class.forName("com.android.systemui.SystemUIApplication", false, loader)
                val field = sysUiAppClass.declaredFields.firstOrNull {
                    it.name == "mInitializer" || it.type.name.endsWith("SystemUIInitializer")
                }?.apply { isAccessible = true }
                field?.get(app)
            }.getOrNull()

            if (initializerHolder != null) {
                val getComp = initializerHolder.javaClass.methods.firstOrNull {
                    it.name == "getSysUIComponent" && it.parameterCount == 0
                }
                getComp?.invoke(initializerHolder)?.let { return it }
            }

            val factoryProvider = Class.forName("com.android.systemui.SystemUIAppComponentFactoryBase", false, loader)
            val compField = factoryProvider.declaredFields.firstOrNull {
                it.name == "systemUIInitializer" || it.type.name.endsWith("SystemUIInitializer")
            }?.apply { isAccessible = true }
            val staticInit = compField?.get(null)
            staticInit?.javaClass?.methods?.firstOrNull {
                it.name == "getSysUIComponent" && it.parameterCount == 0
            }?.invoke(staticInit)
        }.onFailure {
            onPanelWarning("sysui-graph", it)
        }.getOrNull()
    }

    @JvmStatic
    fun onRuntimeAttached(runtime: Any, combinedQs: Any, notificationCards: Any, app: Application) {
        hostAppRef = WeakReference(app)
        runCatching { ShadeMotionHistory.install(app) }
            .onFailure { HookLog.w(TAG, "Shade motion recorder unavailable", it) }
        runCatching {
            val cardsClass = notificationCards.javaClass
            cardsSetEnabled = cardsClass.getDeclaredMethod("setEnabled", Boolean::class.javaPrimitiveType).apply {
                isAccessible = true
            }
            cardsUpdate = cardsClass.getDeclaredMethod("update", View::class.java).apply {
                isAccessible = true
            }
            cardsClear = cardsClass.getDeclaredMethod("clear").apply {
                isAccessible = true
            }
            cardsRef = WeakReference(notificationCards)
            if (transparencyPrefListener == null) {
                ModuleRuntime.nativePrefs()?.let { prefs ->
                    val l = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
                        if (key == null ||
                            key == PrefKeys.AOSP_NOTIFICATION_CARDS ||
                            key == PrefKeys.AOSP_NOTIF_TRANSPARENCY_SHADE ||
                            key == PrefKeys.AOSP_NOTIF_TRANSPARENCY_LOCKSCREEN
                        ) {
                            lastStandaloneDriveUptimeMs = 0L
                            lastSyncedCardsEnabled = null
                            mainHandler.post {
                                val activeRows = synchronized(trackedCardRows) { trackedCardRows.toList() }
                                activeRows.forEach { r ->
                                    r.invalidate()
                                    (r.parent as? View)?.invalidate()
                                }
                                val activeShelves = synchronized(trackedShelves) { trackedShelves.toList() }
                                activeShelves.forEach { s ->
                                    s.invalidate()
                                    (s.parent as? View)?.invalidate()
                                }
                            }
                        }
                    }
                    transparencyPrefListener = l
                    prefs.registerOnSharedPreferenceChangeListener(l)
                }
            }
            if (!screenWakeReceiverRegistered) {
                screenWakeReceiverRegistered = true
                runCatching {
                    val filter = IntentFilter().apply {
                        addAction(Intent.ACTION_SCREEN_OFF)
                        addAction(Intent.ACTION_SCREEN_ON)
                    }
                    val mainHandler = Handler(Looper.getMainLooper())
                    val wakeRefreshTask = Runnable {
                        val anyAnchor = synchronized(trackedCardRows) {
                            trackedCardRows.firstOrNull { it.isAttachedToWindow }
                        } ?: cachedNsslRef?.get()
                        if (anyAnchor != null) {
                            refreshLockscreenBlurSurfacesOnWake(anyAnchor.rootView ?: anyAnchor)
                        }
                    }
                    app.registerReceiver(
                        object : BroadcastReceiver() {
                            override fun onReceive(context: Context?, intent: Intent?) {
                                when (intent?.action) {
                                    Intent.ACTION_SCREEN_OFF -> {
                                        cachedInteractiveState = false
                                        lastInteractiveCheckMs = SystemClock.uptimeMillis()
                                        clearAllShadeWindowFrameRateVotes()
                                        setLockedQsUdfpsSuppress(false)
                                        dev.nonlog.colorosnative.panels.ShadeBackdrop.releaseActiveForScreenOff()
                                    }
                                    Intent.ACTION_SCREEN_ON -> {
                                        cachedInteractiveState = true
                                        cachedDozingState = false
                                        lastInteractiveCheckMs = SystemClock.uptimeMillis()
                                        forceBlurRectSyncUntilMs = SystemClock.uptimeMillis() + 1200L
                                        restoreShadeWindowFrameRateVotes()
                                        mainHandler.removeCallbacks(wakeRefreshTask)
                                        wakeRefreshTask.run()
                                        mainHandler.postDelayed(wakeRefreshTask, 90L)
                                        mainHandler.postDelayed(wakeRefreshTask, 240L)
                                    }
                                }
                            }
                        },
                        filter,
                    )
                }
            }
            HookLog.i(TAG, "AOSP Panels runtime attached to ${app.packageName}")
        }.onFailure {
            HookLog.w(TAG, "Failed to bind NotificationCards reflection handles", it)
        }
    }

    @JvmStatic
    fun updateSplitShadeActive(active: Boolean) {
        shadeSplitLayoutActive = active
    }

    @JvmStatic
    fun isSplitShadeActive(): Boolean =
        shadeDecorCurrentlyOpen && shadeSplitLayoutActive && isCombinedQsEnabled()

    @JvmStatic
    fun updateShadeDecorState(open: Boolean, fullQsOrEditing: Boolean) {
        val wasOpen = shadeDecorCurrentlyOpen
        shadeDecorCurrentlyOpen = open
        shadeFullQsOrEditing = open && fullQsOrEditing
        if (open && !wasOpen) {
            pruneHiddenSurfaceBlurs()
        }
        if (!open) {
            shadeSplitLayoutActive = false
            currentQsExpansion = 0f
            fullQsExitActive = false
            fullQsCollapseSuppressUntilMs = 0L
            setLockedQsUdfpsSuppress(false)
        } else {
            val now = SystemClock.uptimeMillis()
            lastShadeDecorDriveUptimeMs = now
            lastStandaloneDriveUptimeMs = now
        }
        if (wasOpen != open) {
            ColorOs17QsFixes.onShadeDecorOpenChanged(open)
        }
    }

    @JvmStatic
    fun forceCloseShadeDecorForKeyguard() {
        val wasOpen = shadeDecorCurrentlyOpen
        shadeDecorCurrentlyOpen = false
        shadeFullQsOrEditing = false
        shadeSplitLayoutActive = false
        fullQsExitActive = false
        fullQsCollapseSuppressUntilMs = 0L
        currentQsExpansion = 0f
        currentShadeExpansionFraction = 0f
        lsNotificationCenterActive = false
        lsNotificationCenterClosing = false
        lockedQsExpansionAuthoritative = false
        setLockedQsUdfpsSuppress(false)
        dev.nonlog.colorosnative.panels.ShadeBackdrop.releaseActiveForScreenOff()
        if (wasOpen) {
            ColorOs17QsFixes.onShadeDecorOpenChanged(false)
        }
    }

    @Volatile
    private var lockedQsUdfpsSuppress: Boolean = false

    @Volatile
    var onLockedQsUdfpsSuppressChanged: ((Boolean) -> Unit)? = null

    @Volatile
    private var lockedQsExpansionAuthoritative: Boolean = false

    @Volatile
    var onKeyguardQsExpansionChanged: ((Float) -> Unit)? = null

    @JvmStatic
    fun isLockedQsUdfpsSuppressed(): Boolean = lockedQsUdfpsSuppress

    private fun setLockedQsUdfpsSuppress(suppress: Boolean) {
        if (lockedQsUdfpsSuppress != suppress) {
            lockedQsUdfpsSuppress = suppress
            onLockedQsUdfpsSuppressChanged?.invoke(suppress)
        }
    }

    @JvmStatic
    fun updateCurrentQsExpansion(fraction: Float) {
        updateCurrentQsExpansion(fraction, false)
    }

    @JvmStatic
    fun updateCurrentQsExpansion(fraction: Float, lockedShade: Boolean) {
        val clamped = if (fraction.isFinite()) fraction.coerceIn(0f, 1f) else 0f
        val prev = currentQsExpansion
        val prevAuth = lockedQsExpansionAuthoritative
        currentQsExpansion = clamped
        ShadeMotionHistory.changed(currentShadeExpansionFraction, clamped, lockedShade)
        val nowAuth = isCombinedQsEnabled() && (lockedShade || shadeDecorCurrentlyOpen)
        lockedQsExpansionAuthoritative = nowAuth
        setLockedQsUdfpsSuppress(lockedShade && isInteractiveNow() && clamped > 0.02f)
        if (isCombinedQsEnabled() && (lockedShade || prevAuth) &&
            (kotlin.math.abs(clamped - prev) > 0.0005f || prevAuth != nowAuth)
        ) {
            onKeyguardQsExpansionChanged?.invoke(clamped)
        }
        if (clamped > 0.005f && clamped < 0.995f) {
            reassertActiveShadeVri120IfNeeded()
        }
    }

    @JvmStatic
    fun isBridgeQsExpansionAuthoritative(): Boolean =
        isCombinedQsEnabled() && lockedQsExpansionAuthoritative

    @JvmStatic
    fun currentQsExpansionAuthoritative(): Float =
        if (isCombinedQsEnabled() && lockedQsExpansionAuthoritative) currentQsExpansion else 0f

    @JvmStatic
    fun currentQsExpansionFraction(): Float =
        if (shadeDecorCurrentlyOpen && isCombinedQsEnabled()) currentQsExpansion else 0f

    @JvmStatic
    fun isMidQsExpansion(): Boolean {
        val f = currentQsExpansionFraction()
        return f > 0.04f && f < 0.98f
    }

    @JvmStatic
    fun setFullQsExitActive(active: Boolean) {
        fullQsExitActive = active
        if (active) {
            fullQsCollapseSuppressUntilMs = SystemClock.uptimeMillis() + 550L
        }
    }

    @JvmStatic
    fun shouldSuppressNotificationStackDraw(): Boolean {
        if (!isCombinedQsEnabled()) return false
        if (shadeSplitLayoutActive) return false
        // Always suppress notification stack behind Full QS / tile editor / Full QS exit
        // even while swiping up directly to collapse Full QS; in normal Notification Shade
        // (qsExpansion < 0.98f), never hard-cut dispatchDraw so Pane.PORTRAIT fades smoothly.
        if (shadeFullQsOrEditing || currentQsExpansion >= 0.98f || fullQsExitActive) return true
        if (isShadePullingDown()) return false
        return SystemClock.uptimeMillis() < fullQsCollapseSuppressUntilMs
    }

    @JvmStatic
    fun onQsDetailDialogShown(dialog: Dialog?) {
        if (dialog == null) return
        val name = dialog.javaClass.name
        if (name.contains("ScreenRecord", ignoreCase = true) ||
            name.contains("MediaProjection", ignoreCase = true) ||
            name.contains("Recorder", ignoreCase = true) ||
            name.contains("Cast", ignoreCase = true)
        ) {
            clearQsDialogShadeHold()
            return
        }
        activeQsDetailDialogs[dialog] = true
        qsDialogHoldShadeOpenUntilMs = SystemClock.uptimeMillis() + 800L
    }

    @JvmStatic
    fun isTrackedQsDetailDialog(dialog: Dialog?): Boolean =
        dialog != null && activeQsDetailDialogs.containsKey(dialog)

    @JvmStatic
    fun onQsDetailDialogDismissing(dialog: Dialog?) {
        if (dialog != null && !activeQsDetailDialogs.containsKey(dialog)) return
        qsDialogHoldShadeOpenUntilMs = maxOf(qsDialogHoldShadeOpenUntilMs, SystemClock.uptimeMillis() + 700L)
    }

    @JvmStatic
    fun onQsDetailDialogStopped(dialog: Dialog?) {
        if (dialog != null) {
            activeQsDetailDialogs.remove(dialog)
        }
        qsDialogHoldShadeOpenUntilMs = maxOf(qsDialogHoldShadeOpenUntilMs, SystemClock.uptimeMillis() + 450L)
    }

    @JvmStatic
    fun notifyQsDialogActivityLaunch() {
        qsDialogLaunchingActivityUntilMs = SystemClock.uptimeMillis() + 1600L
        qsDialogHoldShadeOpenUntilMs = 0L
        activeQsDetailDialogs.clear()
    }

    @JvmStatic
    fun clearQsDialogShadeHold() {
        qsDialogHoldShadeOpenUntilMs = 0L
        activeQsDetailDialogs.clear()
    }

    @JvmStatic
    fun shouldBlockShadeCollapseFromQsDialog(): Boolean {
        if (!isCombinedQsEnabled() || !shadeDecorCurrentlyOpen) return false
        val now = SystemClock.uptimeMillis()
        if (now < qsDialogLaunchingActivityUntilMs) return false
        synchronized(activeQsDetailDialogs) {
            val it = activeQsDetailDialogs.keys.iterator()
            while (it.hasNext()) {
                val d = it.next()
                if (!d.isShowing) {
                    it.remove()
                }
            }
            if (activeQsDetailDialogs.isNotEmpty()) return true
        }
        return now < qsDialogHoldShadeOpenUntilMs
    }

    @Volatile
    private var currentShadeExpansionFraction: Float = 0f

    @JvmStatic
    fun reportShadeExpansionFraction(fraction: Float) {
        val next = fraction.coerceIn(0f, 1f)
        if (currentShadeExpansionFraction != next) {
            currentShadeExpansionFraction = next
            ShadeMotionHistory.changed(next, currentQsExpansion)
        }
    }

    @JvmStatic
    fun currentShadeExpansionFraction(): Float = currentShadeExpansionFraction

    @JvmStatic
    fun isShadePullingDown(): Boolean =
        currentShadeExpansionFraction > 0.001f && currentShadeExpansionFraction < 0.995f

    @JvmStatic
    fun isShadeDecorOpen(): Boolean = shadeDecorCurrentlyOpen

    @JvmStatic
    fun isFullQsOrEditorCoveringNotifications(): Boolean =
        shadeFullQsOrEditing && isCombinedQsEnabled()

    @JvmStatic
    fun notifyCardsDrivenByShadeDecor() {
        val now = SystemClock.uptimeMillis()
        val wasOpen = shadeDecorCurrentlyOpen
        shadeDecorCurrentlyOpen = true
        lastShadeDecorDriveUptimeMs = now
        lastStandaloneDriveUptimeMs = now
        if (!wasOpen) {
            pruneHiddenSurfaceBlurs()
            ColorOs17QsFixes.onShadeDecorOpenChanged(true)
        }
    }

    @JvmStatic
    fun driveLockscreenCardsWhenShadeClosed(frame: View?) {
        val wasOpen = shadeDecorCurrentlyOpen
        shadeDecorCurrentlyOpen = false
        shadeFullQsOrEditing = false
        shadeSplitLayoutActive = false
        fullQsExitActive = false
        fullQsCollapseSuppressUntilMs = 0L
        currentQsExpansion = 0f
        if (wasOpen) {
            ColorOs17QsFixes.onShadeDecorOpenChanged(false)
        }
        if (frame == null) return
        driveNotificationCardsInternal(frame, allowWhenCombinedQsEnabled = true)
    }

    internal fun isShade120GuardActiveFor(vri: Any?): Boolean =
        vri != null && cachedInteractiveState && !cachedDozingState && shadeWindows.any { it.root?.get() === vri }

    internal fun onDozingStateChanged(dozing: Boolean) {
        val changed = cachedDozingState != dozing
        cachedDozingState = dozing
        if (dozing) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                clearAllShadeWindowFrameRateVotes()
            } else {
                mainHandler.post { if (cachedDozingState) clearAllShadeWindowFrameRateVotes() }
            }
        } else if (changed && cachedInteractiveState) {
            if (Looper.myLooper() == Looper.getMainLooper()) restoreShadeWindowFrameRateVotes()
            else mainHandler.post { restoreShadeWindowFrameRateVotes() }
        }
    }

    private fun restoreShadeWindowFrameRateVotes() {
        if (!isInteractiveNow()) return
        for (state in shadeWindows) {
            val window = state.view.get() ?: continue
            if (window.isAttachedToWindow) {
                state.nextCheckMs = 0L
                syncShadeWindowFrameRate(window)
            }
        }
    }

    internal fun clearAllShadeWindowFrameRateVotes() {
        for (state in shadeWindows) {
            val window = state.view.get() ?: continue
            runCatching { syncShadeWindowFrameRate(window, forceClear = true) }
        }
    }

    internal fun onShadeWindowDetached(window: View) {
        // View.isAttachedToWindow may still be true inside onViewDetachedFromWindow.
        syncShadeWindowFrameRate(window, forceClear = true)
        shadeWindowLpModified.remove(window)
        shadeWindows = shadeWindows.filter { it.view.get()?.let { view -> view !== window } == true }.toTypedArray()
    }

    private fun resolve120DisplayModeId(windowView: View?): Int {
        if (windowView == null) return lastResolved120ModeId
        return runCatching {
            val display = windowView.display ?: return lastResolved120ModeId
            val active = display.mode ?: return lastResolved120ModeId
            val w = active.physicalWidth
            val h = active.physicalHeight
            var bestId = 0
            var bestFps = 0f
            for (m in display.supportedModes) {
                if (m.physicalWidth == w && m.physicalHeight == h && m.refreshRate >= 118.5f && m.refreshRate > bestFps) {
                    bestFps = m.refreshRate
                    bestId = m.modeId
                }
            }
            if (bestId != 0) {
                lastResolved120ModeId = bestId
            }
            bestId
        }.getOrDefault(lastResolved120ModeId)
    }

    private fun stampShadeLayoutParamsFields(
        lp: WindowManager.LayoutParams?,
        enable120: Boolean,
        targetModeId: Int = 0,
    ) {
        if (lp == null) return
        ensureBlurDrawableHandles()
        runCatching {
            if (enable120) {
                lpSetPowerSavingsBalancedMethod?.invoke(lp, false)
                if (targetModeId != 0) {
                    lp.preferredDisplayModeId = targetModeId
                }
                lp.preferredRefreshRate = 120.0f
                lpMinRefreshRateField?.setFloat(lp, 120.0f)
                lpMaxRefreshRateField?.setFloat(lp, 120.0f)
            } else {
                lpSetPowerSavingsBalancedMethod?.invoke(lp, true)
                lp.preferredDisplayModeId = 0
                lp.preferredRefreshRate = 0.0f
                lpMinRefreshRateField?.setFloat(lp, 0.0f)
                lpMaxRefreshRateField?.setFloat(lp, 0.0f)
            }
        }
    }

    internal fun onShadeWindowControllerApplyPre(
        controller: Any,
        lp: WindowManager.LayoutParams?,
        lpChanged: WindowManager.LayoutParams?,
        lpChangedField: Field?,
        windowView: View?,
        stateDozing: Boolean,
    ) {
        if (lpChangedField != null && shadeControllers[windowView]?.owner?.get() !== controller) {
            shadeControllers[windowView] = ShadeController(controller, lpChangedField)
        }
        if (!stateDozing && (!cachedInteractiveState || cachedDozingState)) {
            val ctx = windowView?.context ?: hostApplicationContext()
            val pm = ctx?.getSystemService(PowerManager::class.java)
            if (pm?.isInteractive == true) {
                cachedInteractiveState = true
                cachedDozingState = false
            }
        }
        val want120 = !stateDozing &&
            cachedInteractiveState &&
            !cachedDozingState &&
            (isCombinedQsEnabled() || isNotificationCardsEnabled())
        val targetModeId = if (want120 && (lpChanged != null || lp != null)) resolve120DisplayModeId(windowView) else 0
        stampShadeLayoutParamsFields(lpChanged, want120, targetModeId)
        if (lp !== lpChanged) stampShadeLayoutParamsFields(lp, want120, targetModeId)
        if (windowView != null) {
            shadeWindowLpModified[windowView] = want120
        }
    }

    private fun syncControllerLpChanged(windowView: View, enable120: Boolean, targetModeId: Int = 0) {
        val binding = shadeControllers[windowView] ?: shadeControllers[null] ?: return
        val ctrl = binding.owner.get() ?: return
        val lpChanged = runCatching { binding.lpChanged.get(ctrl) as? WindowManager.LayoutParams }.getOrNull() ?: return
        stampShadeLayoutParamsFields(lpChanged, enable120, targetModeId)
    }

    private fun reassertActiveShadeVri120IfNeeded() {
        if (!isInteractiveNow()) return
        val now = SystemClock.uptimeMillis()
        for (state in shadeWindows) {
            val vri = state.root?.get() ?: continue
            // Retain immediate correction of conflicting votes during expansion, even
            // while the heavier window layout / SurfaceControl check is throttled.
            if (now - state.lastAssertMs < 180L && hasStableShadeRate(vri, missingLastRate = 120f)) continue
            if (Trace.isEnabled()) Trace.setCounter("COSN shade 120 reasserts", ++shadeRateReasserts)
            state.lastAssertMs = now
            assertShadeVri120(vri)
        }
    }

    private fun hasStableShadeRate(vri: Any, missingLastRate: Float): Boolean {
        val curPref = runCatching { vriPrefRateField?.getFloat(vri) }.getOrNull() ?: 120f
        val curLast = runCatching { vriLastPrefRateField?.getFloat(vri) }.getOrNull() ?: missingLastRate
        val curCat = runCatching { vriLastPrefCatField?.getInt(vri) }.getOrNull() ?: 0
        return curPref >= 119f && curLast >= 119f && curCat == 0
    }

    private fun assertShadeVri120(vri: Any) {
        runCatching { vriConflictedField?.setBoolean(vri, false) }
        runCatching { vriCatHighCountField?.setInt(vri, 0) }
        runCatching { vriCatHighHintCountField?.setInt(vri, 0) }
        runCatching { vriCatNormalCountField?.setInt(vri, 0) }
        runCatching { vriCatLowCountField?.setInt(vri, 0) }
        runCatching { vriPrefCatField?.setInt(vri, 0) }
        runCatching { vriLastPrefCatField?.setInt(vri, 0) }
        runCatching { vriSetPrefCatMethod?.invoke(vri, 0) }
        runCatching { vriSetPrefRateMethod?.invoke(vri, 120.0f) }
        runCatching { vriPrefRateField?.setFloat(vri, 120.0f) }
        runCatching { vriLastPrefRateField?.setFloat(vri, 120.0f) }
    }

    private fun applyShadeWindowLayoutParams120(windowView: View, enable120: Boolean) {
        val lp = windowView.layoutParams as? WindowManager.LayoutParams ?: return
        if (!windowView.isAttachedToWindow) {
            if (!enable120) shadeWindowLpModified.remove(windowView)
            return
        }
        if (enable120) {
            val targetModeId = resolve120DisplayModeId(windowView)
            val curBalanced = runCatching {
                lpIsPowerSavingsBalancedMethod?.invoke(lp) as? Boolean
            }.getOrNull() ?: true
            val curMinRate = runCatching { lpMinRefreshRateField?.getFloat(lp) }.getOrNull() ?: 0f
            val needsUpdate = shadeWindowLpModified[windowView] != true ||
                curBalanced ||
                (targetModeId != 0 && lp.preferredDisplayModeId != targetModeId) ||
                lp.preferredRefreshRate < 119f ||
                curMinRate < 119f
            syncControllerLpChanged(windowView, true, targetModeId)
            if (!needsUpdate) return
            // Avoid synchronous relayoutWindow(params=true) Binder IPC stall mid-gesture if already armed
            if (shadeWindowLpModified[windowView] == true && (isMidQsExpansion() || isShadePullingDown())) {
                stampShadeLayoutParamsFields(lp, true, targetModeId)
                return
            }
            runCatching {
                stampShadeLayoutParamsFields(lp, true, targetModeId)
                val wm = windowView.context.getSystemService(WindowManager::class.java)
                wm?.updateViewLayout(windowView, lp)
                shadeWindowLpModified[windowView] = true
            }
        } else {
            syncControllerLpChanged(windowView, false)
            if (shadeWindowLpModified[windowView] != true &&
                lp.preferredDisplayModeId == 0 &&
                lp.preferredRefreshRate == 0f
            ) {
                return
            }
            shadeWindowLpModified[windowView] = false
            runCatching {
                stampShadeLayoutParamsFields(lp, false)
                val wm = windowView.context.getSystemService(WindowManager::class.java)
                wm?.updateViewLayout(windowView, lp)
            }
        }
    }

    internal fun syncShadeWindowFrameRate(windowView: View, forceClear: Boolean = false) {
        ensureBlurDrawableHandles()
        val attached = windowView.isAttachedToWindow
        var state = shadeWindows.firstOrNull { it.view.get() === windowView }
        if (state == null && attached && !forceClear) {
            state = ShadeWindowRate(windowView)
            shadeWindows += state
        }
        val now = SystemClock.uptimeMillis()
        val prevInteractive = cachedInteractiveState
        val interactive = if (forceClear) {
            false
        } else if (now - lastInteractiveCheckMs < 250L) {
            cachedInteractiveState
        } else {
            lastInteractiveCheckMs = now
            runCatching {
                windowView.context.getSystemService(PowerManager::class.java)?.isInteractive == true
            }.getOrDefault(true).also { cachedInteractiveState = it }
        }
        if (!prevInteractive && interactive && isNotificationCardsEnabled()) {
            refreshLockscreenBlurSurfacesOnWake(windowView)
        }
        val want120 = interactive && !cachedDozingState && attached &&
            windowView.visibility == View.VISIBLE && windowView.windowVisibility == View.VISIBLE &&
            (isCombinedQsEnabled() || isNotificationCardsEnabled())

        if (want120 && state != null) {
            if (state.enabled && now < state.nextCheckMs) return
            // Advance even on the stable return. A QS reassert never postpones this check.
            state.nextCheckMs = now + 150L
            if (Trace.isEnabled()) Trace.setCounter("COSN shade 120 checks", ++shadeRateChecks)
            val vri = runCatching { getViewRootImplMethod?.invoke(windowView) }.getOrNull()
            if (state.root?.get() !== vri) {
                state.root = vri?.let { WeakReference(it) }
                state.surfaceVoted = false
            }
            applyShadeWindowLayoutParams120(windowView, enable120 = true)
            if (state.enabled && state.surfaceVoted && vri != null && hasStableShadeRate(vri, missingLastRate = 0f)) return
            state.enabled = true
            state.surfaceVoted = false
            state.lastAssertMs = now
            if (Trace.isEnabled()) Trace.setCounter("COSN shade 120 votes", ++shadeRateVotes)
            runCatching { viewSetRequestedFrameRateMethod?.invoke(windowView, 120.0f) }
            if (vri != null) {
                assertShadeVri120(vri)
                val sc = runCatching { vriGetSurfaceControlMethod?.invoke(vri) as? SurfaceControl }.getOrNull()
                if (sc != null && sc.isValid) {
                    runCatching {
                        val tx = SurfaceControl.Transaction()
                        try {
                            tx.setFrameRate(sc, 120.0f, Surface.FRAME_RATE_COMPATIBILITY_FIXED_SOURCE)
                            tx.apply()
                            state.surfaceVoted = true
                        } finally {
                            tx.close()
                        }
                    }
                }
            }
        } else if (state?.enabled == true || forceClear || shadeWindowLpModified[windowView] == true) {
            val vri = runCatching { getViewRootImplMethod?.invoke(windowView) }.getOrNull() ?: state?.root?.get()
            state?.enabled = false
            state?.surfaceVoted = false
            state?.root = null
            applyShadeWindowLayoutParams120(windowView, enable120 = false)
            runCatching { viewSetRequestedFrameRateMethod?.invoke(windowView, -2.0f) }
            if (vri != null) {
                runCatching { vriPrefCatField?.setInt(vri, 0) }
                runCatching { vriLastPrefCatField?.setInt(vri, 0) }
                runCatching { vriPrefRateField?.setFloat(vri, 0.0f) }
                runCatching { vriLastPrefRateField?.setFloat(vri, 0.0f) }
                val sc = runCatching { vriGetSurfaceControlMethod?.invoke(vri) as? SurfaceControl }.getOrNull()
                if (sc != null && sc.isValid) {
                    runCatching {
                        val tx = SurfaceControl.Transaction()
                        try {
                            tx.setFrameRate(sc, 0.0f, Surface.FRAME_RATE_COMPATIBILITY_DEFAULT)
                            tx.apply()
                        } finally {
                            tx.close()
                        }
                    }
                }
            }
        }
    }

    internal fun driveWindowNotificationCards(shadeWindow: View) {
        syncShadeWindowFrameRate(shadeWindow)
        val nssl = resolveNsslInWindow(shadeWindow)
        val nsslState = if (nssl != null) {
            val sf = stackStatusBarStateField ?: runCatching {
                generateSequence<Class<*>>(nssl.javaClass) { it.superclass }
                    .mapNotNull { c -> runCatching { c.getDeclaredField("mStatusBarState") }.getOrNull() }
                    .firstOrNull()?.apply { isAccessible = true }
            }.getOrNull().also { stackStatusBarStateField = it }
            runCatching { sf?.getInt(nssl) }.getOrNull()
        } else null
        if (nsslState == 1 && currentQsExpansion < 0.02f) {
            if (shadeDecorCurrentlyOpen || shadeFullQsOrEditing) {
                forceCloseShadeDecorForKeyguard()
            }
            driveNotificationCardsInternal(shadeWindow, allowWhenCombinedQsEnabled = true)
            return
        }
        if (isCombinedQsEnabled()) {
            if (shadeDecorCurrentlyOpen || shadeFullQsOrEditing) return
            val now = SystemClock.uptimeMillis()
            if (now - lastShadeDecorDriveUptimeMs < 250L) return
            if (nsslState == 0 && currentShadeExpansionFraction <= 0.005f && now - lastStandaloneDriveUptimeMs < 48L) return
        }
        driveNotificationCardsInternal(shadeWindow, allowWhenCombinedQsEnabled = true)
    }

    @JvmStatic
    fun obtainExpandedGroupHeaderSurface(
        groupHeader: View,
        summaryRow: View,
        topRadiusPx: Float,
        innerRadiusPx: Float,
    ): Drawable {
        val ctx = groupHeader.context
        val onKg = isRowOnKeyguard(summaryRow)
        val wantBlur = onKg &&
            isLockscreenCardTransparencyEnabled() &&
            isCrossWindowBlurActive(ctx) &&
            groupHeader.isAttachedToWindow
        if (!wantBlur) {
            expandedHeaderBlurEntries.remove(groupHeader)?.let { old ->
                runCatching { groupHeader.removeOnAttachStateChangeListener(old.attachListener) }
                old.release()
            }
            val fillColor = resolveCardColorForSurface(ctx, onKg)
            val existingPair = activeExpandedGroupHeaders[summaryRow]
            val existingGd = if (existingPair?.first?.get() === groupHeader) {
                existingPair.second.get() as? GradientDrawable
            } else null
            if (existingGd != null && existingGd !is FrostedBlurGradientDrawable) {
                setSplitGradientRadiiIfChanged(existingGd, topRadiusPx, innerRadiusPx)
                if (existingGd.color?.defaultColor != fillColor) {
                    existingGd.setColor(fillColor)
                }
                return existingGd
            }
            val gd = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                setSplitGradientRadiiIfChanged(this, topRadiusPx, innerRadiusPx)
                setColor(fillColor)
            }
            activeExpandedGroupHeaders[summaryRow] = WeakReference(groupHeader) to WeakReference(gd)
            return gd
        }

        ensureBlurDrawableHandles()
        val vri = runCatching { getViewRootImplMethod?.invoke(groupHeader) }.getOrNull()
        if (vri == null) {
            val gd = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                setSplitGradientRadiiIfChanged(this, topRadiusPx, innerRadiusPx)
                setColor(resolveCardColorForSurface(ctx, onKg))
            }
            activeExpandedGroupHeaders[summaryRow] = WeakReference(groupHeader) to WeakReference(gd)
            return gd
        }
        var entry = expandedHeaderBlurEntries[groupHeader]
        if (entry != null && entry.viewRoot !== vri) {
            runCatching { groupHeader.removeOnAttachStateChangeListener(entry.attachListener) }
            entry.release()
            expandedHeaderBlurEntries.remove(groupHeader)
            entry = null
        }
        if (entry == null) {
            val created = createManagedBlurDrawable(groupHeader, vri, preferAospBlur = false)
            if (created != null) {
                val l = object : View.OnAttachStateChangeListener {
                    override fun onViewAttachedToWindow(v: View) {}
                    override fun onViewDetachedFromWindow(v: View) {
                        expandedHeaderBlurEntries.remove(v)?.release()
                    }
                }
                groupHeader.addOnAttachStateChangeListener(l)
                entry = FrostedBlurGradientDrawable(vri, created.first, created.second, GradientDrawable(), l)
                expandedHeaderBlurEntries[groupHeader] = entry
            }
        }
        val active = entry ?: return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            setSplitGradientRadiiIfChanged(this, topRadiusPx, innerRadiusPx)
            setColor(resolveCardColorForSurface(ctx, onKg))
        }
        if (active.hostViewRef?.get() !== groupHeader) {
            active.hostViewRef = WeakReference(groupHeader)
        }
        active.applyManagedStyle(
            blurRadiusPx = cardBlurRadiusPx(ctx),
            fillColor = resolveFrostedCardTintColor(ctx, onKeyguard = true),
            radiusPx = topRadiusPx,
            blurLayerOpacity = 1.0f,
        )
        setSplitGradientRadiiIfChanged(active, topRadiusPx, innerRadiusPx)
        if (groupHeader.width > 2 && groupHeader.height > 2) {
            active.setBounds(0, 0, groupHeader.width, groupHeader.height)
        }
        val prevPair = activeExpandedGroupHeaders[summaryRow]
        if (prevPair?.first?.get() !== groupHeader || prevPair.second.get() !== active) {
            activeExpandedGroupHeaders[summaryRow] = WeakReference(groupHeader) to WeakReference(active)
        }
        return active
    }

    @JvmStatic
    fun hasExpandedGroupHeaderEntry(groupHeader: View?): Boolean {
        if (groupHeader == null) return false
        if (expandedHeaderBlurEntries.containsKey(groupHeader)) return true
        if (activeExpandedGroupHeaders.isEmpty()) return false
        synchronized(activeExpandedGroupHeaders) {
            for (e in activeExpandedGroupHeaders.values) {
                if (e.first.get() === groupHeader) return true
            }
        }
        return false
    }

    @JvmStatic
    fun releaseExpandedGroupHeaderSurface(groupHeader: View?) {
        if (groupHeader == null) return
        if (activeExpandedGroupHeaders.isNotEmpty()) {
            synchronized(activeExpandedGroupHeaders) {
                val it = activeExpandedGroupHeaders.entries.iterator()
                while (it.hasNext()) {
                    val e = it.next()
                    val h = e.value.first.get()
                    if (h == null || h === groupHeader) it.remove()
                }
            }
        }
        if (expandedHeaderBlurEntries.isNotEmpty()) {
            expandedHeaderBlurEntries.remove(groupHeader)?.let { old ->
                runCatching { groupHeader.removeOnAttachStateChangeListener(old.attachListener) }
                old.release()
            }
        }
    }

    private fun refreshLockscreenBlurSurfacesOnWake(windowView: View) {
        forceBlurRectSyncUntilMs = maxOf(forceBlurRectSyncUntilMs, SystemClock.uptimeMillis() + 900L)
        lastStandaloneDriveUptimeMs = 0L
        windowView.postOnAnimation {
            val rowsSnapshot = synchronized(trackedCardRows) { trackedCardRows.toList() }
            for (r in rowsSnapshot) {
                if (!r.isAttachedToWindow) continue
                if (r.willNotDraw()) r.setWillNotDraw(false)
                r.invalidate()
            }
            val shelvesSnapshot = synchronized(trackedShelves) { trackedShelves.toList() }
            for (s in shelvesSnapshot) {
                if (s.isAttachedToWindow) s.invalidate()
            }
            val headersSnapshot = synchronized(expandedHeaderBlurEntries) { expandedHeaderBlurEntries.keys.toList() }
            for (h in headersSnapshot) {
                if (h.isAttachedToWindow) h.invalidate()
            }
            driveNotificationCardsInternal(windowView, allowWhenCombinedQsEnabled = true)
            windowView.postInvalidateOnAnimation()
        }
    }

    private fun resolveNsslInWindow(root: View): View? {
        cachedNsslRef?.get()?.let { existing ->
            if (existing.isAttachedToWindow && existing.rootView === root) return existing
        }
        var id = cachedNsslId
        if (id == 0) {
            id = root.resources.getIdentifier("notification_stack_scroller", "id", root.context.packageName)
            cachedNsslId = id
        }
        if (id == 0) return null
        return root.findViewById<View>(id)?.also { cachedNsslRef = WeakReference(it) }
    }

    private fun driveNotificationCardsInternal(anchorView: View, allowWhenCombinedQsEnabled: Boolean) {
        if (!allowWhenCombinedQsEnabled && isCombinedQsEnabled()) return
        val cards = cardsRef?.get() ?: return
        val enabled = isNotificationCardsEnabled()
        val now = SystemClock.uptimeMillis()
        if (enabled && now - lastStandaloneDriveUptimeMs < 7L) return
        lastStandaloneDriveUptimeMs = now
        val root = anchorView.rootView ?: anchorView
        runCatching {
            if (lastSyncedCardsEnabled != enabled) {
                cardsSetEnabled?.invoke(cards, enabled)
                lastSyncedCardsEnabled = enabled
            }
            if (enabled) {
                val nssl = resolveNsslInWindow(root)
                if (nssl != null && (nssl.visibility != View.VISIBLE || nssl.alpha <= 0.01f)) {
                    return@runCatching
                }
                cardsUpdate?.invoke(cards, root)
            } else {
                cardsClear?.invoke(cards)
            }
        }
    }

    // The waveform draw callback must never wait for audio or session Binder IPC.
    // Prefer the existing SystemUI feed. Only unattached/legacy hosts need a probe.
    @Volatile private var feedPlaying: Boolean? = null
    @Volatile private var cachedMediaPlaying = false
    @Volatile private var nextMediaCheck = 0L
    private val probingMedia = java.util.concurrent.atomic.AtomicBoolean()

    @JvmStatic
    fun onMediaPlaybackChanged(playing: Boolean?) {
        if (playing != null) cachedMediaPlaying = playing
        feedPlaying = playing
    }

    @JvmStatic
    fun isAnyMediaCurrentlyPlaying(): Boolean {
        feedPlaying?.let { return it }
        val now = SystemClock.uptimeMillis()
        if (now < nextMediaCheck) return cachedMediaPlaying
        val ctx = hostApplicationContext() ?: return cachedMediaPlaying
        if (probingMedia.compareAndSet(false, true)) {
            nextMediaCheck = now + 180L
            java.util.concurrent.ForkJoinPool.commonPool().execute {
                try {
                    val active = runCatching {
                        ctx.getSystemService(android.media.AudioManager::class.java)?.isMusicActive == true ||
                            ctx.getSystemService(android.media.session.MediaSessionManager::class.java)
                                ?.getActiveSessions(null)?.any {
                                    it.playbackState?.state == android.media.session.PlaybackState.STATE_PLAYING
                                } == true
                    }.getOrDefault(false)
                    if (feedPlaying == null) cachedMediaPlaying = active
                } finally {
                    probingMedia.set(false)
                }
            }
        }
        return cachedMediaPlaying
    }

    @JvmStatic
    fun clearRowTouchAndRipple(row: View?) {
        if (row == null) return
        runCatching {
            clearCardTouchState(row)
            rowRippleSuppressUntilMs[row] = SystemClock.uptimeMillis() + 320L
            row.isPressed = false
            row.isActivated = false
            row.isHovered = false
            row.cancelPendingInputEvents()
            fun resetDrawable(d: Drawable?) {
                if (d == null) return
                if (d is RippleDrawable) {
                    d.state = EMPTY_INT_ARRAY
                    d.jumpToCurrentState()
                }
                if (d is LayerDrawable) {
                    for (i in 0 until d.numberOfLayers) {
                        resetDrawable(d.getDrawable(i))
                    }
                }
            }
            resetDrawable(rowCardRipples[row])
            resetDrawable(row.background)
            resetDrawable(row.foreground)
        }
    }
}

internal object AospPanelsHooker {
    private const val TAG = "ColorOSNative-Panels"
    @Volatile private var entryInstance: Any? = null

    private fun ensureEntryInstance(): Any {
        entryInstance?.let { return it }
        synchronized(this) {
            entryInstance?.let { return it }
            return dev.nonlog.colorosnative.panels.ModuleEntry(ModuleRuntime.requireModule())
                .also { entryInstance = it }
        }
    }

    fun hook(loader: ClassLoader) {
        installIconManagerSafetyGuard(loader)
        installShade120FrameRateGuard(loader)
        ColorOs17NotificationFixes.install(loader)
        MediaFullCardPagerHooker.install(loader)
        ColorOs17QsFixes.install(loader)
        installDonorPanels(loader)
        installStandaloneNotificationCardsDriver(loader)
    }

    fun installOptionalHost(packageName: String, loader: ClassLoader) {
        // Optional host theming is handled natively by NativeSettingsHooker.
    }

    private fun installIconManagerSafetyGuard(loader: ClassLoader) {
        runCatching {
            val iconManagerClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.phone.ui.IconManager",
                loader
            ) ?: return
            val statusBarIconClass = Reflect.findClassIfExists(
                "com.android.internal.statusbar.StatusBarIcon",
                loader
            ) ?: return
            val statusBarIconViewClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.StatusBarIconView",
                loader
            ) ?: return
            val groupField: Field = iconManagerClass.getDeclaredField("mGroup").apply { isAccessible = true }
            val shapeField: Field? = runCatching {
                statusBarIconClass.getDeclaredField("shape").apply { isAccessible = true }
            }.getOrNull()
            val createLpMethod: Method? = shapeField?.let { sf ->
                runCatching {
                    iconManagerClass.getDeclaredMethod("onCreateLayoutParams", sf.type).apply { isAccessible = true }
                }.getOrNull()
            }

            iconManagerClass.declaredMethods.firstOrNull {
                it.name == "onSetIcon" && it.parameterCount == 2
            }?.let { method ->
                ModuleRuntime.hookFast("panels:icon-manager-set-safe", method, XposedInterface.Hooker { chain ->
                    val mgr = chain.thisObject ?: return@Hooker null
                    val index = (chain.getArg(0) as? Int) ?: return@Hooker null
                    val icon = chain.getArg(1) ?: return@Hooker null
                    val group = groupField.get(mgr) as? ViewGroup ?: return@Hooker null
                    if (index < 0 || index >= group.childCount) return@Hooker null
                    val child = group.getChildAt(index) ?: return@Hooker null
                    if (!statusBarIconViewClass.isInstance(child)) return@Hooker null
                    if (child.layoutParams == null && shapeField != null && createLpMethod != null) {
                        runCatching {
                            val lp = createLpMethod.invoke(mgr, shapeField.get(icon)) as? ViewGroup.LayoutParams
                            if (lp != null) child.layoutParams = lp
                        }
                    }
                    if (child.layoutParams == null) return@Hooker null
                    chain.proceed()
                })
            }

            iconManagerClass.declaredMethods.firstOrNull {
                it.name == "onRemoveIcon" && it.parameterCount == 1
            }?.let { method ->
                ModuleRuntime.hookFast("panels:icon-manager-remove-safe", method, XposedInterface.Hooker { chain ->
                    val mgr = chain.thisObject ?: return@Hooker null
                    val index = (chain.getArg(0) as? Int) ?: return@Hooker null
                    val group = groupField.get(mgr) as? ViewGroup ?: return@Hooker null
                    if (index < 0 || index >= group.childCount) return@Hooker null
                    if (group.getChildAt(index) == null) return@Hooker null
                    chain.proceed()
                })
            }
            HookLog.i(TAG, "Installed IconManager null/bounds crash guard")
        }.onFailure {
            HookLog.w(TAG, "IconManager safety guard skipped", it)
        }
    }

    private fun installDonorPanels(loader: ClassLoader) {
        runCatching {
            val entry = ensureEntryInstance()
            entry.javaClass.getMethod("installSystemUi", ClassLoader::class.java).invoke(entry, loader)
            HookLog.i(TAG, "Integrated AOSP Panels engine installed")
        }.onFailure {
            HookLog.e(TAG, "Failed to install integrated AOSP Panels engine", it)
        }
    }

    private fun installShade120FrameRateGuard(loader: ClassLoader) {
        runCatching {
            val vriClass = Class.forName("android.view.ViewRootImpl")
            vriClass.declaredMethods.firstOrNull {
                it.name == "updateFrameRateFromThreadedRendererViews" && it.parameterCount == 0
            }?.let { m ->
                ModuleRuntime.deoptimize(m)
            }
            val rate120Arg = arrayOf<Any?>(120.0f)
            val vote120TwoArgs = arrayOf<Any?>(120.0f, Surface.FRAME_RATE_COMPATIBILITY_DEFAULT)
            val catZeroArg = arrayOf<Any?>(0)
            vriClass.declaredMethods.filter { it.name == "votePreferredFrameRate" }.forEach { m ->
                val paramCount = m.parameterCount
                val secondIsInt = paramCount >= 2 && (m.parameterTypes[1] == Int::class.javaPrimitiveType || m.parameterTypes[1] == Int::class.javaObjectType)
                ModuleRuntime.hookFast("panels:vri-vote-rate:$paramCount", m, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isShade120GuardActiveFor(chain.thisObject)) {
                        return@Hooker chain.proceed()
                    }
                    val rate = if (paramCount >= 1) (chain.getArg(0) as? Float) ?: 0f else 0f
                    if (rate >= 119.5f) {
                        return@Hooker chain.proceed()
                    }
                    when {
                        paramCount == 1 -> chain.proceed(rate120Arg)
                        paramCount == 2 && secondIsInt -> chain.proceed(vote120TwoArgs)
                        else -> {
                            val newArgs = chain.args.toTypedArray()
                            if (newArgs.isNotEmpty()) newArgs[0] = 120.0f
                            if (newArgs.size >= 2 && newArgs[1] is Int) {
                                newArgs[1] = Surface.FRAME_RATE_COMPATIBILITY_DEFAULT
                            }
                            chain.proceed(newArgs)
                        }
                    }
                })
            }
            vriClass.declaredMethods.filter { it.name == "setPreferredFrameRate" && it.parameterCount == 1 }.forEach { m ->
                ModuleRuntime.hookFast("panels:vri-set-rate", m, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isShade120GuardActiveFor(chain.thisObject)) {
                        return@Hooker chain.proceed()
                    }
                    val rate = (chain.getArg(0) as? Float) ?: 0f
                    if (rate >= 119.5f) chain.proceed() else chain.proceed(rate120Arg)
                })
            }
            vriClass.declaredMethods.filter { it.name == "votePreferredFrameRateCategory" }.forEach { m ->
                ModuleRuntime.hookFast("panels:vri-vote-cat:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isShade120GuardActiveFor(chain.thisObject)) {
                        return@Hooker chain.proceed()
                    }
                    // Suppress Compose/View NORMAL (60Hz) and HIGH (90Hz) category down-votes on NotificationShade
                    null
                })
            }
            vriClass.declaredMethods.filter { it.name == "setPreferredFrameRateCategory" && it.parameterCount == 1 }.forEach { m ->
                ModuleRuntime.hookFast("panels:vri-set-cat", m, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isShade120GuardActiveFor(chain.thisObject)) {
                        return@Hooker chain.proceed()
                    }
                    val cat = (chain.getArg(0) as? Int) ?: 0
                    if (cat == 0) chain.proceed() else chain.proceed(catZeroArg)
                })
            }
        }.onFailure {
            HookLog.w(TAG, "ViewRootImpl 120Hz guard skipped", it)
        }

        // Synchronously clear 120Hz votes upon entering Doze / AOD (zero conflict with Pixel AOD)
        runCatching {
            listOf(
                "com.android.systemui.statusbar.StatusBarStateControllerImpl",
                "com.android.systemui.statusbar.SysuiStatusBarStateController",
            ).forEach { fqcn ->
                val cls = Reflect.findClassIfExists(fqcn, loader) ?: return@forEach
                cls.declaredMethods.filter {
                    !java.lang.reflect.Modifier.isAbstract(it.modifiers) &&
                        (it.name == "setIsDozing" || it.name == "setDozing") && it.parameterCount == 1
                }.forEach { m ->
                    ModuleRuntime.hookFast("panels:doze-120-guard:${cls.simpleName}:${m.name}", m, XposedInterface.Hooker { chain ->
                        val dozing = (chain.getArg(0) as? Boolean) ?: false
                        if (dozing) {
                            AospPanelsBridge.onDozingStateChanged(true)
                        }
                        val res = chain.proceed()
                        if (!dozing) {
                            AospPanelsBridge.onDozingStateChanged(false)
                        }
                        res
                    })
                }
            }
        }.onFailure {
            HookLog.w(TAG, "Doze 120Hz clear guard skipped", it)
        }
    }

    private fun installStandaloneNotificationCardsDriver(loader: ClassLoader) {
        runCatching {
            val cls = Reflect.findClassIfExists(
                "com.android.systemui.shade.NotificationShadeWindowView",
                loader,
            ) ?: return
            val registeredWindows = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))

            fun ensurePreDrawRegistered(windowView: View) {
                AospPanelsBridge.syncShadeWindowFrameRate(windowView)
                if (!windowView.isAttachedToWindow || !registeredWindows.add(windowView)) return
                val preDraw = ViewTreeObserver.OnPreDrawListener {
                    if (windowView.isAttachedToWindow && windowView.visibility == View.VISIBLE) {
                        AospPanelsBridge.driveWindowNotificationCards(windowView)
                    } else {
                        AospPanelsBridge.syncShadeWindowFrameRate(windowView)
                    }
                    true
                }
                val observer = windowView.viewTreeObserver
                observer.addOnPreDrawListener(preDraw)
                windowView.addOnAttachStateChangeListener(object : View.OnAttachStateChangeListener {
                    override fun onViewAttachedToWindow(v: View) {
                        AospPanelsBridge.syncShadeWindowFrameRate(v)
                    }
                    override fun onViewDetachedFromWindow(v: View) {
                        v.removeOnAttachStateChangeListener(this)
                        registeredWindows.remove(v)
                        if (observer.isAlive) observer.removeOnPreDrawListener(preDraw)
                        AospPanelsBridge.onShadeWindowDetached(v)
                    }
                })
            }

            // Never walk up to android.view.View (hooking View.onAttachedToWindow / onWindowVisibilityChanged / setVisibility
            // would intercept every single View across all of SystemUI!). Only hook when NotificationShadeWindowView
            // itself (or a SystemUI subclass) overrides the method; dispatchDraw already guarantees registration.
            generateSequence<Class<*>>(cls) { it.superclass }
                .takeWhile { !it.name.startsWith("android.view.") && !it.name.startsWith("android.widget.") }
                .mapNotNull { c -> runCatching { c.getDeclaredMethod("onAttachedToWindow") }.getOrNull() }
                .firstOrNull()?.let { attachMethod ->
                    ModuleRuntime.hookFast("panels:notif-window-attach:${cls.simpleName}", attachMethod, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val view = chain.thisObject as? View
                        if (view != null && cls.isInstance(view)) {
                            ensurePreDrawRegistered(view)
                        }
                        res
                    })
                }

            generateSequence<Class<*>>(cls) { it.superclass }
                .takeWhile { !it.name.startsWith("android.view.") && !it.name.startsWith("android.widget.") }
                .mapNotNull { c ->
                    runCatching { c.getDeclaredMethod("onWindowVisibilityChanged", Int::class.javaPrimitiveType) }.getOrNull()
                }
                .firstOrNull()?.let { visMethod ->
                    ModuleRuntime.hookFast("panels:notif-window-vis:${cls.simpleName}", visMethod, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val view = chain.thisObject as? View
                        if (view != null && cls.isInstance(view)) {
                            AospPanelsBridge.syncShadeWindowFrameRate(view)
                        }
                        res
                    })
                }

            generateSequence<Class<*>>(cls) { it.superclass }
                .takeWhile { !it.name.startsWith("android.view.") && !it.name.startsWith("android.widget.") }
                .mapNotNull { c ->
                    runCatching { c.getDeclaredMethod("setVisibility", Int::class.javaPrimitiveType) }.getOrNull()
                }
                .firstOrNull()?.let { setVisMethod ->
                    ModuleRuntime.hookFast("panels:notif-window-setvis:${cls.simpleName}", setVisMethod, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val view = chain.thisObject as? View
                        if (view != null && cls.isInstance(view)) {
                            AospPanelsBridge.syncShadeWindowFrameRate(view)
                        }
                        res
                    })
                }

            cls.declaredMethods.firstOrNull {
                it.name == "dispatchDraw" && it.parameterCount == 1
            }?.let { method ->
                ModuleRuntime.hookFast("panels:standalone-notif-cards:${cls.simpleName}", method, XposedInterface.Hooker { chain ->
                    val view = chain.thisObject as? View
                    if (view != null && !registeredWindows.contains(view)) {
                        ensurePreDrawRegistered(view)
                    }
                    chain.proceed()
                })
            }
        }.onFailure {
            HookLog.w(TAG, "Standalone notification cards driver skipped", it)
        }
    }
}
