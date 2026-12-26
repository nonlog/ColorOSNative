package dev.nonlog.colorosnative.nativeui

import android.app.Activity
import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.os.SystemClock
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.ViewTreeObserver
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
import java.lang.reflect.Modifier
import java.util.Collections
import java.util.WeakHashMap
import kotlin.math.roundToInt

/**
 * Restyles ColorOS 17's `com.android.intentresolver.ChooserActivity` Sharesheet into
 * native Android 17 Material 3 Expressive style using exact OP12 IntentResolver view IDs:
 * - Dynamic Monet `surfaceContainerLow` sheet (`28dp` top radius) + centered `32dp x 4dp` M3 drag handle.
 * - Hides ColorOS's floating `"Cancel"` pill (`oplus_resolve_close_icon`) & `placeholder_view`,
 *   centering `headline_ll` (`headline` / `metadata`) cleanly.
 * - Restyles `text_preview_layout` (link/text preview) and `day_picker_view_pager` (file preview)
 *   into M3 `16dp` rounded `surfaceContainerHigh` cards, tints URL links with Monet `primary`,
 *   and upgrades `copy` into a `40dp` circular `secondaryContainer` M3 tonal button with ripple.
 * - Restyles `ScrollableActionRow` chips, `resolver_item_app_name`/`resolver_item_name` labels,
 *   and `oplus_resolver_app_page_indicator` dots with live Light/Dark Monet colors.
 */
internal object NativeSharesheetHooker {
    private const val TAG = "ColorOSNative-Sharesheet"
    private const val DRAG_HANDLE_TAG = "colorosnative_m3_drag_handle"
    private val attachedActivities = Collections.synchronizedMap(WeakHashMap<Activity, Long>())

    private fun enabled(): Boolean = ModuleRuntime.getBool(PrefKeys.NATIVE_SHARESHEET, true)

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    private fun dp(view: View, value: Float): Int =
        (value * view.resources.displayMetrics.density).roundToInt()

    private data class M3SheetPalette(
        val isDark: Boolean,
        val surfaceLow: Int,
        val surfaceHigh: Int,
        val secondaryContainer: Int,
        val onSecondaryContainer: Int,
        val primary: Int,
        val onSurface: Int,
        val onSurfaceVariant: Int,
        val outlineVariant: Int,
        val ripple: Int,
    )

    private fun resolveColor(ctx: Context, name: String, fallbackRes: Int, fallbackHex: Int): Int {
        val res = ctx.resources
        val id = res.getIdentifier(name, "color", "android")
        if (id != 0) {
            runCatching { return ctx.getColor(id) }
        }
        if (fallbackRes != 0) {
            runCatching { return ctx.getColor(fallbackRes) }
        }
        return fallbackHex
    }

    private fun resolvePalette(ctx: Context): M3SheetPalette {
        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        return if (isDark) {
            M3SheetPalette(
                isDark = true,
                surfaceLow = resolveColor(ctx, "system_surface_container_low_dark", android.R.color.system_neutral1_900, 0xFF191C1D.toInt()),
                surfaceHigh = resolveColor(ctx, "system_surface_container_high_dark", android.R.color.system_neutral1_800, 0xFF252B2C.toInt()),
                secondaryContainer = resolveColor(ctx, "system_secondary_container_dark", android.R.color.system_accent2_700, 0xFF334B4F.toInt()),
                onSecondaryContainer = resolveColor(ctx, "system_on_secondary_container_dark", android.R.color.system_accent2_100, 0xFFCDE7EC.toInt()),
                primary = resolveColor(ctx, "system_primary_dark", android.R.color.system_accent1_200, 0xFF82D3E0.toInt()),
                onSurface = resolveColor(ctx, "system_on_surface_dark", android.R.color.system_neutral1_100, 0xFFE1E3E3.toInt()),
                onSurfaceVariant = resolveColor(ctx, "system_on_surface_variant_dark", android.R.color.system_neutral2_200, 0xFFBFC8CA.toInt()),
                outlineVariant = resolveColor(ctx, "system_outline_variant_dark", android.R.color.system_neutral2_600, 0xFF3F484A.toInt()),
                ripple = 0x29FFFFFF,
            )
        } else {
            M3SheetPalette(
                isDark = false,
                surfaceLow = resolveColor(ctx, "system_surface_container_low_light", android.R.color.system_neutral1_50, 0xFFF2F7F8.toInt()),
                surfaceHigh = resolveColor(ctx, "system_surface_container_high_light", android.R.color.system_neutral1_100, 0xFFE6ECEE.toInt()),
                secondaryContainer = resolveColor(ctx, "system_secondary_container_light", android.R.color.system_accent2_100, 0xFFCDE7EC.toInt()),
                onSecondaryContainer = resolveColor(ctx, "system_on_secondary_container_light", android.R.color.system_accent2_800, 0xFF1C3438.toInt()),
                primary = resolveColor(ctx, "system_primary_light", android.R.color.system_accent1_600, 0xFF006874.toInt()),
                onSurface = resolveColor(ctx, "system_on_surface_light", android.R.color.system_neutral1_900, 0xFF191C1D.toInt()),
                onSurfaceVariant = resolveColor(ctx, "system_on_surface_variant_light", android.R.color.system_neutral2_700, 0xFF3F484A.toInt()),
                outlineVariant = resolveColor(ctx, "system_outline_variant_light", android.R.color.system_neutral2_300, 0xFFBFC8CA.toInt()),
                ripple = 0x1F000000,
            )
        }
    }

