package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.drawable.GradientDrawable
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.ref.WeakReference
import java.lang.reflect.Executable
import java.lang.reflect.Modifier
import java.util.concurrent.atomic.AtomicBoolean

/**
 * ColorOS 17 (`CPH2573_17.0.0.100`) compatibility fixes for AOSP Notification Cards:
 * 1. Forces unlocked Notification Shade (`statusBarState == 0`) out of `MaterialColorMode.MATERIAL`
 *    (which hardcodes pure white `#FFFFFF` liquid-glass text even in Light Mode) into `NORMAL_LIGHT`
 *    / `NORMAL_DARK` + `NO_BLUR_LIGHT` / `NO_BLUR_DARK`, while preserving stock Lockscreen (`1`/`2`).
 * 2. Tints `SectionHeaderViewExImpl` ("Silent" / section headers) & `ClearAllController` floating pill
 *    to Material You `onSurface` / `surfaceContainerHighest` contrast in both Light and Dark modes.
 * 3. Suppresses `ShadeNotificationStackedRuler` 3D bottom card-deck stacking in unlocked Shade so
 *    overflowing bottom notifications scroll cleanly instead of overlapping each other.
 */
internal object ColorOs17NotificationFixes {
    private const val TAG = "ColorOSNative-Panels"
    private val palettesInitialized = AtomicBoolean(false)

