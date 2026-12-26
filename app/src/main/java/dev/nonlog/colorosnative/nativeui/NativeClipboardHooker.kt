package dev.nonlog.colorosnative.nativeui

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import java.lang.ref.WeakReference
import java.util.Collections
import java.util.WeakHashMap
import android.app.RemoteAction
import android.content.ClipData
import android.content.ClipDescription
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PixelFormat
import android.graphics.PorterDuff
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.graphics.Rect
import android.os.SystemClock
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Executable
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import kotlin.math.roundToInt

/**
 * Unlocks AND restyles Android 17 native `ClipboardOverlayController` / `ClipboardOverlayView`
 * 1:1 with `marble` (Evolution X 12.4 Android 17 M3 Expressive) on ColorOS 17 domestic ROMs when
 * `systemui_force_native_clipboard_overlay` is enabled:
 *
 * 1. Bypasses `ClipboardListener.onPrimaryClipChanged()` domestic region / `sIsClosedSuperFirewall` gate.
 * 2. Restores `mShareChip.setVisibility(View.VISIBLE)` inside `ClipboardOverlayController.setExpandedView`
 *    (which ColorOS deleted from bytecode).
 * 3. Suppresses ColorOS `ClipboardOverlayControllerExImpl.showTooltip` (`COUIToolTips`) and Chinese text
 *    labels in `initOverlayActionChips`.
 * 4. Transforms ColorOS's vertical stacked layout (`OPlusSans 3.0` + text-only `#3E3E3E` `OplusOverlayActionChip`s)
 *    into `marble`'s exact Android 17 M3 Expressive horizontal layout:
 *    - Left `80dp` (`12dp` inner radius) `materialColorSecondary` (`system_secondary_*` dark teal) preview
 *      square inside an `88dp` (`16dp` outer radius, `4dp` stroke inset) `materialColorSurfaceBright` border
 *      at `7dp` elevation.
 *    - Direct `materialColorSurfaceBright` horizontal stadium pill (`999dp` radius, `4dp` elevation) on
 *      `actionsScrollHost` anchored `startToStart = preview_border` & `bottomToBottom = preview_border`,
 *      tucked seamlessly underneath `preview_border` and holding `48dp` circular `materialColorSecondary`
 *      icon-only action buttons (`Share` `ic_screenshot_share`, `Remote copy` `ic_baseline_devices_24`)
 *      + M3 tonal `RemoteAction` chips.
 */
internal object NativeClipboardHooker {
    private const val TAG = "ColorOSNative-Clipboard"
    private const val CHIP_ICON_TAG = "colorosnative_chip_icon"
    private const val MINIMIZED_PREVIEW_TAG = "colorosnative_minimized_preview"

    private val inClipboardDispatch = ThreadLocal<Boolean>()
    private val activeControllers = Collections.synchronizedMap(WeakHashMap<View, WeakReference<Any>>())
    @Volatile private var lastOutsideMonitorDownRawX: Float = -1f
    @Volatile private var lastOutsideMonitorDownRawY: Float = -1f
    @Volatile private var lastOutsideMonitorDownUptimeMs: Long = 0L

    private enum class ChipKind {
        SHARE,
        REMOTE_COPY,
        REMOTE_ACTION,
    }

    private fun enabled(): Boolean = ModuleRuntime.getBool(PrefKeys.FORCE_NATIVE_CLIPBOARD, false)

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    private fun dp(view: View, value: Float): Int =
        (value * view.resources.displayMetrics.density).roundToInt()

    private data class M3ClipboardPalette(
        val secondary: Int,
        val onSecondary: Int,
        val surfaceBright: Int,
        val ripple: Int,
    )

    @Volatile private var paletteIdsResolved = false
    @Volatile private var idSecDark = 0
    @Volatile private var idSecLight = 0
    @Volatile private var idOnSecDark = 0
    @Volatile private var idOnSecLight = 0
    @Volatile private var idSurfDark = 0
    @Volatile private var idSurfLight = 0
    @Volatile private var cachedChipIconId = -1
    @Volatile private var cachedChipTextId = -1
    private val SANS_MEDIUM: Typeface by lazy { Typeface.create("sans-serif-medium", Typeface.NORMAL) }

    private fun resolvePalette(ctx: Context): M3ClipboardPalette {
        val liveCtx = ctx.applicationContext ?: ctx
        val res = liveCtx.resources
        if (!paletteIdsResolved) {
            idSecDark = res.getIdentifier("system_secondary_dark", "color", "android")
            idSecLight = res.getIdentifier("system_secondary_light", "color", "android")
            idOnSecDark = res.getIdentifier("system_on_secondary_dark", "color", "android")
            idOnSecLight = res.getIdentifier("system_on_secondary_light", "color", "android")
            idSurfDark = res.getIdentifier("system_surface_bright_dark", "color", "android")
            idSurfLight = res.getIdentifier("system_surface_bright_light", "color", "android")
            paletteIdsResolved = true
        }
        val isDark = (res.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val secondary = runCatching {
            val id = if (isDark) idSecDark else idSecLight
            if (id != 0) liveCtx.getColor(id)
            else liveCtx.getColor(if (isDark) android.R.color.system_accent2_200 else android.R.color.system_accent2_600)
        }.getOrDefault(if (isDark) 0xFFB1CBD0.toInt() else 0xFF4A6267.toInt())

        val onSecondary = runCatching {
            val id = if (isDark) idOnSecDark else idOnSecLight
            if (id != 0) liveCtx.getColor(id)
            else liveCtx.getColor(if (isDark) android.R.color.system_accent2_800 else android.R.color.white)
        }.getOrDefault(if (isDark) 0xFF1C3438.toInt() else Color.WHITE)

        val surfaceBright = runCatching {
            val id = if (isDark) idSurfDark else idSurfLight
            if (id != 0) liveCtx.getColor(id)
            else liveCtx.getColor(if (isDark) android.R.color.system_neutral1_800 else android.R.color.system_neutral1_50)
        }.getOrDefault(if (isDark) 0xFF343A3B.toInt() else 0xFFF5FAFB.toInt())

        val ripple = if (isDark) 0x33000000 else 0x26FFFFFF
        return M3ClipboardPalette(secondary, onSecondary, surfaceBright, ripple)
    }

    @Volatile private var pathCreateMethod: Method? = null
    @Volatile private var pathMethodResolved = false

    private fun parseFrameworkVectorPath(pathData: String): Path? {
        if (!pathMethodResolved) {
            synchronized(this) {
                if (!pathMethodResolved) {
                    pathCreateMethod = runCatching {
                        Class.forName("android.util.PathParser")
                            .getMethod("createPathFromPathData", String::class.java)
                            .apply { isAccessible = true }
                    }.getOrNull()
                    pathMethodResolved = true
                }
            }
        }
        return runCatching { pathCreateMethod?.invoke(null, pathData) as? Path }.getOrNull()
    }

    /**
     * Exact 1:1 `marble` `res/drawable/ic_screenshot_share.xml` (`48x48` viewport) vector drawable,
     * with clean geometric fallback if `android.util.PathParser` is unavailable.
     */
    private class MarbleShareVectorDrawable(color: Int) : Drawable() {
        private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            this.color = color
        }
        private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 3.6f
            strokeCap = Paint.Cap.ROUND
            this.color = color
        }
        private val rawPath: Path? = parseFrameworkVectorPath(
            "M36,32.17c-1.52,0 -2.89,0.59 -3.93,1.54L17.82,25.4c0.11,-0.45 0.18,-0.92 0.18,-1.4s-0.07,-0.95 -0.18,-1.4l14.1,-8.23c1.07,1 2.5,1.62 4.08,1.62 3.31,0 6,-2.69 6,-6s-2.69,-6 -6,-6 -6,2.69 -6,6c0,0.48 0.07,0.95 0.18,1.4l-14.1,8.23c-1.07,-1 -2.5,-1.62 -4.08,-1.62 -3.31,0 -6,2.69 -6,6s2.69,6 6,6c1.58,0 3.01,-0.62 4.08,-1.62l14.25,8.31c-0.1,0.42 -0.16,0.86 -0.16,1.31 0,3.22 2.61,5.83 5.83,5.83s5.83,-2.61 5.83,-5.83 -2.61,-5.83 -5.83,-5.83z"
        )
        private val scaledPath = Path()
        private val scaleMatrix = Matrix()

