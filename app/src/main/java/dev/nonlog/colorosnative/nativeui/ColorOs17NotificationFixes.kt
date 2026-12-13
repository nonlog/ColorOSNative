package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.ref.WeakReference
import java.lang.reflect.Executable
import java.lang.reflect.Field
import java.lang.reflect.Modifier
import java.util.Collections
import java.util.WeakHashMap
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * ColorOS 17 (`CPH2573_17.0.0.100`) Android 17 M3 Expressive Notification Card compatibility & UX suite:
 * 1. Contrast & color mode normalization across BOTH Shade (`state == 0`) AND Keyguard/Lockscreen (`state == 1`).
 * 2. Suppression of ColorOS 3D bottom stacking on BOTH `ShadeNotificationStackedRuler` and `KeyguardNotificationStackedRuler`.
 * 3. Horizontal swipe fix (`ExpandableNotificationRow#setTranslation` + `OplusCustomRow`): syncs `mBackgroundNormal`
 *    translationX, releases stationary outline clipping while swiping so right-edge text (`7m`) never clips,
 *    and smoothly rounds swiped card corners (`4dp -> 24dp`).
 * 4. M3 Expressive `32x22dp` expand pill `( v )` and compact Android 17 section header (`Silent`) styling.
 *
 * IMPORTANT: Never read static fields (`Field.get(null)`) on `NotificationMaterialColorConfig` during `install(loader)`
 * before `SystemUIApplication.onCreate()` initializes `DependencyEx`!
 */
internal object ColorOs17NotificationFixes {
    private const val TAG = "ColorOSNative-Panels"
    private val palettesInitialized = AtomicBoolean(false)
    private val savedClipToOutline = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val styledExpandPills = Collections.synchronizedMap(WeakHashMap<View, Int>())

    fun install(loader: ClassLoader) {
        installNotificationContrastFix(loader)
        installShadeAndKeyguardStackingFix(loader)
        installHorizontalSwipeAndCornerFix(loader)
        installExpandPillAndSectionHeaderFix(loader)
    }

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    private fun enumConst(cls: Class<*>?, name: String): Any? {
        if (cls == null) return null
        return runCatching {
            cls.enumConstants?.firstOrNull { (it as? Enum<*>)?.name == name }
                ?: cls.getField(name).get(null)
        }.getOrNull()
    }

    private fun dp(view: View, dpVal: Float): Int =
        (dpVal * view.resources.displayMetrics.density).roundToInt()

