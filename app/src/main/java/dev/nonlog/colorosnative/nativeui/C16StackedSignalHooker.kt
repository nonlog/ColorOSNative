package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.SharedPreferences
import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.ViewGroup
import kotlin.math.roundToInt
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.InvocationTargetException
import java.lang.reflect.Proxy
import java.util.concurrent.CopyOnWriteArrayList

/**
 * ColorOS 17 fixed AOSP/C16 dual-SIM stacked signal hooker.
 *
 * ColorOS 17 Dual-SIM Stacked Signal renderer:
 * On ColorOS 17 devices whose StatusBarFeatureOption.isSignalMobileIconDefaultParallel() is true
 * (e.g. OnePlus 12 CPH2573), OplusMobileIconsInteractorExImpl.isStackableMode() emits false when
 * Settings.System "signal_icon_display_mode" == 0, so SystemUI renders two side-by-side signal
 * icons and never enters OplusStackedMobileIconLayoutStrategy.SignalIcon-cf5BqRc.
 *
 * This hooker:
 * 1) Forces OplusMobileIconsInteractorExImpl.isStackableMode() to emit true (reactively via
 *    SystemUI's own MutableStateFlow) and StatusBarFeatureOption.isSignalMobileIconDefaultParallel()
 *    to return false whenever C16_STACKED_SIGNAL is enabled.
 * 2) Replaces OplusStackedMobileIconLayoutStrategy.SignalIcon-* drawing with the C16 AOSP
 *    stacked signal Canvas renderer (pure Kotlin).
 */
internal object C16StackedSignalHooker {
    private const val TAG = "ColorOSNative-Signal"
    private const val PREFIX = "com.android.systemui.statusbar.pipeline.shared.ui.composable."

    private data class StackableOverride(
        val overrideFlow: Any,
        val originalFlow: Any?,
        val setValue: java.lang.reflect.Method,
        val getValue: java.lang.reflect.Method?,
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
        hookStackedSignalRenderer(loader)
        hookSignalTypeLeftOrder(loader)
        hookSuppressStackedActivityArrows(loader)
    }

    private fun suppressActivityArrowsEnabled(): Boolean =
        enabled() || ModuleRuntime.getBool(PrefKeys.AOSP_STATUS_BAR_ICONS, false)

    private val signalRenderActive = ThreadLocal<Boolean>()

    private fun hookSuppressStackedActivityArrows(loader: ClassLoader) {
        runCatching {
            listOf(
                "com.oplus.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModelImpl",
                "com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.let { vmClass ->
                    vmClass.declaredMethods.firstOrNull {
                        it.name == "getActivityContainerVisible" && it.parameterCount == 0 && !java.lang.reflect.Modifier.isAbstract(it.modifiers)
                    }?.let { m ->
                        ModuleRuntime.hookFast("c16-signal:no-activity-container:${vmClass.simpleName}", m, XposedInterface.Hooker { chain ->
                            if (suppressActivityArrowsEnabled()) false else chain.proceed()
                        })
                        ModuleRuntime.deoptimize(m)
                    }
                    vmClass.declaredMethods.firstOrNull {
                        it.name == "getActivityIndicatorIconResId" && it.parameterCount == 0 && !java.lang.reflect.Modifier.isAbstract(it.modifiers)
                    }?.let { m ->
                        ModuleRuntime.hookFast("c16-signal:no-activity-res:${vmClass.simpleName}", m, XposedInterface.Hooker { chain ->
                            if (suppressActivityArrowsEnabled()) 0 else chain.proceed()
                        })
                        ModuleRuntime.deoptimize(m)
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
                        mobileVmClass.declaredMethods.firstOrNull { it.name == mName && it.parameterCount == 0 }?.let { m ->
                            ModuleRuntime.hookFast("c16-signal:mobile-vm-$mName", m, XposedInterface.Hooker { chain ->
                                if (suppressActivityArrowsEnabled()) falseFlow else chain.proceed()
                            })
                            ModuleRuntime.deoptimize(m)
                        }
                    }
                }
            }
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants",
                loader
            )?.let { ccClass ->
                ccClass.declaredMethods.filter {
                    it.name.contains("ShouldShowActivityConfig", ignoreCase = true) &&
                        it.returnType == Boolean::class.javaPrimitiveType
                }.forEach { m ->
                    ModuleRuntime.hookFast("c16-signal:no-conn-activity:${m.name}", m, XposedInterface.Hooker { chain ->
                        if (suppressActivityArrowsEnabled()) false else chain.proceed()
                    })
                    ModuleRuntime.deoptimize(m)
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
                ModuleRuntime.hookFast("c16-signal:default-parallel", method, XposedInterface.Hooker { chain ->
                    if (enabled()) false else chain.proceed()
                })
                ModuleRuntime.deoptimize(method)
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
            ModuleRuntime.deoptimize(method)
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
                    it.name.startsWith("SignalIcon-") && it.parameterCount == 7 && !java.lang.reflect.Modifier.isAbstract(it.modifiers)
                }.forEach { method ->
                    ModuleRuntime.deoptimize(method)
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
                ?.forEach { ModuleRuntime.deoptimize(it) }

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

            ModuleRuntime.hookFast("c16-signal:strategy-left-force", getStrategyMethod, XposedInterface.Hooker { chain ->
                if (signalTypeLeftEnabled()) bigTypeInstance else chain.proceed()
            })
            ModuleRuntime.deoptimize(getStrategyMethod)

            Reflect.findClassIfExists(PREFIX + "OplusStackedMobileIconKt", loader)?.declaredMethods
                ?.filter { it.name == "OplusStackedMobileIcon" }
                ?.forEach { ModuleRuntime.deoptimize(it) }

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
            ModuleRuntime.deoptimize(stackedMobileIconMethod)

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
            ModuleRuntime.deoptimize(signalDefaultMethod)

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
            ModuleRuntime.deoptimize(networkTypeTextMethod)
            HookLog.i(TAG, "Installed 5G / network-type left-of-signal Compose order hook")
        }.onFailure {
            HookLog.w(TAG, "5G left-of-signal hook unavailable", it)
        }
    }

