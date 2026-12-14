package dev.nonlog.colorosnative.nativeui

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Context
import android.content.res.Resources
import android.graphics.drawable.Drawable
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
    private val m3SpatialInterpolator by lazy { PathInterpolator(0.2f, 0f, 0f, 1f) }

    fun install(loader: ClassLoader) {
        installTileViewModelSpecStamp(loader)
        installQsTileIconReplacement(loader)
        installQsBuildNumberSuppression(loader)
        installShadeBlurSupportFix(loader)
        installQsAndShadeMotionFix(loader)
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
            val springAnimClass = Reflect.findClassIfExists("androidx.dynamicanimation.animation.SpringAnimation", loader)
            val springForceClass = Reflect.findClassIfExists("androidx.dynamicanimation.animation.SpringForce", loader)
            val getSpring = runCatching { springAnimClass?.getMethod("getSpring") }.getOrNull()
            val setStiffness = runCatching {
                springForceClass?.getMethod("setStiffness", Float::class.javaPrimitiveType)
            }.getOrNull()
            val setDamping = runCatching {
                springForceClass?.getMethod("setDampingRatio", Float::class.javaPrimitiveType)
            }.getOrNull()

            fun tuneSpring(anim: Any?, stiffness: Float, damping: Float) {
                if (anim == null || getSpring == null || setStiffness == null || setDamping == null) return
                runCatching {
                    val force = getSpring.invoke(anim) ?: return@runCatching
                    setStiffness.invoke(force, stiffness)
                    setDamping.invoke(force, damping)
                }
            }

            // 1. OplusPanelAnimationExImpl: soften close duration & spring stiffness on Shade expand/collapse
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
                            val targetDur = (anim.duration * 1.45f).toLong().coerceIn(360L, 480L)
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
                fracClass.declaredMethods.firstOrNull {
                    it.name == "expandedTo" && it.parameterCount == 1
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-shade-frac-spring", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker res
                        val self = chain.thisObject ?: return@Hooker res
                        val target = (chain.args.getOrNull(0) as? Number)?.toFloat() ?: 0f
                        val expanding = target > 0f
                        val stiffness = if (expanding) 300f else 235f
                        val damping = if (expanding) 0.90f else 0.94f
                        tuneSpring(fracAnimField?.get(self), stiffness, damping)
                        tuneSpring(blurAnimField?.get(self), stiffness, damping)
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
                    it.name == "animateToFinalPosition" || it.name == "animateExpandTranslationY"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    val isKgExpand = method.name == "animateExpandTranslationY"
                    ModuleRuntime.hookFast("panels:cos17-shade-trans-spring:${method.name}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (!AospPanelsBridge.isCombinedQsEnabled()) return@Hooker res
                        val self = chain.thisObject ?: return@Hooker res
                        val expanding = if (isKgExpand) {
                            (chain.args.getOrNull(2) as? Boolean) ?: false
                        } else {
                            (chain.args.getOrNull(1) as? Boolean) ?: false
                        }
                        val stiffness = if (expanding) 280f else 235f
                        val damping = if (expanding) 0.88f else 0.94f
                        tuneSpring(transAnimField?.get(self), stiffness, damping)
                        if (isKgExpand) {
                            tuneSpring(kgAnimField?.get(self), if (expanding) 260f else 260f, damping)
                        }
                        res
                    })
                }
            }

            // 2. QuickSettingsControllerImpl.flingQs: smooth M3 spatial curve for expand & non-touch collapse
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
                        // Skip animators already sampled by LockscreenQsRelease (custom TimeInterpolator)
                        val interpName = anim.interpolator?.javaClass?.name.orEmpty()
                        if (interpName.startsWith("dev.oos.nativepanels.")) return@Hooker res
                        val vel = abs((chain.args.getOrNull(0) as? Number)?.toFloat() ?: 0f)
                        val flingType = (chain.args.getOrNull(1) as? Number)?.toInt() ?: 0
                        val minDur = when {
                            vel > 3200f -> 280L
                            flingType != 0 -> 410L
                            else -> 370L
                        }
                        if (anim.duration < minDur) {
                            anim.duration = minDur
                        }
                        if (vel < 2600f) {
                            anim.interpolator = m3SpatialInterpolator
                        }
                        res
                    })
                }
            }
            HookLog.i(TAG, "Installed Android 17 M3 Expressive QS & Shade expand/collapse motion hooks")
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
