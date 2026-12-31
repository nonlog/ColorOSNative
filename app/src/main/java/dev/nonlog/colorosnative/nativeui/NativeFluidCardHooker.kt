package dev.nonlog.colorosnative.nativeui

import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import android.view.ViewOutlineProvider
import android.widget.ProgressBar
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.MethodHook
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import java.lang.ref.WeakReference
import java.util.WeakHashMap

/** The same live template moves between CustomRowEntry and the plugin's floating CardView. */
internal object NativeFluidCardHooker {
    private const val TAG = "ColorOSNative-FluidCard"
    private const val PLUGIN_CARD = "com.oplus.systemui.plugins.seedling.card.ui.view.CardView"
    private val installed = mutableSetOf<Class<*>>()
    private val contentByHost = WeakHashMap<View, WeakReference<View>>()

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
            observeContent(row) { host -> entry.invoke(host)?.let { custom.invoke(it) as? View } }
        }.onFailure { HookLog.w(TAG, "Notification binding unavailable", it) }
    }

    @Synchronized
    private fun installPlugin(loader: ClassLoader) {
        val type = Reflect.findClass(PLUGIN_CARD, loader)
        if (type in installed) return
        val getContent = type.getMethod("getContentView")
        observeContent(type) { host -> getContent.invoke(host) as? View }
        installed.add(type)
        HookLog.i(TAG, "Connected floating live cards")
    }

    // Both hosts bind the entry before the dynamic template is attached. Resolve it
    // after layout, then stop touching that subtree until it is replaced.
    private fun observeContent(type: Class<*>, contentView: (View) -> View?) {
        val layout = type.getDeclaredMethod("onLayout", java.lang.Boolean.TYPE,
            Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE)
        ModuleRuntime.hookMethod(layout, object : MethodHook() {
            override fun after(param: Param) {
                val host = param.thisObject as? ViewGroup ?: return
                runCatching {
                    val content = contentView(host) ?: return
                    if (contentByHost[host]?.get() === content) return
                    if (apply(host, content)) contentByHost[host] = WeakReference(content)
                }.onFailure { HookLog.w(TAG, "Live card skipped", it) }
            }
        })
    }

    private fun apply(host: View, content: View): Boolean {
        if (!AospPanelsBridge.isNotificationCardsEnabled() || content === host || content !is ViewGroup) return false
        if (content.childCount == 0) return false
        val media = content.findViewWithRole("MediaPlayerCardPageRootView") != null
        val controls = content.findViewWithRole("MultiButtonsType1Layout")
        val split = controls != null && content.findViewWithRole("MirrorSplitLayout") != null
        val modular = split || content.findViewWithRole("ModularCenterCommonLayout") != null
        val page = content.findViewWithRole("PageBackgroundView")
        if (!media && !modular && page == null) return false
        val res = host.resources
        val night = (res.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
        // Media artwork and modular Lottie glyphs have baked-in white highlights.
        val dark = media || modular || night
        val context = host.context
        val primary = context.getColor(if (dark) android.R.color.system_neutral1_50 else android.R.color.system_neutral1_900)
        val secondary = context.getColor(if (dark) android.R.color.system_neutral2_200 else android.R.color.system_neutral2_700)
        val accent = context.getColor(if (dark) android.R.color.system_accent1_200 else android.R.color.system_accent1_700)
        val surface = context.getColor(if (dark) android.R.color.system_neutral1_900 else android.R.color.system_neutral1_50)
        val unit = res.displayMetrics.density
        val radius = (if (media) 28f else 24f) * unit
        val bg = if (media) NativeFluidMedia.background(context, radius) else GradientDrawable().apply {
            cornerRadius = radius
            setColor(surface)
        }
        // Preserve the plugin's original view tree, including the hit, privacy and timer owners.
        content.background = bg
        content.outlineProvider = ViewOutlineProvider.BACKGROUND
        content.clipToOutline = true
        page?.alpha = 0f
        if (split && controls != null) {
            // Use a tonal action well, keeping each original button's enabled state,
            // microphone status, touch target and stop/abort semantics intact.
            controls.background = GradientDrawable().apply {
                cornerRadius = 21f * unit
                setColor(context.getColor(android.R.color.system_neutral2_800))
            }
        }
        fun style(v: View, inherited: String) {
            val id = if (v.id ushr 24 != 0 && v.id != View.NO_ID) {
                runCatching { v.resources.getResourceEntryName(v.id) }.getOrDefault("")
            } else ""
            val role = id.ifEmpty { inherited }
            if (media) NativeFluidMedia.bind(v, id, accent, unit)
            if (v is TextView) {
                when (role) {
                    "title", "title_text_a", "title_text_b", "title_line" -> {
                        v.setTextColor(primary)
                        v.typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                        if (!media) v.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
                    }
                    "content_primary", "content_secondary", "content_text_a", "content_text_b", "tv_time", "tv_duration" -> v.setTextColor(secondary)
                    else -> if (modular && v.javaClass.simpleName == "SimpleMarqueeView") {
                        v.setTextColor(if (split || v.textSize >= 15 * unit) primary else secondary)
                        if (split) {
                            v.typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                            v.fontFeatureSettings = "tnum"
                        }
                    }
                }
            }
            if (v is ProgressBar && !v.isIndeterminate) v.progressTintList = ColorStateList.valueOf(accent)
            if (v is ViewGroup) for (i in 0 until v.childCount) style(v.getChildAt(i), role)
        }
        style(content, "")
        HookLog.i(TAG, "Styled ${if (media) "media" else if (split) "multi-action" else if (modular) "modular" else "activity"} on ${host.javaClass.simpleName}")
        return true
    }

    private fun View.findViewWithRole(name: String): View? {
        if (javaClass.simpleName == name) return this
        if (this is ViewGroup) for (i in 0 until childCount) {
            getChildAt(i).findViewWithRole(name)?.let { return it }
        }
        return null
    }
}
