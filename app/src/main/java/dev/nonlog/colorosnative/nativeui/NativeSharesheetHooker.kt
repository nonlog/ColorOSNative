package dev.nonlog.colorosnative.nativeui

import android.app.Activity
import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsetsController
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
import kotlin.math.roundToInt

/**
 * Restyles ColorOS 17's `com.android.intentresolver.ChooserActivity` Sharesheet 1:1 with
 * Android 17 (`marble`) Material 3 Expressive design using exact OP12 framework & resolver IDs:
 *
 * - Exact `content_layout` (`RoundedLinearLayout`) sheet with `surfaceContainer` fill,
 *   16dp top corners (4 corners when centered), and `64dp x 4dp` `outline` M3 drag handle.
 * - Collapses ColorOS's floating `"Cancel"` toolbars (`android:id/chooser_header` and
 *   `oplus_resolve_close_icon` / `placeholder_view` inside `chooser_headline_row`) without
 *   leaving a 68dp blank gap.
 * - Styles link/text (`text_preview_layout`), file (`android:id/content_preview_file_layout`),
 *   and mixed (`image_view` + `content_preview_text`) preview cards to `16dp` `surfaceContainerHigh`,
 *   tints URL links with Monet `primary`, and upgrades `copy` to a `48dp` transparent M3 ripple
 *   target with `onSurfaceVariant` icon.
 * - Hooks `ScrollableActionRow$Adapter.onBindViewHolder`, `ChooserListAdapter.onBindView`,
 *   `OplusResolverRecyclerAdapter.onBindViewHolder`, `ResolverItemNameUtil.updateResolverItemName`,
 *   `ChooserActivity.syncNavBarMaterialWithBlur`, and `ResolverDrawerLayout.setShowAtCenter`
 *   directly (zero polling global-layout loops), and tints `COUIPageIndicator` via its real
 *   `mDotColor`/`mTraceColor`/`mDotPaint`/`mTracePaint` fields.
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

    private fun frameworkId(ctx: Context, name: String): Int =
        ctx.resources.getIdentifier(name, "id", "android")

    private fun resolverId(ctx: Context, name: String): Int =
        ctx.resources.getIdentifier(name, "id", ctx.packageName)

    private data class M3SheetPalette(
        val isDark: Boolean,
        val surfaceContainer: Int,
        val surfaceHigh: Int,
        val primary: Int,
        val onSurface: Int,
        val onSurfaceVariant: Int,
        val outline: Int,
        val outlineVariant: Int,
        val ripple: Int,
    )

    private fun resolveColor(ctx: Context, name: String, fallbackRes: Int, fallbackHex: Int): Int {
        val id = ctx.resources.getIdentifier(name, "color", "android")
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
                surfaceContainer = resolveColor(ctx, "system_surface_container_dark", android.R.color.system_neutral1_900, 0xFF131B1B.toInt()),
                surfaceHigh = resolveColor(ctx, "system_surface_container_high_dark", android.R.color.system_neutral1_800, 0xFF192121.toInt()),
                primary = resolveColor(ctx, "system_primary_dark", android.R.color.system_accent1_200, 0xFF9BD0D2.toInt()),
                onSurface = resolveColor(ctx, "system_on_surface_dark", android.R.color.system_neutral1_100, 0xFFDCE8E8.toInt()),
                onSurfaceVariant = resolveColor(ctx, "system_on_surface_variant_dark", android.R.color.system_neutral2_200, 0xFFA2ADAD.toInt()),
                outline = resolveColor(ctx, "system_outline_dark", android.R.color.system_neutral2_400, 0xFF6D7778.toInt()),
                outlineVariant = resolveColor(ctx, "system_outline_variant_dark", android.R.color.system_neutral2_600, 0xFF3F4A4A.toInt()),
                ripple = 0x29FFFFFF,
            )
        } else {
            M3SheetPalette(
                isDark = false,
                surfaceContainer = resolveColor(ctx, "system_surface_container_light", android.R.color.system_neutral1_100, 0xFFE7EFEF.toInt()),
                surfaceHigh = resolveColor(ctx, "system_surface_container_high_light", android.R.color.system_neutral1_50, 0xFFE1EAEA.toInt()),
                primary = resolveColor(ctx, "system_primary_light", android.R.color.system_accent1_600, 0xFF1A696C.toInt()),
                onSurface = resolveColor(ctx, "system_on_surface_light", android.R.color.system_neutral1_900, 0xFF2A3435.toInt()),
                onSurfaceVariant = resolveColor(ctx, "system_on_surface_variant_light", android.R.color.system_neutral2_700, 0xFF566161.toInt()),
                outline = resolveColor(ctx, "system_outline_light", android.R.color.system_neutral2_500, 0xFF727D7D.toInt()),
                outlineVariant = resolveColor(ctx, "system_outline_variant_light", android.R.color.system_neutral2_300, 0xFFA9B4B4.toInt()),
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

        // 1. Core ChooserActivity lifecycle + preview + nav bar hooks (unique hook keys per overload)
        listOf(
            "onCreate",
            "onResume",
            "onConfigurationChanged",
            "updateStickyContentPreview",
            "syncNavBarMaterialWithBlur",
        ).forEach { methodName ->
            chooserCls.declaredMethods.filter { it.name == methodName }.forEachIndexed { idx, m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("sharesheet:act:$methodName:$idx", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val act = chain.thisObject as? Activity
                    if (act != null && enabled()) {
                        if (methodName == "syncNavBarMaterialWithBlur") {
                            styleNavBar(act, resolvePalette(act))
                        } else {
                            scheduleStyle(act)
                        }
                    }
                    res
                })
                count++
            }
        }

        // 2. ResolverDrawerLayout.setShowAtCenter -> re-sync corners & opaque surface
        Reflect.findClassIfExists("com.android.intentresolver.widget.ResolverDrawerLayout", loader)?.let { drawerCls ->
            drawerCls.declaredMethods.filter { it.name == "setShowAtCenter" && it.parameterCount == 1 }.forEachIndexed { idx, m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("sharesheet:drawer:center:$idx", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val drawer = chain.thisObject as? ViewGroup
                    val centered = chain.getArg(0) as? Boolean ?: false
                    if (drawer != null && enabled()) {
                        styleDrawerAndSheet(drawer, centered)
                    }
                    res
                })
                count++
            }
        }

        // 3. ScrollableActionRow$Adapter.onBindViewHolder -> M3 surfaceContainerHigh 28dp pills
        Reflect.findClassIfExists("com.android.intentresolver.widget.ScrollableActionRow\$Adapter", loader)?.let { actAdapterCls ->
            actAdapterCls.declaredMethods.filter { it.name == "onBindViewHolder" && it.parameterCount >= 2 }.forEachIndexed { idx, m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("sharesheet:actionrow:bind:$idx", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    if (enabled()) {
                        val vh = chain.getArg(0)
                        val itemView = runCatching { vh?.javaClass?.getField("itemView")?.get(vh) as? View }.getOrNull()
                        if (itemView != null) {
                            styleActionChipView(itemView, resolvePalette(itemView.context))
                        }
                    }
                    res
                })
                count++
            }
        }

        // 4. Direct Share target binding (ChooserListAdapter.onBindView)
        Reflect.findClassIfExists("com.android.intentresolver.ChooserListAdapter", loader)?.let { listCls ->
            listCls.declaredMethods.filter { it.name == "onBindView" && it.parameterCount >= 1 }.forEachIndexed { idx, m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("sharesheet:direct:bind:$idx", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    if (enabled()) {
                        val itemView = chain.getArg(0) as? View
                        if (itemView != null) {
                            styleDirectShareItem(itemView, resolvePalette(itemView.context))
                        }
                    }
                    res
                })
                count++
            }
        }

        // 5. App grid target binding (OplusResolverRecyclerAdapter.onBindViewHolder + ResolverItemNameUtil)
        Reflect.findClassIfExists("com.android.intentresolver.widget.OplusResolverRecyclerAdapter", loader)?.let { gridCls ->
            gridCls.declaredMethods.filter { it.name == "onBindViewHolder" && it.parameterCount >= 2 }.forEachIndexed { idx, m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("sharesheet:grid:bind:$idx", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    if (enabled()) {
                        val vh = chain.getArg(0)
                        val itemView = runCatching { vh?.javaClass?.getField("itemView")?.get(vh) as? View }.getOrNull()
                        if (itemView != null) {
                            styleGridItem(itemView, resolvePalette(itemView.context))
                        }
                    }
                    res
                })
                count++
            }
        }
        Reflect.findClassIfExists("com.android.intentresolver.utils.ResolverItemNameUtil", loader)?.let { nameUtilCls ->
            nameUtilCls.declaredMethods.filter { it.name == "updateResolverItemName" }.forEachIndexed { idx, m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("sharesheet:grid:name:$idx", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    if (enabled()) {
                        for (arg in chain.args) {
                            if (arg is TextView) {
                                styleGridLabel(arg, resolvePalette(arg.context))
                            }
                        }
                    }
                    res
                })
                count++
            }
        }

        // 6. ChooserGridAdapter.onBindViewHolder -> tint COUIPageIndicator + collapse empty indicator wrapper
        Reflect.findClassIfExists("com.android.intentresolver.ChooserActivity\$ChooserGridAdapter", loader)?.let { gaCls ->
            gaCls.declaredMethods.filter { it.name == "onBindViewHolder" && it.parameterCount >= 2 }.forEachIndexed { idx, m ->
                deoptimizeSafe(m)
                ModuleRuntime.hookFast("sharesheet:pager:bind:$idx", m, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    if (enabled()) {
                        val vh = chain.getArg(0)
                        val itemView = runCatching { vh?.javaClass?.getField("itemView")?.get(vh) as? View }.getOrNull()
                        if (itemView != null) {
                            stylePageIndicatorInTree(itemView, resolvePalette(itemView.context))
                        }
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
    }

    private fun applyNativeM3Style(activity: Activity) {
        if (!enabled() || activity.isFinishing || activity.isDestroyed) return
        runCatching {
            val palette = resolvePalette(activity)
            val content = activity.window?.decorView?.findViewById<ViewGroup>(android.R.id.content) ?: return

            // 1. Exact sheet surface: content_layout inside ResolverDrawerLayout (android:id/contentPanel)
            val drawerId = frameworkId(activity, "contentPanel")
            val drawer = if (drawerId != 0) content.findViewById<ViewGroup>(drawerId) else null
            val centered = if (drawer != null) {
                runCatching {
                    drawer.javaClass.getDeclaredField("mShowAtCenter").apply { isAccessible = true }.getBoolean(drawer)
                }.getOrDefault(false)
            } else false
            if (drawer != null) {
                styleDrawerAndSheet(drawer, centered)
            }

            // 2. Collapse Cancel toolbars cleanly & inject 64x4dp M3 drag handle
            val sheetId = resolverId(activity, "content_layout")
            val sheet = if (sheetId != 0) content.findViewById<ViewGroup>(sheetId) else null
            if (sheet is LinearLayout) {
                ensureDragHandle(sheet, palette)
            }
            collapseCancelToolbars(activity, content, palette)

            // 3. Restyle Link/Text, File, and Mixed preview cards (leaving outer wrapper transparent!)
            stylePreviewCards(activity, content, palette)

            // 4. Restyle page indicator & collapse empty wrapper
            stylePageIndicatorInTree(content, palette)

            // 5. Sync edge-to-edge nav_bar_spacer & light/dark nav bar icons
            styleNavBar(activity, palette, centered)
        }.onFailure {
            HookLog.w(TAG, "Failed styling native Sharesheet", it)
        }
    }

    private fun styleDrawerAndSheet(drawer: ViewGroup, centered: Boolean) {
        val ctx = drawer.context
        val palette = resolvePalette(ctx)
        val sheetId = resolverId(ctx, "content_layout")
        val sheet = if (sheetId != 0) drawer.findViewById<ViewGroup>(sheetId) else null
        if (sheet == null) return

        // Match marble Android 17: 16dp top corners (or all 4 when centered)
        val r = dp(sheet, 16f).toFloat()
        val radii = if (centered) {
            floatArrayOf(r, r, r, r, r, r, r, r)
        } else {
            floatArrayOf(r, r, r, r, 0f, 0f, 0f, 0f)
        }
        val bg = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadii = radii
            setColor(palette.surfaceContainer)
        }
        // Sync RoundedLinearLayout's own cornerRadius so CustomOutlineProvider matches 1:1
        runCatching {
            sheet.javaClass.methods.firstOrNull { it.name == "setCornerRadius" && it.parameterCount == 1 }
                ?.invoke(sheet, r)
        }
        sheet.background = bg
        sheet.clipToOutline = true
        drawer.setBackgroundColor(Color.TRANSPARENT)
    }

    private fun ensureDragHandle(sheet: LinearLayout, palette: M3SheetPalette) {
        val existing = sheet.findViewWithTag<View>(DRAG_HANDLE_TAG)
        val container: FrameLayout = if (existing is FrameLayout) {
            existing
        } else {
            // Remove any legacy bare View drag handle if present
            if (existing != null) sheet.removeView(existing)
            val bar = View(sheet.context).apply {
                importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
            }
            val barLp = FrameLayout.LayoutParams(dp(sheet, 64f), dp(sheet, 4f), Gravity.CENTER)
            FrameLayout(sheet.context).apply {
                tag = DRAG_HANDLE_TAG
                importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO
                setPadding(0, dp(sheet, 10f), 0, dp(sheet, 4f))
                addView(bar, barLp)
                sheet.addView(this, 0, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
            }
        }
        val bar = container.getChildAt(0) ?: return
        bar.background = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = dp(sheet, 999f).toFloat()
            setColor(palette.outline)
        }
    }

    private fun collapseCancelToolbars(ctx: Context, content: ViewGroup, palette: M3SheetPalette) {
        // Path A: non-preview Cancel-only header (android:id/chooser_header)
        val headerId = frameworkId(ctx, "chooser_header")
        if (headerId != 0) {
            content.findViewById<View>(headerId)?.visibility = View.GONE
        }

        // Path B: sticky preview headline row (chooser_headline_row_container)
        val closeId = resolverId(ctx, "oplus_resolve_close_icon")
        if (closeId != 0) {
            content.findViewById<View>(closeId)?.visibility = View.GONE
        }
        val placeholderId = resolverId(ctx, "placeholder_view")
        if (placeholderId != 0) {
            content.findViewById<View>(placeholderId)?.visibility = View.GONE
        }

        val headlineLlId = resolverId(ctx, "headline_ll")
        val headlineId = resolverId(ctx, "headline")
        val metadataId = resolverId(ctx, "metadata")
        val headlineLl = if (headlineLlId != 0) content.findViewById<View>(headlineLlId) else null
        val headlineTv = if (headlineId != 0) content.findViewById<TextView>(headlineId) else null
        val metadataTv = if (metadataId != 0) content.findViewById<TextView>(metadataId) else null

        if (headlineLl != null) {
            headlineLl.translationY = 0f
            val rowParent = headlineLl.parent as? View
            if (rowParent != null) {
                rowParent.minimumHeight = 0
                rowParent.setPadding(rowParent.paddingLeft, 0, rowParent.paddingRight, dp(rowParent, 4f))
                (rowParent.layoutParams as? ViewGroup.MarginLayoutParams)?.let { mlp ->
                    if (mlp.topMargin != 0) {
                        mlp.topMargin = 0
                        rowParent.layoutParams = mlp
                    }
                }
                // Collapse the headline row completely when both headline & metadata are empty/invisible
                // so it never leaves a ~32dp dead gap between the 64x4dp drag handle and preview card.
                val hasHeadline = headlineTv != null && headlineTv.visibility == View.VISIBLE && !headlineTv.text.isNullOrBlank()
                val hasMeta = metadataTv != null && metadataTv.visibility == View.VISIBLE && !metadataTv.text.isNullOrBlank()
                if (!hasHeadline && !hasMeta) {
                    rowParent.visibility = View.GONE
                } else {
                    rowParent.visibility = View.VISIBLE
                }
            }
        }
        val headlineContainerId = resolverId(ctx, "chooser_headline_row_container")
        if (headlineContainerId != 0) {
            content.findViewById<View>(headlineContainerId)?.let { container ->
                container.minimumHeight = 0
                if (container.paddingTop != 0) {
                    container.setPadding(container.paddingLeft, 0, container.paddingRight, container.paddingBottom)
                }
                (container.layoutParams as? ViewGroup.MarginLayoutParams)?.let { mlp ->
                    if (mlp.topMargin != 0) {
                        mlp.topMargin = 0
                        container.layoutParams = mlp
                    }
                }
            }
        }
        val scrollableId = resolverId(ctx, "chooser_scrollable_container")
        if (scrollableId != 0) {
            content.findViewById<View>(scrollableId)?.let { scroller ->
                (scroller.layoutParams as? ViewGroup.MarginLayoutParams)?.let { mlp ->
                    val targetTop = dp(scroller, 6f)
                    if (mlp.topMargin != targetTop) {
                        mlp.topMargin = targetTop
                        scroller.layoutParams = mlp
                    }
                }
            }
        }
        if (headlineTv != null) {
            headlineTv.setTextColor(palette.onSurface)
            if (headlineTv.typeface !== SANS_MEDIUM) headlineTv.typeface = SANS_MEDIUM
        }
        if (metadataTv != null) {
            metadataTv.setTextColor(palette.onSurfaceVariant)
            if (metadataTv.typeface !== SANS_REGULAR) metadataTv.typeface = SANS_REGULAR
        }
    }

    private fun stylePreviewCards(ctx: Context, content: ViewGroup, palette: M3SheetPalette) {
        val cardRadius = dp(content, 16f).toFloat()
        fun applyCardBg(card: View) {
            card.background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = cardRadius
                setColor(palette.surfaceHigh)
            }
            card.clipToOutline = true
        }

        // Keep outer preview containers transparent so margins & action row stay clean
        listOf("content_preview_container", "content_preview_text_area", "content_preview_file_area").forEach { name ->
            val id = frameworkId(ctx, name)
            if (id != 0) {
                content.findViewById<View>(id)?.background = null
            }
        }

        // 1. Link / Text preview card: text_preview_layout
        val textCardId = resolverId(ctx, "text_preview_layout")
        if (textCardId != 0) {
            content.findViewById<View>(textCardId)?.let { card ->
                applyCardBg(card)
                (card.layoutParams as? ViewGroup.MarginLayoutParams)?.let { mlp ->
                    val edge16 = dp(card, 16f)
                    if (mlp.marginStart != edge16 || mlp.marginEnd != edge16) {
                        mlp.marginStart = edge16
                        mlp.marginEnd = edge16
                        card.layoutParams = mlp
                    }
                }
            }
        }

        // Link / Text title (android:id/content_preview_title) & body/URL (android:id/content_preview_text)
        val previewTitleId = frameworkId(ctx, "content_preview_title")
        if (previewTitleId != 0) {
            content.findViewById<TextView>(previewTitleId)?.let { tv ->
                tv.setTextColor(palette.onSurface)
                if (tv.typeface !== SANS_MEDIUM) tv.typeface = SANS_MEDIUM
            }
        }
        val previewTextId = frameworkId(ctx, "content_preview_text")
        if (previewTextId != 0) {
            content.findViewById<TextView>(previewTextId)?.let { tv ->
                tv.setTextColor(palette.onSurfaceVariant)
                tv.setLinkTextColor(palette.primary)
                if (tv.typeface !== SANS_REGULAR) tv.typeface = SANS_REGULAR
            }
        }

        // Copy button: 48x48dp FrameLayout (#copy) with transparent M3 circular ripple + centered 24dp onSurfaceVariant icon
        val copyId = resolverId(ctx, "copy")
        if (copyId != 0) {
            content.findViewById<View>(copyId)?.let { copyHost ->
                val touch48 = dp(copyHost, 48f)
                copyHost.minimumWidth = touch48
                copyHost.minimumHeight = touch48
                val pillBg = GradientDrawable().apply {
                    shape = GradientDrawable.RECTANGLE
                    cornerRadius = dp(copyHost, 999f).toFloat()
                    setColor(Color.TRANSPARENT)
                }
                val mask = GradientDrawable().apply {
                    shape = GradientDrawable.RECTANGLE
                    cornerRadius = dp(copyHost, 999f).toFloat()
                    setColor(Color.WHITE)
                }
                copyHost.background = RippleDrawable(ColorStateList.valueOf(palette.ripple), pillBg, mask)
                if (copyHost is ViewGroup && copyHost.childCount > 0) {
                    (copyHost.getChildAt(0) as? ImageView)?.let { iv ->
                        iv.background = null
                        iv.imageTintList = ColorStateList.valueOf(palette.onSurfaceVariant)
                    }
                }
            }
        }

        // 2. File preview card: android:id/content_preview_file_layout
        val fileCardId = frameworkId(ctx, "content_preview_file_layout")
        if (fileCardId != 0) {
            content.findViewById<View>(fileCardId)?.let { applyCardBg(it) }
        }
        val fileNameId = resolverId(ctx, "content_preview_filename")
        if (fileNameId != 0) {
            content.findViewById<TextView>(fileNameId)?.let { tv ->
                tv.setTextColor(palette.onSurface)
                if (tv.typeface !== SANS_MEDIUM) tv.typeface = SANS_MEDIUM
            }
        }
        val moreFilesId = resolverId(ctx, "content_preview_more_files")
        if (moreFilesId != 0) {
            content.findViewById<TextView>(moreFilesId)?.let { tv ->
                tv.setTextColor(palette.onSurfaceVariant)
                if (tv.typeface !== SANS_REGULAR) tv.typeface = SANS_REGULAR
            }
        }

        // 3. Mixed Files + Text preview card (unidentified LinearLayout parent of image_view & content_preview_text)
        val imgId = resolverId(ctx, "image_view")
        val resTextId = resolverId(ctx, "content_preview_text")
        val imgView = if (imgId != 0) content.findViewById<View>(imgId) else null
        val mixTextView = (if (resTextId != 0) content.findViewById<TextView>(resTextId) else null)
            ?: (if (previewTextId != 0) content.findViewById<TextView>(previewTextId) else null)
        if (imgView != null && mixTextView != null && imgView.parent === mixTextView.parent) {
            (imgView.parent as? View)?.let { applyCardBg(it) }
            mixTextView.setTextColor(palette.onSurfaceVariant)
            mixTextView.setLinkTextColor(palette.primary)
        }

        // 4. Collapse empty action row wrapper so it leaves zero 24dp dead vertical gap
        val actionRowLayoutId = resolverId(ctx, "chooser_action_row_layout")
        val actionRowId = frameworkId(ctx, "chooser_action_row").takeIf { it != 0 }
            ?: resolverId(ctx, "chooser_action_row")
        val actionRowLayout = if (actionRowLayoutId != 0) content.findViewById<View>(actionRowLayoutId) else null
        val actionRow = if (actionRowId != 0) content.findViewById<ViewGroup>(actionRowId) else null
        if (actionRowLayout != null && actionRow != null) {
            actionRowLayout.visibility = if (actionRow.childCount == 0) View.GONE else View.VISIBLE
        }
    }

    private fun styleActionChipView(view: View, palette: M3SheetPalette) {
        val tv = view as? TextView ?: return
        tv.setTextColor(palette.onSurface)
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f)
        if (tv.typeface !== SANS_MEDIUM) tv.typeface = SANS_MEDIUM
        tv.compoundDrawableTintList = ColorStateList.valueOf(palette.onSurface)
        tv.compoundDrawablePadding = dp(tv, 6f)
        val pillBg = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = dp(tv, 28f).toFloat()
            setColor(palette.surfaceHigh)
        }
        val mask = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = dp(tv, 28f).toFloat()
            setColor(Color.WHITE)
        }
        tv.background = RippleDrawable(ColorStateList.valueOf(palette.ripple), pillBg, mask)
    }

    private fun styleDirectShareItem(itemView: View, palette: M3SheetPalette) {
        itemView.findViewById<TextView>(android.R.id.text1)?.let { tv ->
            tv.setTextColor(palette.onSurface)
            tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f)
            if (tv.typeface !== SANS_REGULAR) tv.typeface = SANS_REGULAR
        }
        itemView.findViewById<TextView>(android.R.id.text2)?.let { tv ->
            tv.setTextColor(palette.onSurfaceVariant)
            tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f)
            if (tv.typeface !== SANS_REGULAR) tv.typeface = SANS_REGULAR
        }
    }

    private fun styleGridItem(itemView: View, palette: M3SheetPalette) {
        val ctx = itemView.context
        val appNameId = resolverId(ctx, "resolver_item_app_name")
        val subNameId = resolverId(ctx, "resolver_item_name")
        if (appNameId != 0) {
            itemView.findViewById<TextView>(appNameId)?.let { styleGridLabel(it, palette, isSecondary = false) }
        }
        if (subNameId != 0) {
            itemView.findViewById<TextView>(subNameId)?.let { styleGridLabel(it, palette, isSecondary = true) }
        }
    }

    private fun styleGridLabel(tv: TextView, palette: M3SheetPalette, isSecondary: Boolean = false) {
        val ctx = tv.context
        val secondary = isSecondary || (tv.id != View.NO_ID && tv.id == resolverId(ctx, "resolver_item_name"))
        tv.setTextColor(if (secondary) palette.onSurfaceVariant else palette.onSurface)
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f)
        if (tv.typeface !== SANS_REGULAR) tv.typeface = SANS_REGULAR
    }

    private fun stylePageIndicatorInTree(root: View, palette: M3SheetPalette) {
        val indId = resolverId(root.context, "oplus_resolver_app_page_indicator")
        val ind = if (indId != 0) root.findViewById<View>(indId) else null
        if (ind != null) {
            runCatching {
                val cls = ind.javaClass
                cls.getDeclaredField("mDotColor").apply { isAccessible = true }.setInt(ind, palette.outlineVariant)
                cls.getDeclaredField("mTraceColor").apply { isAccessible = true }.setInt(ind, palette.primary)
                (cls.getDeclaredField("mDotPaint").apply { isAccessible = true }.get(ind) as? Paint)?.color = palette.outlineVariant
                (cls.getDeclaredField("mTracePaint").apply { isAccessible = true }.get(ind) as? Paint)?.color = palette.primary
                ind.invalidate()
            }
            // Collapse indicator's outer 22dp wrapper when indicator is hidden (< 2 pages)
            (ind.parent as? View)?.let { wrapper ->
                if (wrapper.id == View.NO_ID) {
                    wrapper.visibility = if (ind.visibility == View.VISIBLE) View.VISIBLE else View.GONE
                }
            }
        }
    }

    private fun styleNavBar(activity: Activity, palette: M3SheetPalette, centered: Boolean = false) {
        val window = activity.window ?: return
        val spacerId = resolverId(activity, "nav_bar_spacer")
        if (spacerId != 0) {
            window.decorView.findViewById<View>(spacerId)?.setBackgroundColor(
                if (centered) Color.TRANSPARENT else palette.surfaceContainer
            )
        }
        runCatching {
            val ctrl = window.insetsController ?: return@runCatching
            val mask = WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
            ctrl.setSystemBarsAppearance(if (palette.isDark) 0 else mask, mask)
        }
    }
}
