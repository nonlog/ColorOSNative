package dev.nonlog.colorosnative.nativeui

import android.app.Activity
import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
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
import kotlin.math.roundToInt

/**
 * Restyles ColorOS 17's `com.android.intentresolver.ChooserActivity` Sharesheet into
 * native Android 17 Material 3 Expressive style:
 * - Dynamic Monet `surfaceContainerLow` sheet with `28dp` top corners + `32dp x 4dp` M3 drag handle.
 * - Hides ColorOS's floating `"Cancel"` pill (`oplus_resolve_close_icon`) and spacer.
 * - Restyles link/text content preview card to M3 `16dp` rounded `surfaceContainerHigh` with
 *   clean `onSurface` / `onSurfaceVariant` Monet typography and circular ripple copy action.
 * - Matches navigation bar color to sheet surface in both Light & Dark Mode.
 */
internal object NativeSharesheetHooker {
    private const val TAG = "ColorOSNative-Sharesheet"
    private const val DRAG_HANDLE_TAG = "colorosnative_m3_drag_handle"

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

    fun hook(loader: ClassLoader) {
        val chooserCls = Reflect.findClassIfExists("com.android.intentresolver.ChooserActivity", loader)
        if (chooserCls == null) {
            HookLog.i(TAG, "ChooserActivity not found in intentresolver")
            return
        }
        var count = 0

        listOf("onCreate", "onResume", "onConfigurationChanged", "updateStickyContentPreview").forEach { methodName ->
            chooserCls.declaredMethods.filter { it.name == methodName }.forEach { m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("sharesheet:$methodName", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val act = chain.thisObject as? Activity
                    if (act != null && enabled()) {
                        scheduleStyle(act)
                    }
                    res
                })
                count++
            }
        }

        HookLog.i(TAG, "Installed native Material 3 Sharesheet hooker ($count hooks)")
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

