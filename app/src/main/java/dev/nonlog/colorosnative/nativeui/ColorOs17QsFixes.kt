package dev.nonlog.colorosnative.nativeui

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Context
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.view.animation.PathInterpolator
import dev.nonlog.colorosnative.R
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.ref.WeakReference
import java.lang.reflect.Constructor
import java.lang.reflect.Executable
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.util.Collections
import java.util.WeakHashMap
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.abs

/**
 * ColorOS 17 Android 17 M3 Expressive fixes for AOSP Quick Settings (`QSFragmentCompose`):
 * 1. Stamps `QSTile.State.spec` from `TileViewModel.spec` so Oplus tiles never lose their tile spec.
 * 2. Replaces ColorOS Oplus QS tile icons with authentic `marble` (Evolution X 12.4 Android 17) `<vector>` drawables.
 * 3. Hides engineering build string `"17 (CP2A.260605.016)"` in Expanded QS (`BuildNumberViewModel`).
 * 4. Unlocks `ScrimController.isBlurCurrentlySupported` when cross-window blur is active.
 * 5. Restores 1:1 `marble` Android 17 Notification Shade & Control Center enter/exit motion, velocity
 *    continuity, and `FlingAnimationUtils` physics across BOTH Unlocked (`mBarState == 0`) and
 *    Lockscreen (`mBarState == 1`) without `OplusSpringAnimation`, `getSuitableSpeed` 3000px/s clamps,
 *    `PanelExpandedFraction` 120f blur-lag springs, or Lockscreen `200f/0.6f` spring fights.
 */
internal object ColorOs17QsFixes {
    private const val TAG = "ColorOSNative-QSIcons"

    @Volatile private var modResCache: Resources? = null
    @Volatile private var cachedSbGetStateMethod: Method? = null
    @Volatile private var latestNpvcRef: WeakReference<Any>? = null
    @Volatile private var latestShadeControllerRef: WeakReference<Any>? = null
    @Volatile private var shadeWatchActive: Boolean = false
    @Volatile private var shadeOpenBaselineTopActivity: String = ""
    @Volatile private var shadeOpenBaselineTaskId: Int = -1
    @Volatile private var shadeOpenBaselineAtUptimeMs: Long = 0L
    @Volatile private var atmGetInstanceMethod: Method? = null
    @Volatile private var atmInstanceGetTasksMethod: Method? = null
    @Volatile private var atmGetServiceMethod: Method? = null
    @Volatile private var atmGetTasksMethod: Method? = null
    @Volatile private var atmHandlesResolved: Boolean = false
    @Volatile private var customRowShadeCtrlLazyField: Field? = null
    @Volatile private var latestCustomRowMgrRef: WeakReference<Any>? = null
    private val drawableStateCache = ConcurrentHashMap<Int, Drawable.ConstantState>()
    @Volatile private var cachedComposeEffectKey1: Int = 0
    @Volatile private var cachedComposeEffectVal1: Long? = null
    @Volatile private var cachedComposeEffectKey2: Int = 0
    @Volatile private var cachedComposeEffectVal2: Long? = null
    @Volatile private var cachedNarrowScreen: Boolean = false
    @Volatile private var cachedNarrowScreenAtMs: Long = 0L
    private val touchResponseInterpolator = PathInterpolator(0.3f, 0f, 0.1f, 1f)

    private fun isNarrowScreenFast(): Boolean {
        val now = android.os.SystemClock.uptimeMillis()
        if (now - cachedNarrowScreenAtMs < 1000L) return cachedNarrowScreen
        val sw = AospPanelsBridge.hostApplicationContext()?.resources?.configuration?.screenWidthDp ?: 411
        val narrow = sw < 385
        cachedNarrowScreen = narrow
        cachedNarrowScreenAtMs = now
        return narrow
    }

    fun install(loader: ClassLoader) {
        installTileViewModelSpecStamp(loader)
        installQsDualTargetAndCellularLabelFix(loader)
        installQsTileIconReplacement(loader)
        installQsSurfaceEffectPaletteFix(loader)
        installQsBuildNumberSuppression(loader)
        installShadeBlurSupportFix(loader)
        installOplusNotificationScrimSuppression(loader)
        installQsAndShadeMotionFix(loader)
        installQsDetailDialogShadeHoldGuard(loader)
        installExternalActivityLaunchShadeAutoCollapse(loader)
        installQsTileLabelFitFix(loader)
        installQsPagerEdgeClipFix(loader)
    }

    internal fun onShadeDecorOpenChanged(open: Boolean) {
        if (open) {
            val snap = queryForegroundTopTask()
            shadeOpenBaselineTaskId = snap?.first ?: -1
            shadeOpenBaselineTopActivity = snap?.second ?: ""
            shadeOpenBaselineAtUptimeMs = android.os.SystemClock.uptimeMillis()
            shadeWatchActive = true
        } else {
            shadeWatchActive = false
            shadeOpenBaselineTaskId = -1
            shadeOpenBaselineTopActivity = ""
            shadeOpenBaselineAtUptimeMs = 0L
        }
    }

    private fun queryForegroundTopTask(): Pair<Int, String>? {
        return runCatching {
            if (!atmHandlesResolved) {
                synchronized(this) {
                    if (!atmHandlesResolved) {
                        val atmCls = Class.forName("android.app.ActivityTaskManager")
                        runCatching {
                            val getInst = atmCls.getMethod("getInstance").apply { isAccessible = true }
                            val inst = getInst.invoke(null)
                            if (inst != null) {
                                atmGetInstanceMethod = getInst
                                atmInstanceGetTasksMethod = inst.javaClass.methods.firstOrNull {
                                    it.name == "getTasks" && it.parameterCount == 1 &&
                                        it.parameterTypes[0] == Int::class.javaPrimitiveType
                                }?.apply { isAccessible = true }
                            }
                        }
                        runCatching {
                            val getSvc = atmCls.getMethod("getService").apply { isAccessible = true }
                            val svc = getSvc.invoke(null)
                            if (svc != null) {
                                atmGetServiceMethod = getSvc
                                atmGetTasksMethod = svc.javaClass.methods.firstOrNull {
                                    it.name == "getTasks" && it.parameterCount >= 1 &&
                                        it.parameterTypes[0] == Int::class.javaPrimitiveType
                                }?.apply { isAccessible = true }
                            }
                        }
                        atmHandlesResolved = true
                    }
                }
            }
            var tasks: List<*>? = runCatching {
                val inst = atmGetInstanceMethod?.invoke(null)
                val m = atmInstanceGetTasksMethod
                if (inst != null && m != null) m.invoke(inst, 1) as? List<*> else null
            }.getOrNull()
            if (tasks.isNullOrEmpty()) {
                tasks = runCatching {
                    val svc = atmGetServiceMethod?.invoke(null) ?: return@runCatching null
                    val gm = atmGetTasksMethod ?: return@runCatching null
                    val args = Array<Any?>(gm.parameterCount) { idx ->
                        when (idx) {
                            0 -> 1
                            else -> when (gm.parameterTypes[idx]) {
                                Boolean::class.javaPrimitiveType -> false
                                Int::class.javaPrimitiveType -> 0
                                else -> null
                            }
                        }
                    }
                    gm.invoke(svc, *args) as? List<*>
                }.getOrNull()
            }
            val first = tasks?.firstOrNull() as? android.app.ActivityManager.RunningTaskInfo ?: return null
            val comp = first.topActivity ?: first.baseActivity ?: return null
            first.taskId to comp.flattenToShortString()
        }.getOrNull()
    }

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    private fun findHierarchyMethod(startClass: Class<*>?, name: String, paramCount: Int): Method? {
        var cur = startClass
        while (cur != null && cur != Any::class.java) {
            cur.declaredMethods.firstOrNull { it.name == name && it.parameterCount == paramCount }?.let { return it }
            cur = cur.superclass
        }
        return null
    }

    private fun installTileViewModelSpecStamp(loader: ClassLoader) {
        runCatching {
            val vmClass = Reflect.findClassIfExists(
                "com.android.systemui.qs.panels.ui.viewmodel.TileViewModel",
                loader
            ) ?: return
            val stateClass = Reflect.findClassIfExists(
                "com.android.systemui.plugins.qs.QSTile\$State",
                loader
            ) ?: return
            val specField: Field = stateClass.getField("spec").apply { isAccessible = true }
            val getSpecMethod = vmClass.declaredMethods.firstOrNull {
                it.name == "getSpec" && it.parameterCount == 0
            } ?: return
            val getCurrentStateMethod = vmClass.declaredMethods.firstOrNull {
                it.name == "getCurrentState" && it.parameterCount == 0
            } ?: return

            ModuleRuntime.hookFast("panels:cos17-qs-stamp-spec", getCurrentStateMethod, XposedInterface.Hooker { chain ->
                val state = chain.proceed() ?: return@Hooker null
                if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker state
                runCatching {
                    val existing = specField.get(state) as? String
                    if (existing.isNullOrBlank()) {
                        val tileSpecObj = getSpecMethod.invoke(chain.thisObject)
                        val resolved = (tileSpecObj?.javaClass?.methods?.firstOrNull {
                            it.name == "getSpec" && it.parameterCount == 0
                        }?.invoke(tileSpecObj) as? String) ?: tileSpecObj?.toString()
                        if (!resolved.isNullOrBlank()) {
                            specField.set(state, resolved)
                        }
                    }
                }
                state
            })
        }.onFailure {
            HookLog.w(TAG, "TileViewModel spec stamp skipped", it)
        }
    }

    private fun installQsTileIconReplacement(loader: ClassLoader) {
        runCatching {
            val stateClass = Reflect.findClassIfExists(
                "com.android.systemui.plugins.qs.QSTile\$State",
                loader
            ) ?: return
            val tileUiStateKt = Reflect.findClassIfExists(
                "com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt",
                loader
            ) ?: return
            val drawableIconClass = Reflect.findClassIfExists(
                "com.android.systemui.qs.tileimpl.QSTileImpl\$DrawableIcon",
                loader
            ) ?: return
            val drawableIconCtor: Constructor<*> = drawableIconClass.getConstructor(Drawable::class.java).apply {
                isAccessible = true
            }

            val specField: Field = stateClass.getField("spec").apply { isAccessible = true }
            val stateField: Field = stateClass.getField("state").apply { isAccessible = true }
            val iconField: Field = stateClass.getField("icon").apply { isAccessible = true }
            val labelField: Field? = runCatching {
                stateClass.getField("label").apply { isAccessible = true }
            }.getOrNull()
            val iconSupplierField: Field? = runCatching {
                stateClass.getField("iconSupplier").apply { isAccessible = true }
            }.getOrNull()
            val secondaryLabelField: Field? = runCatching {
                stateClass.getField("secondaryLabel").apply { isAccessible = true }
            }.getOrNull()
            val copyMethod = stateClass.getMethod("copy")

            val toIconProvider = tileUiStateKt.declaredMethods.firstOrNull {
                it.name == "toIconProvider" && it.parameterCount == 1 && it.parameterTypes[0] == stateClass
            } ?: return

            // TileKt.java:1281,1297 calls TileUiStateKt.toIconProvider without inlining; never deoptimize
            // the 700-line TileKt.Tile composable so all 16 tiles render in AOT/JIT code at 120 FPS.
            Reflect.findClassIfExists(
                "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt\$Tile\$3\$icon\$2\$1\$1",
                loader
            )?.declaredMethods?.filter { it.name == "emit" }?.forEach { deoptimizeSafe(it) }

            val cachedProviders = ConcurrentHashMap<Int, Any>()
            ModuleRuntime.hookFast("panels:cos17-qs-tile-icons", toIconProvider, XposedInterface.Hooker { chain ->
                if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                val rawState = chain.getArg(0) ?: return@Hooker chain.proceed()

                val rawSpec = (runCatching { specField.get(rawState) as? String }.getOrNull())?.lowercase()?.trim().orEmpty()
                val labelText = (runCatching { labelField?.get(rawState) as? CharSequence }.getOrNull())
                    ?.toString()?.lowercase()?.trim().orEmpty()
                val tileState = runCatching { stateField.getInt(rawState) }.getOrDefault(1)
                val secondary = (runCatching { secondaryLabelField?.get(rawState) as? CharSequence }.getOrNull())
                    ?.toString().orEmpty()

                val resId = resolveMarbleQsIconRes(rawSpec, labelText, tileState, secondary) ?: return@Hooker chain.proceed()
                cachedProviders[resId]?.let { return@Hooker it }

                val ctx = AospPanelsBridge.hostApplicationContext() ?: return@Hooker chain.proceed()
                val drawable = loadModuleDrawable(ctx, resId) ?: return@Hooker chain.proceed()
                val iconObj = runCatching { drawableIconCtor.newInstance(drawable) }.getOrNull()
                    ?: return@Hooker chain.proceed()

                val copied = runCatching { copyMethod.invoke(rawState) }.getOrNull() ?: return@Hooker chain.proceed()
                iconField.set(copied, iconObj)
                iconSupplierField?.set(copied, null)
                val provider = chain.proceed(arrayOf(copied))
                if (provider != null) {
                    cachedProviders[resId] = provider
                }
                provider
            })
            HookLog.i(TAG, "Installed Android 17 marble QS tile icon replacement hook (25+ tile types)")
        }.onFailure {
            HookLog.w(TAG, "QS tile icon replacement hook skipped", it)
        }
    }

