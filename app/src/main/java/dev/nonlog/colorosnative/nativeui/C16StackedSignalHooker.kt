package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.SharedPreferences
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.telephony.TelephonyManager
import android.view.View
import android.view.ViewGroup
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Field
import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.lang.reflect.Proxy
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList
import kotlin.math.roundToInt

/**
 * ColorOS 17 fixed AOSP/C16 dual-SIM stacked signal hooker (1:1 `marble` Evolution X 12.4 parity).
 *
 * 1) Forces `OplusMobileIconsInteractorExImpl.isStackableMode()` to emit `true` reactively and
 *    `StatusBarFeatureOption.isSignalMobileIconDefaultParallel()` to return `false` when enabled.
 * 2) Suppresses ColorOS's left-side `OplusStackedMobileIconLayoutStrategyKt.RoamingText-*` composable.
 * 3) Replaces `OplusStackedMobileIconLayoutStrategy.SignalIcon-*` drawing with 1:1 `marble`
 *    `StackedMobileIconDimensions` (`16x12dp` 4-bar / `18.5x12dp` 5-bar) AND renders `marble`'s
 *    `stat_sys_roaming_updated` vector `"R"` (`10dp` tall, `1dp` top offset, `2dp` right of the
 *    4 stacked signal bars: `!!!!R` / `5G !!!!R`) whenever either the primary or secondary SIM in
 *    `DualSim` is roaming.
 */
internal object C16StackedSignalHooker {
    private const val TAG = "ColorOSNative-Signal"
    private const val PREFIX = "com.android.systemui.statusbar.pipeline.shared.ui.composable."

    private data class StackableOverride(
        val overrideFlow: Any,
        val originalFlow: Any?,
        val setValue: Method,
        val getValue: Method?,
    )

    private val stackableOverrides = CopyOnWriteArrayList<StackableOverride>()
    private var prefListenerRegistered = false

    private fun enabled(): Boolean = ModuleRuntime.getBool(PrefKeys.C16_STACKED_SIGNAL, false)
    private fun signalTypeLeftEnabled(): Boolean = ModuleRuntime.getBool(PrefKeys.SIGNAL_TYPE_LEFT, false)

    private class SwapFrame(val composer: Any) {
        var groupOpened: Boolean = false
        var swapping: Boolean = false
        var replayingSignal: Boolean = false
        var stashedSignalArgs: Array<Any?>? = null
    }

    private val swapFrameLocal = ThreadLocal<SwapFrame?>()

    fun hook(loader: ClassLoader) {
        hookStackableModeGate(loader)
        hookSuppressOplusLeftRoamingText(loader)
        hookStackedSignalRenderer(loader)
        hookSignalTypeLeftOrder(loader)
        hookSuppressStackedActivityArrows(loader)
    }

    private fun suppressActivityArrowsEnabled(): Boolean =
        enabled() || ModuleRuntime.getBool(PrefKeys.AOSP_STATUS_BAR_ICONS, false)

    private val signalRenderActive = ThreadLocal<Boolean>()

    private fun deoptimizeSafe(m: Method) {
        if (Modifier.isAbstract(m.modifiers) || Modifier.isNative(m.modifiers)) return
        runCatching { ModuleRuntime.deoptimize(m) }
    }