        override fun draw(canvas: Canvas) {
            val b = bounds
            if (b.width() <= 0 || b.height() <= 0) return
            val src = rawPath
            if (src != null) {
                scaleMatrix.reset()
                scaleMatrix.setScale(b.width() / 48f, b.height() / 48f)
                scaleMatrix.postTranslate(b.left.toFloat(), b.top.toFloat())
                src.transform(scaleMatrix, scaledPath)
                canvas.drawPath(scaledPath, fillPaint)
            } else {
                val save = canvas.save()
                canvas.translate(b.left.toFloat(), b.top.toFloat())
                canvas.scale(b.width() / 48f, b.height() / 48f)
                canvas.drawLine(12f, 24f, 36f, 10f, linePaint)
                canvas.drawLine(12f, 24f, 36f, 38f, linePaint)
                canvas.drawCircle(36f, 10f, 6f, fillPaint)
                canvas.drawCircle(12f, 24f, 6f, fillPaint)
                canvas.drawCircle(36f, 38f, 5.83f, fillPaint)
                canvas.restoreToCount(save)
            }
        }

        override fun setAlpha(alpha: Int) {
            fillPaint.alpha = alpha
            linePaint.alpha = alpha
        }

        override fun setColorFilter(colorFilter: ColorFilter?) {
            fillPaint.colorFilter = colorFilter
            linePaint.colorFilter = colorFilter
        }

