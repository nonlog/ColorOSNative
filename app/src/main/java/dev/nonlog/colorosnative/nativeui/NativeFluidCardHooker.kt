package dev.nonlog.colorosnative.nativeui

import android.app.Notification
import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PixelFormat
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.media.session.MediaSession
import android.service.notification.StatusBarNotification
import android.text.TextUtils
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.ViewOutlineProvider
import android.view.ViewTreeObserver
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.MethodHook
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import java.lang.ref.WeakReference
import java.util.Collections
import java.util.WeakHashMap
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/**
 * Restyles Fluid Cloud / Seedling templates across both `OplusCustomRow` (shade/lockscreen) and
 * the floating plugin `CardView` (`SeedlingCard`) into AOSP Android 17 Material 3 surfaces:
 * - Media (`MediaPlayerCardPageRootView`): full-bleed album art + SquigglyProgress + M3 play/pause
 * - Flashlight (`ModularCenterCommonLayout`): unified Light/Dark AOSP frosted notification facade
 *   with Monet vector flashlight badge + M3 tonal power button
 * - Screen Recorder (`MirrorSplitLayout` + `MultiButtonsType1Layout`): unified Light/Dark AOSP
 *   frosted surface + tonal action pills & tabular timer pill
 * - Generic Activity / Progress (`PageBackgroundView`, `NotificationProgressBarView`): unified
 *   frosted surface, light-mode white-icon contrast fix, and Monet-tinted custom progress bars.
 */
internal object NativeFluidCardHooker {
    private const val TAG = "ColorOSNative-FluidCard"
    private const val PLUGIN_CARD = "com.oplus.systemui.plugins.seedling.card.ui.view.CardView"
    private const val PLUGIN_CARD_BG = "com.oplus.systemui.plugins.seedling.card.ui.view.CardBackgroundView"
    private const val NOTIF_PROGRESS_SUB = "com.oplus.systemui.plugins.shared.template.component.view.NotificationProgressSubView"
    private const val CUSTOM_PROGRESS_SUB = "com.oplus.systemui.plugins.shared.template.component.view.ProgressBarSubView"
    private const val FLASHLIGHT_OVERLAY_TAG = "colorosnative_aosp_flashlight_overlay"

    private data class StyledState(
        val content: WeakReference<View>,
        val template: WeakReference<View>,
        val mediaToken: MediaSession.Token?,
        val night: Boolean,
        val onKeyguard: Boolean,
        val surfaceColor: Int,
        val accentColor: Int,
    )

    // Seedling plugin views carry the plugin APK's Context, which lacks dynamic Monet overlays
    // (returning Material baseline purple for system_accent1_*). Always read dynamic palette
    // tokens from SystemUI's host context.
    private fun themeContext(view: View): Context =
        AospPanelsBridge.hostApplicationContext() ?: view.context

    private val installed = Collections.newSetFromMap(WeakHashMap<Class<*>, Boolean>())
    private val progressHooked = Collections.newSetFromMap(WeakHashMap<Class<*>, Boolean>())
    private val bgHooked = Collections.newSetFromMap(WeakHashMap<Class<*>, Boolean>())
    private val stateByHost = WeakHashMap<View, StyledState>()
    private val releaseState = object : View.OnAttachStateChangeListener {
        override fun onViewAttachedToWindow(v: View) = Unit
        override fun onViewDetachedFromWindow(v: View) {
            stateByHost.remove(v)
            v.removeOnAttachStateChangeListener(this)
        }
    }

    fun install(loader: ClassLoader) {
        runCatching {
            val manager = Reflect.findClass("com.oplus.systemui.statusbar.seeding.SeedlingPluginManager", loader)
            val connected = manager.declaredMethods.first { it.name == "onPluginConnectedImpl" && it.parameterCount == 2 }
            ModuleRuntime.hookMethod(connected, object : MethodHook() {
                override fun before(param: Param) {
                    val pluginLoader = param.args[0]?.javaClass?.classLoader ?: return
                    runCatching { installPlugin(pluginLoader) }.onFailure { HookLog.w(TAG, "Card plugin unavailable", it) }
                }
            })
        }.onFailure { HookLog.w(TAG, "Plugin binding unavailable", it) }
        runCatching {
            val row = Reflect.findClass("com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow", loader)
            val entry = row.getMethod("getEntry")
            val custom = entry.returnType.getMethod("getCustomView")
            val getSbn = runCatching { entry.returnType.getMethod("getSbn") }.getOrNull()
            observeContent(row, mediaToken = { host ->
                runCatching {
                    val sbn = getSbn?.invoke(entry.invoke(host)) as? StatusBarNotification
                    sbn?.notification?.extras?.getParcelable(Notification.EXTRA_MEDIA_SESSION, MediaSession.Token::class.java)
                }.getOrNull()
            }) { host -> entry.invoke(host)?.let { custom.invoke(it) as? View } }
        }.onFailure { HookLog.w(TAG, "Notification binding unavailable", it) }
    }