    private class LeftOrderComposeHelper(private val loader: ClassLoader) {
        private fun type(name: String) = Reflect.findClass(name, loader)
        private val composerType = type("androidx.compose.runtime.Composer")
        val startReplaceGroup: java.lang.reflect.Method =
            composerType.getMethod("startReplaceGroup", Int::class.javaPrimitiveType)
        val endReplaceGroup: java.lang.reflect.Method =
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

        private val fourBars = BarsSpec(totalWidthSp = 15.5f, horizontalPaddingSp = 1.85f, barBaseHeightSp = 3.4f)
        private val fiveBars = BarsSpec(totalWidthSp = 18.0f, horizontalPaddingSp = 1.5f, barBaseHeightSp = 2.8f)

        private val textUnitKt = type("androidx.compose.ui.unit.TextUnitKt")
        private val getSpFloat = textUnitKt.getMethod("getSp", Float::class.javaPrimitiveType)
        private fun sp(v: Float): Long = getSpFloat.invoke(null, v) as Long

        private val iconHeightSp = sp(12f)
        private val barsVerticalPaddingSp = sp(1.4f)
        private val barsLevelIncrementSp = sp(1.4f)
        private val secondaryBarHeightSp = sp(2.5f)
        private val exclamationDiameterSp = sp(1.5f)
        private val exclamationHeightSp = sp(4.5f)
        private val exclamationVerticalSpacingSp = sp(1f)
        private val exclamationHorizontalOffsetSp = sp(1f)
        private val exclamationCutoutRadiusSp = sp(5f)

        private val dualType = type("com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim")
        private val primary = dualType.getMethod("getPrimary")
        private val secondary = dualType.getMethod("getSecondary")
        private val cellType = primary.returnType
        private val levels = cellType.getMethod("getNumberOfLevels")
        private val getLevel = cellType.getMethod("getLevel")
        private val getShowExclamationMark = cellType.getMethod("getShowExclamationMark")

        private val composerType = type("androidx.compose.runtime.Composer")
        private val consume = composerType.getMethod("consume", type("androidx.compose.runtime.CompositionLocal"))
        private val densityLocal = type("androidx.compose.ui.platform.CompositionLocalsKt")
            .getMethod("getLocalDensity").invoke(null)
        private val viewLocal = runCatching {
            type("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt")
                .getMethod("getLocalView").invoke(null)
        }.getOrNull()
        private val toDp = type("androidx.compose.ui.unit.FontScaling")
            .getMethod("toDp-GaN1DYA", Long::class.javaPrimitiveType)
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
        private val toPxMethod = type("androidx.compose.ui.unit.Density").getMethod("toPx--R2X_6o", Long::class.javaPrimitiveType)
        private val roundToPxMethod = type("androidx.compose.ui.unit.Density").getMethod("roundToPx--R2X_6o", Long::class.javaPrimitiveType)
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
        private val colorCopy = colorType.getMethod(
            "copy-wmQWz5c",
            Long::class.javaPrimitiveType,
            Float::class.javaPrimitiveType,
            Float::class.javaPrimitiveType,
            Float::class.javaPrimitiveType,
            Float::class.javaPrimitiveType,
        )
        private val colorRed = colorType.getMethod("getRed-impl", Long::class.javaPrimitiveType)
        private val colorGreen = colorType.getMethod("getGreen-impl", Long::class.javaPrimitiveType)
        private val colorBlue = colorType.getMethod("getBlue-impl", Long::class.javaPrimitiveType)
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

        private fun packFloats(a: Float, b: Float): Long =
            (a.toRawBits().toLong() shl 32) or (b.toRawBits().toLong() and 0xffffffffL)

