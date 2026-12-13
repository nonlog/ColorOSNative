package dev.nonlog.colorosnative.nativeui

import android.graphics.Typeface
import android.graphics.fonts.Font
import android.graphics.fonts.FontFamily
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Executable
import java.lang.reflect.Modifier
import java.nio.ByteBuffer
import java.util.zip.ZipFile
import kotlin.math.roundToInt

/**
 * Restores authentic Android 16/17 (`GoogleSansRounded-Bold`) typography on both Dual-SIM Compose
 * stacked mobile indicators (`OplusStackedMobileIconLayoutStrategyKt#NetworkTypeText-*`) and
 * Single-SIM `OplusStatusBarMobileViewBinder$Os17Binding` `mobileTypeText`.
 *
 * Uses `Font.Builder(DirectByteBuffer)` + `Typeface.CustomFallbackBuilder` directly from the module
 * APK zip so global custom Latin fonts (such as `PingFangOne-VF.ttf`) never hijack `5G` / `LTE`.
 */
internal object NativeNetworkTypeFontHooker {
    private const val TAG = "ColorOSNative-5GFont"
    private const val FONT_ASSET_PATH = "assets/fonts/GoogleSansRounded-Bold.ttf"
    private const val COMPOSE_PKG = "com.android.systemui.statusbar.pipeline.shared.ui.composable"

    @Volatile private var cachedTypeface: Typeface? = null