    @Synchronized
    private fun installPlugin(loader: ClassLoader) {
        val type = Reflect.findClass(PLUGIN_CARD, loader)
        if (type !in installed) {
            val getContent = type.getMethod("getContentView")
            observeContent(type) { host -> getContent.invoke(host) as? View }
            installed.add(type)
            HookLog.i(TAG, "Connected floating live cards")
        }
        hookPluginCardBackground(loader)
        hookPluginProgressViews(loader)
    }

    private fun hookPluginCardBackground(loader: ClassLoader) {
        val bgCls = Reflect.findClassIfExists(PLUGIN_CARD_BG, loader) ?: return
        if (bgCls in bgHooked) return
        bgHooked.add(bgCls)
        // CardView.setAlpha() calls CardBackgroundView.setBlurRadiusFollowAlpha(f), which
        // re-enables SurfaceFlinger's BackgroundBlurDrawable behind our styled AOSP card.
        bgCls.declaredMethods.firstOrNull {
            it.name == "setBlurRadiusFollowAlpha" && it.parameterCount == 1
        }?.let { m ->
            ModuleRuntime.hookMethod(m, object : MethodHook() {
                override fun before(param: Param) {
                    val bgView = param.thisObject as? View ?: return
                    val parent = bgView.parent as? ViewGroup ?: return
                    if (AospPanelsBridge.isNotificationCardsEnabled() && stateByHost.containsKey(parent)) {
                        // Suppress the original setter even when there is nothing left to reset.
                        if (bgView.background != null || bgView.visibility != View.GONE || bgView.alpha != 0f) {
                            disableFloatingCardBgView(bgView)
                        }
                        param.result = null
                    }
                }
            })
        }
    }

    internal fun disableFloatingCardBgView(v: View) {
        if (v.background != null) v.background = null
        // Zero out any Oplus ViewRootManager blur radius so SurfaceFlinger drops the blur region.
        runCatching {
            for (f in v.javaClass.declaredFields) {
                if (f.type.simpleName == "ViewRootManager") {
                    f.isAccessible = true
                    val vrm = f.get(v) ?: continue
                    runCatching { Reflect.callMethod(vrm, "setBlurRadius", 0) }
                }
            }
        }
        if (v.visibility != View.GONE) v.visibility = View.GONE
        if (v.alpha != 0f) v.alpha = 0f
    }

    private class CardOutline(val radiusPx: Float) : ViewOutlineProvider() {
        override fun getOutline(view: View, outline: android.graphics.Outline) {
            val w = view.width
            val h = view.height
            if (w > 0 && h > 0) {
                outline.setRoundRect(0, 0, w, h, radiusPx.coerceAtMost(min(w, h) * 0.5f))
            }
        }
    }

    internal fun roundRectOutline(radiusPx: Float): ViewOutlineProvider = CardOutline(radiusPx)

    private fun hookPluginProgressViews(loader: ClassLoader) {
        for (fqcn in listOf(NOTIF_PROGRESS_SUB, CUSTOM_PROGRESS_SUB)) {
            val cls = Reflect.findClassIfExists(fqcn, loader) ?: continue
            if (cls in progressHooked) continue
            progressHooked.add(cls)
            cls.declaredMethods.filter { it.name == "setProgressBarViewData" && it.parameterCount == 1 }.forEach { m ->
                ModuleRuntime.hookMethod(m, object : MethodHook() {
                    override fun after(param: Param) {
                        val v = param.thisObject as? View ?: return
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                        applyMonetProgressTint(v)
                    }
                })
            }
        }
    }

