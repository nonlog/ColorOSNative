package dev.nonlog.colorosnative.nativeui

import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Executable
import java.lang.reflect.Field
import java.lang.reflect.Modifier

/**
 * Unlocks Android 17 native `ClipboardOverlayController` on ColorOS 17 domestic ROMs when
 * `systemui_force_native_clipboard_overlay` is enabled.
 *
 * ColorOS's `ClipboardListener.onPrimaryClipChanged()` blocks domestic builds via:
 *   `if (!FeatureOption.isExpRegion() && !OpUtils.sIsClosedSuperFirewall) return;`
 * Because ART AOT-inlines `FeatureOption.isExpRegion()`, hooking `isExpRegion()` alone is bypassed.
 * We always install at boot (so runtime toggle changes work immediately), `deoptimize`
 * `ClipboardListener`, hook `onPrimaryClipChanged()` directly to temporarily satisfy
 * `OpUtils.sIsClosedSuperFirewall`, and set a zero-allocation `ThreadLocal` for `isExpRegion()`.
 */
internal object NativeClipboardHooker {
    private const val TAG = "ColorOSNative-Clipboard"
    private val inClipboardDispatch = ThreadLocal<Boolean>()

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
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
                    if (!ModuleRuntime.getBool(PrefKeys.FORCE_NATIVE_CLIPBOARD, false)) {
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
                    if (inClipboardDispatch.get() == true && ModuleRuntime.getBool(PrefKeys.FORCE_NATIVE_CLIPBOARD, false)) {
                        true
                    } else {
                        chain.proceed()
                    }
                })
                count++
            }
        }

        HookLog.i(TAG, "Native clipboard overlay hooks installed: $count (firewallField=${firewallField != null})")
    }
}