        @Deprecated("Deprecated in Java")
        override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
    }

    /**
     * Exact 1:1 `marble` `res/drawable/ic_baseline_devices_24.xml` (`24x24` viewport) vector drawable
     * used for `mRemoteCopyChip` (`2131232154`).
     */
    private class MarbleDevicesVectorDrawable(color: Int) : Drawable() {
        private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            this.color = color
        }
        private val rawPath: Path? = parseFrameworkVectorPath(
            "M4,6h18L22,4L4,4c-1.1,0 -2,0.9 -2,2v11L0,17v3h14v-3L4,17L4,6zM23,8h-6c-0.55,0 -1,0.45 -1,1v10c0,0.55 0.45,1 1,1h6c0.55,0 1,-0.45 1,-1L24,9c0,-0.55 -0.45,-1 -1,-1zM22,17h-4v-7h4v7z"
        )
        private val scaledPath = Path()
        private val scaleMatrix = Matrix()

        override fun draw(canvas: Canvas) {
            val b = bounds
            if (b.width() <= 0 || b.height() <= 0) return
            val src = rawPath
            if (src != null) {
                scaleMatrix.reset()
                scaleMatrix.setScale(b.width() / 24f, b.height() / 24f)
                scaleMatrix.postTranslate(b.left.toFloat(), b.top.toFloat())
                src.transform(scaleMatrix, scaledPath)
                canvas.drawPath(scaledPath, fillPaint)
            } else {
                val save = canvas.save()
                canvas.translate(b.left.toFloat(), b.top.toFloat())
                canvas.scale(b.width() / 24f, b.height() / 24f)
                canvas.drawRect(2f, 4f, 22f, 6f, fillPaint)
                canvas.drawRect(2f, 6f, 4f, 17f, fillPaint)
                canvas.drawRect(0f, 17f, 14f, 20f, fillPaint)
                canvas.drawRect(16f, 8f, 24f, 20f, fillPaint)
                canvas.restoreToCount(save)
            }
        }

        override fun setAlpha(alpha: Int) {
            fillPaint.alpha = alpha
        }

        override fun setColorFilter(colorFilter: ColorFilter?) {
            fillPaint.colorFilter = colorFilter
        }

        @Deprecated("Deprecated in Java")
        override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
    }

    /** Horizontal spacer divider for LinearLayout.SHOW_DIVIDER_MIDDLE. */
    private class WidthSpacerDrawable(private val widthPx: Int) : Drawable() {
        override fun getIntrinsicWidth(): Int = widthPx
        override fun getIntrinsicHeight(): Int = 1
        override fun draw(canvas: Canvas) {}
        override fun setAlpha(alpha: Int) {}
        override fun setColorFilter(colorFilter: ColorFilter?) {}
        @Deprecated("Deprecated in Java")
        override fun getOpacity(): Int = PixelFormat.TRANSPARENT
    }

    fun hook(loader: ClassLoader) {
        var count = 0
        val opUtilsClass = Reflect.findClassIfExists("com.oplusos.systemui.util.OpUtils", loader)
        val firewallField: Field? = runCatching {
            opUtilsClass?.getDeclaredField("sIsClosedSuperFirewall")?.apply { isAccessible = true }
        }.getOrNull()

        Reflect.findClassIfExists("com.android.systemui.clipboardoverlay.ClipboardListener", loader)?.let { listenerCls ->
            listenerCls.declaredMethods.forEach { deoptimizeSafe(it) }
            listenerCls.declaredMethods.filter {
                it.name == "onPrimaryClipChanged" && it.parameterCount == 0
            }.forEach { method ->
                ModuleRuntime.hookFast("clipboard:cos17-primary-clip-changed", method, XposedInterface.Hooker { chain ->
                    if (!enabled()) {
                        return@Hooker chain.proceed()
                    }
                    inClipboardDispatch.set(true)
                    val prevFirewall = runCatching { firewallField?.getBoolean(null) }.getOrNull()
                    if (prevFirewall == false) {
                        runCatching { firewallField?.setBoolean(null, true) }
                    }
                    try {
                        chain.proceed()
                    } finally {
                        if (prevFirewall == false) {
                            runCatching { firewallField?.setBoolean(null, false) }
                        }
                        inClipboardDispatch.remove()
                    }
                })
                count++
            }
        }

        Reflect.findClassIfExists("com.oplusos.systemui.common.feature.FeatureOption", loader)?.let { featureCls ->
            featureCls.declaredMethods.filter {
                it.name == "isExpRegion" && it.parameterCount == 0 && it.returnType == Boolean::class.javaPrimitiveType
            }.forEach { method ->
                ModuleRuntime.hookFast("clipboard:cos17-exp-region", method, XposedInterface.Hooker { chain ->
                    if (inClipboardDispatch.get() == true && enabled()) {
                        true
                    } else {
                        chain.proceed()
                    }
                })
                count++
            }
        }

        count += installMarbleM3OverlayStyleHooks(loader)
        HookLog.i(TAG, "Native clipboard overlay hooks installed: $count (firewallField=${firewallField != null})")
    }

    private fun installMarbleM3OverlayStyleHooks(loader: ClassLoader): Int {
        var count = 0
        val clpClass = Reflect.findClassIfExists("androidx.constraintlayout.widget.ConstraintLayout\$LayoutParams", loader)
        val fStartToStart = runCatching { clpClass?.getField("startToStart") }.getOrNull()
        val fStartToEnd = runCatching { clpClass?.getField("startToEnd") }.getOrNull()
        val fEndToEnd = runCatching { clpClass?.getField("endToEnd") }.getOrNull()
        val fEndToStart = runCatching { clpClass?.getField("endToStart") }.getOrNull()
        val fTopToTop = runCatching { clpClass?.getField("topToTop") }.getOrNull()
        val fTopToBottom = runCatching { clpClass?.getField("topToBottom") }.getOrNull()
        val fBottomToBottom = runCatching { clpClass?.getField("bottomToBottom") }.getOrNull()
        val fBottomToTop = runCatching { clpClass?.getField("bottomToTop") }.getOrNull()
        val fHorizontalBias = runCatching { clpClass?.getField("horizontalBias") }.getOrNull()
        val fMatchConstraintMaxWidth = runCatching { clpClass?.getField("matchConstraintMaxWidth") }.getOrNull()
        val fMatchConstraintPercentWidth = runCatching { clpClass?.getField("matchConstraintPercentWidth") }.getOrNull()
        val mValidate = runCatching { clpClass?.getMethod("validate")?.apply { isAccessible = true } }.getOrNull()
        val unset = -1
        val parentId = 0

        // 1. Neutralize ColorOS ClipboardOverlayControllerExImpl tooltip & Chinese chip text
        Reflect.findClassIfExists("com.oplus.systemui.clipboardoverlay.ClipboardOverlayControllerExImpl", loader)?.let { exCls ->
            val viewCtxField = runCatching { exCls.getDeclaredField("viewContext").apply { isAccessible = true } }.getOrNull()
            exCls.declaredMethods.firstOrNull { it.name == "showTooltip" && it.parameterCount == 1 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-no-coui-tooltip", m, XposedInterface.Hooker { chain ->
                    if (enabled()) null else chain.proceed()
                })
                count++
            }
            exCls.declaredMethods.firstOrNull { it.name == "initOverlayActionChips" && it.parameterCount == 3 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-init-action-chips", m, XposedInterface.Hooker { chain ->
                    if (!enabled()) return@Hooker chain.proceed()
                    runCatching { viewCtxField?.set(chain.thisObject, chain.getArg(0)) }
                    null
                })
                count++
            }
            exCls.declaredMethods.firstOrNull { it.name == "setClickableFalse" && it.parameterCount == 1 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-no-disable-click", m, XposedInterface.Hooker { chain ->
                    if (enabled()) null else chain.proceed()
                })
                count++
            }
            exCls.declaredMethods.firstOrNull { it.name == "createActionChip" && it.parameterCount == 3 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-style-remote-action-chip", m, XposedInterface.Hooker { chain ->
                    val chip = chain.proceed() as? View ?: return@Hooker null
                    if (enabled()) {
                        val action = chain.getArg(1) as? RemoteAction
                        val actionIcon = runCatching { action?.icon?.loadDrawable(chip.context)?.mutate() }.getOrNull()
                        styleActionChip(chip, ChipKind.REMOTE_ACTION, actionIcon)
                    }
                    chip
                })
                count++
            }
        }

        // 1b. Record ACTION_DOWN coordinates from ClipboardInputEventReceiver's GestureMonitor so
        //     ColorOS's truncated Lambda7 (which omitted mShareChip & mActionContainer) never kills button taps!
        Reflect.findClassIfExists(
            "com.android.systemui.clipboardoverlay.ClipboardInputEventReceiver\$monitorOutsideTouches\$1\$1",
            loader
        )?.declaredMethods?.firstOrNull { it.name == "onInputEvent" && it.parameterCount == 1 }?.let { m ->
            deoptimizeSafe(m)
            ModuleRuntime.hookFast("clipboard:cos17-outside-touch-track", m, XposedInterface.Hooker { chain ->
                if (enabled()) {
                    val ev = chain.getArg(0) as? MotionEvent
                    if (ev != null && ev.actionMasked == MotionEvent.ACTION_DOWN) {
                        lastOutsideMonitorDownRawX = ev.rawX
                        lastOutsideMonitorDownRawY = ev.rawY
                        lastOutsideMonitorDownUptimeMs = SystemClock.uptimeMillis()
                    }
                }
                chain.proceed()
            })
            count++
        }

        // 1c. Route Remote Copy / Send-to-devices button to Google Quick Share (MainActivity ACTION_SEND)
        //     on ColorOS 17 where GMS RemoteCopyShareSheetActivity rejects REMOTE_COPY from domestic SystemUI uid.
        Reflect.findClassIfExists("com.android.systemui.clipboardoverlay.ActionIntentCreator", loader)?.let { aicCls ->
            aicCls.declaredMethods.firstOrNull { it.name == "getRemoteCopyIntent" && it.parameterCount == 2 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-remote-copy-quickshare", m, XposedInterface.Hooker { chain ->
                    if (!enabled()) return@Hooker chain.proceed()
                    val clipData = chain.getArg(0) as? ClipData
                    val ctx = chain.getArg(1) as? Context ?: return@Hooker chain.proceed()
                    val qsIntent = runCatching {
                        val comp = ComponentName(
                            "com.google.android.gms",
                            "com.google.android.gms.nearby.sharing.main.MainActivity"
                        )
                        Intent(Intent.ACTION_SEND).apply {
                            component = comp
                            val item = clipData?.takeIf { it.itemCount > 0 }?.getItemAt(0)
                            val uri = item?.uri
                            if (uri != null) {
                                val mime = clipData.description
                                    ?.takeIf { it.mimeTypeCount > 0 }
                                    ?.getMimeType(0)
                                    ?.takeIf { it.isNotBlank() }
                                    ?: "image/*"
                                type = mime
                                setClipData(ClipData(ClipDescription("content", arrayOf(mime)), ClipData.Item(uri)))
                                putExtra(Intent.EXTRA_STREAM, uri)
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            } else {
                                val txt = item?.coerceToText(ctx)?.toString().orEmpty()
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, txt)
                            }
                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                        }
                    }.getOrNull()
                    if (qsIntent != null) {
                        val resolved = runCatching { ctx.packageManager.resolveActivity(qsIntent, 0) }.getOrNull()
                        if (resolved != null) {
                            return@Hooker qsIntent
                        }
                    }
                    chain.proceed()
                })
                count++
            }
        }

        val overlayViewCls = Reflect.findClassIfExists("com.android.systemui.clipboardoverlay.ClipboardOverlayView", loader)
        if (overlayViewCls != null) {
            val fActionContainer = runCatching { overlayViewCls.getDeclaredField("mActionContainer").apply { isAccessible = true } }.getOrNull()
            val fClipboardPreview = runCatching { overlayViewCls.getDeclaredField("mClipboardPreview").apply { isAccessible = true } }.getOrNull()
            val fPreviewBorder = runCatching { overlayViewCls.getDeclaredField("mPreviewBorder").apply { isAccessible = true } }.getOrNull()
            val fTextPreview = runCatching { overlayViewCls.getDeclaredField("mTextPreview").apply { isAccessible = true } }.getOrNull()
            val fHiddenPreview = runCatching { overlayViewCls.getDeclaredField("mHiddenPreview").apply { isAccessible = true } }.getOrNull()
            val fImagePreview = runCatching { overlayViewCls.getDeclaredField("mImagePreview").apply { isAccessible = true } }.getOrNull()
            val fShareChip = runCatching { overlayViewCls.getDeclaredField("mShareChip").apply { isAccessible = true } }.getOrNull()
            val fRemoteCopyChip = runCatching { overlayViewCls.getDeclaredField("mRemoteCopyChip").apply { isAccessible = true } }.getOrNull()

            fun applyMarbleOverlayLayoutAndTheme(overlayView: ViewGroup) {
                if (!enabled()) return
                runCatching {
                    val palette = resolvePalette(overlayView.context)
                    val actionContainer = fActionContainer?.get(overlayView) as? LinearLayout ?: return@runCatching
                    val clipboardPreview = fClipboardPreview?.get(overlayView) as? View ?: return@runCatching
                    val previewBorder = fPreviewBorder?.get(overlayView) as? View ?: return@runCatching
                    val textPreview = fTextPreview?.get(overlayView) as? TextView
                    val hiddenPreview = fHiddenPreview?.get(overlayView) as? TextView
                    val imagePreview = fImagePreview?.get(overlayView) as? ImageView
                    val shareChip = fShareChip?.get(overlayView) as? View
                    val remoteCopyChip = fRemoteCopyChip?.get(overlayView) as? View

                    val previewSizePx = dp(overlayView, 80f)
                    val borderInsetPx = dp(overlayView, 4f)
                    val borderTotalPx = previewSizePx + borderInsetPx * 2 // 88dp
                    val edgeStartPx = dp(overlayView, 12f)
                    val edgeBottomPx = dp(overlayView, 12f)

                    // 1) Style preview_border (88dp x 88dp, 16dp radius, surfaceBright fill, 7dp elevation)
                    previewBorder.background = GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        cornerRadius = dp(overlayView, 16f).toFloat()
                        setColor(palette.surfaceBright)
                    }
                    previewBorder.elevation = dp(overlayView, 7f).toFloat()
                    (previewBorder.layoutParams as? ViewGroup.MarginLayoutParams)?.let { lp ->
                        if (clpClass?.isInstance(lp) == true) {
                            lp.width = borderTotalPx
                            lp.height = borderTotalPx
                            lp.setMargins(edgeStartPx, 0, 0, edgeBottomPx)
                            lp.marginStart = edgeStartPx
                            lp.marginEnd = 0
                            fStartToStart?.setInt(lp, parentId)
                            fStartToEnd?.setInt(lp, unset)
                            fEndToEnd?.setInt(lp, unset)
                            fEndToStart?.setInt(lp, unset)
                            fBottomToBottom?.setInt(lp, parentId)
                            fBottomToTop?.setInt(lp, unset)
                            fTopToTop?.setInt(lp, unset)
                            fTopToBottom?.setInt(lp, unset)
                            runCatching { mValidate?.invoke(lp) }
                            previewBorder.layoutParams = lp
                        }
                    }

                    // 2) Style clipboard_preview (80dp x 80dp, 12dp radius, secondary dark-teal fill, centered inside border)
                    clipboardPreview.background = GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        cornerRadius = dp(overlayView, 12f).toFloat()
                        setColor(palette.secondary)
                    }
                    clipboardPreview.clipToOutline = true
                    clipboardPreview.elevation = dp(overlayView, 7.1f).toFloat()
                    (clipboardPreview.layoutParams as? ViewGroup.MarginLayoutParams)?.let { lp ->
                        if (clpClass?.isInstance(lp) == true && previewBorder.id != View.NO_ID) {
                            lp.width = previewSizePx
                            lp.height = previewSizePx
                            lp.setMargins(borderInsetPx, borderInsetPx, borderInsetPx, borderInsetPx)
                            lp.marginStart = borderInsetPx
                            lp.marginEnd = borderInsetPx
                            fStartToStart?.setInt(lp, previewBorder.id)
                            fEndToEnd?.setInt(lp, previewBorder.id)
                            fTopToTop?.setInt(lp, previewBorder.id)
                            fBottomToBottom?.setInt(lp, previewBorder.id)
                            runCatching { mValidate?.invoke(lp) }
                            clipboardPreview.layoutParams = lp
                        }
                    }

                    val mediumSans = SANS_MEDIUM
                    val pad8 = dp(overlayView, 8f)
                    fun stylePreviewTv(tv: TextView?) {
                        if (tv == null) return
                        tv.setBackgroundColor(palette.secondary)
                        tv.setTextColor(palette.onSecondary)
                        tv.setLinkTextColor(palette.onSecondary)
                        if (tv.typeface !== mediumSans) tv.typeface = mediumSans
                        tv.setPadding(pad8, pad8, pad8, pad8)
                        (tv.layoutParams as? FrameLayout.LayoutParams)?.let { flp ->
                            flp.width = ViewGroup.LayoutParams.MATCH_PARENT
                            flp.height = ViewGroup.LayoutParams.MATCH_PARENT
                            flp.gravity = Gravity.CENTER
                            tv.layoutParams = flp
                        }
                    }
                    stylePreviewTv(textPreview)
                    stylePreviewTv(hiddenPreview)
                    imagePreview?.setBackgroundColor(palette.secondary)

                    // 3) Style actionsScrollHost directly as marble's surfaceBright stadium container pill (4dp elevation,
                    //    tucked underneath 7dp preview_border from startToStart=preview_border, bottomToBottom=preview_border).
                    val actionsScrollHost = (actionContainer.parent as? View)?.takeIf { it !== overlayView } ?: actionContainer
                    actionContainer.orientation = LinearLayout.HORIZONTAL
                    actionContainer.gravity = Gravity.CENTER_VERTICAL
                    actionContainer.background = null
                    actionContainer.dividerDrawable = WidthSpacerDrawable(dp(overlayView, 8f))
                    actionContainer.showDividers = LinearLayout.SHOW_DIVIDER_MIDDLE

                    val leadUnderPreviewPx = borderTotalPx + dp(overlayView, 8f) // 88dp under preview_border + 8dp gap
                    val pillPadEndPx = dp(overlayView, 8f)
                    val pillPadVertPx = dp(overlayView, 8f)
                    if (actionsScrollHost !== actionContainer) {
                        actionsScrollHost.setPaddingRelative(0, 0, 0, 0)
                        actionContainer.setPaddingRelative(leadUnderPreviewPx, pillPadVertPx, pillPadEndPx, pillPadVertPx)
                    } else {
                        actionContainer.setPaddingRelative(leadUnderPreviewPx, pillPadVertPx, pillPadEndPx, pillPadVertPx)
                    }

                    actionsScrollHost.background = GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        cornerRadius = dp(overlayView, 999f).toFloat()
                        setColor(palette.surfaceBright)
                    }
                    actionsScrollHost.clipToOutline = true
                    actionsScrollHost.elevation = dp(overlayView, 4f).toFloat()
                    actionContainer.elevation = 0f

                    (actionsScrollHost.layoutParams as? ViewGroup.MarginLayoutParams)?.let { lp ->
                        if (clpClass?.isInstance(lp) == true && previewBorder.id != View.NO_ID) {
                            lp.width = ViewGroup.LayoutParams.WRAP_CONTENT
                            lp.height = ViewGroup.LayoutParams.WRAP_CONTENT
                            lp.setMargins(0, 0, dp(overlayView, 12f), 0)
                            lp.marginStart = 0
                            lp.marginEnd = dp(overlayView, 12f)
                            fStartToStart?.setInt(lp, previewBorder.id)
                            fStartToEnd?.setInt(lp, unset)
                            fEndToEnd?.setInt(lp, unset)
                            fEndToStart?.setInt(lp, unset)
                            fTopToBottom?.setInt(lp, unset)
                            fTopToTop?.setInt(lp, unset)
                            fBottomToBottom?.setInt(lp, previewBorder.id)
                            fBottomToTop?.setInt(lp, unset)
                            fHorizontalBias?.setFloat(lp, 0f)
                            fMatchConstraintMaxWidth?.setInt(lp, 0)
                            fMatchConstraintPercentWidth?.setFloat(lp, 1f)
                            runCatching { mValidate?.invoke(lp) }
                            actionsScrollHost.layoutParams = lp
                        }
                    }

                    // 4) Style mShareChip & mRemoteCopyChip as 48dp circular icon-only dark-teal M3 buttons
                    if (shareChip != null) {
                        styleActionChip(shareChip, ChipKind.SHARE, null)
                    }
                    if (remoteCopyChip != null) {
                        styleActionChip(remoteCopyChip, ChipKind.REMOTE_COPY, null)
                    }
                    for (idx in 0 until actionContainer.childCount) {
                        val ch = actionContainer.getChildAt(idx) ?: continue
                        if (ch !== shareChip && ch !== remoteCopyChip) {
                            styleActionChip(ch, ChipKind.REMOTE_ACTION, null)
                        }
                    }
                    syncActionPillVisibility(overlayView, actionContainer)
                }.onFailure {
                    HookLog.w(TAG, "Failed applying marble M3 clipboard layout", it)
                }
            }

            fun ensureMinimizedPreview(overlayView: ViewGroup): View? {
                val palette = resolvePalette(overlayView.context)
                val existing = overlayView.findViewWithTag<View>(MINIMIZED_PREVIEW_TAG)
                val tabW = dp(overlayView, 52f)
                val tabH = dp(overlayView, 48f)
                val r = dp(overlayView, 24f).toFloat()
                val bg = GradientDrawable().apply {
                    shape = GradientDrawable.RECTANGLE
                    cornerRadii = floatArrayOf(0f, 0f, r, r, r, r, 0f, 0f)
                    setColor(palette.surfaceBright)
                }
                val mask = GradientDrawable().apply {
                    shape = GradientDrawable.RECTANGLE
                    cornerRadii = floatArrayOf(0f, 0f, r, r, r, r, 0f, 0f)
                    setColor(Color.WHITE)
                }
                val tab: FrameLayout = if (existing is FrameLayout) {
                    existing
                } else {
                    val created = FrameLayout(overlayView.context).apply {
                        tag = MINIMIZED_PREVIEW_TAG
                        visibility = View.GONE
                        isClickable = true
                        isFocusable = true
                        elevation = dp(overlayView, 6f).toFloat()
                        clipToOutline = true
                        contentDescription = "Clipboard"
                        val iconView = ImageView(overlayView.context).apply {
                            scaleType = ImageView.ScaleType.FIT_CENTER
                            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
                        }
                        val iconPx = dp(overlayView, 22f)
                        addView(iconView, FrameLayout.LayoutParams(iconPx, iconPx, Gravity.CENTER))
                    }
                    val lp = runCatching {
                        clpClass?.getConstructor(Int::class.javaPrimitiveType, Int::class.javaPrimitiveType)
                            ?.newInstance(tabW, tabH) as? ViewGroup.MarginLayoutParams
                    }.getOrNull() ?: FrameLayout.LayoutParams(tabW, tabH, Gravity.START or Gravity.BOTTOM)
                    lp.setMargins(0, 0, 0, dp(overlayView, 16f))
                    lp.marginStart = 0
                    lp.marginEnd = 0
                    if (clpClass?.isInstance(lp) == true) {
                        fStartToStart?.setInt(lp, parentId)
                        fStartToEnd?.setInt(lp, unset)
                        fEndToEnd?.setInt(lp, unset)
                        fEndToStart?.setInt(lp, unset)
                        fBottomToBottom?.setInt(lp, parentId)
                        fBottomToTop?.setInt(lp, unset)
                        fTopToTop?.setInt(lp, unset)
                        fTopToBottom?.setInt(lp, unset)
                        runCatching { mValidate?.invoke(lp) }
                    }
                    overlayView.addView(created, lp)
                    created
                }
                tab.background = RippleDrawable(ColorStateList.valueOf(palette.ripple), bg, mask)
                val iconView = tab.getChildAt(0) as? ImageView
                iconView?.setImageDrawable(createMinimizedClipboardIcon(palette.secondary))
                tab.setOnClickListener {
                    val ctrl = activeControllers[overlayView]?.get() ?: return@setOnClickListener
                    runCatching {
                        val cCls = ctrl.javaClass
                        cCls.getDeclaredField("mIsMinimized").apply { isAccessible = true }.setBoolean(ctrl, false)
                        val mExp = cCls.declaredMethods.firstOrNull { it.name == "setExpandedView" && it.parameterCount == 1 }?.apply { isAccessible = true }
                        val mAnim = cCls.declaredMethods.firstOrNull { it.name == "animateIn" && it.parameterCount == 0 }?.apply { isAccessible = true }
                        tab.animate().cancel()
                        tab.visibility = View.GONE
                        mExp?.invoke(ctrl, Runnable { runCatching { mAnim?.invoke(ctrl) } })
                    }
                }
                return tab
            }

            overlayViewCls.declaredMethods.firstOrNull { it.name == "onFinishInflate" && it.parameterCount == 0 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-view-finish-inflate", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    (chain.thisObject as? ViewGroup)?.let {
                        ensureMinimizedPreview(it)
                        applyMarbleOverlayLayoutAndTheme(it)
                    }
                    res
                })
                count++
            }

            overlayViewCls.declaredMethods.firstOrNull { it.name == "setMinimized" && it.parameterCount == 1 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-view-minimized", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val v = chain.thisObject as? ViewGroup
                    val min = chain.getArg(0) as? Boolean ?: false
                    if (v != null && enabled()) {
                        val actionContainer = runCatching { fActionContainer?.get(v) as? LinearLayout }.getOrNull()
                        val scrollHost = (actionContainer?.parent as? View)?.takeIf { it !== v }
                        val minTab = ensureMinimizedPreview(v)
                        if (min) {
                            scrollHost?.visibility = View.GONE
                            if (scrollHost == null) {
                                actionContainer?.visibility = View.GONE
                            }
                            minTab?.let { tab ->
                                tab.animate().cancel()
                                tab.alpha = 1f
                                tab.visibility = View.VISIBLE
                                tab.translationX = -dp(v, 52f).toFloat()
                                tab.animate().translationX(0f).setDuration(180L).start()
                            }
                        } else {
                            minTab?.let { tab ->
                                tab.animate().cancel()
                                tab.visibility = View.GONE
                            }
                            scrollHost?.visibility = View.VISIBLE
                            applyMarbleOverlayLayoutAndTheme(v)
                        }
                    }
                    res
                })
                count++
            }

            overlayViewCls.declaredMethods.firstOrNull { it.name == "getMinimizedFadeoutAnimation" && it.parameterCount == 0 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-view-min-fadeout", m, XposedInterface.Hooker { chain ->
                    val v = chain.thisObject as? ViewGroup
                    if (v != null && enabled()) {
                        val minTab = ensureMinimizedPreview(v)
                        if (minTab != null) {
                            return@Hooker ObjectAnimator.ofFloat(minTab, "alpha", 1f, 0f).apply {
                                duration = 66L
                                addListener(object : AnimatorListenerAdapter() {
                                    private var cancelled = false
                                    override fun onAnimationCancel(animation: Animator) {
                                        cancelled = true
                                    }
                                    override fun onAnimationEnd(animation: Animator) {
                                        if (!cancelled) {
                                            minTab.visibility = View.GONE
                                            minTab.alpha = 1f
                                        }
                                    }
                                })
                            }
                        }
                    }
                    chain.proceed()
                })
                count++
            }

            overlayViewCls.declaredMethods.firstOrNull { it.name == "setInsets" && it.parameterCount == 2 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-view-insets-expand", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val v = chain.thisObject as? ViewGroup
                    val insets = chain.getArg(0) as? WindowInsets
                    if (v != null && insets != null && enabled() && insets.getInsets(WindowInsets.Type.ime()).bottom <= 0) {
                        val minTab = v.findViewWithTag<View>(MINIMIZED_PREVIEW_TAG)
                        if (minTab != null && minTab.visibility == View.VISIBLE) {
                            val ctrl = activeControllers[v]?.get()
                            if (ctrl != null) {
                                runCatching {
                                    val cCls = ctrl.javaClass
                                    val fMin = cCls.getDeclaredField("mIsMinimized").apply { isAccessible = true }
                                    if (fMin.getBoolean(ctrl)) {
                                        fMin.setBoolean(ctrl, false)
                                        minTab.animate().cancel()
                                        minTab.visibility = View.GONE
                                        val mExp = cCls.declaredMethods.firstOrNull { it.name == "setExpandedView" && it.parameterCount == 1 }?.apply { isAccessible = true }
                                        val mAnim = cCls.declaredMethods.firstOrNull { it.name == "animateIn" && it.parameterCount == 0 }?.apply { isAccessible = true }
                                        mExp?.invoke(ctrl, Runnable { runCatching { mAnim?.invoke(ctrl) } })
                                    }
                                }
                            }
                        }
                    }
                    res
                })
                count++
            }

            overlayViewCls.declaredMethods.firstOrNull { it.name == "setRemoteCopyVisibility" && it.parameterCount == 1 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-remote-copy-vis", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val v = chain.thisObject as? ViewGroup
                    if (v != null && enabled()) {
                        val actionContainer = runCatching { fActionContainer?.get(v) as? LinearLayout }.getOrNull()
                        if (actionContainer != null) {
                            syncActionPillVisibility(v, actionContainer)
                        }
                    }
                    res
                })
                count++
            }

            // Keep actionsScrollHost stadium pill alpha synchronized with mActionContainer during enter/exit animations
            listOf("getEnterAnimation", "getExitAnimation").forEach { animMethodName ->
                overlayViewCls.declaredMethods.firstOrNull { it.name == animMethodName && it.parameterCount == 0 }?.let { m ->
                    deoptimizeSafe(m)
                    ModuleRuntime.hookFast("clipboard:cos17-view-anim:$animMethodName", m, XposedInterface.Hooker { chain ->
                        val anim = chain.proceed() as? Animator ?: return@Hooker null
                        val v = chain.thisObject as? ViewGroup ?: return@Hooker anim
                        if (!enabled()) return@Hooker anim
                        val actionContainer = runCatching { fActionContainer?.get(v) as? LinearLayout }.getOrNull()
                        val scrollHost = (actionContainer?.parent as? View)?.takeIf { it !== v }
                        if (scrollHost != null && actionContainer != null) {
                            fun syncHostBgAlpha() {
                                val a = (actionContainer.alpha * 255f).roundToInt().coerceIn(0, 255)
                                scrollHost.background?.alpha = a
                            }
                            if (animMethodName == "getEnterAnimation") {
                                scrollHost.background?.alpha = 0
                            }
                            val syncer = ValueAnimator.ofFloat(0f, 1f).apply {
                                duration = anim.totalDuration.takeIf { it > 0L }?.coerceAtLeast(150L) ?: 350L
                                addUpdateListener { syncHostBgAlpha() }
                            }
                            anim.addListener(object : AnimatorListenerAdapter() {
                                override fun onAnimationEnd(animation: Animator) {
                                    syncHostBgAlpha()
                                }
                            })
                            return@Hooker AnimatorSet().apply {
                                playTogether(anim, syncer)
                            }
                        }
                        anim
                    })
                    count++
                }
            }

            val tmpHitLoc = IntArray(2)
            fun isTouchInsideOverlayInteractiveBounds(overlayView: ViewGroup, rawX: Float, rawY: Float): Boolean {
                val pad = dp(overlayView, 14f)
                val rx = rawX.roundToInt()
                val ry = rawY.roundToInt()
                fun hitView(v: View?): Boolean {
                    if (v == null || v.visibility != View.VISIBLE || v.width <= 0 || v.height <= 0) return false
                    v.getLocationOnScreen(tmpHitLoc)
                    return rx >= tmpHitLoc[0] - pad && rx < tmpHitLoc[0] + v.width + pad &&
                        ry >= tmpHitLoc[1] - pad && ry < tmpHitLoc[1] + v.height + pad
                }
                val actionContainer = runCatching { fActionContainer?.get(overlayView) as? LinearLayout }.getOrNull()
                val scrollHost = (actionContainer?.parent as? View)?.takeIf { it !== overlayView }
                if (hitView(overlayView.findViewWithTag(MINIMIZED_PREVIEW_TAG))) return true
                if (hitView(runCatching { fPreviewBorder?.get(overlayView) as? View }.getOrNull())) return true
                if (hitView(runCatching { fClipboardPreview?.get(overlayView) as? View }.getOrNull())) return true
                if (hitView(scrollHost)) return true
                if (hitView(actionContainer)) return true
                if (hitView(runCatching { fShareChip?.get(overlayView) as? View }.getOrNull())) return true
                if (hitView(runCatching { fRemoteCopyChip?.get(overlayView) as? View }.getOrNull())) return true
                if (actionContainer != null && actionContainer.visibility == View.VISIBLE) {
                    for (i in 0 until actionContainer.childCount) {
                        if (hitView(actionContainer.getChildAt(i))) return true
                    }
                }
                return false
            }

            // 2. Restore deleted mShareChip.setVisibility(VISIBLE), outside-touch region protection for mShareChip & action pill,
            //    and IME-close minimized->expanded recovery inside ClipboardOverlayController
            Reflect.findClassIfExists("com.android.systemui.clipboardoverlay.ClipboardOverlayController", loader)?.let { ctrlCls ->
                val fView = runCatching { ctrlCls.getDeclaredField("mView").apply { isAccessible = true } }.getOrNull()
                val fModel = runCatching { ctrlCls.getDeclaredField("mClipboardModel").apply { isAccessible = true } }.getOrNull()
                val fExitAnimator = runCatching { ctrlCls.getDeclaredField("mExitAnimator").apply { isAccessible = true } }.getOrNull()
                val fIsMinimized = runCatching { ctrlCls.getDeclaredField("mIsMinimized").apply { isAccessible = true } }.getOrNull()
                val mSetExpandedView = ctrlCls.declaredMethods.firstOrNull { it.name == "setExpandedView" && it.parameterCount == 1 }?.apply { isAccessible = true }
                val mAnimateIn = ctrlCls.declaredMethods.firstOrNull { it.name == "animateIn" && it.parameterCount == 0 }?.apply { isAccessible = true }
                var getTypeMethod: Method? = null

                mSetExpandedView?.let { m ->
                    deoptimizeSafe(m)
                    ModuleRuntime.hookFast("clipboard:cos17-ctrl-expanded-view", m, XposedInterface.Hooker { chain ->
                        val ctrl = chain.thisObject
                        val view = runCatching { fView?.get(ctrl) as? ViewGroup }.getOrNull()
                        if (ctrl != null && view != null) {
                            activeControllers[view] = WeakReference(ctrl)
                        }
                        fun ensureShareVisibleAndStyled(applyLayoutAndAlpha: Boolean) {
                            if (view == null || !enabled()) return
                            val model = runCatching { fModel?.get(ctrl) }.getOrNull()
                            val typeEnum = runCatching {
                                if (model != null) {
                                    val gm = getTypeMethod ?: model.javaClass.methods.firstOrNull {
                                        it.name == "getType" && it.parameterCount == 0
                                    }?.also { getTypeMethod = it }
                                    gm?.invoke(model) as? Enum<*>
                                } else null
                            }.getOrNull()
                            (runCatching { fClipboardPreview?.get(view) as? View }.getOrNull())?.isClickable = true
                            (runCatching { fRemoteCopyChip?.get(view) as? View }.getOrNull())?.isClickable = true
                            if (typeEnum == null || typeEnum.name != "OTHER") {
                                (runCatching { fShareChip?.get(view) as? View }.getOrNull())?.let { sc ->
                                    sc.visibility = View.VISIBLE
                                    if (applyLayoutAndAlpha) {
                                        sc.alpha = 1f
                                    }
                                    sc.isClickable = true
                                }
                            }
                            if (applyLayoutAndAlpha) {
                                applyMarbleOverlayLayoutAndTheme(view)
                            }
                        }
                        // Ensure mShareChip becomes visible & styled BEFORE runnable.run() starts animateIn(),
                        // and avoid clobbering animateIn() initial alpha=0 or background drawable after proceed().
                        ensureShareVisibleAndStyled(applyLayoutAndAlpha = true)
                        val res = chain.proceed()
                        ensureShareVisibleAndStyled(applyLayoutAndAlpha = false)
                        res
                    })
                    count++
                }

                ctrlCls.declaredMethods.filter {
                    (it.name == "finish" || it.name == "finishWithSharedTransition") && it.parameterCount == 2
                }.forEach { m ->
                    deoptimizeSafe(m)
                    ModuleRuntime.hookFast("clipboard:cos17-ctrl-" + m.name, m, XposedInterface.Hooker { chain ->
                        if (enabled()) {
                            val ctrl = chain.thisObject
                            val evName = (chain.getArg(0) as? Enum<*>)?.name
                            val actionIntent = chain.getArg(1) as? Intent
                            if (evName == "CLIPBOARD_OVERLAY_TAP_OUTSIDE") {
                                val view = runCatching { fView?.get(ctrl) as? ViewGroup }.getOrNull()
                                val ageMs = SystemClock.uptimeMillis() - lastOutsideMonitorDownUptimeMs
                                if (view != null && ageMs in 0L..2500L &&
                                    isTouchInsideOverlayInteractiveBounds(view, lastOutsideMonitorDownRawX, lastOutsideMonitorDownRawY)
                                ) {
                                    return@Hooker null
                                }
                            }
                            if (actionIntent != null) {
                                val curExit = runCatching { fExitAnimator?.get(ctrl) as? Animator }.getOrNull()
                                if (curExit != null && curExit.isRunning) {
                                    runCatching { curExit.cancel() }
                                    runCatching { fExitAnimator?.set(ctrl, null) }
                                }
                            }
                        }
                        chain.proceed()
                    })
                    count++
                }

                val fTimeoutHandler = runCatching { ctrlCls.getDeclaredField("mTimeoutHandler").apply { isAccessible = true } }.getOrNull()
                fun expandFromMinimized(ctrl: Any, view: ViewGroup) {
                    runCatching {
                        if (fIsMinimized?.getBoolean(ctrl) == true) {
                            fIsMinimized.setBoolean(ctrl, false)
                            view.findViewWithTag<View>(MINIMIZED_PREVIEW_TAG)?.let { tab ->
                                tab.animate().cancel()
                                tab.visibility = View.GONE
                            }
                            runCatching {
                                val th = fTimeoutHandler?.get(ctrl)
                                th?.javaClass?.methods?.firstOrNull { it.name == "resetTimeout" && it.parameterCount == 0 }?.invoke(th)
                            }
                            mSetExpandedView?.invoke(ctrl, Runnable {
                                runCatching { mAnimateIn?.invoke(ctrl) }
                            })
                        }
                    }
                }

                ctrlCls.declaredMethods.firstOrNull { it.name == "onInsetsChanged" && it.parameterCount == 2 }?.let { m ->
                    deoptimizeSafe(m)
                    ModuleRuntime.hookFast("clipboard:cos17-ctrl-insets-expand", m, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (enabled()) {
                            val ctrl = chain.thisObject
                            val view = runCatching { fView?.get(ctrl) as? ViewGroup }.getOrNull()
                            if (ctrl != null && view != null) {
                                activeControllers[view] = WeakReference(ctrl)
                            }
                            val insets = chain.getArg(0) as? WindowInsets
                            if (ctrl != null && view != null && insets != null &&
                                insets.getInsets(WindowInsets.Type.ime()).bottom <= 0
                            ) {
                                expandFromMinimized(ctrl, view)
                            }
                        }
                        res
                    })
                    count++
                }

                // Additive ViewTreeObserver listener on ClipboardOverlayView itself (never overwrites any
                // DecorView OnApplyWindowInsetsListener) so IME dismissal expands reliably even if
                // ClipboardOverlayWindow's own keyboard tracker misses an async inset transition.
                ctrlCls.declaredMethods.firstOrNull { it.name == "setClipData" }?.let { m ->
                    deoptimizeSafe(m)
                    ModuleRuntime.hookFast("clipboard:cos17-ctrl-set-clip", m, XposedInterface.Hooker { chain ->
                        val ctrl = chain.thisObject
                        val view = runCatching { fView?.get(ctrl) as? ViewGroup }.getOrNull()
                        if (ctrl != null && view != null) {
                            activeControllers[view] = WeakReference(ctrl)
                        }
                        val res = chain.proceed()
                        if (enabled() && ctrl != null && view != null &&
                            runCatching { fIsMinimized?.getBoolean(ctrl) == true }.getOrDefault(false)
                        ) {
                            val observerTag = 0x434F5343 // 'COSC'
                            if (view.getTag(observerTag) == null) {
                                val cRef = WeakReference(ctrl)
                                val vRef = WeakReference(view)
                                val observer = object : android.view.ViewTreeObserver.OnGlobalLayoutListener,
                                    View.OnAttachStateChangeListener {
                                    private fun cleanup(target: View?) {
                                        if (target != null) {
                                            target.removeOnAttachStateChangeListener(this)
                                            target.viewTreeObserver.takeIf { it.isAlive }?.removeOnGlobalLayoutListener(this)
                                            target.setTag(observerTag, null)
                                        }
                                    }

                                    override fun onGlobalLayout() {
                                        val curView = vRef.get()
                                        val curCtrl = cRef.get()
                                        if (curView == null || curCtrl == null || !curView.isAttachedToWindow) {
                                            cleanup(curView)
                                            return
                                        }
                                        val stillMin = runCatching { fIsMinimized?.getBoolean(curCtrl) == true }.getOrDefault(false)
                                        if (!stillMin) {
                                            cleanup(curView)
                                            return
                                        }
                                        val wi = curView.rootWindowInsets ?: return
                                        if (enabled() && wi.getInsets(WindowInsets.Type.ime()).bottom <= 0) {
                                            cleanup(curView)
                                            expandFromMinimized(curCtrl, curView)
                                        }
                                    }

                                    override fun onViewAttachedToWindow(v: View) {}

                                    override fun onViewDetachedFromWindow(v: View) {
                                        cleanup(v)
                                    }
                                }
                                view.setTag(observerTag, observer)
                                view.viewTreeObserver.addOnGlobalLayoutListener(observer)
                                view.addOnAttachStateChangeListener(observer)
                            }
                        }
                        res
                    })
                    count++
                }
            }
        }
        return count
    }

    private fun createMinimizedClipboardIcon(color: Int): Drawable {
        val rawPath = parseFrameworkVectorPath(
            "M19,2h-4.18C14.4,0.84 13.3,0 12,0c-1.3,0 -2.4,0.84 -2.82,2L5,2c-1.1,0 -2,0.9 -2,2v16c0,1.1 0.9,2 2,2h14c1.1,0 2,-0.9 2,-2L21,4c0,-1.1 -0.9,-2 -2,-2zM12,2c0.55,0 1,0.45 1,1s-0.45,1 -1,1 -1,-0.45 -1,-1 0.45,-1 1,-1zM19,20L5,20L5,4h2v3h10L17,4h2v16z"
        )
        return object : Drawable() {
            private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.FILL
                this.color = color
            }
            private val scaled = Path()
            private val matrix = Matrix()

            override fun draw(canvas: Canvas) {
                val b = bounds
                if (b.width() <= 0 || b.height() <= 0) return
                if (rawPath != null) {
                    matrix.reset()
                    matrix.setScale(b.width() / 24f, b.height() / 24f)
                    matrix.postTranslate(b.left.toFloat(), b.top.toFloat())
                    rawPath.transform(matrix, scaled)
                    canvas.drawPath(scaled, paint)
                } else {
                    val pad = b.width() * 0.2f
                    canvas.drawRect(b.left + pad, b.top + pad, b.right - pad, b.bottom - pad, paint)
                }
            }

            override fun setAlpha(alpha: Int) {
                paint.alpha = alpha
                invalidateSelf()
            }

            override fun setColorFilter(colorFilter: ColorFilter?) {
                paint.colorFilter = colorFilter
                invalidateSelf()
            }

            @Suppress("DEPRECATION")
            override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
        }
    }

    private fun syncActionPillVisibility(overlayView: ViewGroup, actionContainer: LinearLayout) {
        var anyVisible = false
        for (i in 0 until actionContainer.childCount) {
            val ch = actionContainer.getChildAt(i)
            if (ch != null && ch.visibility == View.VISIBLE) {
                anyVisible = true
                break
            }
        }
        val scrollHost = (actionContainer.parent as? View)?.takeIf { it !== overlayView } ?: actionContainer
        if (anyVisible && actionContainer.visibility == View.VISIBLE) {
            if (scrollHost.visibility != View.VISIBLE) scrollHost.visibility = View.VISIBLE
        } else {
            scrollHost.visibility = View.GONE
        }
    }

    /**
     * Strips ColorOS's inner `#3E3E3E` capsule `LinearLayout` inside `OplusOverlayActionChip`,
     * injects a dedicated `ImageView` (since `oplus_overlay_action_chip.xml` has NO `<ImageView>`),
     * and styles the chip 1:1 with `marble`'s `48dp` circular (`Share` / `Remote copy`) or tonal pill
     * (`RemoteAction`) M3 button.
     */
    private fun styleActionChip(chip: View, kind: ChipKind, explicitIcon: Drawable?) {
        runCatching {
            val palette = resolvePalette(chip.context)
            val res = chip.resources
            val pkg = chip.context.packageName
            if (cachedChipIconId < 0) {
                cachedChipIconId = res.getIdentifier("overlay_action_chip_icon", "id", pkg)
                cachedChipTextId = res.getIdentifier("overlay_action_chip_text", "id", pkg)
            }
            val iconId = cachedChipIconId
            val textId = cachedChipTextId

            // Locate or neutralize inner LinearLayout inside OplusOverlayActionChip (FrameLayout)
            val innerLinear: LinearLayout? = when {
                chip is LinearLayout -> chip
                chip is ViewGroup && chip.childCount > 0 && chip.getChildAt(0) is LinearLayout ->
                    chip.getChildAt(0) as LinearLayout
                else -> null
            }

            if (innerLinear != null && innerLinear !== chip) {
                innerLinear.background = null
                innerLinear.minimumWidth = 0
                innerLinear.minimumHeight = 0
                innerLinear.setPadding(0, 0, 0, 0)
                innerLinear.gravity = Gravity.CENTER
                innerLinear.orientation = LinearLayout.HORIZONTAL
                val flp = (innerLinear.layoutParams as? FrameLayout.LayoutParams)
                    ?: FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
                flp.width = ViewGroup.LayoutParams.MATCH_PARENT
                flp.height = ViewGroup.LayoutParams.MATCH_PARENT
                flp.gravity = Gravity.CENTER
                flp.setMargins(0, 0, 0, 0)
                innerLinear.layoutParams = flp
            }

            val tv = (if (textId != 0) chip.findViewById<TextView>(textId) else null) ?: findFirstTextView(chip)
            var iv = (if (iconId != 0) chip.findViewById<ImageView>(iconId) else null)
                ?: (chip.findViewWithTag(CHIP_ICON_TAG) as? ImageView)
                ?: findFirstImageView(chip)

            if (iv == null && chip is ViewGroup) {
                val hostGroup = innerLinear ?: chip
                iv = ImageView(chip.context).apply {
                    tag = CHIP_ICON_TAG
                    scaleType = ImageView.ScaleType.FIT_CENTER
                    importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
                }
                val iconPx = dp(chip, 22f)
                val initLp = if (hostGroup is LinearLayout) {
                    LinearLayout.LayoutParams(iconPx, iconPx).apply { gravity = Gravity.CENTER }
                } else {
                    FrameLayout.LayoutParams(iconPx, iconPx, Gravity.CENTER)
                }
                hostGroup.addView(iv, 0, initLp)
            }

            val chipSizePx = dp(chip, 48f) // marble: 12dp + 24dp + 12dp = 48dp circle
            val bgShape = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = dp(chip, 999f).toFloat()
                setColor(palette.secondary)
            }
            val maskShape = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = dp(chip, 999f).toFloat()
                setColor(Color.WHITE)
            }
            chip.background = RippleDrawable(ColorStateList.valueOf(palette.ripple), bgShape, maskShape)
            chip.minimumWidth = chipSizePx
            chip.minimumHeight = chipSizePx

            if (chip is FrameLayout) {
                // Ensure FrameLayout centers children
                chip.foregroundGravity = Gravity.CENTER
            } else if (chip is LinearLayout) {
                chip.gravity = Gravity.CENTER
                chip.orientation = LinearLayout.HORIZONTAL
            }

            val iconOnly = (kind == ChipKind.SHARE || kind == ChipKind.REMOTE_COPY)
            if (iconOnly) {
                tv?.visibility = View.GONE
                chip.setPadding(0, 0, 0, 0)
                val lp = (chip.layoutParams as? LinearLayout.LayoutParams)
                    ?: LinearLayout.LayoutParams(chipSizePx, chipSizePx)
                lp.width = chipSizePx
                lp.height = chipSizePx
                lp.gravity = Gravity.CENTER_VERTICAL
                lp.setMargins(0, 0, 0, 0)
                lp.marginStart = 0
                lp.marginEnd = 0
                chip.layoutParams = lp

                if (iv != null) {
                    val iconPx = dp(chip, 22f)
                    val vectorDrawable: Drawable = when (kind) {
                        ChipKind.SHARE -> MarbleShareVectorDrawable(palette.onSecondary)
                        else -> MarbleDevicesVectorDrawable(palette.onSecondary)
                    }
                    iv.setImageDrawable(vectorDrawable)
                    iv.imageTintList = null
                    iv.clearColorFilter()
                    iv.visibility = View.VISIBLE
                    iv.alpha = 1f
                    iv.scaleType = ImageView.ScaleType.FIT_CENTER
                    when (val ilp = iv.layoutParams) {
                        is LinearLayout.LayoutParams -> {
                            ilp.width = iconPx
                            ilp.height = iconPx
                            ilp.gravity = Gravity.CENTER
                            ilp.setMargins(0, 0, 0, 0)
                            ilp.marginStart = 0
                            ilp.marginEnd = 0
                            iv.layoutParams = ilp
                        }
                        is FrameLayout.LayoutParams -> {
                            ilp.width = iconPx
                            ilp.height = iconPx
                            ilp.gravity = Gravity.CENTER
                            ilp.setMargins(0, 0, 0, 0)
                            ilp.marginStart = 0
                            ilp.marginEnd = 0
                            iv.layoutParams = ilp
                        }
                        is ViewGroup.MarginLayoutParams -> {
                            ilp.width = iconPx
                            ilp.height = iconPx
                            ilp.setMargins(0, 0, 0, 0)
                            ilp.marginStart = 0
                            ilp.marginEnd = 0
                            iv.layoutParams = ilp
                        }
                    }
                }
            } else {
                val padH = dp(chip, 14f)
                chip.setPaddingRelative(padH, 0, padH, 0)
                val lp = (chip.layoutParams as? LinearLayout.LayoutParams)
                    ?: LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, chipSizePx)
                lp.width = ViewGroup.LayoutParams.WRAP_CONTENT
                lp.height = chipSizePx
                lp.gravity = Gravity.CENTER_VERTICAL
                lp.setMargins(0, 0, 0, 0)
                lp.marginStart = 0
                lp.marginEnd = 0
                chip.layoutParams = lp

                if (iv != null) {
                    if (explicitIcon != null) {
                        iv.setImageDrawable(explicitIcon)
                    }
                    if (iv.drawable != null) {
                        val iconPx = dp(chip, 20f)
                        val gapPx = dp(chip, 8f)
                        iv.visibility = View.VISIBLE
                        iv.alpha = 1f
                        iv.imageTintList = ColorStateList.valueOf(palette.onSecondary)
                        iv.setColorFilter(palette.onSecondary, PorterDuff.Mode.SRC_IN)
                        (iv.layoutParams as? ViewGroup.MarginLayoutParams)?.let { ilp ->
                            ilp.width = iconPx
                            ilp.height = iconPx
                            ilp.setMargins(0, 0, gapPx, 0)
                            ilp.marginStart = 0
                            ilp.marginEnd = gapPx
                            iv.layoutParams = ilp
                        }
                    } else {
                        iv.visibility = View.GONE
                    }
                }
                tv?.let {
                    it.visibility = View.VISIBLE
                    it.maxLines = 1
                    it.setTextColor(palette.onSecondary)
                    if (it.typeface !== SANS_MEDIUM) it.typeface = SANS_MEDIUM
                    (it.layoutParams as? ViewGroup.MarginLayoutParams)?.let { tlp ->
                        tlp.setMargins(0, 0, 0, 0)
                        tlp.marginStart = 0
                        tlp.marginEnd = 0
                        it.layoutParams = tlp
                    }
                }
            }
        }
    }

    private fun findFirstImageView(v: View): ImageView? {
        if (v is ImageView) return v
        if (v is ViewGroup) {
            for (i in 0 until v.childCount) {
                findFirstImageView(v.getChildAt(i))?.let { return it }
            }
        }
        return null
    }

    private fun findFirstTextView(v: View): TextView? {
        if (v is TextView) return v
        if (v is ViewGroup) {
            for (i in 0 until v.childCount) {
                findFirstTextView(v.getChildAt(i))?.let { return it }
            }
        }
        return null
    }
}