    private fun isEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.NATIVE_NETWORK_TYPE_FONT, true)

    fun hook(loader: ClassLoader) {
        hookDualSimComposeNetworkFont(loader)
        hookDualSimBigTypeStrategy(loader)
        hookSingleSimOs17NetworkFont(loader)
    }

    private fun deoptimizeAll(loader: ClassLoader, simpleOrFqcn: String, methodName: String) {
        val fqcn = if (simpleOrFqcn.contains('.')) simpleOrFqcn else "$COMPOSE_PKG.$simpleOrFqcn"
        val cls = Reflect.findClassIfExists(fqcn, loader) ?: return
        cls.declaredMethods.filter { it.name == methodName }.forEach { deoptimizeSafe(it) }
    }

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    @Synchronized
    private fun loadGoogleSansRoundedTypeface(): Typeface? {
        cachedTypeface?.let { return it }
        return runCatching {
            ZipFile(ModuleRuntime.moduleSourceDir()).use { zip ->
                val entry = zip.getEntry(FONT_ASSET_PATH) ?: return null
                val bytes = zip.getInputStream(entry).use { it.readBytes() }
                val direct = ByteBuffer.allocateDirect(bytes.size)
                direct.put(bytes)
                direct.flip()
                val font = Font.Builder(direct).build()
                val family = FontFamily.Builder(font).build()
                Typeface.CustomFallbackBuilder(family)
                    .setStyle(font.style)
                    .setSystemFallback("sans-serif")
                    .build()
                    .also { cachedTypeface = it }
            }
        }.onFailure {
            HookLog.w(TAG, "Failed to build GoogleSansRounded-Bold Typeface from APK", it)
        }.getOrNull()
    }

    private fun hookDualSimComposeNetworkFont(loader: ClassLoader) {
        runCatching {
            val tf = loadGoogleSansRoundedTypeface() ?: return
            val composeFontFamilyClass = Reflect.findClassIfExists("androidx.compose.ui.text.font.FontFamily", loader) ?: return
            val androidTypefaceKt = Reflect.findClassIfExists("androidx.compose.ui.text.font.AndroidTypeface_androidKt", loader) ?: return
            val composeFontFamily = androidTypefaceKt.getMethod("FontFamily", Typeface::class.java).invoke(null, tf) ?: return

            val fontWeightClass = Reflect.findClassIfExists("androidx.compose.ui.text.font.FontWeight", loader) ?: return
            val companion = fontWeightClass.getField("Companion").get(null)
            val boldWeight = companion.javaClass.getMethod("getBold").invoke(companion) ?: return

            val strategyKtClass = Reflect.findClassIfExists("$COMPOSE_PKG.OplusStackedMobileIconLayoutStrategyKt", loader) ?: return
            val targetMethod = strategyKtClass.declaredMethods.firstOrNull { m ->
                m.name.startsWith("NetworkTypeText") &&
                    m.parameterCount == 13 &&
                    m.parameterTypes[4] == composeFontFamilyClass &&
                    m.parameterTypes[5] == fontWeightClass &&
                    m.parameterTypes[6] == composeFontFamilyClass
            } ?: return

            deoptimizeAll(loader, "BigTypeStackedMobileIconLayoutStrategy", "StackedMobileIcon")
            deoptimizeAll(loader, "DefaultStackedMobileIconLayoutStrategy", "StackedMobileIcon")
            deoptimizeAll(loader, "OplusStackedMobileIconLayoutStrategyKt\$\$ExternalSyntheticLambda0", "invoke")
            strategyKtClass.declaredClasses.forEach { inner ->
                inner.declaredMethods.filter { it.name == "invoke" }.forEach { deoptimizeSafe(it) }
            }

            ModuleRuntime.hookFast("5g-font:compose-network-type", targetMethod, XposedInterface.Hooker { chain ->
                if (!isEnabled()) return@Hooker chain.proceed()
                val args = chain.args.toTypedArray()
                args[4] = composeFontFamily
                args[5] = boldWeight
                args[6] = composeFontFamily
                (args[11] as? Int)?.let { args[11] = it and -4186113 }
                (args[12] as? Int)?.let { args[12] = it and -113 }
                chain.proceed(args)
            })
            HookLog.i(TAG, "Hooked Dual-SIM Compose NetworkTypeText (${targetMethod.name}) with GoogleSansRounded-Bold")
        }.onFailure {
            HookLog.w(TAG, "Dual-SIM Compose 5G font hook skipped", it)
        }
    }

    private fun hookDualSimBigTypeStrategy(loader: ClassLoader) {
        runCatching {
            val factoryClass = Reflect.findClassIfExists("$COMPOSE_PKG.OplusStackedMobileIconLayoutStrategyFactory", loader) ?: return
            val bigStrategyClass = Reflect.findClassIfExists("$COMPOSE_PKG.BigTypeStackedMobileIconLayoutStrategy", loader) ?: return
            val bigInstance = bigStrategyClass.getField("INSTANCE").get(null) ?: return
            val getStrategy = factoryClass.getDeclaredMethod("getStrategy")

            deoptimizeAll(loader, "OplusStackedMobileIconKt", "OplusStackedMobileIcon")

            ModuleRuntime.hookFast("5g-font:big-type-strategy", getStrategy, XposedInterface.Hooker { chain ->
                if (isEnabled() && ModuleRuntime.getBool(PrefKeys.C16_STACKED_SIGNAL, false)) {
                    bigInstance
                } else {
                    chain.proceed()
                }
            })
            HookLog.i(TAG, "Hooked OplusStackedMobileIconLayoutStrategyFactory.getStrategy -> BigType")
        }.onFailure {
            HookLog.w(TAG, "BigType strategy hook skipped", it)
        }
    }

    private fun hookSingleSimOs17NetworkFont(loader: ClassLoader) {
        runCatching {
            val tf = loadGoogleSansRoundedTypeface() ?: return
            val bindingClass = Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder\$Os17Binding",
                loader
            ) ?: return
            val textField = bindingClass.getDeclaredField("mobileTypeText").apply { isAccessible = true }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder\$Os17Binding\$bindSubclassFlows\$1\$1",
                loader
            )?.declaredMethods?.filter { it.name == "emit" }?.forEach { deoptimizeSafe(it) }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder",
                loader
            )?.declaredMethods?.filter { it.name == "bindCustEx" }?.forEach { deoptimizeSafe(it) }

            fun applyToBinding(binding: Any?) {
                if (binding == null || !isEnabled()) return
                val tv = runCatching { textField.get(binding) as? TextView }.getOrNull() ?: return
                tv.typeface = tf
                val pad = (tv.resources.displayMetrics.density * 1.5f).roundToInt().coerceAtLeast(0)
                if (tv.paddingStart != pad || tv.paddingEnd != pad) {
                    tv.setPaddingRelative(pad, tv.paddingTop, pad, tv.paddingBottom)
                }
            }

            bindingClass.declaredMethods.filter {
                it.name == "initViews" ||
                    it.name == "access\$setMobileTypeTextTypeface" ||
                    it.name == "bindNetworkTypeText"
            }.forEach { method ->
                deoptimizeSafe(method)
                val isStaticAccess = Modifier.isStatic(method.modifiers)
                ModuleRuntime.hookFast("5g-font:os17-${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val target = if (isStaticAccess) chain.args.firstOrNull() else chain.thisObject
                    applyToBinding(target)
                    res
                })
            }
            HookLog.i(TAG, "Hooked Single-SIM Os17Binding mobileTypeText with GoogleSansRounded-Bold")
        }.onFailure {
            HookLog.w(TAG, "Single-SIM Os17Binding 5G font hook skipped", it)
        }
    }
}
