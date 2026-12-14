package dev.nonlog.colorosnative.nativeui

import android.animation.ValueAnimator
import android.content.Context
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import dev.nonlog.colorosnative.R
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Constructor
import java.lang.reflect.Executable
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.util.Collections
import java.util.WeakHashMap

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
 * 5. Restores 1:1 `marble` Android 17 Notification Shade & Control Center enter/exit motion, velocity
 *    continuity, and `FlingAnimationUtils` parameters without `OplusSpringAnimation` or layered jumps.
 */
internal object ColorOs17QsFixes {
    private const val TAG = "ColorOSNative-QSIcons"

    @Volatile private var modResCache: Resources? = null
    @Volatile private var cachedSbGetStateMethod: Method? = null

    fun install(loader: ClassLoader) {
        installTileViewModelSpecStamp(loader)
        installQsTileIconReplacement(loader)
        installQsBuildNumberSuppression(loader)
        installShadeBlurSupportFix(loader)
        installOplusNotificationScrimSuppression(loader)
        installQsAndShadeMotionFix(loader)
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
     * Suppresses ColorOS's `NotificationBarDrawable` (`━━━━` top horizontal grabber bar at `y ≈ 935`)
     * and duplicate `scrim_notifications` fill when AOSP Combined QS is active so `NotificationStackScrim`
     * renders cleanly over `ShadeBackdrop` (`1:1 marble`).
     */
    private fun installOplusNotificationScrimSuppression(loader: ClassLoader) {
        runCatching {
            Reflect.findClassIfExists(
                "com.oplus.systemui.scrim.NotificationBarDrawable",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "draw" && it.parameterCount == 1
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-hide-notif-bar-handle", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isCombinedQsEnabled()) null else chain.proceed()
                })
            }

            Reflect.findClassIfExists(
                "com.android.systemui.scrim.ScrimView",
                loader
            )?.let { scrimViewClass ->
                var cachedNotifScrimId = 0
                scrimViewClass.declaredMethods.firstOrNull {
                    it.name == "onDraw" && it.parameterCount == 1
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-suppress-oplus-notif-scrim", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val view = chain.thisObject as? View ?: return@Hooker chain.proceed()
                        if (cachedNotifScrimId == 0) {
                            cachedNotifScrimId = view.resources.getIdentifier("scrim_notifications", "id", view.context.packageName)
                        }
                        if (cachedNotifScrimId != 0 && view.id == cachedNotifScrimId) {
                            return@Hooker null
                        }
                        chain.proceed()
                    })
                }
            }
            HookLog.i(TAG, "Installed ColorOS NotificationBarDrawable & duplicate scrim_notifications suppression")
        }.onFailure {
            HookLog.w(TAG, "ColorOS NotificationBarDrawable suppression skipped", it)
        }
    }

    /**
     * Restores 1:1 `marble` Android 17 Shade & Control Center enter/exit speed and velocity continuity:
     * 1. Disables ColorOS layered panel/row overrides on unlocked Shade (`state != 1`) while keeping
     *    `KEYGUARD` (`state == 1`) layered hooks intact for `LockscreenQsMotion` (`updateKeyguardQs`),
     *    and disables `OplusNotificationRowShowAnimationExImpl.getUseLayeredAnimation()` +
     *    `NotificationStackScrollLayoutExtImpl.getShouldNsslAlphaAnimation()` so top-padding never jumps
     *    by `-threshold + firstViewMoveDistance` and `ShadePullMotion` always uses `Pane.PORTRAIT`.
     * 2. Replaces `OplusSpringAnimation` in `getHeightAnimator` with standard `ValueAnimator.ofFloat`
     *    via `resetHeightAnimator()` WITHOUT hooking `isEndHeightAnimator` (preventing synchronous
     *    `ValueAnimator.end()` -> `setExpandedHeightInternal(0f)` infinite recursion crash).
     * 3. Aligns `NPVC` `FlingAnimationUtils` instances (`mFlingAnimationUtils` `0.4s/0.0`,
     *    `mQSFlingAnimationUtils` `0.4s/0.0`, `mFlingAnimationUtilsClosing` `0.6s/0.6`,
     *    `mFlingAnimationUtilsDismissing` `0.5s/0.6`) 1:1 with `marble` Android 17 without artificial
     *    duration floors or `EASE_OUT_SINE` / `200..350ms` velocity-blind overrides.
     */
    private fun installQsAndShadeMotionFix(loader: ClassLoader) {
        runCatching {
            val constructedPanelAnims = Collections.synchronizedSet(
                Collections.newSetFromMap(WeakHashMap<Any, Boolean>())
            )
            var pullDownEndMethod: Method? = null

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

                // Disable ColorOS layered animation overrides on unlocked Shade (state != 1) while
                // preserving Keyguard (state == 1) for LockscreenQsMotion.updateKeyguardQs
                findHierarchyMethod(panelAnimClass, "getUseLayeredAnimation", 0)?.let { method ->
                    deoptimizeSafe(method)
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

                // 1:1 finger drag distance instead of (f * maxDist) / distanceRange 3.5x amplification
                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "getAdjustExpandedHeight" && it.parameterCount == 2
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-1to1-drag-height", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val rawHeight = (chain.args.getOrNull(0) as? Number)?.toFloat() ?: return@Hooker chain.proceed()
                        val maxDist = (chain.args.getOrNull(1) as? Number)?.toInt() ?: return@Hooker chain.proceed()
                        if (maxDist <= 0) return@Hooker 0f
                        rawHeight.coerceIn(0f, maxDist.toFloat())
                    })
                }

                // 50% release threshold when no fling instead of 20% isFirstElementShowing hair-trigger
                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "shouldExpandedWhenNoFling" && it.parameterCount == 1
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-no-fling-threshold", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val fraction = (chain.args.getOrNull(0) as? Number)?.toFloat() ?: 0f
                        fraction > 0.5f
                    })
                }

                // Bypass OplusSpringAnimation in getHeightAnimator -> restore native NPVC FlingAnimationUtils.
                // IMPORTANT: Do NOT hook isEndHeightAnimator (let stock return false when oplusSpringAnimation == null)
                // so ValueAnimator.end() is never re-entered synchronously from setExpandedHeightInternal!
                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "getHeightAnimator" && it.parameterCount == 5
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-aosp-height-animator", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker chain.proceed()
                        val current = (chain.args.getOrNull(0) as? Number)?.toFloat() ?: return@Hooker chain.proceed()
                        val target = (chain.args.getOrNull(1) as? Number)?.toFloat() ?: return@Hooker chain.proceed()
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

                // Completely bypass ColorOS's velocity-blind (rawFraction * 350ms).coerceAtLeast(200ms) override
                panelAnimClass.declaredMethods.firstOrNull {
                    it.name == "setupPanelCloseAnimationDuration" && it.parameterCount == 1
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-shade-close-dur", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) null else chain.proceed()
                    })
                }
            }

            // Eliminate NPVC.requestScrollerTopPaddingUpdate translationYValue + firstViewMoveDistance jump
            Reflect.findClassIfExists(
                "com.oplus.systemui.panelanimation.notification.OplusNotificationRowShowAnimationExImpl",
                loader
            )?.let { rowShowAnimClass ->
                findHierarchyMethod(rowShowAnimClass, "getUseLayeredAnimation", 0)?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-row-no-layered-pad", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) false else chain.proceed()
                    })
                }
            }

            // Ensure ShadePullMotion.listPane always selects Pane.PORTRAIT instead of falling back to STOCK
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl",
                loader
            )?.let { nsslExtClass ->
                findHierarchyMethod(nsslExtClass, "getShouldNsslAlphaAnimation", 0)?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-nssl-no-stock-alpha", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isCombinedQsEnabled()) false else chain.proceed()
                    })
                }
            }

            // Preserve FlingAnimationUtils velocity-matched cubic-bezier spline interpolator on open flings
            Reflect.findClassIfExists(
                "com.oplus.systemui.shade.NotificationPanelViewControllerExImp",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "setFlingToHeightInterpolatorIfNeeded" && it.parameterCount == 1
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-keep-fling-interp", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isCombinedQsEnabled()) null else chain.proceed()
                })
            }

            // Match marble Android 17 exact FlingAnimationUtils physics on NPVC:
            // - mFlingAnimationUtils (open): maxLengthSeconds = 0.4f, speedUpFactor = 0.0f
            // - mQSFlingAnimationUtils (QS open/close): maxLengthSeconds = 0.4f, speedUpFactor = 0.0f
            // - mFlingAnimationUtilsClosing (close): maxLengthSeconds = 0.6f, speedUpFactor = 0.6f
            // - mFlingAnimationUtilsDismissing: maxLengthSeconds = 0.5f, speedUpFactor = 0.6f
            val flingUtilsClass = Reflect.findClassIfExists("com.android.wm.shell.animation.FlingAnimationUtils", loader)
            val maxLenField = runCatching {
                flingUtilsClass?.getDeclaredField("mMaxLengthSeconds")?.apply { isAccessible = true }
            }.getOrNull()
            val speedUpField = runCatching {
                flingUtilsClass?.getDeclaredField("mSpeedUpFactor")?.apply { isAccessible = true }
            }.getOrNull()

            fun configureFlingUtils(utils: Any?, maxLen: Float, speedUp: Float) {
                if (utils == null) return
                runCatching {
                    maxLenField?.setFloat(utils, maxLen)
                    speedUpField?.setFloat(utils, speedUp)
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.shade.NotificationPanelViewController",
                loader
            )?.let { npvcClass ->
                npvcClass.declaredMethods.filter {
                    it.name == "flingToHeight" ||
                        it.name == "createHeightAnimator" ||
                        it.name == "endMotionEvent" ||
                        it.name == "requestScrollerTopPaddingUpdate" ||
                        it.name == "onFlingEnd"
                }.forEach { deoptimizeSafe(it) }

                val openFlingField = runCatching {
                    npvcClass.getDeclaredField("mFlingAnimationUtils").apply { isAccessible = true }
                }.getOrNull()
                val qsFlingField = runCatching {
                    npvcClass.getDeclaredField("mQSFlingAnimationUtils").apply { isAccessible = true }
                }.getOrNull()
                val closeFlingField = runCatching {
                    npvcClass.getDeclaredField("mFlingAnimationUtilsClosing").apply { isAccessible = true }
                }.getOrNull()
                val dismissFlingField = runCatching {
                    npvcClass.getDeclaredField("mFlingAnimationUtilsDismissing").apply { isAccessible = true }
                }.getOrNull()
                val panelAnimExField = runCatching {
                    npvcClass.getDeclaredField("mPanelAnimationEx").apply { isAccessible = true }
                }.getOrNull()

                fun syncMarbleFlingConfigs(npvc: Any) {
                    if (!AospPanelsBridge.isCombinedQsEnabled()) return
                    configureFlingUtils(openFlingField?.get(npvc), 0.4f, 0.0f)
                    configureFlingUtils(qsFlingField?.get(npvc), 0.4f, 0.0f)
                    configureFlingUtils(closeFlingField?.get(npvc), 0.6f, 0.6f)
                    configureFlingUtils(dismissFlingField?.get(npvc), 0.5f, 0.6f)
                }

                npvcClass.declaredConstructors.forEachIndexed { idx, ctor ->
                    ModuleRuntime.hookFast("panels:cos17-npvc-fling-init:$idx", ctor, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        chain.thisObject?.let { syncMarbleFlingConfigs(it) }
                        res
                    })
                }

                npvcClass.declaredMethods.firstOrNull {
                    it.name == "flingToHeight" && it.parameterCount == 5
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-npvc-fling-sync", method, XposedInterface.Hooker { chain ->
                        chain.thisObject?.let { syncMarbleFlingConfigs(it) }
                        chain.proceed()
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

            // Rapid two-swipe exit polish: if QS -> QQS collapse is in its final <8% settling tail when
            // the user immediately starts a second upward swipe to close Notification Shade, snap the
            // remaining tail cleanly on ACTION_DOWN so NPVC handles the Shade close without eating the swipe.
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
                val barStateField = runCatching {
                    qsCtrlClass.getDeclaredField("mBarState").apply { isAccessible = true }
                }.getOrNull()
                val computeFracMethod = runCatching {
                    qsCtrlClass.getMethod("computeExpansionFraction")
                }.getOrNull()

                qsCtrlClass.declaredMethods.filter {
                    it.name == "flingQs" || it.name == "handleTouch" || it.name == "onIntercept"
                }.forEach { deoptimizeSafe(it) }

                qsCtrlClass.declaredMethods.firstOrNull {
                    it.name == "onIntercept" && it.parameterCount == 1 && it.parameterTypes[0] == MotionEvent::class.java
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-qs-tail-settle", method, XposedInterface.Hooker { chain ->
                        val self = chain.thisObject
                        val ev = chain.args.getOrNull(0) as? MotionEvent
                        if (self != null &&
                            ev != null &&
                            ev.actionMasked == MotionEvent.ACTION_DOWN &&
                            AospPanelsBridge.isCombinedQsEnabled()
                        ) {
                            runCatching {
                                val barState = barStateField?.getInt(self) ?: 0
                                val animating = animatingField?.getBoolean(self) == true
                                val expanding = animExpandField?.getBoolean(self) == true
                                if (barState == 0 && animating && !expanding) {
                                    val frac = (computeFracMethod?.invoke(self) as? Number)?.toFloat() ?: 1f
                                    if (frac in 0.0001f..0.08f) {
                                        (expAnimField?.get(self) as? ValueAnimator)?.end()
                                    }
                                }
                            }
                        }
                        chain.proceed()
                    })
                }
            }
            HookLog.i(TAG, "Installed 1:1 marble Android 17 Shade & Control Center motion/fling physics")
        }.onFailure {
            HookLog.w(TAG, "QS & Shade motion hook skipped", it)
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
