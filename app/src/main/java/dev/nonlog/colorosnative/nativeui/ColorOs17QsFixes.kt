package dev.nonlog.colorosnative.nativeui

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Context
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import android.view.WindowManager
import android.view.animation.PathInterpolator
import dev.nonlog.colorosnative.R
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Constructor
import java.lang.reflect.Executable
import java.lang.reflect.Field
import java.lang.reflect.Modifier
import kotlin.math.abs

/**
 * ColorOS 17 Android 17 M3 Expressive fixes for AOSP Quick Settings (`QSFragmentCompose`):
 * 1. Stamps `QSTile.State.spec` from `TileViewModel.spec` so Oplus tiles never lose their tile spec.
 * 2. Replaces ColorOS Oplus QS tile icons (`wifi`, `bt`, `flashlight`, `cell`, `dnd`, `hotspot`,
 *    `airplane`, `rotation`, `battery`, `nfc`, `cast`, `alarm`, `screenrecord`, `location`, `dark`,
 *    `qr_code_scanner`, `calculator`, `camera`, `mic`, `datasaver`, `night`, `vpn`, `ringer`) with
 *    authentic `marble` (Evolution X 12.4 Android 17) standalone `<vector>` drawables.
 * 3. Hides engineering build string `"17 (CP2A.260605.016)"` in Expanded QS (`BuildNumberViewModel`).
 * 4. Unlocks `ScrimController.isBlurCurrentlySupported` when cross-window blur is active so
 *    `ShadeBackdrop` renders real frosted wallpaper blur behind Quick Settings & Notification Shade.
 * 5. Restores Android 17 M3 Expressive damped spatial physics on QS & Shade expand/collapse instead
 *    of ColorOS's stiff `439f`/`986.96f` snap-shut springs and `200ms` close duration.
 */
internal object ColorOs17QsFixes {
    private const val TAG = "ColorOSNative-QSIcons"

    @Volatile private var modResCache: Resources? = null
    @Volatile private var directCollapseFromExpandedQs: Boolean = false
    @Volatile private var directCollapseImmediateOwned: Boolean = false
    private val m3SpatialInterpolator by lazy { PathInterpolator(0.2f, 0f, 0f, 1f) }

    fun install(loader: ClassLoader) {
        installTileViewModelSpecStamp(loader)
        installQsTileIconReplacement(loader)
        installQsBuildNumberSuppression(loader)
        installShadeBlurSupportFix(loader)
        installQsAndShadeMotionFix(loader)
        installExpandedQsDirectCollapseFix(loader)
    }

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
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

            deoptimizeSafe(getCurrentStateMethod)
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

            Reflect.findClassIfExists(
                "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt",
                loader
            )?.declaredMethods?.filter {
                it.name == "Tile" || it.name == "LargeStaticTile" || it.name == "SmallStaticTile"
            }?.forEach { deoptimizeSafe(it) }

            Reflect.findClassIfExists(
                "com.android.systemui.qs.panels.ui.compose.infinitegrid.TileKt\$Tile\$3\$icon\$2\$1\$1",
                loader
            )?.declaredMethods?.filter { it.name == "emit" }?.forEach { deoptimizeSafe(it) }