    private val SANS_MEDIUM: Typeface by lazy { Typeface.create("sans-serif-medium", Typeface.NORMAL) }
    private val SANS_REGULAR: Typeface by lazy { Typeface.create("sans-serif", Typeface.NORMAL) }

    fun hook(loader: ClassLoader) {
        val chooserCls = Reflect.findClassIfExists("com.android.intentresolver.ChooserActivity", loader)
        if (chooserCls == null) {
            HookLog.i(TAG, "ChooserActivity not found in intentresolver")
            return
        }
        var count = 0

        listOf("onCreate", "onResume", "onConfigurationChanged", "updateStickyContentPreview", "notifyGridAdapter").forEach { methodName ->
            chooserCls.declaredMethods.filter { it.name == methodName }.forEach { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("sharesheet:$methodName", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val act = chain.thisObject as? Activity
                    if (act != null && enabled()) {
                        ensureLayoutWatcher(act)
                        scheduleStyle(act)
                    }
                    res
                })
                count++
            }
        }

        HookLog.i(TAG, "Installed native Material 3 Sharesheet hooker ($count hooks)")
    }

    private fun ensureLayoutWatcher(activity: Activity) {
        if (attachedActivities.containsKey(activity)) return
        val decor = activity.window?.decorView ?: return
        attachedActivities[activity] = 0L
        decor.viewTreeObserver.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                if (activity.isFinishing || activity.isDestroyed) {
                    runCatching { decor.viewTreeObserver.removeOnGlobalLayoutListener(this) }
                    attachedActivities.remove(activity)
                    return
                }
                if (!enabled()) return
                val now = SystemClock.uptimeMillis()
                val last = attachedActivities[activity] ?: 0L
                if (now - last < 80L) return
                attachedActivities[activity] = now
                applyNativeM3Style(activity)
            }
        })
    }

    private fun scheduleStyle(activity: Activity) {
        val decor = activity.window?.decorView ?: return
        decor.post { applyNativeM3Style(activity) }
        decor.postDelayed({
            if (!activity.isFinishing && !activity.isDestroyed) {
                applyNativeM3Style(activity)
            }
        }, 120L)
    }

    private fun applyNativeM3Style(activity: Activity) {
        if (!enabled() || activity.isFinishing || activity.isDestroyed) return
        runCatching {
            val palette = resolvePalette(activity)
            val window = activity.window ?: return
            @Suppress("DEPRECATION")
            window.navigationBarColor = palette.surfaceLow
            val content = window.decorView.findViewById<ViewGroup>(android.R.id.content) ?: return

            // 1. Style ResolverDrawerLayout's visible bottom-sheet surface with M3 28dp top corners
            val sheetRoot = findSheetContainer(content) ?: content
            val topRadiusPx = dp(sheetRoot, 28f).toFloat()
            val sheetBg = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadii = floatArrayOf(topRadiusPx, topRadiusPx, topRadiusPx, topRadiusPx, 0f, 0f, 0f, 0f)
                setColor(palette.surfaceLow)
            }
            styleSheetSurface(sheetRoot, sheetBg, palette)

            val res = activity.resources
            val pkg = activity.packageName

            // 2. Inject centered M3 drag handle pill (32dp x 4dp) at top of header host
            val headerHost = findHeaderContainer(content, res, pkg)
            if (headerHost is LinearLayout) {
                ensureDragHandle(headerHost, palette)
            }

            // 3. Walk view tree using exact OP12 IntentResolver IDs
            restyleTree(content, palette, res)
        }.onFailure {
            HookLog.w(TAG, "Failed styling native Sharesheet", it)
        }
    }

    private fun findSheetContainer(root: ViewGroup): ViewGroup? {
        val queue = ArrayDeque<View>()
        queue.add(root)
        var drawer: ViewGroup? = null
        while (queue.isNotEmpty()) {
            val v = queue.removeFirst()
            if (v.javaClass.name.contains("ResolverDrawerLayout", ignoreCase = true) && v is ViewGroup) {
                drawer = v
                break
            }
            if (v is ViewGroup) {
                for (i in 0 until v.childCount) queue.add(v.getChildAt(i))
            }
        }
        if (drawer != null) {
            for (i in 0 until drawer.childCount) {
                val ch = drawer.getChildAt(i)
                if (ch is ViewGroup && ch.visibility == View.VISIBLE && ch.childCount > 0) {
                    return ch
                }
            }
            return drawer
        }
        return null
    }

    private fun styleSheetSurface(sheetRoot: ViewGroup, bg: GradientDrawable, palette: M3SheetPalette) {
        sheetRoot.background = bg
        sheetRoot.clipToOutline = true
        (sheetRoot.parent as? View)?.let { p ->
            if (p.javaClass.name.contains("ResolverDrawerLayout", ignoreCase = true)) {
                p.setBackgroundColor(Color.TRANSPARENT)
            }
        }
        for (i in 0 until sheetRoot.childCount) {
            val ch = sheetRoot.getChildAt(i) ?: continue
            val name = if (ch.id != View.NO_ID) runCatching { sheetRoot.resources.getResourceEntryName(ch.id) }.getOrNull().orEmpty() else ""
            if (name.contains("nav_bar", ignoreCase = true) || name.contains("spacer", ignoreCase = true)) {
                ch.setBackgroundColor(palette.surfaceLow)
            }
        }
    }

    private fun findHeaderContainer(root: ViewGroup, res: android.content.res.Resources, pkg: String): ViewGroup? {
        val candidates = listOf("chooser_headline_row_container", "chooser_header_row_container")
        for (name in candidates) {
            val id = res.getIdentifier(name, "id", pkg)
            if (id != 0) {
                val v = root.findViewById<View>(id)
                if (v is LinearLayout) return v
                if (v?.parent is LinearLayout) return v.parent as LinearLayout
            }
        }
        // Fallback: android:id/datetime is the sticky content preview container in OP12 ChooserActivity
        val dtId = res.getIdentifier("datetime", "id", "android")
        val sticky = if (dtId != 0) root.findViewById<View>(dtId) else null
        if (sticky is LinearLayout) return sticky
        if (sticky?.parent is LinearLayout) return sticky.parent as LinearLayout
        return null
    }

    private fun ensureDragHandle(host: LinearLayout, palette: M3SheetPalette) {
        val existing = host.findViewWithTag<View>(DRAG_HANDLE_TAG)
        val handle = existing ?: View(host.context).apply {
            tag = DRAG_HANDLE_TAG
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
            val lp = LinearLayout.LayoutParams(dp(host, 32f), dp(host, 4f)).apply {
                gravity = Gravity.CENTER_HORIZONTAL
                topMargin = dp(host, 10f)
                bottomMargin = dp(host, 4f)
            }
            host.addView(this, 0, lp)
        }
        handle.background = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = dp(host, 999f).toFloat()
            setColor(palette.outlineVariant)
        }
    }

    private fun restyleTree(root: ViewGroup, palette: M3SheetPalette, res: android.content.res.Resources) {
        val queue = ArrayDeque<View>()
        queue.add(root)
        while (queue.isNotEmpty()) {
            val v = queue.removeFirst()
            if (v.tag == DRAG_HANDLE_TAG) continue
            val vid = v.id
            val entryName = if (vid != View.NO_ID) {
                runCatching { res.getResourceEntryName(vid) }.getOrNull().orEmpty()
            } else ""

            when {
                // Hide ColorOS floating "Cancel" pill & right-side balancing placeholder
                entryName == "oplus_resolve_close_icon" || entryName == "placeholder_view" -> {
                    if (v.visibility != View.GONE) v.visibility = View.GONE
                }
                // Center headline cleanly without ColorOS toolbar translation offset
                entryName == "headline_ll" -> {
                    if (v.translationY != 0f) v.translationY = 0f
                }
                entryName == "headline" || entryName == "title" -> {
                    if (v is TextView) {
                        v.setTextColor(palette.onSurface)
                        if (v.typeface !== SANS_MEDIUM) v.typeface = SANS_MEDIUM
                    }
                }
                entryName == "metadata" -> {
                    if (v is TextView) {
                        v.setTextColor(palette.onSurfaceVariant)
                        if (v.typeface !== SANS_REGULAR) v.typeface = SANS_REGULAR
                    }
                }
                // Link/text preview card (chooser_grid_preview_text.xml -> text_preview_layout)
                // File preview card (chooser_grid_preview_file.xml -> android.R.id.day_picker_view_pager)
                entryName == "text_preview_layout" ||
                    entryName == "day_picker_view_pager" ||
                    entryName.contains("content_preview_text_area", ignoreCase = true) ||
                    entryName.contains("content_preview_file_area", ignoreCase = true) -> {
                    v.background = GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        cornerRadius = dp(v, 16f).toFloat()
                        setColor(palette.surfaceHigh)
                    }
                    v.clipToOutline = true
                }
                // Preview title (android.R.id.development in chooser_grid_preview_text.xml) & filename
                entryName == "development" || entryName == "content_preview_filename" -> {
                    if (v is TextView) {
                        v.setTextColor(palette.onSurface)
                        if (v.typeface !== SANS_MEDIUM) v.typeface = SANS_MEDIUM
                    }
                }
                // Preview URL / body (android.R.id.deleteButton in chooser_grid_preview_text.xml) & more files
                entryName == "deleteButton" || entryName == "content_preview_more_files" -> {
                    if (v is TextView) {
                        v.setTextColor(palette.onSurfaceVariant)
                        v.setLinkTextColor(palette.primary)
                        if (v.typeface !== SANS_REGULAR) v.typeface = SANS_REGULAR
                    }
                }
                // Copy button container (chooser_grid_preview_text.xml -> @+id/copy FrameLayout -> ImageView)
                entryName == "copy" || entryName.contains("copy_button", ignoreCase = true) -> {
                    val iconTarget: ImageView? = when {
                        v is ImageView -> v
                        v is ViewGroup && v.childCount > 0 -> v.getChildAt(0) as? ImageView
                        else -> null
                    }
                    if (iconTarget != null) {
                        iconTarget.imageTintList = ColorStateList.valueOf(palette.onSecondaryContainer)
                        val sizePx = dp(iconTarget, 40f)
                        val padPx = dp(iconTarget, 9f)
                        iconTarget.setPadding(padPx, padPx, padPx, padPx)
                        iconTarget.minimumWidth = sizePx
                        iconTarget.minimumHeight = sizePx
                        val pillBg = GradientDrawable().apply {
                            shape = GradientDrawable.RECTANGLE
                            cornerRadius = dp(iconTarget, 999f).toFloat()
                            setColor(palette.secondaryContainer)
                        }
                        val mask = GradientDrawable().apply {
                            shape = GradientDrawable.RECTANGLE
                            cornerRadius = dp(iconTarget, 999f).toFloat()
                            setColor(Color.WHITE)
                        }
                        iconTarget.background = RippleDrawable(ColorStateList.valueOf(palette.ripple), pillBg, mask)
                    }
                }
                // App grid item labels (oplus_resolver_grid_item.xml)
                entryName == "resolver_item_app_name" || entryName == "resolver_item_name" -> {
                    if (v is TextView) {
                        v.setTextColor(palette.onSurface)
                        if (v.typeface !== SANS_REGULAR) v.typeface = SANS_REGULAR
                    }
                }
                // Action row chips (ScrollableActionRow children)
                v.javaClass.name.contains("ScrollableActionRow", ignoreCase = true) && v is ViewGroup -> {
                    styleActionRowChildren(v, palette)
                }
                // Pagination dots (COUIPageIndicator)
                entryName == "oplus_resolver_app_page_indicator" ||
                    v.javaClass.name.contains("COUIPageIndicator", ignoreCase = true) -> {
                    runCatching {
                        v.javaClass.methods.firstOrNull { it.name == "setDotColor" && it.parameterCount == 1 }
                            ?.invoke(v, palette.outlineVariant)
                        v.javaClass.methods.firstOrNull { it.name == "setTraceDotColor" && it.parameterCount == 1 }
                            ?.invoke(v, palette.primary)
                    }
                }
            }

            if (v is ViewGroup) {
                for (i in 0 until v.childCount) {
                    queue.add(v.getChildAt(i))
                }
            }
        }
    }

    private fun styleActionRowChildren(row: ViewGroup, palette: M3SheetPalette) {
        val queue = ArrayDeque<View>()
        for (i in 0 until row.childCount) queue.add(row.getChildAt(i))
        while (queue.isNotEmpty()) {
            val ch = queue.removeFirst()
            if (ch is TextView) {
                ch.setTextColor(palette.onSecondaryContainer)
                if (ch.typeface !== SANS_MEDIUM) ch.typeface = SANS_MEDIUM
                ch.compoundDrawableTintList = ColorStateList.valueOf(palette.onSecondaryContainer)
                val pillBg = GradientDrawable().apply {
                    shape = GradientDrawable.RECTANGLE
                    cornerRadius = dp(ch, 999f).toFloat()
                    setColor(palette.secondaryContainer)
                }
                val mask = GradientDrawable().apply {
                    shape = GradientDrawable.RECTANGLE
                    cornerRadius = dp(ch, 999f).toFloat()
                    setColor(Color.WHITE)
                }
                ch.background = RippleDrawable(ColorStateList.valueOf(palette.ripple), pillBg, mask)
            } else if (ch is ViewGroup) {
                for (i in 0 until ch.childCount) queue.add(ch.getChildAt(i))
            }
        }
    }
}
