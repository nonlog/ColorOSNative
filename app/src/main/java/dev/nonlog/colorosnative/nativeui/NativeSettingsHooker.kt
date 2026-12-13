package dev.nonlog.colorosnative.nativeui

import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.MethodHook
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface

internal object NativeSettingsHooker {
    private const val TAG = "ColorOSNative-Settings"

    fun hook(packageName: String, loader: ClassLoader) {
        if (packageName == "com.android.settings") {
            hookNotificationBubbleRedirect(loader)
            hookRejectCouiTheme(loader)
        }
        if (packageName == "com.android.settings" ||
            packageName == "com.oplus.wirelesssettings" ||
            packageName == "com.google.android.permissioncontroller" ||
            packageName == "com.android.launcher"
        ) {
            AospPanelsHooker.installOptionalHost(packageName, loader)
        }
    }

    private fun hookNotificationBubbleRedirect(loader: ClassLoader) {
        val clazz = Reflect.findClassIfExists(
            "com.oplus.settings.SettingsActivityPlugin\$ConfigureNotificationSettings",
            loader
        ) ?: return
        runCatching {
            ModuleRuntime.hookAllMethods(clazz, "onCreate", object : MethodHook() {
                override fun before(param: Param) {
                    if (ModuleRuntime.getBool(PrefKeys.NATIVE_NOTIFICATION_BUBBLES, false)) {
                        param.result = null
                    }
                }
            })
            HookLog.i(TAG, "Native notification bubbles settings hook installed")
        }.onFailure { HookLog.w(TAG, "Settings bubble redirect hook failed", it) }
    }

    /**
     * Ported from Amalor (`ff.SETTINGS`): prevents COUIThemeOverlay / Oplus ThemeUtils from
     * overriding Material You dynamic Monet colors inside `com.android.settings`.
     */
    private fun hookRejectCouiTheme(loader: ClassLoader) {
        runCatching {
            var count = 0
            listOf(
                "com.coui.appcompat.theme.COUIThemeOverlay" to "isRejectTheme",
                "com.oplus.settings.utils.ThemeUtils" to "isRejectTheme",
            ).forEach { (clsName, methodName) ->
                val cls = Reflect.findClassIfExists(clsName, loader) ?: return@forEach
                cls.declaredMethods.filter {
                    it.name == methodName && it.returnType == Boolean::class.javaPrimitiveType
                }.forEach { method ->
                    if (ModuleRuntime.hookFast("settings:reject-coui:${cls.simpleName}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                            if (ModuleRuntime.getBool(PrefKeys.NATIVE_SETTINGS_THEME, true)) {
                                true
                            } else {
                                chain.proceed()
                            }
                        })) {
                        count++
                    }
                }
            }
            if (count > 0) {
                HookLog.i(TAG, "Installed Settings Material You theme preservation hooks ($count)")
            }
        }.onFailure {
            HookLog.w(TAG, "Settings theme preservation hook skipped", it)
        }
    }
}