    private fun observeContent(
        type: Class<*>,
        mediaToken: (View) -> MediaSession.Token? = { null },
        contentView: (View) -> View?,
    ) {
        val layout = type.getDeclaredMethod(
            "onLayout",
            java.lang.Boolean.TYPE,
            Integer.TYPE,
            Integer.TYPE,
            Integer.TYPE,
            Integer.TYPE,
        )
        ModuleRuntime.hookMethod(layout, object : MethodHook() {
            override fun after(param: Param) {
                val host = param.thisObject as? ViewGroup ?: return
                runCatching {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    val content = contentView(host) as? ViewGroup ?: return
                    if (content === host || content.childCount == 0) return
                    val ctx = themeContext(host)
                    val night = isNightMode(ctx)
                    val onKeyguard = host.javaClass.simpleName == "OplusCustomRow" &&
                        AospPanelsBridge.isRowOnKeyguard(host)
                    val surfaceColor = resolveUnifiedCardSurface(host, night)
                    val accentColor = ctx.getColor(if (night) android.R.color.system_accent1_200 else android.R.color.system_accent1_600)
                    val prev = stateByHost[host]
                    val template = prev?.template?.get()
                    val sameTemplate = prev?.content?.get() === content && template != null &&
                        (template === content || isAncestorOf(content, template))
                    val mediaRoot = (if (sameTemplate) {
                        template?.takeIf { it.javaClass.simpleName == "MediaPlayerCardPageRootView" }
                    } else {
                        if (prev != null) {
                            val overlay = content.findViewWithTag<AospFlashlightCardOverlay>(FLASHLIGHT_OVERLAY_TAG)
                            if (overlay != null && !isAncestorOf(content, overlay.modularSource)) {
                                (overlay.parent as? ViewGroup)?.removeView(overlay)
                            }
                        }
                        content.findViewWithRole("MediaPlayerCardPageRootView")
                    }) as? ViewGroup
                    val token = if (mediaRoot != null) mediaToken(host) else null
                    if (sameTemplate && prev != null && prev.mediaToken == token &&
                        prev.night == night &&
                        prev.onKeyguard == onKeyguard &&
                        prev.surfaceColor == surfaceColor &&
                        prev.accentColor == accentColor
                    ) {
                        // Keep custombackgroundNormal / floating CardBackgroundView hidden & outlines synced
                        suppressCustomRowOuterBg(host, content)
                        val isMedia = mediaRoot != null
                        if (host.javaClass.simpleName == "OplusCustomRow" && !isMedia) {
                            AospPanelsBridge.applyCustomRowSurface(host, content, 24f * host.resources.displayMetrics.density)
                        } else if (host.javaClass.simpleName == "CardView") {
                            val r = (if (isMedia) 28f else 24f) * host.resources.displayMetrics.density
                            enforceFloatingCardOutlines(host, content, r)
                        }
                        return
                    }
                    val anchor = apply(host, content, mediaRoot, token, night, surfaceColor, accentColor) ?: return
                    if (prev == null) host.addOnAttachStateChangeListener(releaseState)
                    stateByHost[host] = StyledState(
                        WeakReference(content), WeakReference(anchor), token, night, onKeyguard, surfaceColor, accentColor,
                    )
                }.onFailure { HookLog.w(TAG, "Live card skipped", it) }
            }
        })
    }

