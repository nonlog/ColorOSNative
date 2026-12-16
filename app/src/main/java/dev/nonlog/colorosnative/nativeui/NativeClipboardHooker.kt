package dev.nonlog.colorosnative.nativeui

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ValueAnimator
import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PixelFormat
import android.graphics.PorterDuff
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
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
import java.lang.reflect.Modifier
import java.util.Collections
import java.util.WeakHashMap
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
 * 4. Transforms ColorOS's vertical stacked layout (`OPlusSans 3.0` + vertical text chips below preview)
 *    into `marble`'s exact Android 17 M3 Expressive horizontal layout:
 *    - Left `80dp` (`12dp` inner radius) `materialColorSecondary` (`system_secondary_*` dark teal) preview
 *      square inside an `88dp` (`16dp` outer radius, `4dp` stroke inset) `materialColorSurfaceBright` border
 *      at `7dp` elevation.
 *    - Overlapping horizontal `materialColorSurfaceBright` stadium pill (`10000dp` radius, `4dp` elevation)
 *      extending from behind `preview_border` to the right, holding `44dp` circular `materialColorSecondary`
 *      icon-only action buttons (`Share`, `Remote copy`) + M3 tonal `RemoteAction` chips.
 */
internal object NativeClipboardHooker {
    private const val TAG = "ColorOSNative-Clipboard"
    private const val PILL_BG_TAG = "colorosnative_clipboard_pill_bg"

    private val inClipboardDispatch = ThreadLocal<Boolean>()
    private val pillBgMap = Collections.synchronizedMap(WeakHashMap<View, View>())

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

    private fun resolvePalette(ctx: Context): M3ClipboardPalette {
        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val secondary = runCatching {
            val id = ctx.resources.getIdentifier(
                if (isDark) "system_secondary_dark" else "system_secondary_light",
                "color",
                "android"
            )
            if (id != 0) ctx.getColor(id)
            else ctx.getColor(if (isDark) android.R.color.system_accent2_200 else android.R.color.system_accent2_600)
        }.getOrDefault(if (isDark) 0xFFB1CBD0.toInt() else 0xFF4A6267.toInt())

        val onSecondary = runCatching {
            val id = ctx.resources.getIdentifier(
                if (isDark) "system_on_secondary_dark" else "system_on_secondary_light",
                "color",
                "android"
            )
            if (id != 0) ctx.getColor(id)
            else ctx.getColor(if (isDark) android.R.color.system_accent2_800 else android.R.color.white)
        }.getOrDefault(if (isDark) 0xFF1C3438.toInt() else Color.WHITE)

        val surfaceBright = runCatching {
            val id = ctx.resources.getIdentifier(
                if (isDark) "system_surface_bright_dark" else "system_surface_bright_light",
                "color",
                "android"
            )
            if (id != 0) ctx.getColor(id)
            else ctx.getColor(if (isDark) android.R.color.system_neutral1_800 else android.R.color.system_neutral1_50)
        }.getOrDefault(if (isDark) 0xFF343A3B.toInt() else 0xFFF5FAFB.toInt())

        val ripple = if (isDark) 0x33000000 else 0x26FFFFFF
        return M3ClipboardPalette(secondary, onSecondary, surfaceBright, ripple)
    }

