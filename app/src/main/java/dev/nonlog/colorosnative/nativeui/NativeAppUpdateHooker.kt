package dev.nonlog.colorosnative.nativeui

import android.app.Activity
import android.os.Bundle
import android.provider.Settings
import android.view.ContextThemeWrapper
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import kotlin.math.roundToInt

/** Android 17 WM Shell owns task replacement and both surface fades. Only restore its content. */
internal object NativeAppUpdateHooker {
    private const val TAG = "ColorOSNative-AppUpdate"
    private const val ACTIVITY = "com.android.wm.shell.packageupdate.PackageUpdateActivity"

    fun hook(loader: ClassLoader) {
        val cls = Reflect.findClassIfExists(ACTIVITY, loader) ?: return
        runCatching {
            val onCreate = cls.getDeclaredMethod("onCreate", Bundle::class.java)
            ModuleRuntime.hookFast("sysui:packageUpdate:onCreate", onCreate, XposedInterface.Hooker { chain ->
                val result = chain.proceed()
                val activity = chain.thisObject as? Activity ?: return@Hooker result
                runCatching { restoreShellContent(activity) }
                    .onFailure { HookLog.w(TAG, "Cannot restore package update layout", it) }
                result
            })
        }.onFailure { HookLog.w(TAG, "Cannot hook package update activity", it) }
    }

    private fun restoreShellContent(activity: Activity) {
        val res = activity.resources
        fun id(type: String, name: String) = res.getIdentifier(name, type, activity.packageName)
        if (id("layout", "oplus_package_update_activity") == 0) return
        val content = activity.requireViewById<ViewGroup>(android.R.id.content)
        val indicatorId = id("id", "circular_progress_indicator")
        if (indicatorId == 0 || content.findViewById<ProgressBar>(indicatorId) != null) return

        // Oplus onCreate already bound the optional Shell bitmap and accessible window title.
        // Inflate off-tree before the first draw, leaving the original intact on incompatible ROMs.
        val iconId = id("id", "veil_application_icon")
        val originalIcon = content.findViewById<ImageView>(iconId) ?: return
        val layout = id("layout", "package_update_activity")
        val style = id("style", "PackageUpdateActivityTheme")
        if (layout == 0 || style == 0) return
        val themed = ContextThemeWrapper(activity, style)
        val root = LayoutInflater.from(themed).inflate(layout, content, false)
        val icon = root.requireViewById<ImageView>(iconId)
        val indicator = root.requireViewById<ProgressBar>(indicatorId)
        applyExpressiveStyle(indicator)
        if (Settings.Global.getFloat(activity.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f) == 0f) {
            // PackageUpdateActivity.setupStaticProgressIndicator() in android-17.0.0_r1.
            indicator.isIndeterminate = false
            indicator.progress = 70
        }
        icon.setImageDrawable(originalIcon.drawable)
        icon.contentDescription = null
        val attrs = themed.obtainStyledAttributes(intArrayOf(android.R.attr.windowBackground))
        try {
            root.background = attrs.getDrawable(0)
        } finally {
            attrs.recycle()
        }
        activity.setContentView(root, root.layoutParams)
    }

    private fun applyExpressiveStyle(indicator: ProgressBar) {
        // OP12 retains the Shell XML (120dp indicator) but substitutes plain Material3.
        // Restore Widget.Material3Expressive.CircularProgressIndicator.Wavy from Android 17's
        // Material 1.14.0-alpha99 plus package_update_activity.xml's wavelength override.
        val density = indicator.resources.displayMetrics.density
        fun setInt(name: String, value: Int) {
            indicator.javaClass.getMethod(name, Integer.TYPE).invoke(indicator, value)
        }
        setInt("setIndicatorInset", 0)
        setInt("setWavelength", (20f * density).roundToInt())
        setInt("setWaveAmplitude", (1.6f * density).roundToInt())
        val spec = requireNotNull(Reflect.getObjectField(indicator, "spec"))
        Reflect.findField(spec.javaClass, "indeterminateTrackVisible").setBoolean(spec, true)
        setInt("setIndeterminateAnimationType", 1) // retreat, before attachment
    }
}