    private fun isNightMode(context: Context): Boolean =
        (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES

    private fun resolveUnifiedCardSurface(host: View, night: Boolean): Int {
        val ctx = themeContext(host)
        // OplusCustomRow sits directly in the notification shade / lockscreen stack: match
        // ExpandableNotificationRow's exact frosted or opaque surface color.
        if (host.javaClass.simpleName == "OplusCustomRow") {
            return runCatching { AospPanelsBridge.resolveCardColorForRow(host) }
                .getOrElse {
                    ctx.getColor(if (night) android.R.color.system_neutral1_900 else android.R.color.system_neutral1_50)
                }
        }
        return ctx.getColor(if (night) android.R.color.system_neutral1_900 else android.R.color.system_neutral1_50)
    }

    private fun suppressCustomRowOuterBg(host: ViewGroup, content: View? = null) {
        val hostSimple = host.javaClass.simpleName
        if (hostSimple == "OplusCustomRow") {
            for (i in 0 until host.childCount) {
                val child = host.getChildAt(i)
                val simple = child.javaClass.simpleName
                if (simple == "NotificationBackgroundView" || simple == "NotificationOverlayBackgroundView") {
                    if (child.alpha != 0f) child.alpha = 0f
                }
            }
        } else if (hostSimple == "CardView" && content != null) {
            // Completely neutralize ColorOS CardBackgroundView (SurfaceFlinger BackgroundBlurDrawable)
            // and CardGradientOverlayView; View.setAlpha(0f) alone does NOT remove hardware blur regions.
            for (i in 0 until host.childCount) {
                val child = host.getChildAt(i)
                if (child !== content && !isAncestorOf(child, content)) {
                    val simple = child.javaClass.simpleName
                    if (simple == "CardBackgroundView" || simple == "CardGradientOverlayView") {
                        if (child.visibility != View.GONE || child.background != null || child.alpha != 0f) {
                            disableFloatingCardBgView(child)
                        }
                    } else {
                        if (child.background != null) child.background = null
                        if (child.visibility != View.GONE) child.visibility = View.GONE
                        if (child.alpha != 0f) child.alpha = 0f
                    }
                }
            }
        }
    }

    internal fun enforceFloatingCardOutlines(host: ViewGroup, content: View, radiusPx: Float) {
        if (host.background != null) host.background = null
        if (host.foreground != null) host.foreground = null
        if (content.foreground != null) content.foreground = null
        // Override ColorOS SmoothRoundRect (bg1, weight=3.0f) on both CardView and content so
        // shadow, clipping, and inner card share the exact same circular M3 corner radius.
        val outline = (host.outlineProvider as? CardOutline)?.takeIf { it.radiusPx == radiusPx }
            ?: roundRectOutline(radiusPx)
        if (host.outlineProvider !== outline) {
            host.outlineProvider = outline
            host.invalidateOutline()
        }
        if (!host.clipToOutline) host.clipToOutline = true
        if (content.outlineProvider !== outline) {
            content.outlineProvider = outline
            content.invalidateOutline()
        }
        if (!content.clipToOutline) content.clipToOutline = true
    }

    private fun isAncestorOf(candidate: View, target: View): Boolean {
        var cur = target.parent
        while (cur is View) {
            if (cur === candidate) return true
            cur = cur.parent
        }
        return false
    }

    private fun apply(
        host: ViewGroup,
        content: ViewGroup,
        mediaRoot: ViewGroup?,
        token: MediaSession.Token?,
        night: Boolean,
        surfaceColor: Int,
        accentColor: Int,
    ): View? {
        val density = host.resources.displayMetrics.density

        // 1. Media card (floating SeedlingCard or custom row): full AOSP Android 17 full-art facade
        if (mediaRoot != null) {
            suppressCustomRowOuterBg(host, content)
            if (host.javaClass.simpleName == "CardView") {
                enforceFloatingCardOutlines(host, content, 28f * density)
            } else {
                content.foreground = null
            }
            NativeFluidMedia.attachOrUpdate(content, mediaRoot, density, token)
            HookLog.i(TAG, "Styled AOSP full-art media on ${host.javaClass.simpleName}")
            return mediaRoot
        }

        val controls = content.findViewWithRole("MultiButtonsType1Layout") as? ViewGroup
        val mirrorSplit = content.findViewWithRole("MirrorSplitLayout") as? ViewGroup
        val modularCenter = content.findViewWithRole("ModularCenterCommonLayout") as? ViewGroup
        val page = content.findViewWithRole("PageBackgroundView")

        val template = controls ?: modularCenter ?: page ?: return null

        suppressCustomRowOuterBg(host, content)

        val radius = 24f * density
        val paletteCtx = themeContext(host)
        content.foreground = null
        if (host.javaClass.simpleName == "CardView") {
            content.background = GradientDrawable().apply {
                cornerRadius = radius
                setColor(surfaceColor)
            }
            enforceFloatingCardOutlines(host, content, radius)
        } else if (host.javaClass.simpleName == "OplusCustomRow") {
            AospPanelsBridge.applyCustomRowSurface(host, content, radius)
            content.outlineProvider = ViewOutlineProvider.BACKGROUND
            content.clipToOutline = true
        } else {
            content.background = GradientDrawable().apply {
                cornerRadius = radius
                setColor(surfaceColor)
            }
            content.outlineProvider = ViewOutlineProvider.BACKGROUND
            content.clipToOutline = true
        }
        page?.alpha = 0f

        // 2. Modular cards (Flashlight, etc.): replace photorealistic ColorOS dark brick with
        //    an AOSP notification facade matching the shade's Light/Dark frosted surface.
        if (modularCenter != null && controls == null) {
            attachOrUpdateFlashlightFacade(paletteCtx, content, modularCenter, night)
            HookLog.i(TAG, "Styled AOSP modular on ${host.javaClass.simpleName} (night=$night)")
            return modularCenter
        }

        // 3. Multi-action cards (Screen Recorder, etc.): Light/Dark unified surface + M3 tonal pills
        if (mirrorSplit != null && controls != null) {
            styleRecorderCard(paletteCtx, content, mirrorSplit, controls, night, density)
            HookLog.i(TAG, "Styled AOSP multi-action on ${host.javaClass.simpleName} (night=$night)")
            return controls
        }

        // 4. Generic live activity / Progress cards (fallback if a third-party app remains in Fluid Cloud)
        styleGenericActivityCard(paletteCtx, content, night, accentColor, density)
        HookLog.i(TAG, "Styled AOSP activity on ${host.javaClass.simpleName} (night=$night)")
        return template
    }

    private fun attachOrUpdateFlashlightFacade(
        paletteCtx: Context,
        content: ViewGroup,
        modularCenter: ViewGroup,
        night: Boolean,
    ) {
        // Find a full-size FrameLayout overlay slot inside the modular wrapper (d4's last FrameLayout
        // child spans 100% of the card) or fall back to any enclosing FrameLayout.
        val wrapper = modularCenter.parent?.parent as? ViewGroup
        val topFrame = wrapper?.let { w ->
            for (i in w.childCount - 1 downTo 0) {
                val child = w.getChildAt(i)
                if (child is FrameLayout && child !is AospFlashlightCardOverlay && child.visibility == View.VISIBLE) {
                    return@let child
                }
            }
            null
        }
        val container: ViewGroup = topFrame
            ?: (wrapper as? FrameLayout)
            ?: (content as? FrameLayout)
            ?: content

        // Hide the original photorealistic ColorOS modular tree visually while keeping it live
        modularCenter.alpha = 0f
        modularCenter.importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS
        var overlay = content.findViewWithTag<AospFlashlightCardOverlay>(FLASHLIGHT_OVERLAY_TAG)
        if (overlay != null && (overlay.modularSource !== modularCenter || overlay.parent !== container)) {
            (overlay.parent as? ViewGroup)?.removeView(overlay)
            overlay = null
        }
        if (overlay == null) {
            overlay = AospFlashlightCardOverlay(container.context, modularCenter).apply {
                tag = FLASHLIGHT_OVERLAY_TAG
            }
            val lp = if (container is FrameLayout) {
                FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT,
                )
            } else {
                ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT,
                )
            }
            container.addView(overlay, lp)
        }
        overlay.bringToFront()
        overlay.applyStyle(paletteCtx, night)
        overlay.refreshLabels()
    }

    private fun styleRecorderCard(
        context: Context,
        content: ViewGroup,
        mirrorSplit: ViewGroup,
        controls: ViewGroup,
        night: Boolean,
        density: Float,
    ) {
        val primary = context.getColor(if (night) android.R.color.system_neutral1_50 else android.R.color.system_neutral1_900)
        val secondary = context.getColor(if (night) android.R.color.system_neutral2_200 else android.R.color.system_neutral2_700)
        val tonalBtnFill = context.getColor(if (night) android.R.color.system_neutral2_800 else android.R.color.system_neutral2_100)
        val tonalIconTint = context.getColor(if (night) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_800)
        val stopBg = if (night) 0xFF5C1E1B.toInt() else 0xFFFCE8E6.toInt()
        val stopIcon = if (night) 0xFFF28B82.toInt() else 0xFFC5221F.toInt()
        val timerBg = if (night) 0x33F28B82 else 0x1FD93025
        val timerFg = if (night) 0xFFF28B82.toInt() else 0xFFC5221F.toInt()

        // Remove ColorOS dark well so buttons sit directly on the unified AOSP surface
        controls.background = null

        // Style header text views (title + ticking chronometer)
        val marquees = mutableListOf<TextView>()
        collectViews(mirrorSplit) { v ->
            if (v is TextView) marquees.add(v)
        }
        for (tv in marquees) {
            val txt = tv.text?.toString().orEmpty()
            val isTimer = txt.contains(":") && txt.any { it.isDigit() }
            if (isTimer) {
                tv.setTextColor(timerFg)
                tv.typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                tv.fontFeatureSettings = "tnum"
                tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f)
                tv.background = GradientDrawable().apply {
                    cornerRadius = 12f * density
                    setColor(timerBg)
                }
                val ph = (10f * density).roundToInt()
                val pv = (3f * density).roundToInt()
                tv.setPadding(ph, pv, ph, pv)
            } else {
                tv.setTextColor(primary)
                tv.typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
            }
        }

        // Restyle each visible action button (Mic / Camera / Pause / Stop)
        val visibleSwitchers = mutableListOf<ViewGroup>()
        for (i in 0 until controls.childCount) {
            val child = controls.getChildAt(i) as? ViewGroup ?: continue
            if (child.visibility == View.VISIBLE && child.width > 0) {
                visibleSwitchers.add(child)
            }
        }
        visibleSwitchers.forEachIndexed { idx, switcher ->
            val isStop = idx == visibleSwitchers.lastIndex && visibleSwitchers.size >= 2
            val fill = if (isStop) stopBg else tonalBtnFill
            val iconTint = if (isStop) stopIcon else tonalIconTint
            collectViews(switcher) { v ->
                val simple = v.javaClass.simpleName
                if (simple == "LevelEView" || (v is FrameLayout && v.parent?.javaClass?.simpleName == "LevelEView")) {
                    v.background = GradientDrawable().apply {
                        shape = GradientDrawable.OVAL
                        setColor(fill)
                    }
                    v.outlineProvider = ViewOutlineProvider.BACKGROUND
                    v.clipToOutline = true
                }
                if (v is ImageView && !night) {
                    // Only tint monochrome white icons in Light mode; preserve explicit red/accent icons
                    if (isStop || isLikelyWhiteIcon(v)) {
                        v.colorFilter = PorterDuffColorFilter(iconTint, PorterDuff.Mode.SRC_IN)
                    }
                } else if (v is ImageView && night && isStop) {
                    v.colorFilter = PorterDuffColorFilter(stopIcon, PorterDuff.Mode.SRC_IN)
                }
            }
        }

        // Fallback text color for any other labels in the recorder card
        collectViews(content) { v ->
            if (v is TextView && v !in marquees) {
                v.setTextColor(secondary)
            }
        }
    }

    private fun styleGenericActivityCard(
        context: Context,
        content: ViewGroup,
        night: Boolean,
        accentColor: Int,
        density: Float,
    ) {
        val primary = context.getColor(if (night) android.R.color.system_neutral1_50 else android.R.color.system_neutral1_900)
        val secondary = context.getColor(if (night) android.R.color.system_neutral2_200 else android.R.color.system_neutral2_700)
        val iconBadgeFill = context.getColor(if (night) android.R.color.system_accent1_800 else android.R.color.system_accent1_100)
        val iconBadgeFg = context.getColor(if (night) android.R.color.system_accent1_100 else android.R.color.system_accent1_800)

        fun walk(v: View, inherited: String) {
            val id = if (v.id ushr 24 != 0 && v.id != View.NO_ID) {
                runCatching { v.resources.getResourceEntryName(v.id) }.getOrDefault("")
            } else ""
            val role = id.ifEmpty { inherited }

            if (v is TextView) {
                when (role) {
                    "title", "title_text_a", "title_text_b", "title_line" -> {
                        v.setTextColor(primary)
                        v.typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                        v.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
                    }
                    "content_primary", "content_secondary", "content_text_a", "content_text_b", "tv_time", "tv_duration" -> {
                        v.setTextColor(secondary)
                    }
                }
            }

            // Fix white-on-white assist / app icons in Light mode (e.g., Tern's white bird icon
            // inside IconLabelView#component_label -> CustomLottieView).
            if (v is ImageView && !night && (
                    role == "component_pic" ||
                        role == "component_label" ||
                        role == "section_assist" ||
                        role == "img_primary" ||
                        role == "img_secondary"
                    )
            ) {
                if (v.visibility == View.VISIBLE && (v.drawable != null || v.width > 0)) {
                    if (isLikelyWhiteIcon(v) || role == "component_label") {
                        v.colorFilter = PorterDuffColorFilter(iconBadgeFg, PorterDuff.Mode.SRC_IN)
                        val pad = (5f * density).roundToInt()
                        v.setPadding(pad, pad, pad, pad)
                        v.background = GradientDrawable().apply {
                            shape = GradientDrawable.OVAL
                            setColor(iconBadgeFill)
                        }
                    }
                }
            }

            // Standard ProgressBar + ColorOS NotificationProgressSubView / ProgressBarSubView
            if (v is ProgressBar && !v.isIndeterminate) {
                v.progressTintList = ColorStateList.valueOf(accentColor)
            }
            val simple = v.javaClass.simpleName
            if (simple == "NotificationProgressSubView" || simple == "ProgressBarSubView") {
                applyMonetProgressTint(v)
            }

            if (v is ViewGroup) {
                for (i in 0 until v.childCount) walk(v.getChildAt(i), role)
            }
        }
        walk(content, "")
    }

    private fun applyMonetProgressTint(view: View) {
        val ctx = themeContext(view)
        val night = isNightMode(ctx)
        val accent = ctx.getColor(if (night) android.R.color.system_accent1_200 else android.R.color.system_accent1_600)
        val highlight = ctx.getColor(if (night) android.R.color.system_accent1_100 else android.R.color.system_accent1_200)
        runCatching { Reflect.callMethod(view, "setIndeterminateColor", accent) }
        runCatching { Reflect.callMethod(view, "setSegmentsFallbackColor", accent) }
        // NotificationProgressSubView caches its indeterminate RadialGradient into a Bitmap field
        // and reads f21434g / f21425F; clear any cached Bitmap field so it redraws with the Monet color.
        runCatching {
            for (f in view.javaClass.declaredFields) {
                f.isAccessible = true
                if (f.type == Bitmap::class.java) {
                    (f.get(view) as? Bitmap)?.let { f.set(view, null) }
                } else if (f.name == "f21425F" && f.type == Int::class.javaPrimitiveType) {
                    f.setInt(view, highlight)
                }
            }
        }
        view.invalidate()
    }

    /** Samples an ImageView's drawable into a 16x16 bitmap to detect white/near-white monochrome glyphs. */
    private fun isLikelyWhiteIcon(iv: ImageView): Boolean {
        val drw = iv.drawable ?: return false
        return runCatching {
            val bmp = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888)
            try {
                val c = Canvas(bmp)
                val oldBounds = drw.copyBounds()
                drw.setBounds(0, 0, 16, 16)
                drw.draw(c)
                drw.bounds = oldBounds
                var opaqueCount = 0
                var whiteCount = 0
                for (y in 0 until 16) {
                    for (x in 0 until 16) {
                        val px = bmp.getPixel(x, y)
                        val a = Color.alpha(px)
                        if (a < 40) continue
                        opaqueCount++
                        val r = Color.red(px)
                        val g = Color.green(px)
                        val b = Color.blue(px)
                        val maxC = max(r, max(g, b))
                        val minC = min(r, min(g, b))
                        if (minC >= 205 && (maxC - minC) <= 35) {
                            whiteCount++
                        }
                    }
                }
                opaqueCount > 0 && (whiteCount.toFloat() / opaqueCount.toFloat()) >= 0.72f
            } finally {
                bmp.recycle()
            }
        }.getOrDefault(false)
    }

    private fun collectViews(root: View, action: (View) -> Unit) {
        action(root)
        if (root is ViewGroup) {
            for (i in 0 until root.childCount) collectViews(root.getChildAt(i), action)
        }
    }

    private fun View.findViewWithRole(name: String): View? {
        if (javaClass.simpleName == name) return this
        if (this is ViewGroup) {
            for (i in 0 until childCount) {
                getChildAt(i).findViewWithRole(name)?.let { return it }
            }
        }
        return null
    }

    /**
     * Native AOSP Material 3 card overlay for ColorOS's `ModularCenterCommonLayout` (Flashlight).
     * Mirrors live labels from the hidden ColorOS layout and delegates the trailing button click
     * straight to the real `TrailingButtonsLayout` button.
     */
    private class AospFlashlightCardOverlay(
        context: Context,
        val modularSource: ViewGroup,
    ) : FrameLayout(context) {
        private val d = context.resources.displayMetrics.density
        private fun dp(v: Float): Int = (v * d).roundToInt()

        private val iconBadgeBg = GradientDrawable().apply { shape = GradientDrawable.OVAL }
        private val iconView: ImageView
        private val titleView: TextView
        private val subtitleView: TextView
        private val actionBg = GradientDrawable().apply { shape = GradientDrawable.OVAL }
        private val actionBtn: FrameLayout
        private val actionIcon: ImageView
        private val labels = ArrayList<TextView>(4)
        private var lastFirst: String? = null
        private var lastSecond: String? = null
        private val layout = ViewTreeObserver.OnGlobalLayoutListener { refreshLabels() }
        private val preDraw = ViewTreeObserver.OnPreDrawListener {
            if (modularSource.alpha != 0f) modularSource.alpha = 0f
            // ColorOS can change the timer or switch a pair of labels without requesting layout.
            // Read the small cached set in that case; never walk or post on every frame.
            if (isShown) syncFromSource()
            true
        }

        init {
            val row = LinearLayout(context).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(16f), dp(12f), dp(16f), dp(12f))
            }
            addView(row, LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT))

            iconView = ImageView(context).apply {
                scaleType = ImageView.ScaleType.FIT_CENTER
                val pad = dp(9f)
                setPadding(pad, pad, pad, pad)
                background = iconBadgeBg
            }
            row.addView(iconView, LinearLayout.LayoutParams(dp(40f), dp(40f)))

            val textCol = LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER_VERTICAL
            }
            titleView = TextView(context).apply {
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f)
                typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                isSingleLine = true
                ellipsize = TextUtils.TruncateAt.END
            }
            subtitleView = TextView(context).apply {
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f)
                typeface = Typeface.create("sans-serif", Typeface.NORMAL)
                isSingleLine = true
                ellipsize = TextUtils.TruncateAt.END
            }
            textCol.addView(titleView, LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT))
            textCol.addView(subtitleView, LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT).apply {
                topMargin = dp(2f)
            })
            row.addView(textCol, LinearLayout.LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f).apply {
                marginStart = dp(14f)
                marginEnd = dp(12f)
            })

            actionIcon = ImageView(context).apply {
                scaleType = ImageView.ScaleType.FIT_CENTER
            }
            actionBtn = FrameLayout(context).apply {
                isClickable = true
                isFocusable = true
                addView(actionIcon, LayoutParams(dp(20f), dp(20f), Gravity.CENTER))
                setOnClickListener { triggerOriginalTrailingButton() }
            }
            row.addView(actionBtn, LinearLayout.LayoutParams(dp(48f), dp(48f)))

            isClickable = true
            setOnClickListener { triggerOriginalTrailingButton() }
        }

        override fun onAttachedToWindow() {
            super.onAttachedToWindow()
            viewTreeObserver.addOnGlobalLayoutListener(layout)
            viewTreeObserver.addOnPreDrawListener(preDraw)
            refreshLabels()
        }

        override fun onDetachedFromWindow() {
            viewTreeObserver.removeOnGlobalLayoutListener(layout)
            viewTreeObserver.removeOnPreDrawListener(preDraw)
            labels.clear()
            super.onDetachedFromWindow()
        }

        fun applyStyle(paletteCtx: Context, night: Boolean) {
            // Card surface is already drawn on content; keep overlay transparent so frosted card shows cleanly.
            background = null
            val primary = paletteCtx.getColor(if (night) android.R.color.system_neutral1_50 else android.R.color.system_neutral1_900)
            val secondary = paletteCtx.getColor(if (night) android.R.color.system_neutral2_200 else android.R.color.system_neutral2_700)
            val badgeFill = paletteCtx.getColor(if (night) android.R.color.system_accent1_200 else android.R.color.system_accent1_600)
            val badgeFg = if (night) paletteCtx.getColor(android.R.color.system_accent1_900) else Color.WHITE
            val btnFill = paletteCtx.getColor(if (night) android.R.color.system_neutral2_700 else android.R.color.system_accent2_100)
            val btnFg = paletteCtx.getColor(if (night) android.R.color.system_neutral1_50 else android.R.color.system_accent1_800)
            val ripple = if (night) 0x33FFFFFF else 0x22000000

            iconBadgeBg.setColor(badgeFill)
            iconView.setImageDrawable(AospFlashlightGlyph(AospFlashlightGlyph.Kind.TORCH, badgeFg))
            titleView.setTextColor(primary)
            subtitleView.setTextColor(secondary)
            actionBg.setColor(btnFill)
            actionBtn.background = RippleDrawable(ColorStateList.valueOf(ripple), actionBg, null)
            actionIcon.setImageDrawable(AospFlashlightGlyph(AospFlashlightGlyph.Kind.POWER, btnFg))
            actionBtn.contentDescription = if (resources.configuration.locales[0]?.language == "zh") "切换手电筒" else "Toggle flashlight"
        }

        fun refreshLabels() {
            labels.clear()
            collectViews(modularSource) { if (it is TextView) labels.add(it) }
            syncFromSource()
        }

        private fun syncFromSource() {
            var first: CharSequence? = null
            var second: CharSequence? = null
            for (i in labels.indices) {
                val label = labels[i]
                if (label.visibility != View.VISIBLE) continue
                val text = label.text
                if (text.isNullOrBlank()) continue
                if (first == null) {
                    first = text
                } else if (!TextUtils.equals(first, text)) {
                    second = text
                    break
                }
            }
            if (TextUtils.equals(lastFirst, first) && TextUtils.equals(lastSecond, second) && titleView.text.isNotEmpty()) return
            lastFirst = first?.toString()
            lastSecond = second?.toString()
            val zh = resources.configuration.locales[0]?.language == "zh"
            val a = lastFirst?.trim() ?: if (zh) "手电筒" else "Flashlight"
            val b = lastSecond?.trim() ?: if (first != null) "" else if (zh) "已开启" else "On"
            // ColorOS may put the state first, while notification titles name the feature.
            val swap = b.isNotEmpty() && (a.equals("On", true) || a.equals("Off", true) || a.contains("开启") || a.contains("关闭"))
            titleView.text = if (swap) b else a
            subtitleView.text = if (swap) a else b
            subtitleView.visibility = if (b.isEmpty()) View.GONE else View.VISIBLE
        }

        private fun triggerOriginalTrailingButton() {
            val trailing = modularSource.findViewWithRole("TrailingButtonsLayout") ?: modularSource
            val candidates = mutableListOf<View>()
            collectViews(trailing) { v ->
                if (v.visibility == View.VISIBLE && (v.hasOnClickListeners() || v.isClickable)) {
                    candidates.add(v)
                }
            }
            // Prefer innermost clickable button (CircleImageView / LevelEView)
            val target = candidates.lastOrNull() ?: return
            target.performClick()
        }
    }

    /** Crisp Material Symbols vector glyphs for Torch and Power action button. */
    private class AospFlashlightGlyph(
        private val kind: Kind,
        color: Int,
    ) : Drawable() {
        enum class Kind { TORCH, POWER }

        private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            this.color = color
        }
        private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            this.color = color
        }
        private val path = Path()
        private val rect = RectF()

        override fun draw(canvas: Canvas) {
            val b = bounds
            val s = minOf(b.width(), b.height()).toFloat()
            if (s <= 0f) return
            val cx = b.exactCenterX()
            val cy = b.exactCenterY()
            val u = s / 24f

            when (kind) {
                Kind.TORCH -> {
                    // Clean Material flashlight glyph (matching AOSP QS Torch tile)
                    rect.set(cx - 5f * u, cy - 9.5f * u, cx + 5f * u, cy - 6.8f * u)
                    canvas.drawRoundRect(rect, 1.2f * u, 1.2f * u, fillPaint)
                    path.rewind()
                    path.moveTo(cx - 5f * u, cy - 5.6f * u)
                    path.lineTo(cx + 5f * u, cy - 5.6f * u)
                    path.lineTo(cx + 3.2f * u, cy - 2f * u)
                    path.lineTo(cx + 3.2f * u, cy + 8.5f * u)
                    path.quadTo(cx + 3.2f * u, cy + 9.5f * u, cx + 2.2f * u, cy + 9.5f * u)
                    path.lineTo(cx - 2.2f * u, cy + 9.5f * u)
                    path.quadTo(cx - 3.2f * u, cy + 9.5f * u, cx - 3.2f * u, cy + 8.5f * u)
                    path.lineTo(cx - 3.2f * u, cy - 2f * u)
                    path.close()
                    canvas.drawPath(path, fillPaint)
                }
                Kind.POWER -> {
                    strokePaint.strokeWidth = 2.2f * u
                    canvas.drawLine(cx, cy - 8f * u, cx, cy - 1f * u, strokePaint)
                    rect.set(cx - 6.8f * u, cy - 6.2f * u, cx + 6.8f * u, cy + 7.4f * u)
                    canvas.drawArc(rect, -55f, 290f, false, strokePaint)
                }
            }
        }

        override fun setAlpha(alpha: Int) {
            fillPaint.alpha = alpha
            strokePaint.alpha = alpha
        }

        override fun setColorFilter(colorFilter: ColorFilter?) {
            fillPaint.colorFilter = colorFilter
            strokePaint.colorFilter = colorFilter
        }

        @Deprecated("Deprecated in Java")
        override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
    }
}