    private fun installNotificationContrastFix(loader: ClassLoader) {
        runCatching {
            val ctrlClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController",
                loader
            ) ?: return
            val modeClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorMode",
                loader
            )
            val blurClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialBlurMode",
                loader
            )
            val colorExImplClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorExImpl",
                loader
            )

            val ctrlContextField = runCatching {
                ctrlClass.getDeclaredField("context").apply { isAccessible = true }
            }.getOrNull()
            val exContextField = runCatching {
                colorExImplClass?.getDeclaredField("context")?.apply { isAccessible = true }
            }.getOrNull()

            fun ensureNormalPalettesLoaded() {
                if (palettesInitialized.get()) return
                runCatching {
                    val configClass = Reflect.findClassIfExists(
                        "com.oplus.systemui.notification.row.material.NotificationMaterialColorConfig",
                        loader
                    ) ?: return
                    val companionField = configClass.getDeclaredField("Companion").apply { isAccessible = true }
                    val companion = companionField.get(null) ?: return
                    val getNormalLight = companion.javaClass.getMethod("getNORMAL_LIGHT")
                    val getNormalDark = companion.javaClass.getMethod("getNORMAL_DARK")
                    if (getNormalLight.invoke(companion) == null) {
                        runCatching { companion.javaClass.getMethod("updateNormalLightColorConfig").invoke(companion) }
                    }
                    if (getNormalDark.invoke(companion) == null) {
                        runCatching { companion.javaClass.getMethod("updateNormalDarkColorConfig").invoke(companion) }
                    }
                    if (getNormalLight.invoke(companion) != null && getNormalDark.invoke(companion) != null) {
                        palettesInitialized.set(true)
                    }
                }
            }

            fun isNightContext(owner: Any?, ctxField: Field?, row: View?): Boolean {
                val ctx = (runCatching { if (owner != null) ctxField?.get(owner) as? Context else null }.getOrNull())
                    ?: row?.context
                    ?: return false
                val uiMode = ctx.resources.configuration.uiMode
                return (uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.NotificationMaterialColorModeController\$start\$2\$2",
                loader
            )?.declaredMethods?.filter { it.name == "invokeSuspend" }?.forEach { deoptimizeSafe(it) }

            val onKeyguardField: Field? = runCatching {
                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                    loader
                )?.getDeclaredField("mOnKeyguard")?.apply { isAccessible = true }
            }.getOrNull()

            fun shouldNormalizeRow(row: View?): Boolean {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return false
                if (row == null) return true
                val onKg = runCatching { onKeyguardField?.getBoolean(row) == true }.getOrDefault(false)
                return !onKg || AospPanelsBridge.isLockscreenNotificationCardsEnabled()
            }

            // Apply across Shade (state == 0) and (when enabled) Keyguard/Lockscreen (state == 1, 2)
            ctrlClass.declaredMethods.firstOrNull {
                it.name == "access\$updateMaterialColorMode" && it.parameterCount == 5
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-notif-colormode", method, XposedInterface.Hooker { chain ->
                    val state = (chain.args.getOrNull(1) as? Number)?.toInt() ?: 0
                    val allow = AospPanelsBridge.isNotificationCardsEnabled() &&
                        (state == 0 || AospPanelsBridge.isLockscreenNotificationCardsEnabled())
                    if (allow) {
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
                    val state = (chain.args.getOrNull(1) as? Number)?.toInt() ?: 0
                    val allow = AospPanelsBridge.isNotificationCardsEnabled() &&
                        (state == 0 || AospPanelsBridge.isLockscreenNotificationCardsEnabled())
                    if (allow) {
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
                    val row = chain.args.getOrNull(0) as? View
                    if (!shouldNormalizeRow(row) || res == null) return@Hooker res
                    val modeMaterial = enumConst(modeClass, "MATERIAL")
                    val modeAod = enumConst(modeClass, "PANORAMIC_AOD")
                    if (res === modeMaterial || (res != null && res !== modeAod)) {
                        ensureNormalPalettesLoaded()
                        val target = if (isNightContext(chain.thisObject, ctrlContextField, row)) {
                            enumConst(modeClass, "NORMAL_DARK")
                        } else {
                            enumConst(modeClass, "NORMAL_LIGHT")
                        }
                        target ?: res
                    } else {
                        res
                    }
                })
            }

            ctrlClass.declaredMethods.firstOrNull {
                it.name == "getMaterialBlurModeForRow" && it.parameterCount == 2
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-notif-row-blurmode", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val row = chain.args.getOrNull(0) as? View
                    if (!shouldNormalizeRow(row) || res == null) return@Hooker res
                    val blurAod = enumConst(blurClass, "PANORAMIC_AOD")
                    if (res !== blurAod) {
                        val target = if (isNightContext(chain.thisObject, ctrlContextField, row)) {
                            enumConst(blurClass, "NO_BLUR_DARK")
                        } else {
                            enumConst(blurClass, "NO_BLUR_LIGHT")
                        }
                        target ?: res
                    } else {
                        res
                    }
                })
            }

            colorExImplClass?.declaredMethods?.firstOrNull {
                it.name == "applyColorModeForRow" && it.parameterCount == 2
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-apply-row-colormode", method, XposedInterface.Hooker { chain ->
                    val row = chain.args.getOrNull(0) as? View
                    if (!shouldNormalizeRow(row)) return@Hooker chain.proceed()
                    val mode = chain.args.getOrNull(1)
                    val modeAod = enumConst(modeClass, "PANORAMIC_AOD")
                    if (mode != null && mode !== modeAod) {
                        ensureNormalPalettesLoaded()
                        val replacement = if (isNightContext(chain.thisObject, exContextField, row)) {
                            enumConst(modeClass, "NORMAL_DARK")
                        } else {
                            enumConst(modeClass, "NORMAL_LIGHT")
                        }
                        if (replacement != null) {
                            val modified = chain.args.toTypedArray()
                            modified[1] = replacement
                            return@Hooker chain.proceed(modified)
                        }
                    }
                    chain.proceed()
                })
            }
            HookLog.i(TAG, "Installed ColorOS 17 Shade + Lockscreen notification contrast hooks")
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 notification contrast hook skipped", it)
        }
    }

    private fun installShadeAndKeyguardStackingFix(loader: ClassLoader) {
        runCatching {
            val rulerNames = listOf(
                "com.oplus.systemui.notification.stackednotification.ruler.ShadeNotificationStackedRuler",
                "com.oplus.systemui.notification.stackednotification.ruler.KeyguardNotificationStackedRuler",
                "com.oplus.systemui.notification.stackednotification.ruler.BaseNotificationStackedRuler",
            )
            rulerNames.forEach { rulerFqcn ->
                val rulerClass = Reflect.findClassIfExists(rulerFqcn, loader) ?: return@forEach
                val tagSlug = rulerClass.simpleName
                val curStackedField = runCatching {
                    generateSequence<Class<*>>(rulerClass) { it.superclass }
                        .mapNotNull { c -> runCatching { c.getDeclaredField("currentIsStackedNotification") }.getOrNull() }
                        .firstOrNull()?.apply { isAccessible = true }
                }.getOrNull()
                val flowField = runCatching {
                    generateSequence<Class<*>>(rulerClass) { it.superclass }
                        .mapNotNull { c -> runCatching { c.getDeclaredField("_isStackedNotification") }.getOrNull() }
                        .firstOrNull()?.apply { isAccessible = true }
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
                    deoptimizeSafe(ctor)
                    ModuleRuntime.hookFast("panels:cos17-ruler-init:$tagSlug:$idx", ctor, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            forceUnstacked(chain.thisObject)
                        }
                        res
                    })
                }

                rulerClass.declaredMethods.filter {
                    it.name == "updateStackedState" ||
                        it.name == "access\$onConfigChanged" ||
                        it.name == "setCurrentIsStackedNotification"
                }.forEach { deoptimizeSafe(it) }

                rulerClass.declaredMethods.firstOrNull {
                    it.name == "setCurrentIsStackedNotification" && it.parameterCount == 1
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-ruler-set:$tagSlug", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            chain.proceed(arrayOf<Any?>(false))
                        } else {
                            chain.proceed()
                        }
                    })
                }

                rulerClass.declaredMethods.filter {
                    (it.name == "getCurrentIsStackedNotification" || it.name == "isStackedNotification") &&
                        it.parameterCount == 0 &&
                        it.returnType == Boolean::class.javaPrimitiveType
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-ruler-bool:$tagSlug:${method.name}", method, XposedInterface.Hooker { chain ->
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
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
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
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            null
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }
            HookLog.i(TAG, "Installed ColorOS 17 Shade + Keyguard stacking suppression hooks")
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 stacking suppression hook skipped", it)
        }
    }

    private fun installHorizontalSwipeAndCornerFix(loader: ClassLoader) {
        runCatching {
            val rowClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            ) ?: return
            val activatableClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ActivatableNotificationView",
                loader
            )
            val bgNormalField: Field? = runCatching {
                (activatableClass ?: rowClass).getDeclaredField("mBackgroundNormal").apply { isAccessible = true }
            }.getOrElse {
                runCatching {
                    generateSequence<Class<*>>(rowClass) { it.superclass }
                        .mapNotNull { c -> runCatching { c.getDeclaredField("mBackgroundNormal") }.getOrNull() }
                        .firstOrNull()?.apply { isAccessible = true }
                }.getOrNull()
            }
            val dismissRowTxField: Field? = runCatching {
                generateSequence<Class<*>>(rowClass) { it.superclass }
                    .mapNotNull { c -> runCatching { c.getDeclaredField("mDismissUsingRowTranslationX") }.getOrNull() }
                    .firstOrNull()?.apply { isAccessible = true }
            }.getOrNull()
            val getTranslationMethod = runCatching {
                rowClass.getMethod("getTranslation").apply { isAccessible = true }
            }.getOrNull()
            val getShowingLayoutMethod = runCatching {
                rowClass.getMethod("getShowingLayout").apply { isAccessible = true }
            }.getOrNull()

            // Deoptimize SwipeHelper / NotificationSwipeHelper callers so setTranslation is never AOT-inlined
            listOf(
                "com.android.systemui.SwipeHelper",
                "com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper",
                "com.oplus.systemui.statusbar.notification.stack.OplusNotificationSwipeHelper",
            ).forEach { helperFqcn ->
                Reflect.findClassIfExists(helperFqcn, loader)?.declaredMethods?.filter {
                    it.name == "setTranslation" ||
                        it.name == "updateSwipeProgressFromOffset" ||
                        it.name == "onMoveUpdate" ||
                        it.name == "snapChild"
                }?.forEach { deoptimizeSafe(it) }
            }

            fun findNotificationStack(row: View): ViewGroup? {
                var p = row.parent
                while (p is ViewGroup) {
                    if (p.javaClass.name.endsWith("NotificationStackScrollLayout")) return p
                    p = p.parent
                }
                return null
            }

            fun hasAnyActiveSwipe(stack: ViewGroup): Boolean {
                for (i in 0 until stack.childCount) {
                    val child = stack.getChildAt(i) ?: continue
                    if (!rowClass.isInstance(child)) continue
                    val tx = (runCatching { (getTranslationMethod?.invoke(child) as? Number)?.toFloat() }.getOrNull())
                        ?: AospPanelsBridge.computeInnerContentSwipeTx(child)
                    if (abs(tx) > 0.5f || abs(child.translationX) > 0.5f) return true
                }
                return false
            }

            fun releaseClipForSwipe(target: View) {
                synchronized(savedClipToOutline) {
                    if (!savedClipToOutline.containsKey(target)) {
                        savedClipToOutline[target] = target.clipToOutline
                    }
                }
                if (target.clipToOutline) {
                    target.clipToOutline = false
                }
                if (target.clipBounds != null) {
                    target.clipBounds = null
                }
            }

            fun restoreClipAfterSwipe(target: View) {
                val prev = synchronized(savedClipToOutline) { savedClipToOutline.remove(target) }
                if (prev != null && target.clipToOutline != prev) {
                    target.clipToOutline = prev
                }
            }

            fun syncRowSwipeState(row: View) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                val usesRowTx = runCatching { dismissRowTxField?.getBoolean(row) == true }.getOrDefault(false)
                val rawTx = if (usesRowTx) {
                    0f
                } else {
                    (runCatching { (getTranslationMethod?.invoke(row) as? Number)?.toFloat() }.getOrNull())
                        ?: AospPanelsBridge.computeInnerContentSwipeTx(row)
                }

                // 1. Sync mBackgroundNormal translationX so NotificationCards$Card.drawInRow moves 1:1 with text
                val bgView = runCatching { bgNormalField?.get(row) as? View }.getOrNull()
                if (bgView != null && bgView.translationX != rawTx) {
                    bgView.translationX = rawTx
                    bgView.invalidate()
                }

                // 2. Release stationary outline & clipBounds on row, showingLayout, and stack during active swipe
                val showingLayout = runCatching { getShowingLayoutMethod?.invoke(row) as? View }.getOrNull()
                val stack = findNotificationStack(row)
                val swiping = abs(rawTx) > 0.5f || abs(row.translationX) > 0.5f
                if (swiping) {
                    releaseClipForSwipe(row)
                    if (showingLayout != null) {
                        releaseClipForSwipe(showingLayout)
                    }
                    if (stack != null && stack.clipBounds != null) {
                        stack.clipBounds = null
                    }
                } else {
                    restoreClipAfterSwipe(row)
                    if (showingLayout != null) {
                        restoreClipAfterSwipe(showingLayout)
                    }
                    if (stack != null && !hasAnyActiveSwipe(stack)) {
                        runCatching {
                            stack.javaClass.getMethod("updateClipping").invoke(stack)
                        }
                    }
                }

                row.invalidate()
                showingLayout?.invalidate()
                (row.parent as? View)?.invalidate()
            }

            listOf(
                rowClass,
                Reflect.findClassIfExists("com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow", loader),
            ).filterNotNull().forEach { cls ->
                cls.declaredMethods.filter {
                    it.name == "setTranslation" ||
                        it.name == "resetTranslation" ||
                        it.name == "setDismissUsingRowTranslationXInner"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast(
                        "panels:cos17-swipe:${cls.simpleName}:${method.name}:${method.parameterCount}",
                        method,
                        XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            val row = chain.thisObject as? View
                            if (row != null) {
                                syncRowSwipeState(row)
                            }
                            res
                        }
                    )
                }
            }
            HookLog.i(TAG, "Installed ColorOS 17 horizontal notification swipe & outline clip sync")
        }.onFailure {
            HookLog.w(TAG, "Horizontal swipe sync hook skipped", it)
        }
    }

    private fun installExpandPillAndSectionHeaderFix(loader: ClassLoader) {
        runCatching {
            // 1. Compact Android 17 SectionHeaderView ("Silent" / "Alerting") & Clear-All pill
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.SectionHeaderViewExImpl",
                loader
            )?.let { headerExClass ->
                val labelField = runCatching { headerExClass.getDeclaredField("labelView").apply { isAccessible = true } }.getOrNull()
                val clearBtnField = runCatching { headerExClass.getDeclaredField("clearButton").apply { isAccessible = true } }.getOrNull()
                val ctxField = runCatching { headerExClass.getDeclaredField("context").apply { isAccessible = true } }.getOrNull()

                fun applySectionHeaderStyle(self: Any?) {
                    if (self == null) return
                    if (!AospPanelsBridge.isNotificationExpandPillEnabled()) return
                    if (!AospPanelsBridge.isNotificationCardsEnabled() && !AospPanelsBridge.isCombinedQsEnabled()) return
                    runCatching {
                        val label = (labelField?.get(self) as? WeakReference<*>)?.get() as? TextView ?: return@runCatching
                        val clearBtn = (clearBtnField?.get(self) as? WeakReference<*>)?.get() as? ImageView
                        val ctx = (ctxField?.get(self) as? Context) ?: label.context
                        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                            Configuration.UI_MODE_NIGHT_YES
                        val fg = ctx.getColor(
                            if (isDark) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_800
                        )
                        label.setTextColor(fg)
                        label.setShadowLayer(0f, 0f, 0f, 0)
                        // Android 17 compact M3 section header scale (14sp instead of giant ColorOS 20sp heading)
                        label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
                        val padH = dp(label, 8f)
                        val padV = dp(label, 4f)
                        if (label.paddingTop > padV * 2 || label.paddingBottom > padV * 2) {
                            label.setPaddingRelative(padH, padV, padH, padV)
                        }
                        clearBtn?.imageTintList = ColorStateList.valueOf(fg)
                    }
                }

                headerExClass.declaredMethods.filter {
                    it.name == "updateSectionHeaderColor" || it.name == "bindContents"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-section-header:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        applySectionHeaderStyle(chain.thisObject)
                        res
                    })
                }
            }

            // 2. Android 17 M3 Expressive 32x22dp rounded pill around notification expand chevron `( v )`
            Reflect.findClassIfExists(
                "android.view.NotificationHeaderView",
                loader
            )?.let { headerViewClass ->
                fun styleNotificationExpandPill(headerView: View) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled() || !AospPanelsBridge.isNotificationExpandPillEnabled()) return
                    runCatching {
                        val res = headerView.resources
                        val pillId = res.getIdentifier("expand_button_pill", "id", "android")
                            .takeIf { it != 0 }
                            ?: res.getIdentifier("expand_button", "id", "android")
                        if (pillId == 0) return@runCatching
                        val pillView = headerView.findViewById<View>(pillId) ?: return@runCatching

                        // Skip inside expanded group header title where ColorOS uses a full collapse bar
                        var p = headerView.parent
                        while (p is View) {
                            val pName = p.javaClass.simpleName
                            if (pName.contains("ChildrenContainer", ignoreCase = true) && headerView.top < dp(headerView, 48f)) {
                                break
                            }
                            p = p.parent
                        }

                        val ctx = headerView.context
                        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                            Configuration.UI_MODE_NIGHT_YES
                        val pillColor = if (isDark) {
                            val c = ctx.getColor(android.R.color.system_neutral1_700)
                            Color.argb(180, Color.red(c), Color.green(c), Color.blue(c))
                        } else {
                            val c = ctx.getColor(android.R.color.system_neutral1_100)
                            Color.argb(210, Color.red(c), Color.green(c), Color.blue(c))
                        }
                        val fgColor = ctx.getColor(
                            if (isDark) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_800
                        )

                        val wPx = dp(pillView, 30f)
                        val hPx = dp(pillView, 20f)
                        if (styledExpandPills[pillView] != pillColor) {
                            val bg = GradientDrawable().apply {
                                shape = GradientDrawable.RECTANGLE
                                cornerRadius = dp(pillView, 99f).toFloat()
                                setColor(pillColor)
                            }
                            val rippleColor = ColorStateList.valueOf(if (isDark) 0x33FFFFFF else 0x22000000)
                            pillView.background = RippleDrawable(rippleColor, bg, null)
                            pillView.minimumWidth = wPx
                            pillView.minimumHeight = hPx
                            val padX = dp(pillView, 5f)
                            val padY = dp(pillView, 2f)
                            pillView.setPaddingRelative(padX, padY, padX, padY)
                            styledExpandPills[pillView] = pillColor
                        }
                        val iconId = res.getIdentifier("expand_button_icon", "id", "android")
                        val iconIv = (if (iconId != 0) headerView.findViewById<ImageView>(iconId) else null)
                            ?: (pillView as? ImageView)
                        iconIv?.imageTintList = ColorStateList.valueOf(fgColor)
                    }
                }

                headerViewClass.declaredMethods.filter {
                    it.name == "onFinishInflate" || it.name == "updateExpandButton"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-expand-pill:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let { styleNotificationExpandPill(it) }
                        res
                    })
                }
            }

            // 3. Clear-All tonal pill button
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
            HookLog.w(TAG, "ColorOS 17 expand pill / section header hook skipped", it)
        }
    }
}