    private fun hookSuppressOplusLeftRoamingText(loader: ClassLoader) {
        runCatching {
            val strategyKtClass = Reflect.findClassIfExists(
                PREFIX + "OplusStackedMobileIconLayoutStrategyKt",
                loader
            ) ?: return
            strategyKtClass.declaredMethods.filter {
                it.name.startsWith("RoamingText-") && it.parameterCount >= 8
            }.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("c16-signal:suppress-left-roaming-text", method, XposedInterface.Hooker { chain ->
                    if (!enabled()) return@Hooker chain.proceed()
                    // Pass roaming = false into RoamingText so its Compose restart group stays 100% balanced while emitting zero nodes!
                    val modified = chain.args.toTypedArray()
                    if (modified.isNotEmpty() && modified[0] is Boolean) {
                        modified[0] = false
                    }
                    chain.proceed(modified)
                })
            }
        }.onFailure {
            HookLog.w(TAG, "Left RoamingText suppression skipped", it)
        }
    }

    private fun hookSuppressStackedActivityArrows(loader: ClassLoader) {
        runCatching {
            listOf(
                "com.oplus.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModelImpl",
                "com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.let { vmClass ->
                    vmClass.declaredMethods.firstOrNull {
                        it.name == "getActivityContainerVisible" && it.parameterCount == 0 && !Modifier.isAbstract(it.modifiers)
                    }?.let { m ->
                        deoptimizeSafe(m)
                        ModuleRuntime.hookFast("c16-signal:no-activity-container:${vmClass.simpleName}", m, XposedInterface.Hooker { chain ->
                            if (suppressActivityArrowsEnabled()) false else chain.proceed()
                        })
                    }
                    vmClass.declaredMethods.firstOrNull {
                        it.name == "getActivityIndicatorIconResId" && it.parameterCount == 0 && !Modifier.isAbstract(it.modifiers)
                    }?.let { m ->
                        deoptimizeSafe(m)
                        ModuleRuntime.hookFast("c16-signal:no-activity-res:${vmClass.simpleName}", m, XposedInterface.Hooker { chain ->
                            if (suppressActivityArrowsEnabled()) 0 else chain.proceed()
                        })
                    }
                }
            }
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModel",
                loader
            )?.let { mobileVmClass ->
                val flowKt = Reflect.findClassIfExists("kotlinx.coroutines.flow.FlowKt", loader)
                val flowOfOne = flowKt?.declaredMethods?.firstOrNull {
                    it.name == "flowOf" && it.parameterCount == 1 && it.parameterTypes[0] == Any::class.java
                }
                val falseFlow = runCatching { flowOfOne?.invoke(null, false) }.getOrNull()
                if (falseFlow != null) {
                    listOf("getActivityInVisible", "getActivityOutVisible", "getActivityContainerVisible").forEach { mName ->
                        mobileVmClass.declaredMethods.firstOrNull {
                            it.name == mName && it.parameterCount == 0 && !Modifier.isAbstract(it.modifiers)
                        }?.let { m ->
                            deoptimizeSafe(m)
                            ModuleRuntime.hookFast("c16-signal:mobile-vm-$mName", m, XposedInterface.Hooker { chain ->
                                if (suppressActivityArrowsEnabled()) falseFlow else chain.proceed()
                            })
                        }
                    }
                }
            }
            listOf(
                "com.android.systemui.statusbar.pipeline.shared.ConnectivityConstantsImpl",
                "com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants",
            ).forEach { ccFqcn ->
                Reflect.findClassIfExists(ccFqcn, loader)?.let { ccClass ->
                    ccClass.declaredMethods.filter {
                        it.name.contains("ShouldShowActivityConfig", ignoreCase = true) &&
                            it.returnType == Boolean::class.javaPrimitiveType &&
                            !Modifier.isAbstract(it.modifiers)
                    }.forEach { m ->
                        deoptimizeSafe(m)
                        ModuleRuntime.hookFast("c16-signal:no-conn-activity:${ccClass.simpleName}:${m.name}", m, XposedInterface.Hooker { chain ->
                            if (suppressActivityArrowsEnabled()) false else chain.proceed()
                        })
                    }
                }
            }
        }.onFailure {
            HookLog.w(TAG, "Stacked mobile activity arrow suppression skipped", it)
        }
    }

    private fun hookStackableModeGate(loader: ClassLoader) {
        runCatching {
            val featureOption = Reflect.findClassIfExists(
                "com.oplusos.systemui.common.feature.StatusBarFeatureOption",
                loader
            )
            featureOption?.declaredMethods?.filter {
                it.name == "isSignalMobileIconDefaultParallel" && it.parameterCount == 0
            }?.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("c16-signal:default-parallel", method, XposedInterface.Hooker { chain ->
                    if (enabled()) false else chain.proceed()
                })
                HookLog.i(TAG, "Hooked StatusBarFeatureOption.isSignalMobileIconDefaultParallel")
            }
        }.onFailure {
            HookLog.w(TAG, "StatusBarFeatureOption hook skipped", it)
        }

        runCatching {
            val interactorExImpl = Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorExImpl",
                loader
            ) ?: return
            val method = interactorExImpl.declaredMethods.firstOrNull {
                it.name == "isStackableMode" && it.parameterCount == 0
            } ?: return

            val stateFlowKt = Reflect.findClass("kotlinx.coroutines.flow.StateFlowKt", loader)
            val mutableFactory = stateFlowKt.getMethod("MutableStateFlow", Any::class.java)
            val mutableType = Reflect.findClass("kotlinx.coroutines.flow.MutableStateFlow", loader)
            val stateType = Reflect.findClass("kotlinx.coroutines.flow.StateFlow", loader)
            val setValue = mutableType.getMethod("setValue", Any::class.java)
            val getValue = stateType.getMethod("getValue")

            deoptimizeSafe(method)
            ModuleRuntime.hookFast("c16-signal:stackable-mode", method, XposedInterface.Hooker { chain ->
                val original = chain.proceed()
                val initial = if (enabled()) true else (runCatching {
                    original?.let { getValue.invoke(it) as? Boolean }
                }.getOrNull() ?: false)
                val overrideFlow = mutableFactory.invoke(null, initial)!!
                stackableOverrides.add(StackableOverride(overrideFlow, original, setValue, getValue))
                ensureStackablePrefListener()
                HookLog.i(TAG, "Injected reactive isStackableMode override (initial=$initial)")
                overrideFlow
            })
        }.onFailure {
            HookLog.w(TAG, "OplusMobileIconsInteractorExImpl.isStackableMode hook unavailable", it)
        }
    }

    private fun ensureStackablePrefListener() {
        if (prefListenerRegistered) return
        val prefs = ModuleRuntime.nativePrefs() ?: return
        prefListenerRegistered = true
        val main = Handler(Looper.getMainLooper())
        prefs.registerOnSharedPreferenceChangeListener { _, key ->
            if (key == null || key == PrefKeys.C16_STACKED_SIGNAL) {
                main.post {
                    val on = enabled()
                    stackableOverrides.forEach { entry ->
                        runCatching {
                            val target = if (on) true else (entry.originalFlow?.let {
                                entry.getValue?.invoke(it) as? Boolean
                            } ?: false)
                            entry.setValue.invoke(entry.overrideFlow, target)
                        }
                    }
                }
            }
        }
    }

    private fun hookStackedSignalRenderer(loader: ClassLoader) {
        runCatching {
            var adapter: Adapter? = null
            var unavailable = false

            val candidateClasses = listOf(
                "OplusStackedMobileIconLayoutStrategy",
                "DefaultStackedMobileIconLayoutStrategy",
                "BigTypeStackedMobileIconLayoutStrategy",
                "TigoFiveGStackedMobileIconLayoutStrategy",
            )
            var hookedCount = 0
            candidateClasses.forEach { simpleName ->
                val cls = Reflect.findClassIfExists(PREFIX + simpleName, loader) ?: return@forEach
                cls.declaredMethods.filter {
                    it.name.startsWith("SignalIcon-") && it.parameterCount == 7 && !Modifier.isAbstract(it.modifiers)
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("c16-stacked-signal:render:$simpleName", method, XposedInterface.Hooker { chain ->
                        if (unavailable || signalRenderActive.get() == true) return@Hooker chain.proceed()
                        val renderer = adapter ?: runCatching { Adapter(loader) }.getOrElse {
                            unavailable = true
                            HookLog.w(TAG, "Host Compose ABI unavailable; retaining stock stacked signal", it)
                            return@Hooker chain.proceed()
                        }.also { adapter = it }

                        val drawingReady = renderer.readState.invoke(renderer.state) == true && renderer.prepare()
                        val args = chain.args.toTypedArray()
                        signalRenderActive.set(true)
                        try {
                            val composer = requireNotNull(renderer.start.invoke(args[5], 0x4f4e1637))
                            val on = renderer.readState.invoke(renderer.state) == true
                            if (on && drawingReady) renderer.render(args, composer)
                            else chain.proceed()
                            val scope = renderer.end.invoke(composer)
                            if (scope != null) {
                                val target = chain.thisObject
                                val restart = Proxy.newProxyInstance(loader, arrayOf(renderer.function2)) { proxy, called, next ->
                                    when (called.name) {
                                        "invoke" -> {
                                            val replay = args.copyOf()
                                            replay[5] = next!![0]
                                            replay[6] = (replay[6] as Int) or 1
                                            try { method.invoke(target, *replay) }
                                            catch (error: InvocationTargetException) { throw error.targetException }
                                            renderer.unit
                                        }
                                        "equals" -> proxy === next?.getOrNull(0)
                                        "hashCode" -> System.identityHashCode(proxy)
                                        "toString" -> "C16StackedSignalRestart"
                                        else -> null
                                    }
                                }
                                renderer.updateScope.invoke(scope, restart)
                            }
                            null
                        } catch (error: InvocationTargetException) {
                            throw error.targetException
                        } finally {
                            signalRenderActive.remove()
                        }
                    })
                    hookedCount++
                }
            }

            Reflect.findClassIfExists(PREFIX + "OplusStackedMobileIconLayoutStrategy\$ComposeDefaultImpls", loader)
                ?.declaredMethods
                ?.filter { it.name.contains("SignalIcon") }
                ?.forEach { deoptimizeSafe(it) }

            HookLog.i(TAG, "C16 AOSP stacked signal renderer installed across $hookedCount SignalIcon method(s)")
        }.onFailure {
            HookLog.w(TAG, "Stacked signal renderer entry unavailable", it)
        }
    }

    private fun hookSignalTypeLeftOrder(loader: ClassLoader) {
        runCatching {
            val factoryClass = Reflect.findClassIfExists(
                PREFIX + "OplusStackedMobileIconLayoutStrategyFactory",
                loader
            ) ?: return
            val bigTypeClass = Reflect.findClassIfExists(
                PREFIX + "BigTypeStackedMobileIconLayoutStrategy",
                loader
            ) ?: return
            val defaultImplsClass = Reflect.findClassIfExists(
                PREFIX + "OplusStackedMobileIconLayoutStrategy\$ComposeDefaultImpls",
                loader
            ) ?: return
            val strategyKtClass = Reflect.findClassIfExists(
                PREFIX + "OplusStackedMobileIconLayoutStrategyKt",
                loader
            ) ?: return

            val bigTypeInstance = bigTypeClass.getField("INSTANCE").get(null)
            val getStrategyMethod = factoryClass.declaredMethods.firstOrNull {
                it.name == "getStrategy" && it.parameterCount == 0
            } ?: return
            val stackedMobileIconMethod = bigTypeClass.declaredMethods.firstOrNull {
                it.name == "StackedMobileIcon" && it.parameterCount == 8
            } ?: return
            val signalDefaultMethod = defaultImplsClass.declaredMethods.firstOrNull {
                it.name.startsWith("SignalIcon\$default") && it.parameterCount == 9
            } ?: return
            val networkTypeTextMethod = strategyKtClass.declaredMethods.firstOrNull {
                it.name.startsWith("NetworkTypeText-") && it.parameterCount == 13
            } ?: return

            var leftHelper: LeftOrderComposeHelper? = null
            var helperUnavailable = false
            fun helper(): LeftOrderComposeHelper? {
                if (helperUnavailable) return null
                leftHelper?.let { return it }
                return runCatching { LeftOrderComposeHelper(loader) }.getOrElse {
                    helperUnavailable = true
                    HookLog.w(TAG, "LeftOrderComposeHelper unavailable; keeping stock 5G side", it)
                    null
                }.also { leftHelper = it }
            }

            deoptimizeSafe(getStrategyMethod)
            ModuleRuntime.hookFast("c16-signal:strategy-left-force", getStrategyMethod, XposedInterface.Hooker { chain ->
                if (signalTypeLeftEnabled()) bigTypeInstance else chain.proceed()
            })

            Reflect.findClassIfExists(PREFIX + "OplusStackedMobileIconKt", loader)?.declaredMethods
                ?.filter { it.name == "OplusStackedMobileIcon" }
                ?.forEach { deoptimizeSafe(it) }

            deoptimizeSafe(stackedMobileIconMethod)
            ModuleRuntime.hookFast("c16-signal:bigtype-stacked-entry", stackedMobileIconMethod, XposedInterface.Hooker { chain ->
                val composer = chain.args.getOrNull(6) ?: return@Hooker chain.proceed()
                val prev = swapFrameLocal.get()
                val frame = SwapFrame(composer)
                swapFrameLocal.set(frame)
                try {
                    chain.proceed()
                } finally {
                    if (frame.groupOpened) {
                        frame.groupOpened = false
                        runCatching { helper()?.endReplaceGroup?.invoke(composer) }
                    }
                    swapFrameLocal.set(prev)
                }
            })

            deoptimizeSafe(signalDefaultMethod)
            ModuleRuntime.hookFast("c16-signal:bigtype-signal-order", signalDefaultMethod, XposedInterface.Hooker { chain ->
                val frame = swapFrameLocal.get()
                if (frame == null || frame.replayingSignal) {
                    return@Hooker chain.proceed()
                }
                val h = helper() ?: return@Hooker chain.proceed()
                val leftOn = h.readLeftEnabled()
                h.startReplaceGroup.invoke(frame.composer, if (leftOn) 0x2561EEF7 else 0x25610000)
                frame.groupOpened = true
                if (!leftOn) {
                    frame.swapping = false
                    chain.proceed()
                } else {
                    frame.swapping = true
                    frame.stashedSignalArgs = chain.args.toTypedArray()
                    null
                }
            })

            deoptimizeSafe(networkTypeTextMethod)
            ModuleRuntime.hookFast("c16-signal:bigtype-nettype-order", networkTypeTextMethod, XposedInterface.Hooker { chain ->
                val frame = swapFrameLocal.get()
                if (frame == null || !frame.groupOpened) {
                    return@Hooker chain.proceed()
                }
                val h = helper()
                try {
                    if (!frame.swapping || h == null) {
                        chain.proceed()
                    } else {
                        val modified = chain.args.toTypedArray()
                        modified[3] = h.leftNetworkModifier
                        val res = chain.proceed(modified)
                        val stashed = frame.stashedSignalArgs
                        frame.stashedSignalArgs = null
                        if (stashed != null) {
                            frame.replayingSignal = true
                            try {
                                signalDefaultMethod.invoke(null, *stashed)
                            } catch (e: InvocationTargetException) {
                                throw e.targetException
                            } finally {
                                frame.replayingSignal = false
                            }
                        }
                        res
                    }
                } finally {
                    if (frame.groupOpened) {
                        frame.groupOpened = false
                        runCatching { h?.endReplaceGroup?.invoke(frame.composer) }
                    }
                }
            })
            HookLog.i(TAG, "Installed 5G / network-type left-of-signal Compose order hook")
        }.onFailure {
            HookLog.w(TAG, "5G left-of-signal hook unavailable", it)
        }
    }

    private class LeftOrderComposeHelper(private val loader: ClassLoader) {
        private fun type(name: String) = Reflect.findClass(name, loader)
        private val composerType = type("androidx.compose.runtime.Composer")
        val startReplaceGroup: Method =
            composerType.getMethod("startReplaceGroup", Int::class.javaPrimitiveType)
        val endReplaceGroup: Method =
            composerType.getMethod("endReplaceGroup")
        private val snapshots = type("androidx.compose.runtime.SnapshotStateKt")
        private val state = snapshots.getMethod(
            "mutableStateOf",
            Any::class.java,
            type("androidx.compose.runtime.SnapshotMutationPolicy")
        ).invoke(null, signalTypeLeftEnabled(), snapshots.getMethod("structuralEqualityPolicy").invoke(null))
        private val readState = type("androidx.compose.runtime.State").getMethod("getValue")
        private val writeState = type("androidx.compose.runtime.MutableState").getMethod("setValue", Any::class.java)
        private val main = Handler(Looper.getMainLooper())
        private val listener = SharedPreferences.OnSharedPreferenceChangeListener { prefs, key ->
            if (key == null || key == PrefKeys.SIGNAL_TYPE_LEFT) {
                main.post { writeState.invoke(state, prefs.getBoolean(PrefKeys.SIGNAL_TYPE_LEFT, false)) }
            }
        }

        val leftNetworkModifier: Any = run {
            val modifierType = type("androidx.compose.ui.Modifier")
            val companion = modifierType.getField("Companion").get(null)
            val rowScope = type("androidx.compose.foundation.layout.RowScopeInstance")
                .getField("INSTANCE").get(null)
            val alignInRow = type("androidx.compose.foundation.layout.RowScope")
                .getMethod("align", modifierType, type("androidx.compose.ui.Alignment\$Vertical"))
            val centerVertically = type("androidx.compose.ui.Alignment\$Companion")
                .getMethod("getCenterVertically")
                .invoke(type("androidx.compose.ui.Alignment").getField("Companion").get(null))
            val aligned = alignInRow.invoke(rowScope, companion, centerVertically)
            val padding4 = runCatching {
                type("androidx.compose.foundation.layout.PaddingKt").getMethod(
                    "padding-qDBjuR0",
                    modifierType,
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                )
            }.getOrNull()
            if (padding4 != null) {
                padding4.invoke(null, aligned, 1.5f, 0f, 1.75f, 0f)!!
            } else {
                val horizontalPadding = type("androidx.compose.foundation.layout.PaddingKt")
                    .getMethod("padding-VpY3zN4", modifierType, Float::class.javaPrimitiveType, Float::class.javaPrimitiveType)
                horizontalPadding.invoke(null, aligned, 1.6f, 0f)!!
            }
        }

        init {
            ModuleRuntime.nativePrefs()?.let { prefs ->
                prefs.registerOnSharedPreferenceChangeListener(listener)
                writeState.invoke(state, prefs.getBoolean(PrefKeys.SIGNAL_TYPE_LEFT, false))
            }
        }

        fun readLeftEnabled(): Boolean = readState.invoke(state) == true
    }

    private class Adapter(private val loader: ClassLoader) {
        private fun type(name: String) = Reflect.findClass(name, loader)
        private val composerType = type("androidx.compose.runtime.Composer")
        val start = composerType.getMethod("startRestartGroup", Int::class.javaPrimitiveType)
        val end = composerType.getMethod("endRestartGroup")
        val function2 = type("kotlin.jvm.functions.Function2")
        val unit = type("kotlin.Unit").getField("INSTANCE").get(null)
        val updateScope = type("androidx.compose.runtime.ScopeUpdateScope").getMethod("updateScope", function2)
        private val snapshots = type("androidx.compose.runtime.SnapshotStateKt")
        val state = snapshots.getMethod(
            "mutableStateOf",
            Any::class.java,
            type("androidx.compose.runtime.SnapshotMutationPolicy")
        ).invoke(null, enabled(), snapshots.getMethod("structuralEqualityPolicy").invoke(null))
        val readState = type("androidx.compose.runtime.State").getMethod("getValue")
        private val writeState = type("androidx.compose.runtime.MutableState").getMethod("setValue", Any::class.java)
        private val main = Handler(Looper.getMainLooper())
        private val listener = SharedPreferences.OnSharedPreferenceChangeListener { prefs, key ->
            if (key == null || key == PrefKeys.C16_STACKED_SIGNAL) {
                main.post { writeState.invoke(state, prefs.getBoolean(PrefKeys.C16_STACKED_SIGNAL, false)) }
            }
        }

        @Volatile private var drawing: Drawing? = null
        @Volatile private var failed = false

        init {
            ModuleRuntime.nativePrefs()?.let { prefs ->
                prefs.registerOnSharedPreferenceChangeListener(listener)
                writeState.invoke(state, prefs.getBoolean(PrefKeys.C16_STACKED_SIGNAL, false))
            }
        }

        fun prepare(): Boolean {
            if (drawing != null) return true
            if (failed) return false
            return synchronized(this) {
                if (drawing != null) return@synchronized true
                if (failed) return@synchronized false
                runCatching { Drawing(loader).also { drawing = it } }.onFailure {
                    failed = true
                    HookLog.w(TAG, "C16 donor dex unavailable; retaining stock drawing", it)
                }.isSuccess
            }
        }

        fun render(args: Array<Any?>, composer: Any) = requireNotNull(drawing).render(args, composer)
    }

    private class Drawing(private val loader: ClassLoader) {
        private fun type(name: String) = Reflect.findClass(name, loader)

        private data class BarsSpec(
            val totalWidthSp: Float,
            val horizontalPaddingSp: Float,
            val barBaseHeightSp: Float,
        )

        // Exact 1:1 Evolution X 12.4 (marble) StackedMobileIconDimensions:
        // IconHeight=12, FourBars(width=16, padH=2, baseH=4.5), FiveBars(width=18.5, padH=1.5, baseH=3.5),
        // BarsVerticalPadding=1.5, BarsLevelIncrement=1.0, SecondaryBarHeight=3.0,
        // IconSpacing=2.0, RoamingIconHeight=10.0 (viewport 6.16x10.14 -> width=6.08dp), RoamingIconPaddingTop=1.0
        private val fourBars = BarsSpec(totalWidthSp = 16.0f, horizontalPaddingSp = 2.0f, barBaseHeightSp = 4.5f)
        private val fiveBars = BarsSpec(totalWidthSp = 18.5f, horizontalPaddingSp = 1.5f, barBaseHeightSp = 3.5f)

        private val iconHeightDp = 12f
        private val barsVerticalPaddingDp = 1.5f
        private val barsLevelIncrementDp = 1.0f
        private val secondaryBarHeightDp = 3.0f
        private val exclamationDiameterDp = 1.5f
        private val exclamationHeightDp = 4.5f
        private val exclamationVerticalSpacingDp = 1.0f
        private val exclamationHorizontalOffsetDp = 1.0f
        private val exclamationCutoutRadiusDp = 5.0f

        private val roamingSpacingDp = 2.0f
        private val roamingHeightDp = 10.0f
        private val roamingTopOffsetDp = 1.0f
        private val roamingViewportW = 6.16f
        private val roamingViewportH = 10.14f
        private val roamingWidthDp = roamingHeightDp * (roamingViewportW / roamingViewportH) // 6.075dp

        // Exact stat_sys_roaming_updated.xml vector path from Evolution X 12.4 (marble)
        private val roamingVectorPath: Path = run {
            val rawPathData =
                "M0.983,10.132C0.712,10.132 0.479,10.034 0.283,9.838C0.092,9.637 -0.004,9.402 -0.004,9.131" +
                "L-0.004,1.081C-0.004,0.787 0.103,0.533 0.318,0.318C0.533,0.103 0.787,-0.004 1.081,-0.004" +
                "L2.908,-0.004C3.851,-0.004 4.595,0.253 5.141,0.766C5.687,1.275 5.96,1.979 5.96,2.88" +
                "L5.96,3.279C5.96,4.208 5.678,4.938 5.113,5.47C4.548,6.002 3.818,6.268 2.922,6.268" +
                "L0.85,6.268L0.85,4.77L2.817,4.77C3.167,4.77 3.447,4.66 3.657,4.441C3.872,4.217 3.979,3.923 3.979,3.559" +
                "L3.979,2.95C3.979,2.572 3.874,2.278 3.664,2.068C3.459,1.853 3.181,1.746 2.831,1.746" +
                "L1.97,1.746L1.97,9.131C1.97,9.402 1.872,9.637 1.676,9.838C1.485,10.034 1.254,10.132 0.983,10.132Z" +
                "M5.19,10.125C4.999,10.125 4.824,10.074 4.665,9.971C4.506,9.864 4.387,9.731 4.308,9.572" +
                "L2.271,5.484L4.308,5.407L5.995,8.662C6.196,9.003 6.205,9.332 6.023,9.649C5.841,9.966 5.563,10.125 5.19,10.125Z"
            runCatching {
                val parserCls = Class.forName("android.util.PathParser")
                parserCls.getMethod("createPathFromPathData", String::class.java).invoke(null, rawPathData) as Path
            }.getOrElse {
                buildFallbackRoamingPath()
            }
        }
        private val roamingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
        }

        private val dualType = type("com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim")
        private val primary = dualType.getMethod("getPrimary")
        private val secondary = dualType.getMethod("getSecondary")
        private val primarySubIdField: Field? = runCatching { dualType.getField("primarySubId") }.getOrNull()
        private val secondarySubIdField: Field? = runCatching { dualType.getField("secondarySubId") }.getOrNull()
        private val cellType = primary.returnType
        private val levels = cellType.getMethod("getNumberOfLevels")
        private val getLevel = cellType.getMethod("getLevel")
        private val getShowExclamationMark = cellType.getMethod("getShowExclamationMark")

        private val oplusVmStackedField: Field? = runCatching {
            type("com.oplus.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModelImpl")
                .getDeclaredField("stackedMobileIconViewModel").apply { isAccessible = true }
        }.getOrNull()
        private val isRoamingVisibleMethod: Method? = runCatching {
            type("com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel")
                .methods.firstOrNull { it.name == "isRoamingVisible" && it.parameterCount == 0 }
        }.getOrNull()
        private val getRoamingMethod: Method? = runCatching {
            type("com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel")
                .methods.firstOrNull { it.name == "getRoaming" && it.parameterCount == 0 }
        }.getOrNull()

        private data class SubRoamingCacheEntry(val roaming: Boolean, val checkedAtMs: Long)
        private val subRoamingCache = ConcurrentHashMap<Int, SubRoamingCacheEntry>()

        private val composerType = type("androidx.compose.runtime.Composer")
        private val consume = composerType.getMethod("consume", type("androidx.compose.runtime.CompositionLocal"))
        private val viewLocal = runCatching {
            type("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt")
                .getMethod("getLocalView").invoke(null)
        }.getOrNull()
        private val getDensityMethod = type("androidx.compose.ui.unit.Density").getMethod("getDensity")
        private val modifierType = type("androidx.compose.ui.Modifier")
        private val rowScope = type("androidx.compose.foundation.layout.RowScopeInstance")
            .getField("INSTANCE").get(null)
        private val alignInRow = type("androidx.compose.foundation.layout.RowScope")
            .getMethod("align", modifierType, type("androidx.compose.ui.Alignment\$Vertical"))
        private val centerVertically = type("androidx.compose.ui.Alignment\$Companion")
            .getMethod("getCenterVertically")
            .invoke(type("androidx.compose.ui.Alignment").getField("Companion").get(null))
        private val size = type("androidx.compose.foundation.layout.SizeKt")
            .getMethod("size-VpY3zN4", modifierType, Float::class.javaPrimitiveType, Float::class.javaPrimitiveType)
        private val padding4 = runCatching {
            type("androidx.compose.foundation.layout.PaddingKt").getMethod(
                "padding-qDBjuR0",
                modifierType,
                Float::class.javaPrimitiveType,
                Float::class.javaPrimitiveType,
                Float::class.javaPrimitiveType,
                Float::class.javaPrimitiveType,
            )
        }.getOrNull()
        private val horizontalPadding = type("androidx.compose.foundation.layout.PaddingKt")
            .getMethod("padding-VpY3zN4", modifierType, Float::class.javaPrimitiveType, Float::class.javaPrimitiveType)
        private val function1Type = type("kotlin.jvm.functions.Function1")
        private val unitInstance = type("kotlin.Unit").getField("INSTANCE").get(null)
        private val canvas = type("androidx.compose.foundation.CanvasKt").getMethod(
            "Canvas",
            modifierType,
            function1Type,
            composerType,
            Int::class.javaPrimitiveType
        )

        private val drawScopeType = type("androidx.compose.ui.graphics.drawscope.DrawScope")
        private val getSizeMethod = drawScopeType.getMethod("getSize-NH-jbRc")
        private val getDrawContextMethod = drawScopeType.getMethod("getDrawContext")
        private val getComposeCanvasMethod = getDrawContextMethod.returnType.getMethod("getCanvas")
        private val androidCanvasKtMethod: Method? = runCatching {
            type("androidx.compose.ui.graphics.AndroidCanvas_androidKt")
                .getMethod("getNativeCanvas", getComposeCanvasMethod.returnType)
        }.getOrNull()
        private val colorKtToArgb: Method = type("androidx.compose.ui.graphics.ColorKt")
            .getMethod("toArgb-8_81llA", Long::class.javaPrimitiveType)

        private val fillInstance = type("androidx.compose.ui.graphics.drawscope.Fill").getField("INSTANCE").get(null)
        private val drawStyleType = type("androidx.compose.ui.graphics.drawscope.DrawStyle")
        private val colorFilterType = type("androidx.compose.ui.graphics.ColorFilter")
        private val drawScopeCompanion = drawScopeType.getField("Companion").get(null)
        private val defaultBlendMode = drawScopeCompanion.javaClass.getMethod("getDefaultBlendMode-0nO6VwU").invoke(drawScopeCompanion) as Int
        private val blendModeCompanion = type("androidx.compose.ui.graphics.BlendMode").getField("Companion").get(null)
        private val srcInBlendMode = blendModeCompanion.javaClass.getMethod("getSrcIn-0nO6VwU").invoke(blendModeCompanion) as Int
        private val colorType = type("androidx.compose.ui.graphics.Color")
        private val colorCompanion = colorType.getField("Companion").get(null)
        private val transparentColor = colorCompanion.javaClass.getMethod("getTransparent-0d7_KjU").invoke(colorCompanion) as Long
        private val drawRoundRectMethod = drawScopeType.getMethod(
            "drawRoundRect-u-Aw5IA",
            Long::class.javaPrimitiveType,
            Long::class.javaPrimitiveType,
            Long::class.javaPrimitiveType,
            Long::class.javaPrimitiveType,
            drawStyleType,
            Float::class.javaPrimitiveType,
            colorFilterType,
            Int::class.javaPrimitiveType,
        )
        private val drawCircleMethod = drawScopeType.getMethod(
            "drawCircle-VaOC9Bg",
            Long::class.javaPrimitiveType,
            Float::class.javaPrimitiveType,
            Long::class.javaPrimitiveType,
            Float::class.javaPrimitiveType,
            drawStyleType,
            colorFilterType,
            Int::class.javaPrimitiveType,
        )
        private var reported = false

        private fun buildFallbackRoamingPath(): Path = Path().apply {
            moveTo(0.98f, 10.13f)
            lineTo(0f, 10.13f)
            lineTo(0f, 0f)
            lineTo(3.1f, 0f)
            cubicTo(4.9f, 0f, 5.96f, 1.1f, 5.96f, 3.0f)
            cubicTo(5.96f, 4.6f, 5.0f, 5.7f, 3.6f, 6.1f)
            lineTo(6.05f, 10.12f)
            lineTo(4.3f, 10.12f)
            lineTo(2.1f, 6.2f)
            lineTo(1.97f, 6.2f)
            lineTo(1.97f, 10.13f)
            close()
        }

        private fun isSubIdRoaming(ctx: Context?, subId: Int): Boolean {
            if (ctx == null || subId <= 0) return false
            val now = SystemClock.uptimeMillis()
            val cached = subRoamingCache[subId]
            if (cached != null && now - cached.checkedAtMs < 1500L) {
                return cached.roaming
            }
            val roam = runCatching {
                val tm = ctx.getSystemService(TelephonyManager::class.java)
                tm?.createForSubscriptionId(subId)?.isNetworkRoaming == true
            }.getOrDefault(false)
            subRoamingCache[subId] = SubRoamingCacheEntry(roam, now)
            return roam
        }

        private fun resolveIsRoaming(dual: Any, oplusVm: Any?, hostCtx: Context?): Boolean {
            runCatching {
                val stackedVm = if (oplusVm != null && oplusVmStackedField != null && oplusVmStackedField.declaringClass.isInstance(oplusVm)) {
                    oplusVmStackedField.get(oplusVm)
                } else null
                if (stackedVm != null) {
                    if ((isRoamingVisibleMethod?.invoke(stackedVm) as? Boolean) == true) return true
                    if ((getRoamingMethod?.invoke(stackedVm) as? Boolean) == true) return true
                }
            }
            val priSub = runCatching { primarySubIdField?.getInt(dual) ?: -1 }.getOrDefault(-1)
            val secSub = runCatching { secondarySubIdField?.getInt(dual) ?: -1 }.getOrDefault(-1)
            return isSubIdRoaming(hostCtx, priSub) || isSubIdRoaming(hostCtx, secSub)
        }

        private fun extractNativeCanvas(drawScope: Any): Canvas? {
            return runCatching {
                val drawCtx = getDrawContextMethod.invoke(drawScope) ?: return null
                val composeCanvas = getComposeCanvasMethod.invoke(drawCtx) ?: return null
                (androidCanvasKtMethod?.invoke(null, composeCanvas) as? Canvas)
                    ?: (composeCanvas.javaClass.declaredFields.firstOrNull { it.name == "internalCanvas" }
                        ?.apply { isAccessible = true }?.get(composeCanvas) as? Canvas)
            }.getOrNull()
        }

        private fun packFloats(a: Float, b: Float): Long =
            (a.toRawBits().toLong() shl 32) or (b.toRawBits().toLong() and 0xffffffffL)

        private fun drawBar(
            drawScope: Any,
            level: Int,
            barIndex: Int,
            x: Float,
            y: Float,
            w: Float,
            h: Float,
            activeColor: Long,
        ) {
            val radius = w / 2f
            drawRoundRectMethod.invoke(
                drawScope,
                activeColor,
                packFloats(x, y),
                packFloats(w, h),
                packFloats(radius, radius),
                fillInstance,
                if (level >= barIndex) 1f else 0.3f,
                null,
                defaultBlendMode,
            )
        }

        private fun drawStacked(
            drawScope: Any,
            spec: BarsSpec,
            numberOfBars: Int,
            dual: Any,
            activeColor: Long,
            showRoaming: Boolean,
        ) {
            val densityScale = (getDensityMethod.invoke(drawScope) as Number).toFloat().coerceAtLeast(1f)
            val verticalPad = (barsVerticalPaddingDp * densityScale).roundToInt().toFloat()
            val horizontalPad = (spec.horizontalPaddingSp * densityScale).roundToInt().toFloat()
            val packedSize = getSizeMethod.invoke(drawScope) as Long
            val canvasW = Float.fromBits((packedSize ushr 32).toInt())
            val totalH = Float.fromBits((packedSize and 0xffffffffL).toInt())
            val barsTotalW = if (showRoaming) (spec.totalWidthSp * densityScale) else canvasW
            val barWidth = (barsTotalW - (numberOfBars - 1) * horizontalPad) / numberOfBars
            val secHeight = secondaryBarHeightDp * densityScale
            val baseHeight = spec.barBaseHeightSp * densityScale
            val levelInc = barsLevelIncrementDp * densityScale

            val priCell = primary.invoke(dual)!!
            val secCell = secondary.invoke(dual)!!
            val priLevels = levels.invoke(priCell) as Int
            val priLevel = getLevel.invoke(priCell) as Int
            val secLevels = levels.invoke(secCell) as Int
            val secLevel = getLevel.invoke(secCell) as Int

            var x = 0f
            for (barIdx in 1..numberOfBars) {
                val secY = totalH - secHeight
                if (barIdx <= secLevels) {
                    drawBar(drawScope, secLevel, barIdx, x, secY, barWidth, secHeight, activeColor)
                }
                if (barIdx <= priLevels) {
                    val priHeight = baseHeight + levelInc * (barIdx - 1)
                    val priY = secY - verticalPad - priHeight
                    drawBar(drawScope, priLevel, barIdx, x, priY, barWidth, priHeight, activeColor)
                }
                x += barWidth + horizontalPad
            }

            if (getShowExclamationMark.invoke(priCell) as Boolean) {
                val diam = exclamationDiameterDp * densityScale
                val rad = diam / 2f
                val stemH = exclamationHeightDp * densityScale
                val vSpace = exclamationVerticalSpacingDp * densityScale
                val totalExclH = vSpace + stemH + diam
                val centerX = barsTotalW - (exclamationHorizontalOffsetDp * densityScale)
                val dotCenterY = totalH - rad
                val cutoutRadius = exclamationCutoutRadiusDp * densityScale
                drawCircleMethod.invoke(
                    drawScope,
                    transparentColor,
                    cutoutRadius,
                    packFloats(centerX, totalH - totalExclH / 2f),
                    1f,
                    fillInstance,
                    null,
                    srcInBlendMode,
                )
                drawRoundRectMethod.invoke(
                    drawScope,
                    activeColor,
                    packFloats(centerX - rad, totalH - totalExclH),
                    packFloats(diam, stemH),
                    packFloats(rad, rad),
                    fillInstance,
                    1f,
                    null,
                    defaultBlendMode,
                )
                drawCircleMethod.invoke(
                    drawScope,
                    activeColor,
                    rad,
                    packFloats(centerX, dotCenterY),
                    1f,
                    fillInstance,
                    null,
                    defaultBlendMode,
                )
            }

            if (showRoaming) {
                val nativeCanvas = extractNativeCanvas(drawScope)
                if (nativeCanvas != null) {
                    val argb = (colorKtToArgb.invoke(null, activeColor) as Number).toInt()
                    roamingPaint.color = argb
                    val targetH = roamingHeightDp * densityScale
                    val scale = targetH / roamingViewportH
                    val roamX = barsTotalW + roamingSpacingDp * densityScale
                    val roamY = ((totalH - targetH) * 0.5f) + (roamingTopOffsetDp * 0.5f * densityScale)
                    val save = nativeCanvas.save()
                    nativeCanvas.translate(roamX, roamY)
                    nativeCanvas.scale(scale, scale)
                    nativeCanvas.drawPath(roamingVectorPath, roamingPaint)
                    nativeCanvas.restoreToCount(save)
                }
            }
        }

        private fun makeDrawCallback(spec: BarsSpec, bars: Int, dual: Any, activeColor: Long, showRoaming: Boolean): Any =
            Proxy.newProxyInstance(loader, arrayOf(function1Type)) { proxy, method, args ->
                when (method.name) {
                    "invoke" -> {
                        drawStacked(args!![0]!!, spec, bars, dual, activeColor, showRoaming)
                        unitInstance
                    }
                    "equals" -> proxy === args?.firstOrNull()
                    "hashCode" -> System.identityHashCode(proxy)
                    "toString" -> "StackedMobileSignalDraw"
                    else -> null
                }
            }

        fun render(args: Array<Any?>, composer: Any) {
            val dual = args[0]!!
            val oplusVm = args.getOrNull(1)
            val bars = maxOf(
                levels.invoke(primary.invoke(dual)) as Int,
                levels.invoke(secondary.invoke(dual)) as Int
            ) - 1
            val spec = if (bars == 5) fiveBars else fourBars
            var hostCtx: Context? = AospPanelsBridge.hostApplicationContext()
            if (viewLocal != null) {
                runCatching {
                    val hostView = consume.invoke(composer, viewLocal) as? View
                    if (hostCtx == null) hostCtx = hostView?.context
                    val composeHost = hostView?.parent as? View
                    val lp = composeHost?.layoutParams
                    if (composeHost != null && lp != null) {
                        val minSafePx = (14f * composeHost.resources.displayMetrics.density).roundToInt()
                        if (lp.height in 1 until minSafePx) {
                            lp.height = ViewGroup.LayoutParams.WRAP_CONTENT
                            composeHost.layoutParams = lp
                        }
                    }
                }
            }
            val showRoaming = resolveIsRoaming(dual, oplusVm, hostCtx)
            val aligned = alignInRow.invoke(rowScope, args[4], centerVertically)
            val spaced = if (padding4 != null) {
                padding4.invoke(null, aligned, 0.75f, 0f, 2.0f, 0f)
            } else {
                horizontalPadding.invoke(null, aligned, 1.5f, 0f)
            }
            val compactW = if (showRoaming) {
                spec.totalWidthSp + roamingSpacingDp + roamingWidthDp
            } else {
                spec.totalWidthSp
            }
            val compactH = iconHeightDp
            val modifier = size.invoke(null, spaced, compactW, compactH)
            val colorLong = (args[2] as Number).toLong()
            canvas.invoke(null, modifier, makeDrawCallback(spec, bars, dual, colorLong, showRoaming), composer, 0)
            if (!reported) {
                reported = true
                HookLog.i(TAG, "Pure Kotlin AOSP stacked signal active ($bars bars, roaming=$showRoaming)")
            }
        }
    }
}