            deoptimizeSafe(toIconProvider)
            ModuleRuntime.hookFast("panels:cos17-qs-tile-icons", toIconProvider, XposedInterface.Hooker { chain ->
                if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                val rawState = chain.args.getOrNull(0) ?: return@Hooker chain.proceed()
                val ctx = AospPanelsBridge.hostApplicationContext() ?: return@Hooker chain.proceed()

                val rawSpec = (runCatching { specField.get(rawState) as? String }.getOrNull())?.lowercase()?.trim().orEmpty()
                val labelText = (runCatching { labelField?.get(rawState) as? CharSequence }.getOrNull())
                    ?.toString()?.lowercase()?.trim().orEmpty()
                val tileState = runCatching { stateField.getInt(rawState) }.getOrDefault(1)
                val secondary = (runCatching { secondaryLabelField?.get(rawState) as? CharSequence }.getOrNull())
                    ?.toString().orEmpty()

                val resId = resolveMarbleQsIconRes(rawSpec, labelText, tileState, secondary) ?: return@Hooker chain.proceed()
                val drawable = loadModuleDrawable(ctx, resId) ?: return@Hooker chain.proceed()
                val iconObj = runCatching { drawableIconCtor.newInstance(drawable) }.getOrNull()
                    ?: return@Hooker chain.proceed()

                val copied = runCatching { copyMethod.invoke(rawState) }.getOrNull() ?: return@Hooker chain.proceed()
                iconField.set(copied, iconObj)
                iconSupplierField?.set(copied, null)
                chain.proceed(arrayOf(copied))
            })
            HookLog.i(TAG, "Installed Android 17 marble QS tile icon replacement hook (25+ tile types)")
        }.onFailure {
            HookLog.w(TAG, "QS tile icon replacement hook skipped", it)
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

            deoptimizeSafe(getBuildNumber)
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
            val scrimCtrlClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.phone.ScrimController",
                loader
            ) ?: return
            val blurSupportedMethod = scrimCtrlClass.declaredMethods.firstOrNull {
                it.name == "isBlurCurrentlySupported" && it.parameterCount == 0
            } ?: return
            deoptimizeSafe(blurSupportedMethod)
            ModuleRuntime.hookFast("panels:cos17-scrim-blur-supported", blurSupportedMethod, XposedInterface.Hooker { chain ->
                val res = chain.proceed() as? Boolean ?: false
                if (res || (!AospPanelsBridge.isCombinedQsEnabled() && !AospPanelsBridge.isNotificationCardsEnabled())) {
                    return@Hooker res
                }
                val ctx = AospPanelsBridge.hostApplicationContext() ?: return@Hooker res
                val wm = ctx.getSystemService(WindowManager::class.java)
                wm?.isCrossWindowBlurEnabled == true
            })
            HookLog.i(TAG, "Installed ColorOS 17 ShadeBackdrop blur support unlock")
        }.onFailure {
            HookLog.w(TAG, "ShadeBackdrop blur support unlock skipped", it)
        }
    }

    /**
     * Replaces ColorOS 17's aggressive Shade/QS close springs (`439f` / `986.96f` stiffness, `200ms`
     * duration) with Android 17 M3 Expressive spatial motion (`stiffness = 240..300f`, `damping = 0.92f`,
     * `380..480ms` damped spatial curve) so expanding and collapsing QS/Shade matches `marble`.
     */
    private fun installQsAndShadeMotionFix(loader: ClassLoader) {
        runCatching {
            fun tuneSpring(anim: Any?, stiffness: Float, damping: Float) {
                if (anim == null) return
                runCatching {
                    val getSpring = anim.javaClass.methods.firstOrNull {
                        it.name == "getSpring" && it.parameterCount == 0
                    } ?: return@runCatching
                    val force = getSpring.invoke(anim) ?: return@runCatching
                    force.javaClass.methods.firstOrNull {
                        it.name == "setStiffness" && it.parameterCount == 1
                    }?.invoke(force, stiffness)
                    force.javaClass.methods.firstOrNull {
                        it.name == "setDampingRatio" && it.parameterCount == 1
                    }?.invoke(force, damping)
                }
            }

            // 1. OplusPanelAnimationExImpl + OplusSpringAnimation: damp 986.96f / 439f snap springs & high fling velocities
            Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.OplusSpringAnimation",
                loader
            )?.declaredConstructors?.forEachIndexed { idx, ctor ->
                deoptimizeSafe(ctor)
                ModuleRuntime.hookFast("panels:cos17-oplus-spring-vel:$idx", ctor, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                    val args = chain.args.toTypedArray()
                    if (args.size >= 5 && args[4] is Float) {
                        val rawVel = (args[4] as Float)
                        args[4] = (rawVel * 0.42f).coerceIn(-2100f, 2100f)
                    }
                    chain.proceed(args)
                })
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl",
                loader
            )?.let { panelAnimClass ->
                val oplusSpringClass = Reflect.findClassIfExists(
                    "com.oplus.systemui.panelanimation.OplusSpringAnimation",
                    loader
                )
                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "setupPanelCloseAnimationDuration" && it.parameterCount == 1
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-shade-close-dur", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker res
                        val anim = chain.args.getOrNull(0) as? Animator ?: return@Hooker res
                        if (oplusSpringClass?.isInstance(anim) != true) {
                            val targetDur = (anim.duration * 1.55f).toLong().coerceIn(380L, 500L)
                            anim.duration = targetDur
                            if (anim is ValueAnimator) {
                                anim.interpolator = m3SpatialInterpolator
                            }
                        }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl\$PanelExpandedFraction",
                loader
            )?.let { fracClass ->
                val fracAnimField = runCatching {
                    fracClass.getDeclaredField("fractionAnimation").apply { isAccessible = true }
                }.getOrNull()
                val blurAnimField = runCatching {
                    fracClass.getDeclaredField("blurFractionAnimation").apply { isAccessible = true }
                }.getOrNull()

                fracClass.declaredMethods.filter {
                    (it.name == "getFractionAnimationStiffness" || it.name == "getBlurFractionAnimationStiffness") &&
                        it.parameterCount == 0
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-frac-stiff:${method.name}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) 230f else chain.proceed()
                    })
                }

                fracClass.declaredMethods.filter {
                    it.name == "expandedTo" && it.parameterCount >= 1
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-shade-frac-spring:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val self = chain.thisObject
                        val target = (chain.args.getOrNull(0) as? Number)?.toFloat() ?: 0f
                        val expanding = target > 0.05f
                        val stiffness = if (expanding) 245f else 205f
                        val damping = 0.94f
                        if (self != null) {
                            tuneSpring(fracAnimField?.get(self), stiffness, damping)
                            tuneSpring(blurAnimField?.get(self), stiffness, damping)
                        }
                        val res = chain.proceed()
                        if (self != null) {
                            tuneSpring(fracAnimField?.get(self), stiffness, damping)
                            tuneSpring(blurAnimField?.get(self), stiffness, damping)
                        }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl\$PanelTranslationYValue",
                loader
            )?.let { transClass ->
                val transAnimField = runCatching {
                    transClass.getDeclaredField("translationYAnimation").apply { isAccessible = true }
                }.getOrNull()
                val kgAnimField = runCatching {
                    transClass.getDeclaredField("keyguardHAnimation").apply { isAccessible = true }
                }.getOrNull()

                transClass.declaredMethods.filter {
                    it.name == "animateToFinalPosition" ||
                        it.name == "animateExpandTranslationY" ||
                        it.name == "updateKeyguardQs"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    val isKgExpand = method.name == "animateExpandTranslationY"
                    val isKgQs = method.name == "updateKeyguardQs"
                    ModuleRuntime.hookFast("panels:cos17-shade-trans-spring:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val self = chain.thisObject
                        val expanding = when {
                            isKgQs -> true
                            isKgExpand -> (chain.args.getOrNull(2) as? Boolean) ?: false
                            else -> (chain.args.getOrNull(1) as? Boolean) ?: false
                        }
                        val stiffness = if (expanding) 240f else 205f
                        val damping = 0.94f
                        if (self != null) {
                            tuneSpring(transAnimField?.get(self), stiffness, damping)
                            tuneSpring(kgAnimField?.get(self), 240f, damping)
                        }
                        val args = chain.args.toTypedArray()
                        if (method.name == "animateToFinalPosition" && args.size >= 4 && args[3] is Float) {
                            args[3] = ((args[3] as Float) * 0.45f).coerceIn(-2100f, 2100f)
                        }
                        val res = chain.proceed(args)
                        if (self != null) {
                            tuneSpring(transAnimField?.get(self), stiffness, damping)
                            tuneSpring(kgAnimField?.get(self), 240f, damping)
                        }
                        res
                    })
                }
            }

            // 2. QuickSettingsControllerImpl.flingQs: smooth M3 spatial curve for expand & collapse
            Reflect.findClassIfExists(
                "com.android.systemui.shade.QuickSettingsControllerImpl",
                loader
            )?.let { qsCtrlClass ->
                val expAnimField = runCatching {
                    qsCtrlClass.getDeclaredField("mExpansionAnimator").apply { isAccessible = true }
                }.getOrNull()
                qsCtrlClass.declaredMethods.firstOrNull {
                    it.name == "flingQs" && it.parameterCount == 4
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-qs-fling-curve", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker res
                        val immediate = (chain.args.getOrNull(3) as? Boolean) ?: false
                        if (immediate) return@Hooker res
                        val self = chain.thisObject ?: return@Hooker res
                        val anim = runCatching { expAnimField?.get(self) as? ValueAnimator }.getOrNull() ?: return@Hooker res
                        val interpName = anim.interpolator?.javaClass?.name.orEmpty()
                        if (interpName.startsWith("dev.oos.nativepanels.")) return@Hooker res
                        val vel = abs((chain.args.getOrNull(0) as? Number)?.toFloat() ?: 0f)
                        val flingType = (chain.args.getOrNull(1) as? Number)?.toInt() ?: 0
                        val minDur = when {
                            vel > 3600f -> 330L
                            flingType != 0 -> 430L
                            else -> 390L
                        }
                        if (anim.duration < minDur) {
                            anim.duration = minDur
                        }
                        anim.interpolator = m3SpatialInterpolator
                        res
                    })
                }
            }
            HookLog.i(TAG, "Installed Android 17 M3 Expressive QS & Shade expand/collapse damped physics hooks")
        }.onFailure {
            HookLog.w(TAG, "QS & Shade motion hook skipped", it)
        }
    }

    /**
     * Enables single-swipe direct collapse when Expanded Control Center (QS) is open on unlocked
     * screen (`mBarState == 0 && !mSplitShadeEnabled`), matching `marble` so swiping up closes the
     * entire panel in one continuous gesture instead of stopping in Notification Center (QQS) first.
     */
    private fun installExpandedQsDirectCollapseFix(loader: ClassLoader) {
        runCatching {
            val qsCtrlClass = Reflect.findClassIfExists(
                "com.android.systemui.shade.QuickSettingsControllerImpl",
                loader
            ) ?: return
            val npvcClass = Reflect.findClassIfExists(
                "com.android.systemui.shade.NotificationPanelViewController",
                loader
            )

            val barStateField = runCatching { qsCtrlClass.getDeclaredField("mBarState").apply { isAccessible = true } }.getOrNull()
            val splitField = runCatching { qsCtrlClass.getDeclaredField("mSplitShadeEnabled").apply { isAccessible = true } }.getOrNull()
            val initTouchYField = runCatching { qsCtrlClass.getDeclaredField("mInitialTouchY").apply { isAccessible = true } }.getOrNull()
            val initTouchXField = runCatching { qsCtrlClass.getDeclaredField("mInitialTouchX").apply { isAccessible = true } }.getOrNull()
            val panelViewField = runCatching { qsCtrlClass.getDeclaredField("mPanelView").apply { isAccessible = true } }.getOrNull()

            val getExpandedMethod = runCatching { qsCtrlClass.getMethod("getExpanded") }.getOrNull()
            val computeFracMethod = runCatching { qsCtrlClass.getMethod("computeExpansionFraction") }.getOrNull()
            val isCustomizingMethod = runCatching { qsCtrlClass.getMethod("isCustomizing") }.getOrNull()
            val isExpandImmediateMethod = runCatching { qsCtrlClass.getMethod("isExpandImmediate") }.getOrNull()
            val setExpandImmediateMethod = runCatching {
                qsCtrlClass.getMethod("setExpandImmediate", Boolean::class.javaPrimitiveType)
            }.getOrNull()
            val setTrackingMethod = runCatching {
                qsCtrlClass.getDeclaredMethod("setTracking", Boolean::class.javaPrimitiveType).apply { isAccessible = true }
            }.getOrNull()
            val closeQsMethod = runCatching { qsCtrlClass.getMethod("closeQs") }.getOrNull()

            fun isUnlockedExpandedQs(qsCtrl: Any): Boolean {
                val barState = runCatching { barStateField?.getInt(qsCtrl) }.getOrNull() ?: return false
                if (barState != 0) return false
                if (runCatching { splitField?.getBoolean(qsCtrl) == true }.getOrDefault(false)) return false
                if (runCatching { isCustomizingMethod?.invoke(qsCtrl) == true }.getOrDefault(false)) return false
                val expanded = runCatching { getExpandedMethod?.invoke(qsCtrl) == true }.getOrDefault(false)
                if (!expanded) return false
                val frac = runCatching { (computeFracMethod?.invoke(qsCtrl) as? Number)?.toFloat() ?: 0f }.getOrDefault(0f)
                return frac >= 0.95f
            }

            fun engageDirectCollapseImmediate(qsCtrl: Any) {
                val already = runCatching { isExpandImmediateMethod?.invoke(qsCtrl) == true }.getOrDefault(false)
                if (!already) {
                    runCatching { setExpandImmediateMethod?.invoke(qsCtrl, true) }
                    directCollapseImmediateOwned = true
                }
                runCatching { setTrackingMethod?.invoke(qsCtrl, false) }
            }

            fun releaseDirectCollapseImmediate(qsCtrl: Any?, fullyCollapsed: Boolean) {
                directCollapseFromExpandedQs = false
                if (qsCtrl == null) {
                    directCollapseImmediateOwned = false
                    return
                }
                if (fullyCollapsed) {
                    directCollapseImmediateOwned = false
                    runCatching { closeQsMethod?.invoke(qsCtrl) }
                    runCatching { setExpandImmediateMethod?.invoke(qsCtrl, false) }
                } else if (directCollapseImmediateOwned) {
                    directCollapseImmediateOwned = false
                    runCatching { setExpandImmediateMethod?.invoke(qsCtrl, false) }
                }
            }

            qsCtrlClass.declaredMethods.firstOrNull {
                it.name == "onIntercept" && it.parameterCount == 1 && it.parameterTypes[0] == MotionEvent::class.java
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-qs-direct-collapse-intercept", method, XposedInterface.Hooker { chain ->
                    val qsCtrl = chain.thisObject ?: return@Hooker chain.proceed()
                    val ev = chain.args.getOrNull(0) as? MotionEvent ?: return@Hooker chain.proceed()
                    if (!AospPanelsBridge.isCombinedQsEnabled()) {
                        directCollapseFromExpandedQs = false
                        return@Hooker chain.proceed()
                    }
                    when (ev.actionMasked) {
                        MotionEvent.ACTION_DOWN -> {
                            directCollapseFromExpandedQs = isUnlockedExpandedQs(qsCtrl)
                        }
                        MotionEvent.ACTION_MOVE -> {
                            if (directCollapseFromExpandedQs) {
                                val panelView = runCatching { panelViewField?.get(qsCtrl) as? View }.getOrNull()
                                val slop = if (panelView != null) {
                                    ViewConfiguration.get(panelView.context).scaledTouchSlop.toFloat()
                                } else {
                                    24f
                                }
                                val downY = runCatching { initTouchYField?.getFloat(qsCtrl) }.getOrNull() ?: ev.y
                                val downX = runCatching { initTouchXField?.getFloat(qsCtrl) }.getOrNull() ?: ev.x
                                val dy = ev.y - downY
                                val dx = ev.x - downX
                                if (dy < -slop && abs(dy) > abs(dx)) {
                                    engageDirectCollapseImmediate(qsCtrl)
                                    return@Hooker false
                                }
                            }
                        }
                    }
                    chain.proceed()
                })
            }

            qsCtrlClass.declaredMethods.filter {
                it.name == "shouldQuickSettingsIntercept" && it.parameterCount >= 3
            }.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-qs-direct-collapse-should:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val qsCtrl = chain.thisObject ?: return@Hooker chain.proceed()
                    if (AospPanelsBridge.isCombinedQsEnabled() && (directCollapseFromExpandedQs || isUnlockedExpandedQs(qsCtrl))) {
                        val yDiff = (chain.args.getOrNull(2) as? Number)?.toFloat() ?: 0f
                        if (yDiff <= 0f) {
                            if (yDiff < 0f) {
                                engageDirectCollapseImmediate(qsCtrl)
                            }
                            return@Hooker false
                        }
                    }
                    chain.proceed()
                })
            }

            qsCtrlClass.declaredMethods.firstOrNull {
                it.name == "closeQs" && it.parameterCount == 0
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-qs-direct-collapse-close", method, XposedInterface.Hooker { chain ->
                    directCollapseFromExpandedQs = false
                    directCollapseImmediateOwned = false
                    chain.proceed()
                })
            }

            if (npvcClass != null) {
                val qsCtrlField = runCatching { npvcClass.getDeclaredField("mQsController").apply { isAccessible = true } }.getOrNull()
                val isFullyCollapsedMethod = runCatching { npvcClass.getMethod("isFullyCollapsed") }.getOrNull()
                npvcClass.declaredClasses.forEach { inner ->
                    inner.declaredMethods.filter { it.name == "onTouch" || it.name == "onInterceptTouchEvent" }
                        .forEach { deoptimizeSafe(it) }
                }
                npvcClass.declaredMethods.filter {
                    it.name == "onExpandingFinished" || it.name == "notifyExpandingFinished"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-npvc-direct-collapse-end:${method.name}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val npvc = chain.thisObject
                        if (npvc != null && (directCollapseFromExpandedQs || directCollapseImmediateOwned)) {
                            val qsCtrl = runCatching { qsCtrlField?.get(npvc) }.getOrNull()
                            val collapsed = runCatching { isFullyCollapsedMethod?.invoke(npvc) == true }.getOrDefault(false)
                            releaseDirectCollapseImmediate(qsCtrl, collapsed)
                        }
                        res
                    })
                }
            }
            HookLog.i(TAG, "Installed Expanded QS single-swipe direct collapse hook")
        }.onFailure {
            HookLog.w(TAG, "Expanded QS direct collapse hook skipped", it)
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
            else -> null
        }
    }

    private fun loadModuleDrawable(hostContext: Context, resId: Int): Drawable? {
        val res = moduleResources(hostContext) ?: return null
        return runCatching { res.getDrawable(resId, null)?.mutate() }.getOrNull()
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