    /**
     * Replaces ColorOS's mis-mapped `datepicker_default_pressed_text_color_material_*` resource IDs
     * inside `com.android.compose.theme.AndroidColorScheme` (`surfaceEffect1` & `surfaceEffect2`) with
     * `marble`'s authentic Android 17 M3 Expressive tile capsule & inactive dual-target icon colors
     * (`#1C2329` capsule body + `#353E46` inactive circle over `ShadeBackdrop`, never `#0A0B0D` pure black),
     * while keeping `TileDefaults.activeDualTargetTileColors`'s left-square `MaterialTheme.colorScheme.primary`
     * highlight 100% intact.
     */
    private fun installQsSurfaceEffectPaletteFix(loader: ClassLoader) {
        runCatching {
            val schemeClass = Reflect.findClassIfExists(
                "com.android.compose.theme.AndroidColorScheme",
                loader
            ) ?: return
            val companionClass = Reflect.findClassIfExists(
                "com.android.compose.theme.AndroidColorScheme\$Companion",
                loader
            )
            val colorKtClass = Reflect.findClassIfExists(
                "androidx.compose.ui.graphics.ColorKt",
                loader
            ) ?: return
            val toComposeColor = colorKtClass.declaredMethods.firstOrNull {
                it.name == "Color" && it.parameterCount == 1 && it.parameterTypes[0] == Int::class.javaPrimitiveType
            }?.apply { isAccessible = true } ?: return

            val effect1Field = runCatching {
                schemeClass.getDeclaredField("surfaceEffect1").apply { isAccessible = true }
            }.getOrNull()
            val effect2Field = runCatching {
                schemeClass.getDeclaredField("surfaceEffect2").apply { isAccessible = true }
            }.getOrNull()

            fun composeColor1(ctx: Context): Long? {
                val argb = AospPanelsBridge.resolveMarbleQsSurfaceEffect1(ctx)
                val cached = cachedComposeEffectVal1
                if (cached != null && cachedComposeEffectKey1 == argb) return cached
                return (runCatching { toComposeColor.invoke(null, argb) as? Long }.getOrNull())?.also {
                    cachedComposeEffectKey1 = argb
                    cachedComposeEffectVal1 = it
                }
            }

            fun composeColor2(ctx: Context): Long? {
                val argb = AospPanelsBridge.resolveMarbleQsSurfaceEffect2(ctx)
                val cached = cachedComposeEffectVal2
                if (cached != null && cachedComposeEffectKey2 == argb) return cached
                return (runCatching { toComposeColor.invoke(null, argb) as? Long }.getOrNull())?.also {
                    cachedComposeEffectKey2 = argb
                    cachedComposeEffectVal2 = it
                }
            }

            var companionHooked = false
            companionClass?.declaredMethods?.firstOrNull {
                it.name == "invoke" && it.parameterCount == 1 && Context::class.java.isAssignableFrom(it.parameterTypes[0])
            }?.let { invokeMethod ->
                if (effect1Field != null && effect2Field != null) {
                    companionHooked = ModuleRuntime.hookFast("panels:cos17-qs-scheme-invoke", invokeMethod, XposedInterface.Hooker { chain ->
                        val scheme = chain.proceed() ?: return@Hooker null
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker scheme
                        val ctx = (chain.getArg(0) as? Context)
                            ?: AospPanelsBridge.hostApplicationContext()
                            ?: return@Hooker scheme
                        runCatching {
                            val c1 = composeColor1(ctx)
                            val c2 = composeColor2(ctx)
                            if (c1 != null) effect1Field.setLong(scheme, c1)
                            if (c2 != null) effect2Field.setLong(scheme, c2)
                        }
                        scheme
                    })
                }
            }

            // Only install per-call getter hooks as fallback if AndroidColorScheme$Companion.invoke field mutation wasn't bound
            if (!companionHooked) {
                schemeClass.declaredMethods.firstOrNull {
                    it.name.startsWith("getSurfaceEffect1") && it.parameterCount == 0 && it.returnType == Long::class.javaPrimitiveType
                }?.let { getter1 ->
                    ModuleRuntime.hookFast("panels:cos17-qs-surface-effect1", getter1, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val ctx = AospPanelsBridge.hostApplicationContext() ?: return@Hooker chain.proceed()
                        composeColor1(ctx) ?: chain.proceed()
                    })
                }

                schemeClass.declaredMethods.firstOrNull {
                    it.name.startsWith("getSurfaceEffect2") && it.parameterCount == 0 && it.returnType == Long::class.javaPrimitiveType
                }?.let { getter2 ->
                    ModuleRuntime.hookFast("panels:cos17-qs-surface-effect2", getter2, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val ctx = AospPanelsBridge.hostApplicationContext() ?: return@Hooker chain.proceed()
                        composeColor2(ctx) ?: chain.proceed()
                    })
                }
            }
            HookLog.i(TAG, "Installed marble AndroidColorScheme surfaceEffect1/surfaceEffect2 QS tile palette hook (companionField=$companionHooked)")
        }.onFailure {
            HookLog.w(TAG, "AndroidColorScheme QS tile palette hook skipped", it)
        }
    }

    /**
     * 1. Restricts dual-target split QS tile rendering (`handlesSecondaryClick` / `dualTarget`) strictly to
     *    `marble`'s 4 split tiles (`wifi`/`internet`, `bt`/`bluetooth`, `cell`/`cellular`, `dnd`/`modes`),
     *    so single-action toggles (`Torch`, `Hotspot`, `Location`, `Auto-rotate`, `Aeroplane mode`, etc.)
     *    render as clean unsplit capsules when inactive and full primary rounded-rects when active.
     * 2. Restores `marble` Android 17 2-line `Mobile data` (`移动数据`) + `<Carrier> , <NetworkType>` / `Off`
     *    labels on `OplusCellularTile` instead of ColorOS's single-line `"SIM2"`.
     */
    private fun installQsDualTargetAndCellularLabelFix(loader: ClassLoader) {
        val allowedDualTargetSpecs = setOf(
            "wifi", "internet",
            "bt", "bluetooth",
            "cell", "cellular",
            "dnd", "modes",
        )
        val flashlightSpecs = setOf("flashlight", "torch")

        runCatching {
            val stateClass = Reflect.findClassIfExists(
                "com.android.systemui.plugins.qs.QSTile\$State",
                loader
            ) ?: return@runCatching
            val tileUiStateKt = Reflect.findClassIfExists(
                "com.android.systemui.qs.panels.ui.viewmodel.TileUiStateKt",
                loader
            ) ?: return@runCatching

            val specField = stateClass.getField("spec").apply { isAccessible = true }
            val handlesSecondaryField = runCatching {
                stateClass.getField("handlesSecondaryClick").apply { isAccessible = true }
            }.getOrNull() ?: return@runCatching
            val dualTargetField = runCatching {
                stateClass.getField("dualTarget").apply { isAccessible = true }
            }.getOrNull()
            val copyMethod = stateClass.getMethod("copy")

            val toUiState = tileUiStateKt.declaredMethods.firstOrNull {
                it.name == "toUiState" && it.parameterCount == 2 && it.parameterTypes[0] == stateClass
            } ?: return@runCatching

            ModuleRuntime.hookFast("panels:cos17-qs-dual-target-whitelist", toUiState, XposedInterface.Hooker { chain ->
                if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                val rawState = chain.getArg(0) ?: return@Hooker chain.proceed()
                val spec = (runCatching { specField.get(rawState) as? String }.getOrNull())
                    ?.lowercase()?.trim().orEmpty()
                if (spec in flashlightSpecs && AospPanelsBridge.isPanelFeatureEnabled("flashlight")) {
                    val hasSec = runCatching { handlesSecondaryField.getBoolean(rawState) }.getOrDefault(false)
                    val hasDual = runCatching { dualTargetField?.getBoolean(rawState) == true }.getOrDefault(false)
                    if (!hasSec || (dualTargetField != null && !hasDual)) {
                        val copied = runCatching { copyMethod.invoke(rawState) }.getOrNull()
                        if (copied != null) {
                            runCatching { handlesSecondaryField.setBoolean(copied, true) }
                            runCatching { dualTargetField?.setBoolean(copied, true) }
                            return@Hooker chain.proceed(arrayOf(copied, chain.getArg(1)))
                        }
                    }
                    return@Hooker chain.proceed()
                }
                if (spec.isNotEmpty() && spec !in allowedDualTargetSpecs) {
                    val hasSec = runCatching { handlesSecondaryField.getBoolean(rawState) }.getOrDefault(false)
                    val hasDual = runCatching { dualTargetField?.getBoolean(rawState) == true }.getOrDefault(false)
                    if (hasSec || hasDual) {
                        val copied = runCatching { copyMethod.invoke(rawState) }.getOrNull()
                        if (copied != null) {
                            runCatching { handlesSecondaryField.setBoolean(copied, false) }
                            runCatching { dualTargetField?.setBoolean(copied, false) }
                            return@Hooker chain.proceed(arrayOf(copied, chain.getArg(1)))
                        }
                    }
                }
                chain.proceed()
            })
        }.onFailure {
            HookLog.w(TAG, "QS dual-target whitelist hook skipped", it)
        }

        runCatching {
            val cellClass = Reflect.findClassIfExists(
                "com.oplus.systemui.qs.tiles.OplusCellularTile",
                loader
            ) ?: return@runCatching
            val stateClass = Reflect.findClassIfExists(
                "com.android.systemui.plugins.qs.QSTile\$State",
                loader
            ) ?: return@runCatching

            val labelField = stateClass.getField("label").apply { isAccessible = true }
            val secondaryLabelField = stateClass.getField("secondaryLabel").apply { isAccessible = true }
            val tileStateField = stateClass.getField("state").apply { isAccessible = true }

            val getTileLabelMethod = findHierarchyMethod(cellClass, "getTileLabel", 0)?.apply { isAccessible = true }
            val getMobileDataContentNameMethod = cellClass.declaredMethods.firstOrNull {
                it.name == "getMobileDataContentName" && it.parameterCount == 1
            }?.apply { isAccessible = true }
            val appendMobileDataTypeMethod = cellClass.declaredMethods.firstOrNull {
                it.name == "appendMobileDataType" && it.parameterCount == 2
            }?.apply { isAccessible = true }

            val signalCallbackField = generateSequence<Class<*>>(cellClass) { it.superclass }
                .mapNotNull { c -> runCatching { c.getDeclaredField("mSignalCallback") }.getOrNull() }
                .firstOrNull()?.apply { isAccessible = true }
            val keyguardMonitorField = runCatching {
                cellClass.getDeclaredField("mKeyguardUpdateMonitor").apply { isAccessible = true }
            }.getOrNull()
            val activeDataSlotField = runCatching {
                cellClass.getDeclaredField("mActiveDataSlot").apply { isAccessible = true }
            }.getOrNull()
            val contextField = generateSequence<Class<*>>(cellClass) { it.superclass }
                .mapNotNull { c -> runCatching { c.getDeclaredField("mContext") }.getOrNull() }
                .firstOrNull()?.apply { isAccessible = true }

            val subtitleMappingClass = Reflect.findClassIfExists(
                "com.android.systemui.qs.tileimpl.SubtitleArrayMapping",
                loader
            )
            val subtitleMappingInstance = runCatching {
                subtitleMappingClass?.getField("INSTANCE")?.get(null)
            }.getOrNull()
            val getSubtitleIdMethod = runCatching {
                subtitleMappingClass?.getMethod("getSubtitleId", String::class.java)
            }.getOrNull()

            val handleUpdateState = cellClass.declaredMethods.firstOrNull {
                it.name == "handleUpdateState" && it.parameterCount == 2
            } ?: return@runCatching

            val slotPlaceholderRegex = Regex("^(SIM|Card|卡)\\s*\\d+$", RegexOption.IGNORE_CASE)
            var cachedCbInfoField: Field? = null
            var cachedDataSubNameField: Field? = null
            var cachedGetSubInfoMethod: Method? = null
            ModuleRuntime.hookFast("panels:cos17-qs-cellular-two-line", handleUpdateState, XposedInterface.Hooker { chain ->
                val res = chain.proceed()
                if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker res
                val tile = chain.thisObject ?: return@Hooker res
                val booleanState = chain.getArg(0) ?: return@Hooker res
                runCatching {
                    val simDisplayLabel = (labelField.get(booleanState) as? CharSequence)?.toString()?.trim().orEmpty()
                    val genericTitle = (getTileLabelMethod?.invoke(tile) as? CharSequence)?.toString()?.trim().orEmpty()
                    if (genericTitle.isNotEmpty()) {
                        labelField.set(booleanState, genericTitle)
                    }

                    val st = tileStateField.getInt(booleanState)
                    val ctx = (contextField?.get(tile) as? Context) ?: AospPanelsBridge.hostApplicationContext()
                    if (st == 2) {
                        val sigCb = signalCallbackField?.get(tile)
                        val cbInfo = sigCb?.let { cb ->
                            runCatching {
                                val f = cachedCbInfoField ?: cb.javaClass.getDeclaredField("mInfo").apply {
                                    isAccessible = true
                                    cachedCbInfoField = this
                                }
                                f.get(cb)
                            }.getOrNull()
                        }
                        fun isSlotPlaceholder(s: String): Boolean =
                            s.isEmpty() ||
                                s.equals("null", ignoreCase = true) ||
                                slotPlaceholderRegex.matches(s)

                        var carrierName = ""
                        if (cbInfo != null) {
                            carrierName = (runCatching {
                                val f = cachedDataSubNameField ?: cbInfo.javaClass.getField("dataSubscriptionName").apply {
                                    cachedDataSubNameField = this
                                }
                                f.get(cbInfo) as? CharSequence
                            }.getOrNull())?.toString()?.trim().orEmpty()
                        }
                        if (isSlotPlaceholder(carrierName) ||
                            (carrierName.equals(simDisplayLabel, ignoreCase = true) && isSlotPlaceholder(simDisplayLabel))
                        ) {
                            val subId = runCatching {
                                val slot = (activeDataSlotField?.getInt(tile) ?: -1)
                                if (slot >= 0) {
                                    android.telephony.SubscriptionManager.getSubscriptionId(slot)
                                } else {
                                    android.telephony.SubscriptionManager.getDefaultDataSubscriptionId()
                                }
                            }.getOrDefault(android.telephony.SubscriptionManager.getDefaultDataSubscriptionId())
                            val kgm = keyguardMonitorField?.get(tile)
                            val subInfo = if (kgm != null && subId != -1) {
                                runCatching {
                                    val m = cachedGetSubInfoMethod ?: kgm.javaClass.getMethod(
                                        "getSubscriptionInfoForSubId",
                                        Int::class.javaPrimitiveType
                                    ).apply { cachedGetSubInfoMethod = this }
                                    m.invoke(kgm, subId) as? android.telephony.SubscriptionInfo
                                }.getOrNull()
                            } else null
                            val fromSub = subInfo?.carrierName?.toString()?.trim().orEmpty()
                            val opName = if (ctx != null) {
                                val tm = ctx.getSystemService(android.telephony.TelephonyManager::class.java)
                                val subTm = if (subId != -1) tm?.createForSubscriptionId(subId) else tm
                                subTm?.networkOperatorName?.trim().orEmpty()
                            } else ""
                            val bestCandidate = when {
                                !isSlotPlaceholder(fromSub) -> fromSub
                                !isSlotPlaceholder(opName) -> opName
                                !isSlotPlaceholder(carrierName) -> carrierName
                                else -> ""
                            }
                            if (bestCandidate.isNotEmpty()) {
                                carrierName = bestCandidate
                            }
                        }

                        val locale = ctx?.resources?.configuration?.locales?.takeIf { !it.isEmpty }?.get(0)
                            ?: java.util.Locale.getDefault()
                        val isZh = locale.language.startsWith("zh", ignoreCase = true)
                        if (carrierName.isNotEmpty()) {
                            carrierName = if (!isZh) {
                                when {
                                    carrierName == "中国联通" || carrierName.equals("CHN-UNICOM", ignoreCase = true) -> "CU"
                                    carrierName == "中国移动" || carrierName.equals("CHN-CMCC", ignoreCase = true) -> "CMCC"
                                    carrierName == "中国电信" ||
                                        carrierName.equals("CHN-CT", ignoreCase = true) ||
                                        carrierName.equals("CHN-TELECOM", ignoreCase = true) -> "CT"
                                    carrierName == "中国广电" || carrierName.equals("CHN-CBN", ignoreCase = true) -> "CBN"
                                    else -> carrierName
                                }
                            } else {
                                when {
                                    carrierName.equals("CHN-UNICOM", ignoreCase = true) ||
                                        carrierName.equals("CU", ignoreCase = true) -> "中国联通"
                                    carrierName.equals("CMCC", ignoreCase = true) -> "中国移动"
                                    carrierName.equals("CHN-CT", ignoreCase = true) ||
                                        carrierName.equals("CT", ignoreCase = true) -> "中国电信"
                                    carrierName.equals("CHN-CBN", ignoreCase = true) ||
                                        carrierName.equals("CBN", ignoreCase = true) -> "中国广电"
                                    else -> carrierName
                                }
                            }
                        }
                        if (carrierName.isEmpty()) carrierName = simDisplayLabel

                        val dataType = if (cbInfo != null && getMobileDataContentNameMethod != null) {
                            (runCatching { getMobileDataContentNameMethod.invoke(tile, cbInfo) as? CharSequence }.getOrNull())
                                ?.toString()?.trim().orEmpty()
                        } else ""

                        val combined = when {
                            carrierName.isNotEmpty() && dataType.isNotEmpty() -> "$carrierName , $dataType"
                            carrierName.isNotEmpty() -> carrierName
                            else -> dataType
                        }
                        if (combined.isNotEmpty()) {
                            secondaryLabelField.set(booleanState, combined)
                        }
                    } else if (st == 1 && ctx != null) {
                        val existingSec = (secondaryLabelField.get(booleanState) as? CharSequence)?.toString()?.trim().orEmpty()
                        if (existingSec.isEmpty() && subtitleMappingInstance != null && getSubtitleIdMethod != null) {
                            val arrId = (runCatching { getSubtitleIdMethod.invoke(subtitleMappingInstance, "cell") as? Number }.getOrNull())?.toInt() ?: 0
                            if (arrId != 0) {
                                val arr = runCatching { ctx.resources.getStringArray(arrId) }.getOrNull()
                                val offText = arr?.getOrNull(1).orEmpty()
                                if (offText.isNotEmpty()) {
                                    secondaryLabelField.set(booleanState, offText)
                                }
                            }
                        }
                    }
                }
                res
            })
            HookLog.i(TAG, "Installed marble QS dual-target whitelist & OplusCellularTile 2-line subtitle hook")
        }.onFailure {
            HookLog.w(TAG, "OplusCellularTile 2-line subtitle hook skipped", it)
        }

        runCatching {
            val wifiClass = Reflect.findClassIfExists(
                "com.oplus.systemui.qs.tiles.OplusWifiTile",
                loader
            ) ?: return@runCatching
            val stateClass = Reflect.findClassIfExists(
                "com.android.systemui.plugins.qs.QSTile\$State",
                loader
            ) ?: return@runCatching
            val labelField = stateClass.getField("label").apply { isAccessible = true }
            val secondaryLabelField = stateClass.getField("secondaryLabel").apply { isAccessible = true }
            val tileStateField = stateClass.getField("state").apply { isAccessible = true }
            val getTileLabelMethod = findHierarchyMethod(wifiClass, "getTileLabel", 0)?.apply { isAccessible = true }
            val handleUpdateState = wifiClass.declaredMethods.firstOrNull {
                it.name == "handleUpdateState" && it.parameterCount == 2
            } ?: return@runCatching

            ModuleRuntime.hookFast("panels:cos17-qs-wifi-two-line", handleUpdateState, XposedInterface.Hooker { chain ->
                val res = chain.proceed()
                if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker res
                val tile = chain.thisObject ?: return@Hooker res
                val booleanState = chain.getArg(0) ?: return@Hooker res
                runCatching {
                    val st = tileStateField.getInt(booleanState)
                    if (st != 2) return@runCatching
                    val curLabel = (labelField.get(booleanState) as? CharSequence)?.toString()?.trim().orEmpty()
                    val genericTitle = (getTileLabelMethod?.invoke(tile) as? CharSequence)?.toString()?.trim().orEmpty()
                    if (genericTitle.isEmpty() || curLabel.isEmpty() || curLabel.equals(genericTitle, ignoreCase = true)) {
                        return@runCatching
                    }
                    labelField.set(booleanState, genericTitle)
                    val curSec = (secondaryLabelField.get(booleanState) as? CharSequence)?.toString()?.trim().orEmpty()
                    if (curSec.isEmpty() ||
                        curSec.equals("on", ignoreCase = true) ||
                        curSec.equals("connected", ignoreCase = true) ||
                        curSec == "已连接" ||
                        curSec == "开启"
                    ) {
                        secondaryLabelField.set(booleanState, curLabel)
                    }
                }
                res
            })
            HookLog.i(TAG, "Installed OplusWifiTile 2-line SSID subtitle hook")
        }.onFailure {
            HookLog.w(TAG, "OplusWifiTile 2-line SSID subtitle hook skipped", it)
        }
    }

    private fun installQsBuildNumberSuppression(loader: ClassLoader) {
        runCatching {
            val buildVmClass = Reflect.findClassIfExists(
                "com.android.systemui.development.ui.viewmodel.BuildNumberViewModel",
                loader
            ) ?: return
            val getBuildNumber = buildVmClass.declaredMethods.firstOrNull {
                it.name.startsWith("getBuildNumber") && it.parameterCount == 0 && it.returnType == String::class.java
            } ?: return

            Reflect.findClassIfExists(
                "com.android.systemui.development.ui.compose.BuildNumberKt",
                loader
            )?.declaredMethods?.filter { it.name.startsWith("BuildNumber") }?.forEach { deoptimizeSafe(it) }

            ModuleRuntime.hookFast("panels:cos17-qs-hide-build-number", getBuildNumber, XposedInterface.Hooker { chain ->
                if (AospPanelsBridge.isQsHideBuildTextEnabled()) {
                    null
                } else {
                    chain.proceed()
                }
            })
            HookLog.i(TAG, "Installed QS developer build number suppression hook")
        }.onFailure {
            HookLog.w(TAG, "QS developer build number suppression hook skipped", it)
        }
    }

    private fun installShadeBlurSupportFix(loader: ClassLoader) {
        runCatching {
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.phone.ScrimController",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "isBlurCurrentlySupported" && it.parameterCount == 0
            }?.let { blurSupportedMethod ->
                ModuleRuntime.hookFast("panels:cos17-scrim-blur-supported", blurSupportedMethod, XposedInterface.Hooker { chain ->
                    val res = chain.proceed() as? Boolean ?: false
                    if (res || (!AospPanelsBridge.isCombinedQsEnabled() && !AospPanelsBridge.isNotificationCardsEnabled())) {
                        return@Hooker res
                    }
                    val ctx = AospPanelsBridge.hostApplicationContext()
                    if (ctx != null) AospPanelsBridge.isCrossWindowBlurActive(ctx) else AospPanelsBridge.isOplusHardwareBlurSupported()
                })
            }

            // ColorOS 17 omits ro.surface_flinger.supports_background_blur, causing BlurUtils.supportsBlursOnWindowsBase()
            // to return false and skip builder.withBackgroundBlurRadius(i) on NotificationShade / Control Center.
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.BlurUtils",
                loader
            )?.let { blurUtilsClass ->
                blurUtilsClass.declaredMethods.filter {
                    (it.name == "supportsBlursOnWindowsBase" || it.name == "supportsBlursOnWindows") &&
                        it.parameterCount == 0 &&
                        it.returnType == Boolean::class.javaPrimitiveType
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-blur-utils-supported:${method.name}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed() as? Boolean ?: false
                        if (res || (!AospPanelsBridge.isCombinedQsEnabled() && !AospPanelsBridge.isNotificationCardsEnabled())) {
                            return@Hooker res
                        }
                        val ctx = AospPanelsBridge.hostApplicationContext()
                        if (ctx != null) AospPanelsBridge.isCrossWindowBlurActive(ctx) else AospPanelsBridge.isOplusHardwareBlurSupported()
                    })
                }

                // Prevent double full-screen 1440x3168 Kawase blur on VRI-NotificationShade during Control Center
                // expand/collapse: ShadeBackdrop already renders a 202px KawaseDualFilterV2 BackgroundBlurDrawable
                // on mScrimBehind; zeroing duplicate whole-window backgroundBlurRadius on NotificationShadeWindowView
                // cuts GPU Kawase fillrate by 50% and avoids competing RenderThread SyncTransactions while keeping
                // BlurUtils.applyBlur active on separate dialog windows (Bouncer, GlobalActions).
                var vriGetViewMethod: Method? = null
                blurUtilsClass.declaredMethods.filter {
                    it.name == "applyBlur" &&
                        it.parameterCount >= 2 &&
                        it.parameterTypes[1] == Int::class.javaPrimitiveType
                }.forEach { applyMethod ->
                    ModuleRuntime.hookFast("panels:cos17-dedupe-shade-window-blur:${applyMethod.parameterCount}", applyMethod, XposedInterface.Hooker { chain ->
                        val radius = (chain.getArg(1) as? Number)?.toInt() ?: 0
                        if (radius > 0 && AospPanelsBridge.isCombinedQsEnabled()) {
                            val vri = chain.getArg(0)
                            val rootView = runCatching {
                                if (vri != null) {
                                    val gm = vriGetViewMethod ?: vri.javaClass.getMethod("getView").apply {
                                        isAccessible = true
                                    }.also { vriGetViewMethod = it }
                                    gm.invoke(vri) as? View
                                } else null
                            }.getOrNull()
                            if (rootView != null && rootView.javaClass.name.endsWith("NotificationShadeWindowView")) {
                                val modified = chain.args.toTypedArray()
                                modified[1] = 0
                                return@Hooker chain.proceed(modified)
                            }
                        }
                        chain.proceed()
                    })
                }
            }

            // Coalesce duplicate per-frame window blur emissions in DefaultBlurChoreographer without Log.w spam
            Reflect.findClassIfExists(
                "com.android.systemui.window.ui.DefaultBlurChoreographer",
                loader
            )?.let { blurChoreoClass ->
                val wasScheduledField = runCatching {
                    blurChoreoClass.getDeclaredField("wasUpdateScheduledForThisFrame").apply { isAccessible = true }
                }.getOrNull()
                val lastEffectField = runCatching {
                    blurChoreoClass.getDeclaredField("lastScheduledBlurEffect").apply { isAccessible = true }
                }.getOrNull()
                blurChoreoClass.declaredMethods.firstOrNull {
                    it.name == "applyBlur" && it.parameterCount == 1
                }?.let { applyBlurMethod ->
                    if (wasScheduledField != null && lastEffectField != null) {
                        ModuleRuntime.hookFast("panels:cos17-coalesce-blur-choreographer", applyBlurMethod, XposedInterface.Hooker { chain ->
                            val self = chain.thisObject
                            val effect = chain.getArg(0)
                            if (self != null && effect != null && AospPanelsBridge.isCombinedQsEnabled()) {
                                if (wasScheduledField.getBoolean(self)) {
                                    lastEffectField.set(self, effect)
                                    return@Hooker null
                                }
                            }
                            chain.proceed()
                        })
                    }
                }
            }

            // Stamp 120Hz preferredDisplayModeId/preferredRefreshRate on BOTH mLpChanged and mLp inside
            // NotificationShadeWindowControllerImpl.apply(NotificationShadeWindowState) so mLp.copyFrom(mLpChanged)
            // never resets mLp back to 0Hz or triggers 12-32ms synchronous relayoutWindow(params=true) ping-pong
            // during Control Center (QQS <-> Full QS) expand/collapse!
            Reflect.findClassIfExists(
                "com.android.systemui.shade.NotificationShadeWindowControllerImpl",
                loader
            )?.let { ctrlClass ->
                val lpField = runCatching {
                    ctrlClass.getDeclaredField("mLp").apply { isAccessible = true }
                }.getOrNull()
                val lpChangedField = runCatching {
                    ctrlClass.getDeclaredField("mLpChanged").apply { isAccessible = true }
                }.getOrNull()
                val windowRootField = runCatching {
                    ctrlClass.getDeclaredField("mWindowRootView").apply { isAccessible = true }
                }.getOrNull()
                var stateDozingField: Field? = null
                ctrlClass.declaredMethods.firstOrNull {
                    it.name == "apply" && it.parameterCount == 1 &&
                        it.parameterTypes[0].simpleName == "NotificationShadeWindowState"
                }?.let { applyStateMethod ->
                    ModuleRuntime.hookFast("panels:cos17-shade-window-lp-120", applyStateMethod, XposedInterface.Hooker { chain ->
                        val ctrl = chain.thisObject
                        val state = chain.getArg(0)
                        if (ctrl != null) {
                            runCatching {
                                val dozing = if (state != null) {
                                    val df = stateDozingField ?: state.javaClass.getDeclaredField("dozing").apply {
                                        isAccessible = true
                                    }.also { stateDozingField = it }
                                    df.getBoolean(state)
                                } else false
                                val lp = lpField?.get(ctrl) as? WindowManager.LayoutParams
                                val lpChanged = lpChangedField?.get(ctrl) as? WindowManager.LayoutParams
                                val winView = windowRootField?.get(ctrl) as? View
                                AospPanelsBridge.onShadeWindowControllerApplyPre(
                                    controller = ctrl,
                                    lp = lp,
                                    lpChanged = lpChanged,
                                    lpChangedField = lpChangedField,
                                    windowView = winView,
                                    stateDozing = dozing,
                                )
                            }
                        }
                        chain.proceed()
                    })
                }
            }
            HookLog.i(TAG, "Installed ColorOS 17 ShadeBackdrop & BlurUtils hardware blur unlock")
        }.onFailure {
            HookLog.w(TAG, "ShadeBackdrop blur support unlock skipped", it)
        }
    }

    private fun installOplusNotificationScrimSuppression(loader: ClassLoader) {
        runCatching {
            Reflect.findClassIfExists(
                "com.oplus.systemui.scrim.NotificationBarDrawable",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "draw" && it.parameterCount == 1
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-hide-notif-bar-handle", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isCombinedQsEnabled()) null else chain.proceed()
                })
            }

            Reflect.findClassIfExists(
                "com.android.systemui.scrim.ScrimView",
                loader
            )?.let { scrimViewClass ->
                var cachedNotifScrimId = -1
                fun isNotifScrimView(view: View): Boolean {
                    if (cachedNotifScrimId < 0) {
                        cachedNotifScrimId = view.resources.getIdentifier("scrim_notifications", "id", view.context.packageName)
                    }
                    return cachedNotifScrimId != 0 && view.id == cachedNotifScrimId
                }
                // ONLY hook draw/onDraw/dispatchDraw declared on ScrimView (never walk up to android.view.View,
                // which would intercept View.draw/dispatchDraw for every single View across all of SystemUI!).
                listOf("draw", "onDraw", "dispatchDraw").forEach { mName ->
                    scrimViewClass.declaredMethods.firstOrNull {
                        it.name == mName && it.parameterCount == 1 && it.parameterTypes[0] == android.graphics.Canvas::class.java
                    }?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-suppress-oplus-notif-scrim:$mName", method, XposedInterface.Hooker { chain ->
                            if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                            val view = chain.thisObject as? View ?: return@Hooker chain.proceed()
                            if (isNotifScrimView(view)) {
                                // P0-1: never hard-suppress scrim_notifications mid-pull; let OEM scrim
                                // composite continuously during pull and suppress only once full QS covers
                                // or shade has settled open with NotificationStackScrim owning the backdrop.
                                if (AospPanelsBridge.isShadePullingDown()) {
                                    return@Hooker chain.proceed()
                                }
                                if (AospPanelsBridge.isFullQsOrEditorCoveringNotifications() || AospPanelsBridge.currentShadeExpansionFraction() >= 0.995f) {
                                    return@Hooker null
                                }
                            }
                            chain.proceed()
                        })
                    }
                }
            }
            HookLog.i(TAG, "Installed ColorOS NotificationBarDrawable & duplicate scrim_notifications suppression")
        }.onFailure {
            HookLog.w(TAG, "ColorOS NotificationBarDrawable suppression skipped", it)
        }
    }

    /**
     * Complete 1:1 `marble` Android 17 Shade & Control Center enter/exit physics (Unlocked + Lockscreen):
     * 1. Bypasses `NotificationPanelViewControllerExImp.getSuitableSpeed` (which choked pull-down flings to
     *    `3000 px/s` = `750 dp/s` on `4.0x` OnePlus 12) so `FlingAnimationUtils` receives true finger velocity.
     * 2. Bypasses `OplusPanelAnimationExImpl.isSeamlessRunning()` (which forced `setDuration(350L)` in
     *    `QuickSettingsControllerImpl.flingQs`), `expandedForKeyguardQs` (which started a competing
     *    `200.0f / 0.6f` bouncy spring fighting `ValueAnimator`), and `onTouchMoveForKeyguardQs` spring lag
     *    so Lockscreen Control Center tracks 1:1 under the finger.
     * 3. Synchronizes `PanelExpandedFraction` (`rawFraction` & `blurFraction`) 1:1 every frame via
     *    `updateFraction(f, false)` instead of ColorOS's `120.0f` stiffness (~750ms) close-blur lag spring.
     * 4. Aligns `FlingAnimationUtils` (`mFlingAnimationUtils` `0.4s / 0.6`, `mQSFlingAnimationUtils` `0.4s / 0.6`,
     *    `mFlingAnimationUtilsClosing` `0.5s / 0.6`, `mFlingAnimationUtilsDismissing` `0.45s / 0.6`) with `marble`
     *    and fixes `QuickSettingsControllerImpl.flingQs` (`f4 - mInitialHeightOnTouch = 0` Lockscreen close bug
     *    and `±7000 px/s` velocity cap) without hooking `isEndHeightAnimator` (zero recursion crash).
     */
    private fun installQsAndShadeMotionFix(loader: ClassLoader) {
        runCatching {
            val constructedPanelAnims = Collections.synchronizedSet(
                Collections.newSetFromMap(WeakHashMap<Any, Boolean>())
            )
            var pullDownEndMethod: Method? = null

            val transYClass = Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl\$PanelTranslationYValue",
                loader
            )
            val cancelKgHMethod = runCatching {
                transYClass?.getDeclaredMethod("cancelKeyguardHAnimation")?.apply { isAccessible = true }
            }.getOrNull()
            val cancelTransYMethod = runCatching {
                transYClass?.getDeclaredMethod("cancel")?.apply { isAccessible = true }
            }.getOrNull()
            val setMblockMethod = runCatching {
                transYClass?.declaredMethods?.firstOrNull { it.name == "setMblock" && it.parameterCount == 1 }
                    ?.apply { isAccessible = true }
            }.getOrNull()
            val setTransYValMethod = runCatching {
                transYClass?.getDeclaredMethod("setTranslationYValue", Float::class.javaPrimitiveType)
                    ?.apply { isAccessible = true }
            }.getOrNull()

            fun neutralizeKeyguardSpring(transYObj: Any?) {
                if (transYObj == null) return
                runCatching { cancelKgHMethod?.invoke(transYObj) }
                runCatching { setMblockMethod?.invoke(transYObj, null) }
                runCatching { cancelTransYMethod?.invoke(transYObj) }
                runCatching { setTransYValMethod?.invoke(transYObj, 0f) }
            }

            // Synchronize PanelExpandedFraction (rawFraction & blurFraction) 1:1 without 120f (~750ms) close lag
            Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl\$PanelExpandedFraction",
                loader
            )?.let { fracClass ->
                val updateFracMethod = fracClass.declaredMethods.firstOrNull {
                    it.name == "updateFraction" && it.parameterCount == 2
                }
                val getRawFracMethod = runCatching {
                    fracClass.getMethod("getRawFraction").apply { isAccessible = true }
                }.getOrNull()
                if (updateFracMethod != null) {
                    ModuleRuntime.hookFast("panels:cos17-frac-1to1", updateFracMethod, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        if (chain.getArg(1) == false) return@Hooker chain.proceed()
                        val modified = chain.args.toTypedArray()
                        modified[1] = false
                        chain.proceed(modified)
                    })
                }

                fracClass.declaredMethods.firstOrNull {
                    it.name == "expandedTo" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-frac-no-120f-lag", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val target = (chain.getArg(0) as? Number)?.toFloat() ?: return@Hooker null
                        if (target <= 0f) {
                            val raw = runCatching {
                                (getRawFracMethod?.invoke(chain.thisObject) as? Number)?.toFloat() ?: 1f
                            }.getOrDefault(1f)
                            if (raw <= 0.001f && updateFracMethod != null) {
                                runCatching { updateFracMethod.invoke(chain.thisObject, 0f, false) }
                            }
                        }
                        null
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl",
                loader
            )?.let { panelAnimClass ->
                val sbStateCtrlField = runCatching {
                    panelAnimClass.getDeclaredField("statusBarStateController").apply { isAccessible = true }
                }.getOrNull()
                val resetHeightAnimMethod = runCatching {
                    panelAnimClass.getDeclaredMethod("resetHeightAnimator").apply { isAccessible = true }
                }.getOrNull()
                val oplusSpringField = runCatching {
                    panelAnimClass.getDeclaredField("oplusSpringAnimation").apply { isAccessible = true }
                }.getOrNull()
                val getTransYMethod = runCatching {
                    panelAnimClass.getDeclaredMethod("getTranslationYValue").apply { isAccessible = true }
                }.getOrNull()
                val setElementShowingMethod = runCatching {
                    panelAnimClass.declaredMethods.firstOrNull {
                        it.name == "setElementShowing" && it.parameterCount == 1
                    }?.apply { isAccessible = true }
                }.getOrNull()
                pullDownEndMethod = runCatching {
                    panelAnimClass.getDeclaredMethod("pullDownNotificationPanelAnimatorEnd").apply { isAccessible = true }
                }.getOrNull()

                fun currentBarState(panelAnim: Any): Int {
                    val ctrl = runCatching { sbStateCtrlField?.get(panelAnim) }.getOrNull() ?: return 0
                    val getter = cachedSbGetStateMethod ?: ctrl.javaClass.methods.firstOrNull {
                        it.name == "getState" && it.parameterCount == 0
                    }?.also { cachedSbGetStateMethod = it }
                    return runCatching { (getter?.invoke(ctrl) as? Number)?.toInt() ?: 0 }.getOrDefault(0)
                }

                panelAnimClass.declaredConstructors.forEachIndexed { idx, ctor ->
                    ModuleRuntime.hookFast("panels:cos17-panel-anim-ctor:$idx", ctor, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        chain.thisObject?.let { constructedPanelAnims.add(it) }
                        res
                    })
                }

                findHierarchyMethod(panelAnimClass, "getUseLayeredAnimation", 0)?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-panel-use-layered", method, XposedInterface.Hooker { chain ->
                        val self = chain.thisObject
                        if (self != null &&
                            constructedPanelAnims.contains(self) &&
                            AospPanelsBridge.isCombinedQsEnabled() &&
                            currentBarState(self) != 1
                        ) {
                            return@Hooker false
                        }
                        chain.proceed()
                    })
                }

                // Prevent QuickSettingsControllerImpl.flingQs line 1014 from overwriting duration to 350ms
                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "isSeamlessRunning" && it.parameterCount == 0
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-no-seamless-350ms", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) false else chain.proceed()
                    })
                }

                // Prevent Lockscreen QS release from launching competing 200f/0.6f bouncy keyguardHAnimation
                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "expandedForKeyguardQs" && it.parameterCount == 6
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-kg-qs-no-spring-fight", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val self = chain.thisObject ?: return@Hooker null
                        val isExpanded = (chain.getArg(0) as? Boolean) == true
                        runCatching { setElementShowingMethod?.invoke(self, isExpanded) }
                        neutralizeKeyguardSpring(runCatching { getTransYMethod?.invoke(self) }.getOrNull())
                        null
                    })
                }

                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "expandedForKeyguardQsImmediate" && it.parameterCount == 6
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-kg-qs-imm-no-spring", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val self = chain.thisObject ?: return@Hooker null
                        val h = (chain.getArg(0) as? Number)?.toFloat() ?: 0f
                        runCatching { setElementShowingMethod?.invoke(self, h > 0f) }
                        neutralizeKeyguardSpring(runCatching { getTransYMethod?.invoke(self) }.getOrNull())
                        null
                    })
                }

                // 1:1 direct finger tracking during Lockscreen QS drag (no keyguardHAnimation spring lag)
                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "onTouchMoveForKeyguardQs" && it.parameterCount == 4
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-kg-qs-touch4", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val self = chain.thisObject
                        if (self != null) {
                            neutralizeKeyguardSpring(runCatching { getTransYMethod?.invoke(self) }.getOrNull())
                        }
                        null
                    })
                }

                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "onTouchMoveForKeyguardQs" && it.parameterCount == 2
                }?.let { method ->
                    var fn2InvokeMethod: Method? = null
                    ModuleRuntime.hookFast("panels:cos17-kg-qs-direct-drag", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val self = chain.thisObject ?: return@Hooker chain.proceed()
                        val targetH = (chain.getArg(0) as? Number)?.toFloat() ?: return@Hooker chain.proceed()
                        val fn2 = chain.getArg(1) ?: return@Hooker chain.proceed()
                        neutralizeKeyguardSpring(runCatching { getTransYMethod?.invoke(self) }.getOrNull())
                        runCatching {
                            val inv = fn2InvokeMethod ?: fn2.javaClass.methods.firstOrNull {
                                it.name == "invoke" && it.parameterCount == 2
                            }?.apply { isAccessible = true }?.also { fn2InvokeMethod = it }
                            inv?.invoke(fn2, targetH, false)
                        }
                        null
                    })
                }

                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "getAdjustExpandedHeight" && it.parameterCount == 2
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-1to1-drag-height", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val rawHeight = (chain.getArg(0) as? Number)?.toFloat() ?: return@Hooker chain.proceed()
                        val maxDist = (chain.getArg(1) as? Number)?.toInt() ?: return@Hooker chain.proceed()
                        if (maxDist <= 0) return@Hooker 0f
                        // rawHeight is dy (negative when swiping UP to collapse shade/QS); preserve negative delta
                        rawHeight.coerceIn(-maxDist.toFloat(), maxDist.toFloat())
                    })
                }

                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "shouldExpandedWhenNoFling" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-no-fling-threshold", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val fraction = (chain.getArg(0) as? Number)?.toFloat() ?: 0f
                        fraction > 0.5f
                    })
                }

                // Standard ValueAnimator.ofFloat without hooking isEndHeightAnimator (zero close recursion crash)
                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "getHeightAnimator" && it.parameterCount == 5
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-aosp-height-animator", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val current = (chain.getArg(0) as? Number)?.toFloat() ?: return@Hooker chain.proceed()
                        val target = (chain.getArg(1) as? Number)?.toFloat() ?: return@Hooker chain.proceed()
                        chain.thisObject?.let { self ->
                            runCatching {
                                if (resetHeightAnimMethod != null) {
                                    resetHeightAnimMethod.invoke(self)
                                } else {
                                    oplusSpringField?.set(self, null)
                                }
                            }
                        }
                        ValueAnimator.ofFloat(current, target)
                    })
                }

                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "setupPanelCloseAnimationDuration" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-shade-close-dur", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) null else chain.proceed()
                    })
                }

                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "isNotInterceptTouchEvent" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-panel-allow-intercept", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) false else chain.proceed()
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.notification.OplusNotificationRowShowAnimationExImpl",
                loader
            )?.let { rowShowAnimClass ->
                findHierarchyMethod(rowShowAnimClass, "getUseLayeredAnimation", 0)?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-row-no-layered-pad", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) false else chain.proceed()
                    })
                }
            }

            // P0-1: Restore the complete AOSP SharedNotificationContainerViewModel keyguard alpha pipeline.
            // ColorOS OplusNotificationContainerExImpl overrides all 13 single-arg Flow->Flow methods:
            // 10 return FlowKt.emptyFlow() (leaving mMaxAlphaForKeyguard stuck at 0f on DOZING/OFF/
            // OCCLUDED/PRIMARY_BOUNCER -> LOCKSCREEN wake), lockscreenToPrimaryBouncerTransition returns
            // getClockAlpha(), and mapNotificationKeyguardAlphaFlow clamps with _notificationAnimAlpha
            // (which stays 0f across interrupted screen-off/AOD wake). Pass through the verified AOSP
            // Flow on all 13 explicitly allowlisted methods when combined QS is enabled.
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.container.OplusNotificationContainerExImpl",
                loader
            )?.let { containerExClass ->
                val flowClass = Reflect.findClassIfExists("kotlinx.coroutines.flow.Flow", loader)
                listOf(
                    "alphaForShadeAndQsExpansion",
                    "bouncerToGoneTransition",
                    "dozingToDreamingTransition",
                    "dozingToLockscreenTransition",
                    "dozingToOccludedTransition",
                    "dozingToPrimaryBouncerTransition",
                    "lockscreenToGoneTransition",
                    "lockscreenToOccludedTransition",
                    "lockscreenToPrimaryBouncerTransition",
                    "mapNotificationKeyguardAlphaFlow",
                    "occludedToLockscreenTransition",
                    "offToLockscreenTransition",
                    "primaryBouncerToLockscreenTransition",
                ).forEach { mName ->
                    val method = containerExClass.declaredMethods.firstOrNull { m ->
                        m.name == mName &&
                            m.parameterCount == 1 &&
                            (flowClass == null || (flowClass.isAssignableFrom(m.parameterTypes[0]) && flowClass.isAssignableFrom(m.returnType))) &&
                            m.returnType == m.parameterTypes[0]
                    }
                    if (method != null) {
                        ModuleRuntime.hookFast("panels:cos17-aosp-notif-alpha-flow:$mName", method, XposedInterface.Hooker { chain ->
                            if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                            val aospFlow = chain.getArg(0)
                            aospFlow ?: chain.proceed()
                        })
                        HookLog.i(TAG, "Hooked OplusNotificationContainerExImpl.$mName for AOSP smooth alpha flow")
                    } else {
                        HookLog.w(TAG, "OplusNotificationContainerExImpl.$mName signature not matched; keeping OEM flow")
                    }
                }
            }

            // P0-1 single-owner lockscreen QS fade: AOSP alphaForShadeAndQsExpansion$2$1 only emits
            // binary 1.0f during lockscreen QS expansion, and NSSL.setQsExpansionFraction() lags or
            // stays 0f while ShadeLayout drives qsExpansion. Use ONE authoritative QS source (no maxOf),
            // invalidate NSSLC.updateAlpha$2() on the UI thread when bridge expansion changes, and clamp
            // mMaxAlphaForKeyguard BEFORE updateAlpha$2() runs (restoring in finally) so OEM performs
            // the single setAlpha() + syncVisibilityForKeyguardQsCoverAlpha() write.
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController",
                loader
            )?.let { nsslcClass ->
                fun findDeclaredFieldInHierarchy(cls: Class<*>?, name: String): Field? =
                    generateSequence<Class<*>>(cls) { it.superclass }
                        .mapNotNull { c -> runCatching { c.getDeclaredField(name) }.getOrNull() }
                        .firstOrNull()?.apply { isAccessible = true }

                val ctrlViewField = findDeclaredFieldInHierarchy(nsslcClass, "mView")
                val ctrlBarStateField = findDeclaredFieldInHierarchy(nsslcClass, "mBarState")
                val ctrlMaxKgAlphaField = findDeclaredFieldInHierarchy(nsslcClass, "mMaxAlphaForKeyguard")
                val ctrlUpdateAlphaMethod = findHierarchyMethod(nsslcClass, "updateAlpha\$2", 0)
                val separateModeHelperCls = Reflect.findClassIfExists(
                    "com.oplus.systemui.separate.SeparateModeHelper",
                    loader
                )
                val separateModeInstance = runCatching {
                    separateModeHelperCls?.getDeclaredField("INSTANCE")?.apply { isAccessible = true }?.get(null)
                }.getOrNull()
                val getSeparateModeMethod = runCatching {
                    separateModeHelperCls?.getDeclaredMethod("getSeparateMode")?.apply { isAccessible = true }
                }.getOrNull()
                var cachedNsslGetQsExpMethod: Method? = null
                var cachedNsslSplitField: Field? = null
                var cachedNsslClass: Class<*>? = null
                var activeKgNsslcRef: WeakReference<Any>? = null
                var inKgQsAlphaUpdate = false

                fun ensureNsslHandles(nssl: View) {
                    val cls = nssl.javaClass
                    if (cls !== cachedNsslClass) {
                        cachedNsslGetQsExpMethod = findHierarchyMethod(cls, "getQsExpansionFraction", 0)
                        cachedNsslSplitField = findDeclaredFieldInHierarchy(cls, "mInSplitShade")
                            ?: findDeclaredFieldInHierarchy(cls, "mSplitShadeEnabled")
                        cachedNsslClass = cls
                    }
                }

                fun readNsslQsExpansion(nssl: View): Float {
                    ensureNsslHandles(nssl)
                    return (runCatching { (cachedNsslGetQsExpMethod?.invoke(nssl) as? Number)?.toFloat() }.getOrNull()) ?: 0f
                }

                fun isPortraitCombinedKeyguardQs(ctrl: Any, nssl: View): Boolean {
                    if (!AospPanelsBridge.isCombinedQsEnabled()) return false
                    val barState = runCatching { ctrlBarStateField?.getInt(ctrl) }.getOrNull() ?: -1
                    if (barState != 1 && barState != 2) return false
                    val sep = runCatching { (getSeparateModeMethod?.invoke(separateModeInstance) as? Boolean) == true }.getOrDefault(false)
                    if (sep) return false
                    ensureNsslHandles(nssl)
                    val split = runCatching { cachedNsslSplitField?.getBoolean(nssl) == true }.getOrDefault(false)
                    return !split
                }

                fun invalidateKgAlphaFromBridge() {
                    val ctrl = activeKgNsslcRef?.get() ?: return
                    val nssl = runCatching { ctrlViewField?.get(ctrl) as? View }.getOrNull() ?: return
                    val runUpdate = {
                        if (!inKgQsAlphaUpdate && isPortraitCombinedKeyguardQs(ctrl, nssl)) {
                            runCatching { ctrlUpdateAlphaMethod?.invoke(ctrl) }
                        }
                    }
                    if (android.os.Looper.myLooper() == android.os.Looper.getMainLooper()) {
                        runUpdate()
                    } else {
                        nssl.post { runUpdate() }
                    }
                }
                AospPanelsBridge.onKeyguardQsExpansionChanged = { invalidateKgAlphaFromBridge() }

                findHierarchyMethod(nsslcClass, "setQsExpansionFraction", 1)?.let { setQsFracMethod ->
                    ModuleRuntime.hookFast("panels:cos17-nsslc-kg-qs-exp-sync", setQsFracMethod, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val ctrl = chain.thisObject
                        val nssl = ctrl?.let { runCatching { ctrlViewField?.get(it) as? View }.getOrNull() }
                        if (ctrl != null) {
                            activeKgNsslcRef = WeakReference(ctrl)
                            if (!inKgQsAlphaUpdate && nssl != null && isPortraitCombinedKeyguardQs(ctrl, nssl)) {
                                runCatching { ctrlUpdateAlphaMethod?.invoke(ctrl) }
                            }
                        }
                        res
                    })
                }

                ctrlUpdateAlphaMethod?.let { updAlphaMethod ->
                    ModuleRuntime.hookFast("panels:cos17-nsslc-kg-qs-alpha-curve", updAlphaMethod, XposedInterface.Hooker { chain ->
                        val ctrl = chain.thisObject ?: return@Hooker chain.proceed()
                        activeKgNsslcRef = WeakReference(ctrl)
                        val nssl = runCatching { ctrlViewField?.get(ctrl) as? View }.getOrNull()
                            ?: return@Hooker chain.proceed()
                        if (!isPortraitCombinedKeyguardQs(ctrl, nssl) || ctrlMaxKgAlphaField == null) {
                            return@Hooker chain.proceed()
                        }
                        val qs = if (AospPanelsBridge.isBridgeQsExpansionAuthoritative()) {
                            AospPanelsBridge.currentQsExpansionAuthoritative()
                        } else {
                            readNsslQsExpansion(nssl)
                        }.coerceIn(0f, 1f)
                        if (qs <= 0.001f) {
                            return@Hooker chain.proceed()
                        }
                        val qsCurve = if (qs >= 0.995f) 0f else (1f - qs) * (1f - qs)
                        val origKgAlpha = runCatching { ctrlMaxKgAlphaField.getFloat(ctrl) }.getOrNull()
                            ?: return@Hooker chain.proceed()
                        if (qsCurve >= origKgAlpha) {
                            return@Hooker chain.proceed()
                        }
                        inKgQsAlphaUpdate = true
                        runCatching { ctrlMaxKgAlphaField.setFloat(ctrl, qsCurve) }
                        try {
                            chain.proceed()
                        } finally {
                            runCatching { ctrlMaxKgAlphaField.setFloat(ctrl, origKgAlpha) }
                            inKgQsAlphaUpdate = false
                        }
                    })
                }

                Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExtImpl",
                    loader
                )?.let { nsslcExtClass ->
                    val extHiddenField = findDeclaredFieldInHierarchy(nsslcExtClass, "hiddenByKeyguardQsCover")
                    val extScrollerField = findDeclaredFieldInHierarchy(nsslcExtClass, "notifScroller")
                    val applyCoverVisMethod = findHierarchyMethod(nsslcExtClass, "applyKeyguardQsCoverVisibility", 4)

                    fun setCoverVis(ext: Any, nssl: View, alpha: Float, qs: Float, vis: Int) {
                        if (applyCoverVisMethod != null) {
                            runCatching { applyCoverVisMethod.invoke(ext, nssl, alpha, qs, vis) }
                        } else {
                            if (nssl.visibility != vis) nssl.visibility = vis
                            runCatching { extHiddenField?.setBoolean(ext, vis == View.INVISIBLE) }
                        }
                    }

                    findHierarchyMethod(nsslcExtClass, "onStatusBarStateChanged", 1)?.let { stateMethod ->
                        ModuleRuntime.hookFast("panels:cos17-nsslcext-kg-state-vis", stateMethod, XposedInterface.Hooker { chain ->
                            val ext = chain.thisObject
                            val wasHidden = ext != null && runCatching { extHiddenField?.getBoolean(ext) == true }.getOrDefault(false)
                            val res = chain.proceed()
                            if (ext != null && AospPanelsBridge.isCombinedQsEnabled()) {
                                val nssl = runCatching { extScrollerField?.get(ext) as? View }.getOrNull()
                                val newState = (chain.getArg(0) as? Number)?.toInt() ?: -1
                                if (nssl != null && (wasHidden || nssl.visibility == View.INVISIBLE)) {
                                    if (newState == 0 && nssl.alpha > 0.001f) {
                                        setCoverVis(ext, nssl, nssl.alpha, readNsslQsExpansion(nssl), View.VISIBLE)
                                    } else if (wasHidden && nssl.visibility == View.INVISIBLE) {
                                        runCatching { extHiddenField?.setBoolean(ext, true) }
                                    }
                                    invalidateKgAlphaFromBridge()
                                }
                            }
                            res
                        })
                    }

                    findHierarchyMethod(nsslcExtClass, "syncVisibilityForKeyguardQsCoverAlpha", 4)?.let { syncVisMethod ->
                        ModuleRuntime.hookFast("panels:cos17-nsslcext-kg-qs-cover-vis", syncVisMethod, XposedInterface.Hooker { chain ->
                            if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                            val sep = runCatching { (getSeparateModeMethod?.invoke(separateModeInstance) as? Boolean) == true }.getOrDefault(false)
                            if (sep) return@Hooker chain.proceed()
                            val ext = chain.thisObject ?: return@Hooker chain.proceed()
                            val nssl = chain.getArg(0) as? View ?: return@Hooker chain.proceed()
                            val minAlpha = (chain.getArg(1) as? Number)?.toFloat() ?: nssl.alpha
                            val barState = (chain.getArg(3) as? Number)?.toInt() ?: -1
                            ensureNsslHandles(nssl)
                            val split = runCatching { cachedNsslSplitField?.getBoolean(nssl) == true }.getOrDefault(false)
                            val qs = (if (AospPanelsBridge.isBridgeQsExpansionAuthoritative()) {
                                AospPanelsBridge.currentQsExpansionAuthoritative()
                            } else {
                                readNsslQsExpansion(nssl)
                            }).coerceIn(0f, 1f)
                            val wasHidden = runCatching { extHiddenField?.getBoolean(ext) == true }.getOrDefault(false)
                            val shouldHideForCover = !split && (barState == 1 || barState == 2) && qs >= 0.995f && minAlpha <= 0.001f
                            if (shouldHideForCover) {
                                setCoverVis(ext, nssl, minAlpha, qs, View.INVISIBLE)
                            } else if (minAlpha > 0.001f && (wasHidden || ((barState == 1 || barState == 2) && nssl.visibility == View.INVISIBLE))) {
                                setCoverVis(ext, nssl, minAlpha, qs, View.VISIBLE)
                            }
                            null
                        })
                    }
                }
                HookLog.i(TAG, "Installed single-owner lockscreen QS (1-qs)^2 alpha + visibility sync on NSSLC")
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl",
                loader
            )?.let { nsslExtClass ->
                findHierarchyMethod(nsslExtClass, "getShouldNsslAlphaAnimation", 0)?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-nssl-no-stock-alpha", method, XposedInterface.Hooker { chain ->
                        // Keep ShadePullMotion stably on Pane.PORTRAIT across rest, pull-down, and
                        // bottom-up collapse/hold so continuous AOSP ShadeInterpolation (0.30..0.88)
                        // drives notification card fade without Pane.STOCK alpha=1.0 lock or hold oscillation.
                        if (AospPanelsBridge.isCombinedQsEnabled()) false else chain.proceed()
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.shade.NotificationPanelViewControllerExImp",
                loader
            )?.let { npvcExClass ->
                // Bypass ColorOS 3000px/s (750dp/s) fling speed cap in NPVC.flingToHeight
                npvcExClass.declaredMethods.firstOrNull {
                    it.name == "getSuitableSpeed" && it.parameterCount == 4
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-unclamped-fling-speed", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        (chain.getArg(0) as? Number)?.toFloat() ?: chain.proceed()
                    })
                }

                npvcExClass.declaredMethods.firstOrNull {
                    it.name == "setFlingToHeightInterpolatorIfNeeded" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-keep-fling-interp", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) null else chain.proceed()
                    })
                }

                // Prevent ColorOS QSFragmentHelper overscroll from swallowing upward collapse drag in QS
                npvcExClass.declaredMethods.firstOrNull {
                    it.name == "handleQsTouch" && it.parameterCount == 1 && it.parameterTypes[0] == MotionEvent::class.java
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-bypass-oplus-handle-qs-touch", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) false else chain.proceed()
                    })
                }
            }

            val flingUtilsClass = Reflect.findClassIfExists("com.android.wm.shell.animation.FlingAnimationUtils", loader)
            val maxLenField = runCatching {
                flingUtilsClass?.getDeclaredField("mMaxLengthSeconds")?.apply { isAccessible = true }
            }.getOrNull()
            val speedUpField = runCatching {
                flingUtilsClass?.getDeclaredField("mSpeedUpFactor")?.apply { isAccessible = true }
            }.getOrNull()
            val applyFling5Method = runCatching {
                flingUtilsClass?.getMethod(
                    "apply",
                    Animator::class.java,
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                )?.apply { isAccessible = true }
            }.getOrNull()

            fun configureFlingUtils(utils: Any?, maxLen: Float, speedUp: Float) {
                if (utils == null) return
                runCatching {
                    maxLenField?.setFloat(utils, maxLen)
                    speedUpField?.setFloat(utils, speedUp)
                }
            }

            var openFlingField: Field? = null
            var closeFlingField: Field? = null
            val pendingUnclampedQsVel = ThreadLocal<Float?>()

            // Intercept FlingAnimationUtils.apply(Animator, float, float, float) so QuickSettingsControllerImpl.flingQs
            // receives true unclamped velocity (> ±7000 px/s) BEFORE ValueAnimator.start() runs
            flingUtilsClass?.declaredMethods?.firstOrNull {
                it.name == "apply" && it.parameterCount == 4
            }?.let { apply4 ->
                ModuleRuntime.hookFast("panels:cos17-qs-fling-apply4-unclamped", apply4, XposedInterface.Hooker { chain ->
                    val overrideVel = pendingUnclampedQsVel.get()
                    if (overrideVel != null && AospPanelsBridge.isCombinedQsEnabled()) {
                        val modified = chain.args.toTypedArray()
                        modified[3] = overrideVel
                        return@Hooker chain.proceed(modified)
                    }
                    chain.proceed()
                })
            }

            Reflect.findClassIfExists(
                "com.android.systemui.shade.NotificationPanelViewController",
                loader
            )?.let { npvcClass ->
                npvcClass.declaredMethods.filter {
                    it.name == "flingToHeight" ||
                        it.name == "createHeightAnimator" ||
                        it.name == "endMotionEvent" ||
                        it.name == "onFlingEnd"
                }.forEach { deoptimizeSafe(it) }

                openFlingField = runCatching {
                    npvcClass.getDeclaredField("mFlingAnimationUtils").apply { isAccessible = true }
                }.getOrNull()
                val qsFlingField = runCatching {
                    npvcClass.getDeclaredField("mQSFlingAnimationUtils").apply { isAccessible = true }
                }.getOrNull()
                closeFlingField = runCatching {
                    npvcClass.getDeclaredField("mFlingAnimationUtilsClosing").apply { isAccessible = true }
                }.getOrNull()
                val dismissFlingField = runCatching {
                    npvcClass.getDeclaredField("mFlingAnimationUtilsDismissing").apply { isAccessible = true }
                }.getOrNull()
                val panelAnimExField = runCatching {
                    npvcClass.getDeclaredField("mPanelAnimationEx").apply { isAccessible = true }
                }.getOrNull()

                // Match marble Android 17 NPVC FlingAnimationUtils (speedUpFactor = 0.6f for responsive flicks)
                fun syncMarbleFlingConfigs(npvc: Any) {
                    latestNpvcRef = WeakReference(npvc)
                    if (!AospPanelsBridge.isCombinedQsEnabled()) return
                    configureFlingUtils(openFlingField?.get(npvc), 0.4f, 0.6f)
                    configureFlingUtils(qsFlingField?.get(npvc), 0.4f, 0.6f)
                    configureFlingUtils(closeFlingField?.get(npvc), 0.5f, 0.6f)
                    configureFlingUtils(dismissFlingField?.get(npvc), 0.45f, 0.6f)
                }

                npvcClass.declaredConstructors.forEachIndexed { idx, ctor ->
                    ModuleRuntime.hookFast("panels:cos17-npvc-fling-init:$idx", ctor, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        chain.thisObject?.let { syncMarbleFlingConfigs(it) }
                        res
                    })
                }

                npvcClass.declaredMethods.filter {
                    it.name == "flingToHeight" || it.name == "loadDimens"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-npvc-fling-sync:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = if (method.name == "loadDimens") chain.proceed() else null
                        chain.thisObject?.let { syncMarbleFlingConfigs(it) }
                        if (method.name == "loadDimens") res else chain.proceed()
                    })
                }

                npvcClass.declaredMethods.firstOrNull {
                    it.name == "onFlingEnd" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-npvc-fling-end-cleanup", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isCombinedQsEnabled()) {
                            val npvc = chain.thisObject
                            val panelAnim = runCatching { if (npvc != null) panelAnimExField?.get(npvc) else null }.getOrNull()
                            if (panelAnim != null) {
                                runCatching { pullDownEndMethod?.invoke(panelAnim) }
                            }
                        }
                        res
                    })
                }
            }

            // 1:1 marble QuickSettingsControllerImpl.flingQs (Unlocked + Lockscreen enter & exit)
            Reflect.findClassIfExists(
                "com.android.systemui.shade.QuickSettingsControllerImpl",
                loader
            )?.let { qsCtrlClass ->
                val animatingField = runCatching {
                    qsCtrlClass.getDeclaredField("mAnimating").apply { isAccessible = true }
                }.getOrNull()
                val animExpandField = runCatching {
                    qsCtrlClass.getDeclaredField("mAnimatorExpand").apply { isAccessible = true }
                }.getOrNull()
                val expAnimField = runCatching {
                    qsCtrlClass.getDeclaredField("mExpansionAnimator").apply { isAccessible = true }
                }.getOrNull()
                val expHeightField = runCatching {
                    qsCtrlClass.getDeclaredField("mExpansionHeight").apply { isAccessible = true }
                }.getOrNull()
                val barStateField = runCatching {
                    qsCtrlClass.getDeclaredField("mBarState").apply { isAccessible = true }
                }.getOrNull()
                val initHeightOnTouchField = runCatching {
                    qsCtrlClass.getDeclaredField("mInitialHeightOnTouch").apply { isAccessible = true }
                }.getOrNull()
                val initTouchYField = runCatching {
                    qsCtrlClass.getDeclaredField("mInitialTouchY").apply { isAccessible = true }
                }.getOrNull()
                val trackingPointerField = runCatching {
                    qsCtrlClass.getDeclaredField("mTrackingPointer").apply { isAccessible = true }
                }.getOrNull()
                val trackingMethod = runCatching {
                    qsCtrlClass.getMethod("isTracking")
                }.getOrNull()
                val expandImmediateMethod = runCatching {
                    qsCtrlClass.getMethod("isExpandImmediate")
                }.getOrNull()
                val computeFracMethod = runCatching {
                    qsCtrlClass.getMethod("computeExpansionFraction")
                }.getOrNull()

                qsCtrlClass.declaredMethods.filter {
                    it.name == "flingQs" && it.parameterCount != 4
                }.forEach { deoptimizeSafe(it) }

                // Pre-start fix for OnePlus 12 QuickSettingsControllerImpl.flingQs:
                // 1) Zero mInitialHeightOnTouch around proceed() on Keyguard so line 986 computes
                //    fValueOf = mExpansionHeight instead of 0.0f (preventing 0ms instant snap on close!)
                // 2) Pass true unclamped velocity via pendingUnclampedQsVel into FlingAnimationUtils.apply
                //    BEFORE ValueAnimator.start() executes inside flingQs (bypassing ±7000 px/s cap cleanly).
                qsCtrlClass.declaredMethods.firstOrNull {
                    it.name == "flingQs" && it.parameterCount == 4
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-marble-fling-qs", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val self = chain.thisObject ?: return@Hooker chain.proceed()
                        val rawVel = (chain.getArg(0) as? Number)?.toFloat() ?: 0f
                        val flingType = (chain.getArg(1) as? Number)?.toInt() ?: 0
                        val isClick = (chain.getArg(3) as? Boolean) == true

                        val savedInitH = runCatching { initHeightOnTouchField?.getFloat(self) }.getOrNull()
                        val expanding = flingType == 0
                        val opposes = (expanding && rawVel < 0f) || (!expanding && rawVel > 0f)
                        if (!isClick) {
                            pendingUnclampedQsVel.set(if (opposes) 0f else rawVel)
                        }
                        if (savedInitH != null && savedInitH != 0f) {
                            runCatching { initHeightOnTouchField?.setFloat(self, 0f) }
                        }
                        try {
                            chain.proceed()
                        } finally {
                            pendingUnclampedQsVel.remove()
                            if (savedInitH != null && savedInitH != 0f) {
                                runCatching { initHeightOnTouchField?.setFloat(self, savedInitH) }
                            }
                        }
                    })
                }

                qsCtrlClass.declaredMethods.firstOrNull {
                    it.name == "onIntercept" && it.parameterCount == 1 && it.parameterTypes[0] == MotionEvent::class.java
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-qs-tail-settle", method, XposedInterface.Hooker { chain ->
                        val self = chain.thisObject
                        val ev = chain.getArg(0) as? MotionEvent
                        if (self != null && ev != null && AospPanelsBridge.isCombinedQsEnabled()) {
                            when (ev.actionMasked) {
                                MotionEvent.ACTION_DOWN -> {
                                    runCatching {
                                        val barState = barStateField?.getInt(self) ?: 0
                                        val animating = animatingField?.getBoolean(self) == true
                                        val expanding = animExpandField?.getBoolean(self) == true
                                        if (barState == 0 && animating && !expanding) {
                                            val frac = (computeFracMethod?.invoke(self) as? Number)?.toFloat() ?: 1f
                                            if (frac in 0.0001f..0.15f) {
                                                (expAnimField?.get(self) as? ValueAnimator)?.end()
                                            }
                                        }
                                    }
                                }
                                MotionEvent.ACTION_MOVE -> {
                                    // Restore AOSP !isExpandImmediate() guard: when Control Center was opened
                                    // directly via top-right swipe (isExpandImmediate == true), QuickSettingsControllerImpl
                                    // MUST NOT intercept upward collapse drags (otherwise NPVC.mTracking stays false and
                                    // handleTouch skips isExpandImmediate, freezing panel until ACTION_UP).
                                    val isImm = runCatching { expandImmediateMethod?.invoke(self) as? Boolean == true }.getOrDefault(false)
                                    val alreadyTracking = runCatching { trackingMethod?.invoke(self) as? Boolean == true }.getOrDefault(false)
                                    if (isImm && !alreadyTracking) {
                                        val ptrId = runCatching { trackingPointerField?.getInt(self) ?: -1 }.getOrDefault(-1)
                                        val idx = ev.findPointerIndex(ptrId).let { if (it < 0) 0 else it }
                                        val initY = runCatching { initTouchYField?.getFloat(self) ?: ev.y }.getOrDefault(ev.y)
                                        val dy = ev.getY(idx) - initY
                                        if (dy < 0f) {
                                            return@Hooker false
                                        }
                                    }
                                }
                            }
                        }
                        chain.proceed()
                    })
                }
            }
            HookLog.i(TAG, "Installed 1:1 marble Android 17 Shade & Control Center motion/fling physics (Unlocked + Lockscreen)")
        }.onFailure {
            HookLog.w(TAG, "QS & Shade motion hook skipped", it)
        }
    }

    private fun installQsDetailDialogShadeHoldGuard(loader: ClassLoader) {
        runCatching {
            listOf(
                "com.android.systemui.statusbar.phone.ActivityStarterImpl",
                "com.android.systemui.statusbar.phone.LegacyActivityStarterImpl",
            ).forEach { clsName ->
                Reflect.findClassIfExists(clsName, loader)?.declaredMethods?.filter {
                    it.name.startsWith("startActivity") ||
                        it.name.startsWith("postStartActivity") ||
                        it.name.startsWith("startPendingIntent")
                }?.forEach { m ->
                    ModuleRuntime.hookFast("panels:cos17-qs-dlg-act:${clsName.substringAfterLast('.')}:${m.name}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) {
                            AospPanelsBridge.notifyQsDialogActivityLaunch()
                        }
                        chain.proceed()
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.animation.DialogTransitionAnimator",
                loader
            )?.declaredMethods?.filter {
                it.name == "createActivityTransitionController"
            }?.forEach { m ->
                ModuleRuntime.hookFast("panels:cos17-qs-dlg-trans-act:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isCombinedQsEnabled()) {
                        AospPanelsBridge.notifyQsDialogActivityLaunch()
                    }
                    chain.proceed()
                })
            }

            listOf(
                "com.android.systemui.shade.ShadeControllerImpl",
                "com.android.systemui.shade.BaseShadeControllerImpl",
            ).forEach { clsName ->
                Reflect.findClassIfExists(clsName, loader)?.declaredMethods?.filter {
                    it.name == "animateCollapseShade" ||
                        it.name == "collapseShade" ||
                        it.name == "closeShadeIfOpen" ||
                        it.name == "instantCollapseShade" ||
                        it.name == "collapseWithDuration" ||
                        it.name == "collapseOnMainThread"
                }?.forEach { m ->
                    ModuleRuntime.hookFast("panels:cos17-qs-dlg-hold-shade:${clsName.substringAfterLast('.')}:${m.name}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                        chain.thisObject?.let { self ->
                            if (self.javaClass.name.endsWith("ShadeControllerImpl")) {
                                latestShadeControllerRef = WeakReference(self)
                            }
                        }
                        if (AospPanelsBridge.isCombinedQsEnabled() && AospPanelsBridge.shouldBlockShadeCollapseFromQsDialog()) {
                            return@Hooker if (m.returnType == Boolean::class.javaPrimitiveType) false else null
                        }
                        chain.proceed()
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.shade.NotificationPanelViewController",
                loader
            )?.declaredMethods?.filter {
                it.name == "collapse" || it.name == "instantCollapse"
            }?.forEach { m ->
                ModuleRuntime.hookFast("panels:cos17-qs-dlg-hold-npvc:${m.name}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isCombinedQsEnabled() && AospPanelsBridge.shouldBlockShadeCollapseFromQsDialog()) {
                        return@Hooker null
                    }
                    chain.proceed()
                })
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.phone.CentralSurfacesImpl",
                loader
            )?.declaredMethods?.filter {
                it.name == "animateCollapsePanels" || it.name == "collapsePanels" || it.name == "postAnimateCollapsePanels"
            }?.forEach { m ->
                ModuleRuntime.hookFast("panels:cos17-qs-dlg-hold-cs:${m.name}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isCombinedQsEnabled() && AospPanelsBridge.shouldBlockShadeCollapseFromQsDialog()) {
                        return@Hooker null
                    }
                    chain.proceed()
                })
            }

            listOf(
                "com.android.systemui.shade.NotificationShadeWindowView",
                "com.oplus.systemui.shade.OplusNotificationShadeWindowViewExImpl",
            ).forEach { clsName ->
                Reflect.findClassIfExists(clsName, loader)?.declaredMethods?.filter {
                    it.name == "onCloseSystemDialogs" || it.name == "collapseShadePanel"
                }?.forEach { m ->
                    val strIdx = m.parameterTypes.indexOfFirst { it == String::class.java }
                    ModuleRuntime.hookFast("panels:cos17-qs-dlg-close-sys:${clsName.substringAfterLast('.')}:${m.name}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val reason = if (strIdx >= 0) chain.getArg(strIdx) as? String else null
                        if (reason == "homekey" || reason == "recentapps" || reason == "fs_gesture" || reason == "dream" || reason == "globalactions") {
                            AospPanelsBridge.clearQsDialogShadeHold()
                            return@Hooker chain.proceed()
                        }
                        if (AospPanelsBridge.shouldBlockShadeCollapseFromQsDialog()) {
                            return@Hooker null
                        }
                        chain.proceed()
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.phone.OplusCentralSurfacesExImpl",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "onScreenTurnedOff"
            }?.let { m ->
                ModuleRuntime.hookFast("panels:cos17-qs-dlg-screen-off", m, XposedInterface.Hooker { chain ->
                    AospPanelsBridge.clearQsDialogShadeHold()
                    AospPanelsBridge.forceCloseShadeDecorForKeyguard()
                    chain.proceed()
                })
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.StatusBarStateControllerImpl",
                loader
            )?.declaredMethods?.filter {
                (it.name == "setState" || it.name == "setUpcomingState") &&
                    it.parameterCount >= 1 &&
                    it.parameterTypes[0] == Int::class.javaPrimitiveType
            }?.forEach { m ->
                ModuleRuntime.hookFast("panels:cos17-sb-state-kg-reset:${m.name}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                    val newState = (chain.getArg(0) as? Number)?.toInt()
                    if (newState == 1) {
                        AospPanelsBridge.forceCloseShadeDecorForKeyguard()
                    }
                    chain.proceed()
                })
            }
            HookLog.i(TAG, "Installed QS detail dialog shade-collapse hold guard")
        }.onFailure {
            HookLog.w(TAG, "QS detail dialog shade-collapse hold guard skipped", it)
        }
    }

    private fun installExternalActivityLaunchShadeAutoCollapse(loader: ClassLoader) {
        runCatching {
            val shadeCtrlClass = Reflect.findClassIfExists("com.android.systemui.shade.ShadeControllerImpl", loader)
            val sbCtrlField = shadeCtrlClass?.let { cls ->
                runCatching { cls.getDeclaredField("mStatusBarStateController").apply { isAccessible = true } }.getOrNull()
            }
            val npvcLazyField = shadeCtrlClass?.let { cls ->
                runCatching { cls.getDeclaredField("mNpvc").apply { isAccessible = true } }.getOrNull()
            }
            val animateCollapse4 = shadeCtrlClass?.let { cls ->
                runCatching {
                    cls.getMethod(
                        "animateCollapseShade",
                        Float::class.javaPrimitiveType,
                        Int::class.javaPrimitiveType,
                        Boolean::class.javaPrimitiveType,
                        Boolean::class.javaPrimitiveType,
                    ).apply { isAccessible = true }
                }.getOrNull()
            }
            val collapseOnMainMethod = shadeCtrlClass?.let { cls ->
                runCatching { cls.getMethod("collapseOnMainThread").apply { isAccessible = true } }.getOrNull()
            }

            val collapseShadeBoolMethod = shadeCtrlClass?.let { cls ->
                runCatching {
                    cls.getMethod("collapseShade", Boolean::class.javaPrimitiveType).apply { isAccessible = true }
                }.getOrNull()
            }

            shadeCtrlClass?.declaredConstructors?.forEachIndexed { idx, ctor ->
                ModuleRuntime.hookFast("panels:cos17-shade-ctrl-capture:$idx", ctor, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    chain.thisObject?.let { latestShadeControllerRef = WeakReference(it) }
                    res
                })
            }

            fun resolveShadeControllerInstance(): Any? {
                latestShadeControllerRef?.get()?.let { return it }
                val mgr = latestCustomRowMgrRef?.get() ?: return null
                val lazyField = customRowShadeCtrlLazyField ?: return null
                return runCatching {
                    val lazyObj = lazyField.get(mgr) ?: return@runCatching null
                    val resolved = lazyObj.javaClass.getMethod("get").invoke(lazyObj)
                    if (resolved != null) {
                        latestShadeControllerRef = WeakReference(resolved)
                    }
                    resolved
                }.getOrNull()
            }

            val mainHandler = android.os.Handler(android.os.Looper.getMainLooper())
            var cachedSbGetStateMethod: Method? = null
            var cachedSbCtrlClass: Class<*>? = null

            fun collapseUnlockedShadeSafely() {
                if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) {
                    mainHandler.post { collapseUnlockedShadeSafely() }
                    return
                }
                runCatching {
                    if (!AospPanelsBridge.isCombinedQsEnabled()) return
                    if (AospPanelsBridge.shouldBlockShadeCollapseFromQsDialog()) return
                    val ctrl = resolveShadeControllerInstance()
                    if (ctrl != null && sbCtrlField != null && shadeCtrlClass != null && shadeCtrlClass.isInstance(ctrl)) {
                        val sbCtrl = sbCtrlField.get(ctrl)
                        if (sbCtrl != null) {
                            val sCls = sbCtrl.javaClass
                            if (sCls !== cachedSbCtrlClass) {
                                cachedSbGetStateMethod = sCls.methods.firstOrNull { it.name == "getState" && it.parameterCount == 0 }
                                cachedSbCtrlClass = sCls
                            }
                            val state = (cachedSbGetStateMethod?.invoke(sbCtrl) as? Number)?.toInt() ?: 0
                            if (state != 0) return
                        }
                    }
                    val npvc = latestNpvcRef?.get() ?: runCatching {
                        val lazyObj = if (ctrl != null && npvcLazyField != null && shadeCtrlClass?.isInstance(ctrl) == true) {
                            npvcLazyField.get(ctrl)
                        } else null
                        lazyObj?.javaClass?.getMethod("get")?.invoke(lazyObj)
                    }.getOrNull()
                    if (npvc != null) {
                        val tracking = runCatching {
                            findHierarchyMethod(npvc.javaClass, "isTracking", 0)?.invoke(npvc) as? Boolean
                        }.getOrNull() ?: false
                        if (tracking) return
                        val expanded = runCatching {
                            findHierarchyMethod(npvc.javaClass, "isPanelExpanded", 0)?.invoke(npvc) as? Boolean
                        }.getOrNull() ?: true
                        if (!expanded && !AospPanelsBridge.isShadeDecorOpen() && AospPanelsBridge.currentShadeExpansionFraction() <= 0.02f) {
                            return
                        }
                    }
                    AospPanelsBridge.clearQsDialogShadeHold()
                    if (ctrl != null && animateCollapse4 != null && shadeCtrlClass?.isInstance(ctrl) == true) {
                        animateCollapse4.invoke(ctrl, 1.0f, 0, false, false)
                    } else if (ctrl != null && collapseShadeBoolMethod != null && shadeCtrlClass?.isInstance(ctrl) == true) {
                        collapseShadeBoolMethod.invoke(ctrl, true)
                    } else if (ctrl != null) {
                        val anyCollapse = findHierarchyMethod(ctrl.javaClass, "collapseShade", 1) ?: collapseOnMainMethod
                        if (anyCollapse != null) {
                            if (anyCollapse.parameterCount == 1) anyCollapse.invoke(ctrl, true) else anyCollapse.invoke(ctrl)
                        }
                    } else if (npvc != null) {
                        findHierarchyMethod(npvc.javaClass, "collapse", 3)?.invoke(npvc, 1.0f, true, false)
                    }
                }
            }

            // Capture OplusCustomRowControllerManager.shadeController Lazy + auto-collapse on OplusCustomRow plugin activity start
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.customcard.OplusCustomRowControllerManager",
                loader
            )?.let { customMgrCls ->
                customRowShadeCtrlLazyField = runCatching {
                    customMgrCls.getDeclaredField("shadeController").apply { isAccessible = true }
                }.getOrNull()
                customMgrCls.declaredConstructors.forEachIndexed { idx, ctor ->
                    ModuleRuntime.hookFast("panels:cos17-customrow-mgr-capture:$idx", ctor, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        chain.thisObject?.let { latestCustomRowMgrRef = WeakReference(it) }
                        res
                    })
                }
                customMgrCls.declaredMethods.firstOrNull {
                    it.name == "callPluginStartActivity" && it.parameterCount == 2
                }?.let { m ->
                    ModuleRuntime.hookFast("panels:cos17-customrow-start-collapse", m, XposedInterface.Hooker { chain ->
                        chain.thisObject?.let { latestCustomRowMgrRef = WeakReference(it) }
                        val res = chain.proceed()
                        if (AospPanelsBridge.isCombinedQsEnabled() &&
                            (AospPanelsBridge.isShadeDecorOpen() || AospPanelsBridge.currentShadeExpansionFraction() > 0.05f)
                        ) {
                            collapseUnlockedShadeSafely()
                        }
                        res
                    })
                }
            }

            // Auto-collapse Combined Shade when Fluid Cloud / Seedling plugin launches an external Activity or Share sheet
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.seeding.SeedlingPluginManager\$SeedlingHost",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "call" && it.parameterCount == 1 && it.parameterTypes[0] == android.os.Bundle::class.java
            }?.let { m ->
                ModuleRuntime.hookFast("panels:cos17-seedling-launch-collapse", m, XposedInterface.Hooker { chain ->
                    val bundle = chain.getArg(0) as? android.os.Bundle
                    val methodStr = runCatching { bundle?.getString("method") }.getOrNull()
                    val res = chain.proceed()
                    if (methodStr != null && AospPanelsBridge.isCombinedQsEnabled() &&
                        (methodStr == "startActivityAsUser" ||
                            methodStr == "startPendingIntent" ||
                            methodStr == "startTask" ||
                            methodStr == "loopStartActivity" ||
                            methodStr == "startSettingIntent") &&
                        (AospPanelsBridge.isShadeDecorOpen() || AospPanelsBridge.currentShadeExpansionFraction() > 0.05f)
                    ) {
                        collapseUnlockedShadeSafely()
                    }
                    res
                })
            }

            listOf(
                "com.oplus.systemui.separate.OplusSeparateNotificationAndQSExImpl",
                "com.oplus.systemui.separate.OplusSeparateQSManager",
            ).forEach { clsName ->
                Reflect.findClassIfExists(clsName, loader)?.declaredMethods?.filter {
                    it.name == "collapseQSPanel"
                }?.forEach { m ->
                    ModuleRuntime.hookFast("panels:cos17-sep-qs-collapse-fwd:${clsName.substringAfterLast('.')}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isCombinedQsEnabled() &&
                            (AospPanelsBridge.isShadeDecorOpen() || AospPanelsBridge.currentShadeExpansionFraction() > 0.05f)
                        ) {
                            collapseUnlockedShadeSafely()
                        }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.shared.system.TaskStackChangeListeners\$Impl",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "handleMessage" && it.parameterCount == 1 && it.parameterTypes[0] == android.os.Message::class.java
            }?.let { m ->
                ModuleRuntime.hookFast("panels:cos17-task-stack-shade-collapse", m, XposedInterface.Hooker { chain ->
                    val msg = chain.getArg(0) as? android.os.Message
                    val what = msg?.what ?: -1
                    val msgObj = msg?.obj
                    val msgArg1 = msg?.arg1 ?: -1
                    val res = chain.proceed()
                    if (what != 1 && what != 12 && what != 14) return@Hooker res
                    if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker res
                    val shadeOpen = AospPanelsBridge.isShadeDecorOpen() || AospPanelsBridge.currentShadeExpansionFraction() > 0.08f
                    if (!shadeOpen || AospPanelsBridge.shouldBlockShadeCollapseFromQsDialog()) return@Hooker res

                    val directSnap: Pair<Int, String>? = when (what) {
                        12 -> (msgObj as? android.content.ComponentName)?.let { msgArg1 to it.flattenToShortString() }
                        14 -> (msgObj as? android.app.ActivityManager.RunningTaskInfo)?.let { rti ->
                            val comp = rti.topActivity ?: rti.baseActivity
                            if (comp != null) rti.taskId to comp.flattenToShortString() else null
                        }
                        else -> null
                    }
                    val snap = directSnap ?: queryForegroundTopTask() ?: return@Hooker res
                    val curTaskId = snap.first
                    val curTop = snap.second
                    if (curTop.isEmpty() || curTop.startsWith("com.android.systemui/")) return@Hooker res

                    val isShareOrCaptureActivity =
                        curTop.contains("Chooser", ignoreCase = true) ||
                            curTop.contains("Resolver", ignoreCase = true) ||
                            curTop.contains("Share", ignoreCase = true) ||
                            curTop.startsWith("com.oplus.screenshot/") ||
                            curTop.startsWith("com.oplus.screenrecorder/") ||
                            curTop.startsWith("com.coloros.oshare/")

                    val now = android.os.SystemClock.uptimeMillis()
                    val baselineReady = shadeWatchActive && (now - shadeOpenBaselineAtUptimeMs >= 80L)
                    val activityChanged = baselineReady &&
                        (
                            (shadeOpenBaselineTopActivity.isNotEmpty() && curTop != shadeOpenBaselineTopActivity) ||
                                (curTaskId != -1 && shadeOpenBaselineTaskId != -1 && curTaskId != shadeOpenBaselineTaskId)
                            )

                    if (activityChanged || isShareOrCaptureActivity || ((what == 12 || what == 14) && baselineReady)) {
                        shadeOpenBaselineTaskId = curTaskId
                        shadeOpenBaselineTopActivity = curTop
                        collapseUnlockedShadeSafely()
                    }
                    res
                })
            }
            HookLog.i(TAG, "Installed external Activity / Share sheet launch Shade auto-collapse")
        }.onFailure {
            HookLog.w(TAG, "External Activity launch Shade auto-collapse skipped", it)
        }
    }

    private fun installQsTileLabelFitFix(loader: ClassLoader) {
        runCatching {
            val defaultsClass = Reflect.findClassIfExists(
                "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileDefaults",
                loader
            )
            // Update both static final fields (in case of direct field reads) and getters on CommonTileDefaults
            if (defaultsClass != null) {
                runCatching {
                    val unsafeCls = Class.forName("sun.misc.Unsafe")
                    val unsafe = unsafeCls.getDeclaredField("theUnsafe").apply { isAccessible = true }.get(null)
                    val staticBase = unsafeCls.getMethod("staticFieldBase", Field::class.java)
                    val staticOffset = unsafeCls.getMethod("staticFieldOffset", Field::class.java)
                    val putFloat = unsafeCls.getMethod("putFloat", Any::class.java, Long::class.javaPrimitiveType, Float::class.javaPrimitiveType)
                    defaultsClass.declaredFields.firstOrNull { it.name == "TileLabelBlurWidth" }?.let { f ->
                        putFloat.invoke(unsafe, staticBase.invoke(unsafe, f), staticOffset.invoke(unsafe, f), 2.0f)
                    }
                    defaultsClass.declaredFields.firstOrNull { it.name == "TileEndPadding" }?.let { f ->
                        putFloat.invoke(unsafe, staticBase.invoke(unsafe, f), staticOffset.invoke(unsafe, f), 6.0f)
                    }
                }
            }
            defaultsClass?.declaredMethods?.firstOrNull {
                it.name.contains("getTileLabelBlurWidth") && it.returnType == Float::class.javaPrimitiveType
            }?.let { m ->
                ModuleRuntime.hookFast("panels:cos17-qs-label-blur-width", m, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isCombinedQsEnabled()) 2.0f else chain.proceed()
                })
            }
            defaultsClass?.declaredMethods?.firstOrNull {
                it.name.contains("getTileEndPadding") && it.returnType == Float::class.javaPrimitiveType
            }?.let { m ->
                ModuleRuntime.hookFast("panels:cos17-qs-tile-end-pad", m, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isCombinedQsEnabled()) 8.0f else chain.proceed()
                })
            }
            defaultsClass?.declaredMethods?.firstOrNull {
                it.name == "getStartPadding" && it.returnType == Float::class.javaPrimitiveType
            }?.let { m ->
                ModuleRuntime.hookFast("panels:cos17-qs-tile-start-pad", m, XposedInterface.Hooker { chain ->
                    val orig = (chain.proceed() as? Float) ?: return@Hooker 12.0f
                    if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker orig
                    if (isNarrowScreenFast()) orig.coerceAtMost(8.0f) else orig
                })
            }
            defaultsClass?.declaredMethods?.firstOrNull {
                it.name == "getDualTargetEndPadding" && it.returnType == Float::class.javaPrimitiveType
            }?.let { m ->
                ModuleRuntime.hookFast("panels:cos17-qs-dual-end-pad", m, XposedInterface.Hooker { chain ->
                    val orig = (chain.proceed() as? Float) ?: return@Hooker 8.0f
                    if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker orig
                    if (isNarrowScreenFast()) orig.coerceAtMost(6.0f) else orig
                })
            }
            defaultsClass?.declaredMethods?.firstOrNull {
                it.name == "getToggleTargetSize" && it.returnType == Float::class.javaPrimitiveType
            }?.let { m ->
                ModuleRuntime.hookFast("panels:cos17-qs-toggle-target-size", m, XposedInterface.Hooker { chain ->
                    val orig = (chain.proceed() as? Float) ?: return@Hooker 56.0f
                    if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker orig
                    if (isNarrowScreenFast()) orig.coerceAtMost(48.0f) else orig
                })
            }

            val textStyleClass = Reflect.findClassIfExists("androidx.compose.ui.text.TextStyle", loader)
            val fontSizeField = runCatching {
                textStyleClass?.getDeclaredField("spanStyle")?.apply { isAccessible = true }
            }.getOrNull()
            val spanFontSizeField = runCatching {
                fontSizeField?.type?.getDeclaredField("fontSize")?.apply { isAccessible = true }
            }.getOrNull()
            val paraStyleField = runCatching {
                textStyleClass?.getDeclaredField("paragraphStyle")?.apply { isAccessible = true }
            }.getOrNull()
            val paraLineHeightField = runCatching {
                paraStyleField?.type?.getDeclaredField("lineHeight")?.apply { isAccessible = true }
            }.getOrNull()

            // Pure IEEE-754 Compose TextUnit(Sp) packer: immune to R8 stripping TextUnitKt.getSp(double)!
            fun packSp(sp: Float): Long = 4294967296L or (java.lang.Float.floatToRawIntBits(sp).toLong() and 0xFFFFFFFFL)

            val scaledQsMidStyleCache = ConcurrentHashMap<Any, Any>()
            val scaledQsLongStyleCache = ConcurrentHashMap<Any, Any>()
            val scaledEditStyleCache = ConcurrentHashMap<Any, Any>()

            val unsafePair = runCatching {
                val unsafeCls = Class.forName("sun.misc.Unsafe")
                val unsafe = unsafeCls.getDeclaredField("theUnsafe").apply { isAccessible = true }.get(null)
                val alloc = unsafeCls.getMethod("allocateInstance", Class::class.java)
                unsafe to alloc
            }.getOrNull()
            val classFieldsCache = ConcurrentHashMap<Class<*>, List<Field>>()
            fun copyableFieldsOf(cls: Class<*>): List<Field> =
                classFieldsCache.getOrPut(cls) {
                    val list = ArrayList<Field>()
                    var c: Class<*>? = cls
                    while (c != null && c != Any::class.java) {
                        for (f in c.declaredFields) {
                            if (Modifier.isStatic(f.modifiers)) continue
                            f.isAccessible = true
                            list.add(f)
                        }
                        c = c.superclass
                    }
                    list
                }

            fun cloneTextStyleWithSp(baseStyle: Any, fontSp: Double, lineSp: Double, cache: ConcurrentHashMap<Any, Any>): Any {
                cache[baseStyle]?.let { return it }
                val created = runCatching {
                    val (unsafe, alloc) = unsafePair ?: return@runCatching baseStyle
                    if (fontSizeField == null || spanFontSizeField == null) return@runCatching baseStyle
                    val newFontUnit = packSp(fontSp.toFloat())
                    val newLineUnit = packSp(lineSp.toFloat())
                    val baseSpan = fontSizeField.get(baseStyle) ?: return@runCatching baseStyle
                    val basePara = paraStyleField?.get(baseStyle)
                    fun shallowClone(src: Any): Any {
                        val dst = alloc.invoke(unsafe, src.javaClass)
                        for (f in copyableFieldsOf(src.javaClass)) {
                            f.set(dst, f.get(src))
                        }
                        return dst
                    }
                    val clonedSpan = shallowClone(baseSpan)
                    spanFontSizeField.setLong(clonedSpan, newFontUnit)
                    val clonedStyle = shallowClone(baseStyle)
                    fontSizeField.set(clonedStyle, clonedSpan)
                    if (basePara != null && paraStyleField != null && paraLineHeightField != null) {
                        val clonedPara = shallowClone(basePara)
                        paraLineHeightField.setLong(clonedPara, newLineUnit)
                        paraStyleField.set(clonedStyle, clonedPara)
                    }
                    clonedStyle
                }.getOrDefault(baseStyle)
                cache[baseStyle] = created
                return created
            }

            // Keep LargeTileLabels, SmallTileContent, EditTileKt, and PaginatedGridLayout.TileGrid in AOT/JIT
            // compiled machine code (never deoptimize large @Composable functions into Switch interpreter!).
            Reflect.findClassIfExists(
                "com.android.systemui.qs.panels.ui.compose.infinitegrid.CommonTileKt",
                loader
            )?.let { commonTileKt ->
                commonTileKt.declaredMethods.filter {
                    it.name == "TileLabel" && it.parameterCount >= 6
                }.forEach { m ->
                    val styleIdx = m.parameterTypes.indexOfFirst { textStyleClass != null && it == textStyleClass }
                    ModuleRuntime.hookFast("panels:cos17-qs-tile-label-fit:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val label = chain.getArg(0) as? String ?: return@Hooker chain.proceed()
                        if (isNarrowScreenFast() && label.length >= 12 && styleIdx >= 0) {
                            val args = chain.args.toTypedArray()
                            val baseStyle = args[styleIdx]
                            if (baseStyle != null) {
                                args[styleIdx] = if (label.length >= 15) {
                                    cloneTextStyleWithSp(baseStyle, 10.6, 13.5, scaledQsLongStyleCache)
                                } else {
                                    cloneTextStyleWithSp(baseStyle, 11.4, 14.5, scaledQsMidStyleCache)
                                }
                                return@Hooker chain.proceed(args)
                            }
                        }
                        chain.proceed()
                    })
                }
            }
            HookLog.i(TAG, "Installed QS & EditTile label truncation fit hooks")
        }.onFailure {
            HookLog.w(TAG, "QS & EditTile label fit hook skipped", it)
        }
    }

    private fun installQsPagerEdgeClipFix(loader: ClassLoader) {
        runCatching {
            val paginatedClass = Reflect.findClassIfExists(
                "com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout",
                loader
            ) ?: return
            val modifierClass = Reflect.findClassIfExists("androidx.compose.ui.Modifier", loader) ?: return
            val clipKtClass = Reflect.findClassIfExists("androidx.compose.ui.draw.ClipKt", loader) ?: return
            val clipToBoundsMethod = clipKtClass.declaredMethods.firstOrNull {
                it.name == "clipToBounds" && it.parameterCount == 1 && it.parameterTypes[0] == modifierClass
            }?.apply { isAccessible = true } ?: return

            // Wrap PaginatedGridLayout.TileGrid's own outer Column Modifier with ClipKt.clipToBounds(modifier)
            // so the -InterPageSpacing HorizontalPager inside clips strictly at the 16dp-inset QS container
            // aligned 1:1 with the Brightness slider and Media card without shifting resting tile widths!
            paginatedClass.declaredMethods.filter {
                it.name == "TileGrid" && it.parameterTypes.contains(modifierClass)
            }.forEach { m ->
                val modIdx = m.parameterTypes.indexOfFirst { it == modifierClass }
                ModuleRuntime.hookFast("panels:cos17-qs-paginated-outer-clip:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isCombinedQsEnabled() || modIdx < 0) return@Hooker chain.proceed()
                    val args = chain.args.toTypedArray()
                    val origMod = args[modIdx]
                    if (origMod != null) {
                        val clipped = runCatching { clipToBoundsMethod.invoke(null, origMod) }.getOrNull()
                        if (clipped != null) {
                            args[modIdx] = clipped
                            return@Hooker chain.proceed(args)
                        }
                    }
                    chain.proceed()
                })
            }
            HookLog.i(TAG, "Installed Full QS PaginatedGridLayout 16dp outer clipToBounds fix")
        }.onFailure {
            HookLog.w(TAG, "Full QS PaginatedGridLayout edge clip fix skipped", it)
        }
    }

    private fun resolveMarbleQsIconRes(spec: String, label: String, state: Int, secondaryLabel: String): Int? {
        val active = state == 2
        val s = spec.removePrefix("oplus_")
        return when {
            s == "wifi" || s == "internet" || (!s.startsWith("custom(") && (label == "wi-fi" || label == "wlan")) ->
                if (active) R.drawable.qs_evox_wifi_on else R.drawable.qs_evox_wifi_off
            s == "bt" || s == "bluetooth" -> {
                if (!active) {
                    R.drawable.qs_evox_bt_off
                } else if (secondaryLabel.isNotBlank() &&
                    !secondaryLabel.equals("on", ignoreCase = true) &&
                    !secondaryLabel.contains("not connected", ignoreCase = true) &&
                    !secondaryLabel.contains("未连接")
                ) {
                    R.drawable.qs_evox_bt_connected
                } else {
                    R.drawable.qs_evox_bt_on
                }
            }
            s == "flashlight" || s == "torch" || (!s.startsWith("custom(") && (label == "torch" || label == "flashlight" || label == "手电筒")) ->
                if (active) R.drawable.qs_evox_flashlight_on else R.drawable.qs_evox_flashlight_off
            s == "cell" || s == "cellular" || s == "mobile" || s == "mobiledata" || s == "mobile_data" ||
                (!s.startsWith("custom(") && (label == "sim1" || label == "sim2" || label == "mobile data" || label == "移动数据")) ->
                if (active) R.drawable.qs_evox_cell_on else R.drawable.qs_evox_cell_off
            s == "dnd" || s == "modes" || s == "zen" || s == "nodisturb" ->
                if (active) R.drawable.qs_evox_dnd_on else R.drawable.qs_evox_dnd_off
            s == "hotspot" ->
                if (active) R.drawable.qs_evox_hotspot_on else R.drawable.qs_evox_hotspot_off
            s == "airplane" || (!s.startsWith("custom(") && (label.contains("aeroplane") || label.contains("airplane") || label == "飞行模式")) ->
                if (active) R.drawable.qs_evox_airplane_on else R.drawable.qs_evox_airplane_off
            s == "rotation" || s == "autorotate" ->
                if (active) R.drawable.qs_evox_autorotate_on else R.drawable.qs_evox_autorotate_off
            s == "battery" || s == "powersave" ->
                if (active) R.drawable.qs_evox_battery_saver_on else R.drawable.qs_evox_battery_saver_off
            s == "saver" || s == "datasaver" || s == "data_saver" ->
                if (active) R.drawable.qs_evox_data_saver_on else R.drawable.qs_evox_data_saver_off
            s == "location" ->
                if (active) R.drawable.qs_evox_location_on else R.drawable.qs_evox_location_off
            s == "dark" || s == "darkmode" || s == "uimodenight" || s == "ui_mode_night" ->
                if (active) R.drawable.qs_evox_dark_on else R.drawable.qs_evox_dark_off
            s == "night" || s == "nightlight" || s == "eyecomfort" || s.contains("screen_temperature") ->
                if (active) R.drawable.qs_evox_nightlight_on else R.drawable.qs_evox_nightlight_off
            s == "qr_code_scanner" || s == "qrcodescanner" || s == "qrcode" || s == "aliscan" ||
                (!s.startsWith("custom(") && (label == "qr code" || label == "扫一扫")) ->
                R.drawable.qs_evox_qr_code
            s == "calculator" -> R.drawable.qs_evox_calculator
            s == "camera" || s == "cameratoggle" || s == "camera_toggle" ->
                if (active) R.drawable.qs_evox_camera_on else R.drawable.qs_evox_camera_off
            s == "mic" || s == "microphone" || s == "microphonetoggle" || s == "microphone_toggle" ->
                if (active) R.drawable.qs_evox_mic_on else R.drawable.qs_evox_mic_off
            s == "vpn" || s.contains("vpntile") -> R.drawable.qs_evox_vpn
            s == "ringer" || s == "ringermode" || s == "threestageringermode" || s == "mute" -> {
                when {
                    secondaryLabel.contains("vibrate", true) || secondaryLabel.contains("振动") -> R.drawable.qs_evox_ringer_vibrate
                    !active || secondaryLabel.contains("silent", true) || secondaryLabel.contains("静音") -> R.drawable.qs_evox_ringer_silent
                    else -> R.drawable.qs_evox_ringer_audible
                }
            }
            s == "autobrightness" || s == "auto_brightness" ->
                if (active) R.drawable.qs_evox_brightness_auto_on else R.drawable.qs_evox_brightness_auto_off
            s == "nfc" -> R.drawable.qs_evox_nfc
            s == "cast" || s == "wfd" -> R.drawable.qs_evox_cast
            s == "alarm" -> R.drawable.qs_evox_alarm
            s == "screenrecord" || s.contains("screenrecorder") ->
                if (active) R.drawable.qs_evox_screen_record_on else R.drawable.qs_evox_screen_record_off
            s == "screenshot" || s.contains("screenshot") ||
                (!s.startsWith("custom(") && (label == "screenshot" || label == "截屏" || label == "屏幕截图")) ->
                R.drawable.qs_evox_screenshot
            else -> null
        }
    }

    private fun loadModuleDrawable(hostContext: Context, resId: Int): Drawable? {
        val res = moduleResources(hostContext) ?: return null
        drawableStateCache[resId]?.let { cs ->
            return runCatching { cs.newDrawable(res).mutate() }.getOrNull()
        }
        return runCatching {
            val d = res.getDrawable(resId, null) ?: return null
            d.constantState?.let { drawableStateCache[resId] = it }
            d.mutate()
        }.getOrNull()
    }

    private fun moduleResources(hostContext: Context): Resources? {
        modResCache?.let { return it }
        return runCatching {
            val apkPath = ModuleRuntime.moduleSourceDir()
            val pm = hostContext.packageManager
            val pkgInfo = pm.getPackageArchiveInfo(apkPath, 0) ?: return null
            val appInfo = pkgInfo.applicationInfo ?: return null
            appInfo.sourceDir = apkPath
            appInfo.publicSourceDir = apkPath
            pm.getResourcesForApplication(appInfo).also { modResCache = it }
        }.getOrNull()
    }
}