        private fun withAlpha(color: Long, alpha: Float): Long {
            val r = colorRed.invoke(null, color) as Float
            val g = colorGreen.invoke(null, color) as Float
            val b = colorBlue.invoke(null, color) as Float
            return colorCopy.invoke(null, color, alpha, r, g, b) as Long
        }

        private fun drawBar(
            drawScope: Any,
            level: Int,
            barIndex: Int,
            x: Float,
            y: Float,
            w: Float,
            h: Float,
            activeColor: Long,
            dimColor: Long,
        ) {
            val radius = w / 2f
            drawRoundRectMethod.invoke(
                drawScope,
                if (level >= barIndex) activeColor else dimColor,
                packFloats(x, y),
                packFloats(w, h),
                packFloats(radius, radius),
                fillInstance,
                1f,
                null,
                defaultBlendMode,
            )
        }

        private fun drawStacked(drawScope: Any, spec: BarsSpec, numberOfBars: Int, dual: Any, activeColor: Long) {
            val verticalPad = (roundToPxMethod.invoke(drawScope, barsVerticalPaddingSp) as Int).toFloat()
            val horizontalPad = (roundToPxMethod.invoke(drawScope, sp(spec.horizontalPaddingSp)) as Int).toFloat()
            val packedSize = getSizeMethod.invoke(drawScope) as Long
            val totalW = Float.fromBits((packedSize ushr 32).toInt())
            val totalH = Float.fromBits((packedSize and 0xffffffffL).toInt())
            val barWidth = (totalW - (numberOfBars - 1) * horizontalPad) / numberOfBars
            val secHeight = toPxMethod.invoke(drawScope, secondaryBarHeightSp) as Float
            val baseHeight = toPxMethod.invoke(drawScope, sp(spec.barBaseHeightSp)) as Float
            val levelInc = toPxMethod.invoke(drawScope, barsLevelIncrementSp) as Float
            val dimColor = withAlpha(activeColor, 0.3f)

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
                    drawBar(drawScope, secLevel, barIdx, x, secY, barWidth, secHeight, activeColor, dimColor)
                }
                if (barIdx <= priLevels) {
                    val priHeight = baseHeight + levelInc * (barIdx - 1)
                    val priY = secY - verticalPad - priHeight
                    drawBar(drawScope, priLevel, barIdx, x, priY, barWidth, priHeight, activeColor, dimColor)
                }
                x += barWidth + horizontalPad
            }

            if (getShowExclamationMark.invoke(priCell) as Boolean) {
                val diam = toPxMethod.invoke(drawScope, exclamationDiameterSp) as Float
                val rad = diam / 2f
                val stemH = toPxMethod.invoke(drawScope, exclamationHeightSp) as Float
                val vSpace = toPxMethod.invoke(drawScope, exclamationVerticalSpacingSp) as Float
                val totalExclH = vSpace + stemH + diam
                val centerX = totalW - (toPxMethod.invoke(drawScope, exclamationHorizontalOffsetSp) as Float)
                val dotCenterY = totalH - rad
                val cutoutRadius = toPxMethod.invoke(drawScope, exclamationCutoutRadiusSp) as Float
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
        }

        private fun makeDrawCallback(spec: BarsSpec, bars: Int, dual: Any, activeColor: Long): Any =
            Proxy.newProxyInstance(loader, arrayOf(function1Type)) { proxy, method, args ->
                when (method.name) {
                    "invoke" -> {
                        drawStacked(args!![0]!!, spec, bars, dual, activeColor)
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
            val bars = maxOf(
                levels.invoke(primary.invoke(dual)) as Int,
                levels.invoke(secondary.invoke(dual)) as Int
            ) - 1
            val spec = if (bars == 5) fiveBars else fourBars
            if (viewLocal != null) {
                runCatching {
                    val hostView = consume.invoke(composer, viewLocal) as? View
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
            val density = consume.invoke(composer, densityLocal)
            val aligned = alignInRow.invoke(rowScope, args[4], centerVertically)
            val spaced = if (padding4 != null) {
                padding4.invoke(null, aligned, 0.5f, 0f, 2.25f, 0f)
            } else {
                horizontalPadding.invoke(null, aligned, 1.8f, 0f)
            }
            val compactW = (toDp.invoke(density, sp(spec.totalWidthSp)) as Number).toFloat()
            val compactH = (toDp.invoke(density, iconHeightSp) as Number).toFloat()
            val modifier = size.invoke(null, spaced, compactW, compactH)
            val colorLong = (args[2] as Number).toLong()
            canvas.invoke(null, modifier, makeDrawCallback(spec, bars, dual, colorLong), composer, 0)
            if (!reported) {
                reported = true
                HookLog.i(TAG, "Pure Kotlin AOSP stacked signal active ($bars bars)")
            }
        }
    }
}