            // 1. Find sheet container (ResolverDrawerLayout or top-level sheet child)
            val sheetRoot = findSheetContainer(content) ?: content
            val topRadiusPx = dp(sheetRoot, 28f).toFloat()
            val sheetBg = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadii = floatArrayOf(topRadiusPx, topRadiusPx, topRadiusPx, topRadiusPx, 0f, 0f, 0f, 0f)
                setColor(palette.surfaceLow)
            }
            styleSheetSurface(sheetRoot, sheetBg, palette)

            // 2. Hide ColorOS floating "Cancel" pill & placeholder spacer
            val pkg = activity.packageName
            val res = activity.resources
            val closeId = res.getIdentifier("oplus_resolve_close_icon", "id", pkg)
            if (closeId != 0) {
                content.findViewById<View>(closeId)?.visibility = View.GONE
            }
            val placeholderId = res.getIdentifier("placeholder_view", "id", pkg)
            if (placeholderId != 0) {
                content.findViewById<View>(placeholderId)?.visibility = View.GONE
            }

            // 3. Inject centered M3 drag handle pill (32dp x 4dp) at top of header container
            val headerHost = findHeaderContainer(content, res, pkg)
            if (headerHost is LinearLayout) {
                ensureDragHandle(headerHost, palette)
            }

            // 4. Restyle link/text preview card & copy button + title/app labels
            restyleTree(content, palette, res, pkg)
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
            val clsName = v.javaClass.name
            if (clsName.contains("ResolverDrawerLayout", ignoreCase = true) && v is ViewGroup) {
                drawer = v
                break
            }
            if (v is ViewGroup) {
                for (i in 0 until v.childCount) queue.add(v.getChildAt(i))
            }
        }
        if (drawer != null) {
            // Find the main visible card/panel child inside ResolverDrawerLayout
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
        // Apply rounded M3 surface to sheetRoot and clear stale white COUI background on its immediate parent if needed
        sheetRoot.background = bg
        sheetRoot.clipToOutline = true
        (sheetRoot.parent as? View)?.let { p ->
            if (p.javaClass.name.contains("ResolverDrawerLayout", ignoreCase = true)) {
                p.setBackgroundColor(Color.TRANSPARENT)
            }
        }
        // Also recolor any inner bottom navigation spacer to surfaceLow
        for (i in 0 until sheetRoot.childCount) {
            val ch = sheetRoot.getChildAt(i) ?: continue
            val name = runCatching { sheetRoot.resources.getResourceEntryName(ch.id) }.getOrNull().orEmpty()
            if (name.contains("nav_bar", ignoreCase = true) || name.contains("spacer", ignoreCase = true)) {
                ch.setBackgroundColor(palette.surfaceLow)
            }
        }
    }

    private fun findHeaderContainer(root: ViewGroup, res: android.content.res.Resources, pkg: String): ViewGroup? {
        val candidates = listOf("chooser_header_row_container", "chooser_headline_row_container", "content_preview_container")
        for (name in candidates) {
            val id = res.getIdentifier(name, "id", pkg)
            if (id != 0) {
                val v = root.findViewById<View>(id)
                if (v is LinearLayout) return v
                if (v?.parent is LinearLayout) return v.parent as LinearLayout
            }
        }
        val dt = root.findViewById<View>(android.R.id.content)
        return dt as? ViewGroup
    }

    private fun ensureDragHandle(host: LinearLayout, palette: M3SheetPalette) {
        val existing = host.findViewWithTag<View>(DRAG_HANDLE_TAG)
        val handle = existing ?: View(host.context).apply {
            tag = DRAG_HANDLE_TAG
            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
            val lp = LinearLayout.LayoutParams(dp(host, 32f), dp(host, 4f)).apply {
                gravity = Gravity.CENTER_HORIZONTAL
                topMargin = dp(host, 10f)
                bottomMargin = dp(host, 6f)
            }
            host.addView(this, 0, lp)
        }
        handle.background = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = dp(host, 999f).toFloat()
            setColor(palette.outlineVariant)
        }
    }

    private fun restyleTree(root: ViewGroup, palette: M3SheetPalette, res: android.content.res.Resources, pkg: String) {
        val queue = ArrayDeque<View>()
        queue.add(root)
        while (queue.isNotEmpty()) {
            val v = queue.removeFirst()
            if (v.tag == DRAG_HANDLE_TAG) continue
            val entryName = if (v.id != View.NO_ID) {
                runCatching { res.getResourceEntryName(v.id) }.getOrNull().orEmpty()
            } else ""

            when {
                entryName == "oplus_resolve_close_icon" || entryName == "placeholder_view" -> {
                    v.visibility = View.GONE
                }
                entryName.contains("content_preview_text_area", ignoreCase = true) ||
                    entryName.contains("content_preview_file_area", ignoreCase = true) ||
                    entryName.contains("content_preview_container", ignoreCase = true) -> {
                    if (v is ViewGroup && entryName != "content_preview_container") {
                        v.background = GradientDrawable().apply {
                            shape = GradientDrawable.RECTANGLE
                            cornerRadius = dp(v, 16f).toFloat()
                            setColor(palette.surfaceHigh)
                        }
                        v.clipToOutline = true
                    }
                }
                entryName.contains("copy_button", ignoreCase = true) ||
                    entryName.contains("content_preview_copy", ignoreCase = true) -> {
                    if (v is ImageView) {
                        v.imageTintList = ColorStateList.valueOf(palette.onSurfaceVariant)
                    } else if (v is TextView) {
                        v.setTextColor(palette.onSecondaryContainer)
                    }
                    val pill = GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        cornerRadius = dp(v, 999f).toFloat()
                        setColor(Color.TRANSPARENT)
                    }
                    val mask = GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        cornerRadius = dp(v, 999f).toFloat()
                        setColor(Color.WHITE)
                    }
                    v.background = RippleDrawable(ColorStateList.valueOf(palette.ripple), pill, mask)
                }
                entryName == "title" || entryName.contains("headline", ignoreCase = true) -> {
                    if (v is TextView) {
                        v.setTextColor(palette.onSurface)
                        v.typeface = SANS_MEDIUM
                    }
                }
                entryName.contains("content_preview_text", ignoreCase = true) ||
                    entryName.contains("content_preview_title", ignoreCase = true) -> {
                    if (v is TextView) {
                        v.setTextColor(palette.onSurface)
                        v.setLinkTextColor(palette.primary)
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
}