    /** Crisp Material 3 Share icon vector (24x24 viewport) fallback if host chip ImageView lacks drawable. */
    private class ShareVectorDrawable(color: Int) : Drawable() {
        private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            this.color = color
        }
        private val path = Path().apply {
            // Material Symbols Outlined 'share' (24x24)
            // Three nodes at (18,5), (6,12), (18,19) radius 2.6 + connecting bars
            addCircle(18f, 5f, 2.6f, Path.Direction.CW)
            addCircle(6f, 12f, 2.6f, Path.Direction.CW)
            addCircle(18f, 19f, 2.6f, Path.Direction.CW)
        }
        private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 2.0f
            strokeCap = Paint.Cap.ROUND
            this.color = color
        }

        override fun draw(canvas: Canvas) {
            val b = bounds
            if (b.width() <= 0 || b.height() <= 0) return
            val save = canvas.save()
            canvas.translate(b.left.toFloat(), b.top.toFloat())
            canvas.scale(b.width() / 24f, b.height() / 24f)
            canvas.drawLine(8.2f, 10.7f, 15.8f, 6.3f, linePaint)
            canvas.drawLine(8.2f, 13.3f, 15.8f, 17.7f, linePaint)
            canvas.drawPath(path, paint)
            canvas.restoreToCount(save)
        }

        override fun setAlpha(alpha: Int) {
            paint.alpha = alpha
            linePaint.alpha = alpha
        }

        override fun setColorFilter(colorFilter: ColorFilter?) {
            paint.colorFilter = colorFilter
            linePaint.colorFilter = colorFilter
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
        val clpCtor = runCatching { clpClass?.getConstructor(Int::class.javaPrimitiveType, Int::class.javaPrimitiveType) }.getOrNull()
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
                    runCatching { viewCtxField?.set(chain.thisObject, chain.args.getOrNull(0)) }
                    null
                })
                count++
            }
            exCls.declaredMethods.firstOrNull { it.name == "createActionChip" && it.parameterCount == 3 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-style-remote-action-chip", m, XposedInterface.Hooker { chain ->
                    val chip = chain.proceed() as? View ?: return@Hooker null
                    if (enabled()) {
                        styleActionChip(chip, iconOnly = false, isShare = false)
                    }
                    chip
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
                    val edgeBottomPx = dp(overlayView, 10f)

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
                            lp.marginStart = edgeStartPx
                            lp.bottomMargin = edgeBottomPx
                            lp.topMargin = 0
                            lp.marginEnd = 0
                            fStartToStart?.setInt(lp, parentId)
                            fStartToEnd?.setInt(lp, unset)
                            fEndToEnd?.setInt(lp, unset)
                            fEndToStart?.setInt(lp, unset)
                            fBottomToBottom?.setInt(lp, parentId)
                            fBottomToTop?.setInt(lp, unset)
                            fTopToTop?.setInt(lp, unset)
                            fTopToBottom?.setInt(lp, unset)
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
                            clipboardPreview.layoutParams = lp
                        }
                    }

                    val mediumSans = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                    val pad8 = dp(overlayView, 8f)
                    listOfNotNull(textPreview, hiddenPreview).forEach { tv ->
                        tv.setBackgroundColor(palette.secondary)
                        tv.setTextColor(palette.onSecondary)
                        tv.setLinkTextColor(palette.onSecondary)
                        tv.typeface = mediumSans
                        tv.setPadding(pad8, pad8, pad8, pad8)
                        (tv.layoutParams as? FrameLayout.LayoutParams)?.let { flp ->
                            flp.width = ViewGroup.LayoutParams.MATCH_PARENT
                            flp.height = ViewGroup.LayoutParams.MATCH_PARENT
                            flp.gravity = Gravity.CENTER
                            tv.layoutParams = flp
                        }
                    }
                    imagePreview?.setBackgroundColor(palette.secondary)

                    // 3) Convert vertical ScrollView + vertical LinearLayout into marble horizontal action bar to the RIGHT of preview_border
                    val actionsScrollHost = (actionContainer.parent as? View)?.takeIf { it !== overlayView } ?: actionContainer
                    actionContainer.orientation = LinearLayout.HORIZONTAL
                    actionContainer.gravity = Gravity.CENTER_VERTICAL
                    actionContainer.setPaddingRelative(dp(overlayView, 10f), dp(overlayView, 8f), dp(overlayView, 10f), dp(overlayView, 8f))
                    actionContainer.dividerDrawable = WidthSpacerDrawable(dp(overlayView, 8f))
                    actionContainer.showDividers = LinearLayout.SHOW_DIVIDER_MIDDLE
                    actionContainer.elevation = dp(overlayView, 4.2f).toFloat()
                    actionsScrollHost.elevation = dp(overlayView, 4.2f).toFloat()

                    if (actionsScrollHost.id == View.NO_ID) {
                        actionsScrollHost.id = View.generateViewId()
                    }

                    (actionsScrollHost.layoutParams as? ViewGroup.MarginLayoutParams)?.let { lp ->
                        if (clpClass?.isInstance(lp) == true && previewBorder.id != View.NO_ID) {
                            lp.width = ViewGroup.LayoutParams.WRAP_CONTENT
                            lp.height = ViewGroup.LayoutParams.WRAP_CONTENT
                            lp.setMargins(0, 0, dp(overlayView, 12f), 0)
                            lp.marginStart = 0
                            lp.marginEnd = dp(overlayView, 12f)
                            actionsScrollHost.setPadding(0, 0, 0, 0)
                            fStartToStart?.setInt(lp, unset)
                            fStartToEnd?.setInt(lp, previewBorder.id)
                            fEndToEnd?.setInt(lp, unset)
                            fEndToStart?.setInt(lp, unset)
                            fTopToBottom?.setInt(lp, unset)
                            fTopToTop?.setInt(lp, unset)
                            fBottomToBottom?.setInt(lp, previewBorder.id)
                            fBottomToTop?.setInt(lp, unset)
                            fHorizontalBias?.setFloat(lp, 0f)
                            actionsScrollHost.layoutParams = lp
                        }
                    }

                    // 4) Create or update the stadium pill background (actionsPillBg) tucked behind preview_border -> actionsScrollHost
                    var pillBg = pillBgMap[overlayView] ?: overlayView.findViewWithTag(PILL_BG_TAG)
                    if (pillBg == null && clpCtor != null && previewBorder.id != View.NO_ID) {
                        pillBg = View(overlayView.context).apply {
                            id = View.generateViewId()
                            tag = PILL_BG_TAG
                            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
                        }
                        val pillLp = clpCtor.newInstance(0, 0) as ViewGroup.MarginLayoutParams
                        fStartToStart?.setInt(pillLp, previewBorder.id)
                        fEndToEnd?.setInt(pillLp, actionsScrollHost.id)
                        fTopToTop?.setInt(pillLp, actionsScrollHost.id)
                        fBottomToBottom?.setInt(pillLp, actionsScrollHost.id)
                        overlayView.addView(pillBg, 0, pillLp)
                        pillBgMap[overlayView] = pillBg
                    }
                    if (pillBg != null) {
                        pillBg.background = GradientDrawable().apply {
                            shape = GradientDrawable.RECTANGLE
                            cornerRadius = dp(overlayView, 999f).toFloat()
                            setColor(palette.surfaceBright)
                        }
                        pillBg.elevation = dp(overlayView, 4f).toFloat()
                        (pillBg.layoutParams as? ViewGroup.MarginLayoutParams)?.let { pillLp ->
                            if (clpClass?.isInstance(pillLp) == true && previewBorder.id != View.NO_ID) {
                                pillLp.width = 0
                                pillLp.height = 0
                                fStartToStart?.setInt(pillLp, previewBorder.id)
                                fEndToEnd?.setInt(pillLp, actionsScrollHost.id)
                                fTopToTop?.setInt(pillLp, actionsScrollHost.id)
                                fBottomToBottom?.setInt(pillLp, actionsScrollHost.id)
                                pillBg.layoutParams = pillLp
                            }
                        }
                    }

                    // 5) Style mShareChip & mRemoteCopyChip as 44dp circular icon-only dark-teal M3 buttons
                    if (shareChip != null) {
                        styleActionChip(shareChip, iconOnly = true, isShare = true)
                    }
                    if (remoteCopyChip != null) {
                        styleActionChip(remoteCopyChip, iconOnly = true, isShare = false)
                    }
                    for (idx in 0 until actionContainer.childCount) {
                        val ch = actionContainer.getChildAt(idx) ?: continue
                        if (ch !== shareChip && ch !== remoteCopyChip) {
                            styleActionChip(ch, iconOnly = false, isShare = false)
                        }
                    }
                    syncActionPillVisibility(overlayView, actionContainer)
                }.onFailure {
                    HookLog.w(TAG, "Failed applying marble M3 clipboard layout", it)
                }
            }

            overlayViewCls.declaredMethods.firstOrNull { it.name == "onFinishInflate" && it.parameterCount == 0 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-view-finish-inflate", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    (chain.thisObject as? ViewGroup)?.let { applyMarbleOverlayLayoutAndTheme(it) }
                    res
                })
                count++
            }

            overlayViewCls.declaredMethods.firstOrNull { it.name == "setMinimized" && it.parameterCount == 1 }?.let { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("clipboard:cos17-view-minimized", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val v = chain.thisObject as? ViewGroup
                    val min = chain.args.getOrNull(0) as? Boolean ?: false
                    if (v != null && enabled()) {
                        val pill = pillBgMap[v] ?: v.findViewWithTag(PILL_BG_TAG)
                        if (min) {
                            pill?.visibility = View.GONE
                        } else {
                            applyMarbleOverlayLayoutAndTheme(v)
                        }
                    }
                    res
                })
                count++
            }

            // Keep actionsPillBg alpha synchronized with mActionContainer during enter/exit animations
            listOf("getEnterAnimation", "getExitAnimation").forEach { animMethodName ->
                overlayViewCls.declaredMethods.firstOrNull { it.name == animMethodName && it.parameterCount == 0 }?.let { m ->
                    deoptimizeSafe(m)
                    ModuleRuntime.hookFast("clipboard:cos17-view-anim:$animMethodName", m, XposedInterface.Hooker { chain ->
                        val anim = chain.proceed() as? Animator ?: return@Hooker null
                        val v = chain.thisObject as? ViewGroup ?: return@Hooker anim
                        if (!enabled()) return@Hooker anim
                        val actionContainer = runCatching { fActionContainer?.get(v) as? LinearLayout }.getOrNull()
                        val pill = pillBgMap[v] ?: v.findViewWithTag(PILL_BG_TAG)
                        if (pill != null && actionContainer != null) {
                            if (animMethodName == "getEnterAnimation") {
                                pill.alpha = 0f
                            }
                            val syncer = ValueAnimator.ofFloat(0f, 1f).apply {
                                duration = anim.totalDuration.coerceIn(250L, 600L)
                                addUpdateListener {
                                    pill.alpha = actionContainer.alpha
                                }
                            }
                            anim.addListener(object : AnimatorListenerAdapter() {
                                override fun onAnimationEnd(animation: Animator) {
                                    pill.alpha = actionContainer.alpha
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

            // 2. Restore deleted mShareChip.setVisibility(VISIBLE) inside ClipboardOverlayController.setExpandedView
            Reflect.findClassIfExists("com.android.systemui.clipboardoverlay.ClipboardOverlayController", loader)?.let { ctrlCls ->
                val fView = runCatching { ctrlCls.getDeclaredField("mView").apply { isAccessible = true } }.getOrNull()
                val fModel = runCatching { ctrlCls.getDeclaredField("mClipboardModel").apply { isAccessible = true } }.getOrNull()
                ctrlCls.declaredMethods.firstOrNull { it.name == "setExpandedView" && it.parameterCount == 1 }?.let { m ->
                    deoptimizeSafe(m)
                    ModuleRuntime.hookFast("clipboard:cos17-ctrl-expanded-view", m, XposedInterface.Hooker { chain ->
                        val ctrl = chain.thisObject
                        val view = runCatching { fView?.get(ctrl) as? ViewGroup }.getOrNull()
                        if (view != null && enabled()) {
                            // Ensure mShareChip becomes visible BEFORE runnable.run() starts animateIn()!
                            val model = runCatching { fModel?.get(ctrl) }.getOrNull()
                            val typeEnum = runCatching {
                                model?.javaClass?.methods?.firstOrNull { it.name == "getType" && it.parameterCount == 0 }?.invoke(model) as? Enum<*>
                            }.getOrNull()
                            if (typeEnum == null || typeEnum.name != "OTHER") {
                                (runCatching { fShareChip?.get(view) as? View }.getOrNull())?.visibility = View.VISIBLE
                            }
                            applyMarbleOverlayLayoutAndTheme(view)
                        }
                        val res = chain.proceed()
                        if (view != null && enabled()) {
                            val model = runCatching { fModel?.get(ctrl) }.getOrNull()
                            val typeEnum = runCatching {
                                model?.javaClass?.methods?.firstOrNull { it.name == "getType" && it.parameterCount == 0 }?.invoke(model) as? Enum<*>
                            }.getOrNull()
                            if (typeEnum == null || typeEnum.name != "OTHER") {
                                (runCatching { fShareChip?.get(view) as? View }.getOrNull())?.visibility = View.VISIBLE
                            }
                            applyMarbleOverlayLayoutAndTheme(view)
                        }
                        res
                    })
                    count++
                }
            }
        }
        return count
    }

    private fun syncActionPillVisibility(overlayView: ViewGroup, actionContainer: LinearLayout) {
        val pill = pillBgMap[overlayView] ?: overlayView.findViewWithTag(PILL_BG_TAG) ?: return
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
            if (pill.visibility != View.VISIBLE) pill.visibility = View.VISIBLE
        } else {
            pill.visibility = View.GONE
        }
    }

    private fun styleActionChip(chip: View, iconOnly: Boolean, isShare: Boolean) {
        runCatching {
            val palette = resolvePalette(chip.context)
            val res = chip.resources
            val pkg = chip.context.packageName
            val iconId = res.getIdentifier("overlay_action_chip_icon", "id", pkg)
            val textId = res.getIdentifier("overlay_action_chip_text", "id", pkg)
            val iv = (if (iconId != 0) chip.findViewById<ImageView>(iconId) else null) ?: findFirstImageView(chip)
            val tv = (if (textId != 0) chip.findViewById<TextView>(textId) else null) ?: findFirstTextView(chip)

            val chipHeightPx = dp(chip, 44f)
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
            chip.minimumWidth = chipHeightPx
            chip.minimumHeight = chipHeightPx

            if (chip is LinearLayout) {
                chip.gravity = Gravity.CENTER
                chip.orientation = LinearLayout.HORIZONTAL
            }

            if (iconOnly) {
                tv?.visibility = View.GONE
                chip.setPadding(0, 0, 0, 0)
                val lp = (chip.layoutParams as? LinearLayout.LayoutParams) ?: LinearLayout.LayoutParams(chipHeightPx, chipHeightPx)
                lp.width = chipHeightPx
                lp.height = chipHeightPx
                lp.setMargins(0, 0, 0, 0)
                chip.layoutParams = lp
                if (iv != null) {
                    val iconPx = dp(chip, 20f)
                    if (isShare && iv.drawable == null) {
                        val sysShareId = res.getIdentifier("ic_screenshot_share", "drawable", pkg)
                            .takeIf { it != 0 }
                            ?: android.R.drawable.ic_menu_share
                        val loaded = runCatching { chip.context.getDrawable(sysShareId)?.mutate() }.getOrNull()
                        iv.setImageDrawable(loaded ?: ShareVectorDrawable(palette.onSecondary))
                    } else if (isShare) {
                        // Replace any non-standard ColorOS share glyph with clean M3 share vector if needed
                        val sysShareId = res.getIdentifier("ic_screenshot_share", "drawable", pkg)
                        if (sysShareId != 0) {
                            runCatching { chip.context.getDrawable(sysShareId)?.mutate() }?.getOrNull()?.let { iv.setImageDrawable(it) }
                        }
                    }
                    iv.visibility = View.VISIBLE
                    iv.scaleType = ImageView.ScaleType.FIT_CENTER
                    iv.imageTintList = ColorStateList.valueOf(palette.onSecondary)
                    iv.setColorFilter(palette.onSecondary, PorterDuff.Mode.SRC_IN)
                    (iv.layoutParams as? ViewGroup.MarginLayoutParams)?.let { ilp ->
                        ilp.width = iconPx
                        ilp.height = iconPx
                        ilp.setMargins(0, 0, 0, 0)
                        ilp.marginStart = 0
                        ilp.marginEnd = 0
                        iv.layoutParams = ilp
                    }
                }
            } else {
                val padH = dp(chip, 14f)
                chip.setPaddingRelative(padH, 0, padH, 0)
                val lp = (chip.layoutParams as? LinearLayout.LayoutParams)
                    ?: LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, chipHeightPx)
                lp.width = ViewGroup.LayoutParams.WRAP_CONTENT
                lp.height = chipHeightPx
                lp.setMargins(0, 0, 0, 0)
                chip.layoutParams = lp
                iv?.let {
                    it.imageTintList = ColorStateList.valueOf(palette.onSecondary)
                    it.setColorFilter(palette.onSecondary, PorterDuff.Mode.SRC_IN)
                }
                tv?.let {
                    it.setTextColor(palette.onSecondary)
                    it.typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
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