    fun install(loader: ClassLoader) {
        installNotificationContrastFix(loader)
        installSectionHeaderAndClearAllFix(loader)
        installShadeStackingFix(loader)
    }

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    private fun installNotificationContrastFix(loader: ClassLoader) {
        runCatching {
            val ctrlClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController",
                loader
            ) ?: return
            val modeClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.MaterialColorMode",
                loader
            ) ?: return
            val blurClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationBlurMode",
                loader
            )
            val configClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorConfig",
                loader
            )
            val rowClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            )

            val modeMaterial = runCatching { modeClass.getField("MATERIAL").get(null) }.getOrNull()
            val modeNormalLight = runCatching { modeClass.getField("NORMAL_LIGHT").get(null) }.getOrNull()
            val modeNormalDark = runCatching { modeClass.getField("NORMAL_DARK").get(null) }.getOrNull()
            val blurShadeLight = blurClass?.let { runCatching { it.getField("SHADE_LIGHT").get(null) }.getOrNull() }
            val blurShadeDark = blurClass?.let { runCatching { it.getField("SHADE_DARK").get(null) }.getOrNull() }
            val blurNoBlurLight = blurClass?.let { runCatching { it.getField("NO_BLUR_LIGHT").get(null) }.getOrNull() }
            val blurNoBlurDark = blurClass?.let { runCatching { it.getField("NO_BLUR_DARK").get(null) }.getOrNull() }

            val configInstance = configClass?.let {
                runCatching { it.getDeclaredField("INSTANCE").apply { isAccessible = true }.get(null) }.getOrNull()
            }
            val lightPrimaryField = configClass?.let {
                runCatching { it.getDeclaredField("couiColorPrimaryNeutralLight").apply { isAccessible = true } }.getOrNull()
            }
            val darkPrimaryField = configClass?.let {
                runCatching { it.getDeclaredField("couiColorPrimaryNeutralDark").apply { isAccessible = true } }.getOrNull()
            }
            val loadConfigMethod = configClass?.let {
                runCatching { it.getDeclaredMethod("loadConfig", String::class.java).apply { isAccessible = true } }.getOrNull()
            }
            val onKeyguardField = rowClass?.let {
                runCatching { it.getDeclaredField("mOnKeyguard").apply { isAccessible = true } }.getOrNull()
            }
            val ctrlContextField = runCatching {
                ctrlClass.getDeclaredField("context").apply { isAccessible = true }
            }.getOrNull()

            fun ensureNormalPalettesLoaded() {
                if (configInstance == null || loadConfigMethod == null) return
                runCatching {
                    val needInit = palettesInitialized.compareAndSet(false, true)
                    val splitMissing = if (lightPrimaryField != null && darkPrimaryField != null) {
                        val l = lightPrimaryField.getInt(configInstance)
                        val d = darkPrimaryField.getInt(configInstance)
                        l == 0 || d == 0 || l == d
                    } else {
                        false
                    }
                    if (needInit || splitMissing) {
                        loadConfigMethod.invoke(configInstance, "colorosnative")
                    }
                }
            }

            fun isNightContext(ctrl: Any?, row: View?): Boolean {
                val ctx = row?.context ?: ctrl?.let { runCatching { ctrlContextField?.get(it) as? Context }.getOrNull() }
                val uiMode = ctx?.resources?.configuration?.uiMode ?: return false
                return (uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
            }

            fun isRowOnKeyguard(row: View?): Boolean {
                if (row == null || onKeyguardField == null || rowClass?.isInstance(row) != true) return false
                return runCatching { onKeyguardField.getBoolean(row) }.getOrDefault(false)
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController\$start\$2\$2",
                loader
            )?.declaredMethods?.filter { it.name == "invokeSuspend" }?.forEach { deoptimizeSafe(it) }

            ctrlClass.declaredMethods.firstOrNull {
                it.name == "access\$updateMaterialColorMode" && it.parameterCount == 5
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-notif-colormode", method, XposedInterface.Hooker { chain ->
                    val state = chain.args.getOrNull(1) as? Int
                    if (AospPanelsBridge.isNotificationCardsEnabled() && state == 0) {
                        ensureNormalPalettesLoaded()
                        val modified = chain.args.toTypedArray()
                        modified[4] = true
                        chain.proceed(modified)
                    } else {
                        chain.proceed()
                    }
                })
            }

            ctrlClass.declaredMethods.firstOrNull {
                it.name == "access\$updateBlurMode" && it.parameterCount == 6
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-notif-blurmode", method, XposedInterface.Hooker { chain ->
                    val state = chain.args.getOrNull(1) as? Int
                    if (AospPanelsBridge.isNotificationCardsEnabled() && state == 0) {
                        val modified = chain.args.toTypedArray()
                        modified[3] = true
                        chain.proceed(modified)
                    } else {
                        chain.proceed()
                    }
                })
            }

            ctrlClass.declaredMethods.firstOrNull {
                it.name == "getMaterialColorModeForRow" && it.parameterCount == 2
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-notif-row-colormode", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    if (!AospPanelsBridge.isNotificationCardsEnabled() || res == null) return@Hooker res
                    val row = chain.args.getOrNull(0) as? View
                    if (res === modeMaterial && !isRowOnKeyguard(row) && modeNormalLight != null && modeNormalDark != null) {
                        ensureNormalPalettesLoaded()
                        if (isNightContext(chain.thisObject, row)) modeNormalDark else modeNormalLight
                    } else {
                        res
                    }
                })
            }

            if (blurNoBlurLight != null && blurNoBlurDark != null) {
                ctrlClass.declaredMethods.firstOrNull {
                    it.name == "getMaterialBlurModeForRow" && it.parameterCount == 2
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-notif-row-blurmode", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (!AospPanelsBridge.isNotificationCardsEnabled() || res == null) return@Hooker res
                        val row = chain.args.getOrNull(0) as? View
                        if ((res === blurShadeLight || res === blurShadeDark) && !isRowOnKeyguard(row)) {
                            if (isNightContext(chain.thisObject, row)) blurNoBlurDark else blurNoBlurLight
                        } else {
                            res
                        }
                    })
                }
            }
            HookLog.i(TAG, "Installed ColorOS 17 notification contrast hooks")
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 notification contrast hook skipped", it)
        }
    }

    private fun installSectionHeaderAndClearAllFix(loader: ClassLoader) {
        runCatching {
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.SectionHeaderViewExImpl",
                loader
            )?.let { headerExClass ->
                val labelField = runCatching { headerExClass.getDeclaredField("labelView").apply { isAccessible = true } }.getOrNull()
                val clearBtnField = runCatching { headerExClass.getDeclaredField("clearButton").apply { isAccessible = true } }.getOrNull()
                val ctxField = runCatching { headerExClass.getDeclaredField("context").apply { isAccessible = true } }.getOrNull()

                fun applySectionHeaderTint(self: Any?) {
                    if (self == null) return
                    if (!AospPanelsBridge.isNotificationCardsEnabled() && !AospPanelsBridge.isCombinedQsEnabled()) return
                    runCatching {
                        val label = (labelField?.get(self) as? WeakReference<*>)?.get() as? TextView ?: return@runCatching
                        val clearBtn = (clearBtnField?.get(self) as? WeakReference<*>)?.get() as? ImageView
                        val ctx = (ctxField?.get(self) as? Context) ?: label.context
                        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                            Configuration.UI_MODE_NIGHT_YES
                        val fg = ctx.getColor(
                            if (isDark) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_900
                        )
                        label.setTextColor(fg)
                        label.setShadowLayer(0f, 0f, 0f, 0)
                        clearBtn?.imageTintList = ColorStateList.valueOf(fg)
                    }
                }

                headerExClass.declaredMethods.filter {
                    it.name == "updateSectionHeaderColor" || it.name == "bindContents"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-section-header:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        applySectionHeaderTint(chain.thisObject)
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.clearall.ClearAllController",
                loader
            )?.let { clearClass ->
                val clearAllField = runCatching { clearClass.getDeclaredField("clearAll").apply { isAccessible = true } }.getOrNull()
                val ctxField = runCatching { clearClass.getDeclaredField("context").apply { isAccessible = true } }.getOrNull()
                fun styleClearAllPill(ctrl: Any?) {
                    if (ctrl == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
                    runCatching {
                        val btn = clearAllField?.get(ctrl) as? ImageView ?: return@runCatching
                        val ctx = (ctxField?.get(ctrl) as? Context) ?: btn.context
                        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                            Configuration.UI_MODE_NIGHT_YES
                        val bgTokenName = if (isDark) {
                            "system_surface_container_highest_dark"
                        } else {
                            "system_surface_container_highest_light"
                        }
                        val bgRes = ctx.resources.getIdentifier(bgTokenName, "color", "android")
                        val bgColor = if (bgRes != 0) {
                            ctx.getColor(bgRes)
                        } else {
                            ctx.getColor(if (isDark) android.R.color.system_neutral1_800 else android.R.color.system_neutral1_100)
                        }
                        val fgColor = ctx.getColor(
                            if (isDark) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_900
                        )
                        val pill = GradientDrawable().apply {
                            shape = GradientDrawable.RECTANGLE
                            cornerRadius = 999f * ctx.resources.displayMetrics.density
                            setColor(bgColor)
                        }
                        btn.clipToOutline = true
                        btn.background = pill
                        btn.drawable?.mutate()?.setTint(fgColor)
                        btn.imageTintList = ColorStateList.valueOf(fgColor)
                    }
                }
                clearClass.declaredMethods.filter {
                    it.name == "updatePlatformBlurDrawable" ||
                        it.name == "updatePlatformBlurDrawable\$default" ||
                        it.name == "updateClearAllBackgroundTint"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-clearall:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val ctrl = chain.thisObject ?: chain.args.firstOrNull()
                        styleClearAllPill(ctrl)
                        res
                    })
                }
            }
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 section header / clear-all hook skipped", it)
        }
    }

    private fun installShadeStackingFix(loader: ClassLoader) {
        runCatching {
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.stackednotification.ruler.ShadeNotificationStackedRuler",
                loader
            )?.let { rulerClass ->
                val curStackedField = runCatching {
                    rulerClass.getDeclaredField("currentIsStackedNotification").apply { isAccessible = true }
                }.getOrNull()
                val flowField = runCatching {
                    rulerClass.getDeclaredField("_isStackedNotification").apply { isAccessible = true }
                }.getOrNull()

                fun forceUnstacked(ruler: Any?) {
                    if (ruler == null) return
                    runCatching { curStackedField?.setBoolean(ruler, false) }
                    runCatching {
                        val flow = flowField?.get(ruler) ?: return@runCatching
                        val setVal = flow.javaClass.methods.firstOrNull { it.name == "setValue" && it.parameterCount == 1 }
                        setVal?.invoke(flow, false)
                    }
                }

                rulerClass.declaredConstructors.forEachIndexed { idx, ctor ->
                    ModuleRuntime.hookFast("panels:cos17-ruler-init:$idx", ctor, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            forceUnstacked(chain.thisObject)
                        }
                        res
                    })
                }
                rulerClass.declaredMethods.filter {
                    it.name == "updateStackedState" || it.name == "access\$onConfigChanged"
                }.forEach { deoptimizeSafe(it) }

                rulerClass.declaredMethods.firstOrNull {
                    it.name == "access\$onConfigChanged" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-ruler-config", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            forceUnstacked(chain.args.firstOrNull())
                        }
                        res
                    })
                }

                rulerClass.declaredMethods.filter {
                    (it.name == "getCurrentIsStackedNotification" || it.name == "isStackedNotification") &&
                        it.parameterCount == 0 &&
                        it.returnType == Boolean::class.javaPrimitiveType
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-ruler-bool:${method.name}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            forceUnstacked(chain.thisObject)
                            false
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.stackednotification.OplusStackedNotificationExImpl",
                loader
            )?.let { stackedExClass ->
                val sbStateCtrlField = runCatching {
                    stackedExClass.getDeclaredField("statusBarStateController").apply { isAccessible = true }
                }.getOrNull()
                val shadeRulerField = runCatching {
                    stackedExClass.getDeclaredField("shadeNotificationStackedRuler").apply { isAccessible = true }
                }.getOrNull()
                val getCurrentRulerMethod = runCatching {
                    stackedExClass.getDeclaredMethod("getCurrentStackRuler").apply { isAccessible = true }
                }.getOrNull()

                fun usesShadeRuler(ext: Any?): Boolean {
                    if (ext == null) return false
                    if (getCurrentRulerMethod != null && shadeRulerField != null) {
                        val cur = runCatching { getCurrentRulerMethod.invoke(ext) }.getOrNull()
                        val shade = runCatching { shadeRulerField.get(ext) }.getOrNull()
                        if (cur != null && shade != null) return cur === shade
                    }
                    val ctrl = runCatching { sbStateCtrlField?.get(ext) }.getOrNull() ?: return false
                    val getState = runCatching { ctrl.javaClass.getMethod("getState") }.getOrNull() ?: return false
                    return (runCatching { getState.invoke(ctrl) as? Int }.getOrNull()) == 0
                }

                stackedExClass.declaredMethods.filter {
                    it.name == "updateStackedNotification" ||
                        it.name == "updateAppearanceForStackedNotification" ||
                        it.name == "updateShelfStateForStackedNotification"
                }.forEach { deoptimizeSafe(it) }

                stackedExClass.declaredMethods.filter {
                    it.name.startsWith("isStackedNotification") &&
                        it.parameterCount == 0 &&
                        it.returnType == Boolean::class.javaPrimitiveType
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-stacked-query:${method.name}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && usesShadeRuler(chain.thisObject)) {
                            false
                        } else {
                            chain.proceed()
                        }
                    })
                }

                stackedExClass.declaredMethods.firstOrNull {
                    it.name == "updateShelfStateForStackedNotification" && it.parameterCount == 3
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-stacked-shelf", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && usesShadeRuler(chain.thisObject)) {
                            null
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }
            HookLog.i(TAG, "Installed ColorOS 17 shade stacking suppression hooks")
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 shade stacking hook skipped", it)
        }
    }
}
