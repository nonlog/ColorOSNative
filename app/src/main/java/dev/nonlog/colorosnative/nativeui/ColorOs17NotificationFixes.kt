package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.PorterDuff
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
    private val savedClipState = Collections.synchronizedMap(WeakHashMap<View, ClipSnapshot>())
    private val styledExpandPills = Collections.synchronizedMap(WeakHashMap<View, Int>())

    private data class ClipSnapshot(
        val clipToOutline: Boolean,
        val clipChildren: Boolean?,
        val clipToPadding: Boolean?,
    )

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
            // IMPORTANT: Only suppress ShadeNotificationStackedRuler!
            // On ColorOS 17 Keyguard, OplusStackedNotificationExImpl.updateShelfStateForStackedNotification
            // requires KeyguardNotificationStackedRuler.currentIsStackedNotification == true so it sets
            // NotificationShelf.yTranslation = screenHeight (3168f); forcing KeyguardNotificationStackedRuler
            // false leaves NotificationShelf at y=0 and hides ALL lockscreen notifications!
            val rulerClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.stackednotification.ruler.ShadeNotificationStackedRuler",
                loader
            )
            if (rulerClass != null) {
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

                fun forceShadeUnstacked(ruler: Any?) {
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
                            forceShadeUnstacked(chain.thisObject)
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
                            forceShadeUnstacked(chain.thisObject)
                            false
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            // Ensure Lockscreen uses unstacked flat list mode (sinking disabled, list style 0 unless hidden==2)
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.observer.LockScreenNotificationEnableSinkingObserver",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "getLockScreenNotificationEnableSinking" && it.parameterCount == 0
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-ls-sinking-off", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isLockscreenNotificationCardsEnabled()) {
                        false
                    } else {
                        chain.proceed()
                    }
                })
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.observer.LockScreenNotificationStyleObserver",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "getLockScreenNotificationStyle" && it.parameterCount == 0
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-ls-style-cards", method, XposedInterface.Hooker { chain ->
                    val style = (chain.proceed() as? Number)?.toInt() ?: 0
                    if (AospPanelsBridge.isLockscreenNotificationCardsEnabled() && style == 1) {
                        0
                    } else {
                        style
                    }
                })
            }

            HookLog.i(TAG, "Installed ColorOS 17 Shade stacking suppression + Lockscreen unstacked list observer hooks")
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
            val bgDimmedField: Field? = runCatching {
                generateSequence<Class<*>>(rowClass) { it.superclass }
                    .mapNotNull { c -> runCatching { c.getDeclaredField("mBackgroundDimmed") }.getOrNull() }
                    .firstOrNull()?.apply { isAccessible = true }
            }.getOrNull()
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
                synchronized(savedClipState) {
                    if (!savedClipState.containsKey(target)) {
                        val vg = target as? ViewGroup
                        savedClipState[target] = ClipSnapshot(
                            clipToOutline = target.clipToOutline,
                            clipChildren = vg?.clipChildren,
                            clipToPadding = vg?.clipToPadding,
                        )
                    }
                }
                if (target.clipToOutline) {
                    target.clipToOutline = false
                }
                if (target.clipBounds != null) {
                    target.clipBounds = null
                }
                if (target is ViewGroup) {
                    if (target.clipChildren) target.clipChildren = false
                    if (target.clipToPadding) target.clipToPadding = false
                }
            }

            fun restoreClipAfterSwipe(target: View) {
                val prev = synchronized(savedClipState) { savedClipState.remove(target) } ?: return
                if (target.clipToOutline != prev.clipToOutline) {
                    target.clipToOutline = prev.clipToOutline
                }
                if (target is ViewGroup) {
                    prev.clipChildren?.let { if (target.clipChildren != it) target.clipChildren = it }
                    prev.clipToPadding?.let { if (target.clipToPadding != it) target.clipToPadding = it }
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

                // 1. Sync mBackgroundNormal & mBackgroundDimmed translationX so card surface moves 1:1 with text
                val bgView = runCatching { bgNormalField?.get(row) as? View }.getOrNull()
                if (bgView != null && bgView.translationX != rawTx) {
                    bgView.translationX = rawTx
                    bgView.invalidate()
                }
                val bgDimmed = runCatching { bgDimmedField?.get(row) as? View }.getOrNull()
                if (bgDimmed != null && bgDimmed.translationX != rawTx) {
                    bgDimmed.translationX = rawTx
                    bgDimmed.invalidate()
                }

                // 2. Release stationary outline, clipChildren & clipBounds on row, showingLayout, and stack during active swipe
                val showingLayout = runCatching { getShowingLayoutMethod?.invoke(row) as? View }.getOrNull()
                val stack = findNotificationStack(row)
                val swiping = abs(rawTx) > 0.5f || abs(row.translationX) > 0.5f
                if (swiping) {
                    releaseClipForSwipe(row)
                    if (showingLayout != null) {
                        releaseClipForSwipe(showingLayout)
                    }
                    if (stack != null) {
                        releaseClipForSwipe(stack)
                    }
                } else {
                    restoreClipAfterSwipe(row)
                    if (showingLayout != null) {
                        restoreClipAfterSwipe(showingLayout)
                    }
                    if (stack != null && !hasAnyActiveSwipe(stack)) {
                        restoreClipAfterSwipe(stack)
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
                        clearBtn?.background = null
                        clearBtn?.drawable?.mutate()?.setTint(fg)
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

            // 2. Android 17 M3 Expressive 32x20dp rounded pill around notification expand chevron `( v )`
            fun styleExpandButtonTarget(rootOrButton: View) {
                if (!AospPanelsBridge.isNotificationCardsEnabled() || !AospPanelsBridge.isNotificationExpandPillEnabled()) return
                runCatching {
                    val res = rootOrButton.resources
                    val pillId = res.getIdentifier("expand_button_pill", "id", "android")
                    val btnId = res.getIdentifier("expand_button", "id", "android")
                    val pillView = when {
                        pillId != 0 && rootOrButton.id == pillId -> rootOrButton
                        pillId != 0 -> rootOrButton.findViewById<View>(pillId)
                            ?: (if (btnId != 0 && rootOrButton.id == btnId) rootOrButton else rootOrButton.findViewById(btnId))
                        btnId != 0 -> if (rootOrButton.id == btnId) rootOrButton else rootOrButton.findViewById(btnId)
                        rootOrButton.javaClass.name == "com.android.internal.widget.NotificationExpandButton" -> rootOrButton
                        else -> null
                    } ?: return@runCatching

                    // Skip group summary's own collapse bar inside NotificationChildrenContainer
                    var anc = pillView.parent
                    while (anc is View) {
                        val name = anc.javaClass.simpleName
                        if (name.endsWith("ExpandableNotificationRow") || name.endsWith("OplusCustomRow")) {
                            break
                        }
                        if (name.contains("ChildrenContainer", ignoreCase = true)) {
                            return@runCatching
                        }
                        anc = anc.parent
                    }

                    // Allow 32x20dp pill to render cleanly without parent header row clipping
                    var clipParent = pillView.parent
                    var depth = 0
                    while (clipParent is ViewGroup && depth < 2) {
                        if (clipParent.clipChildren) clipParent.clipChildren = false
                        if (clipParent.clipToPadding) clipParent.clipToPadding = false
                        clipParent = clipParent.parent
                        depth++
                    }

                    val ctx = pillView.context
                    val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                        Configuration.UI_MODE_NIGHT_YES
                    val pillColor = if (isDark) {
                        val tokenRes = ctx.resources.getIdentifier("system_surface_container_highest_dark", "color", "android")
                        val c = if (tokenRes != 0) ctx.getColor(tokenRes) else ctx.getColor(android.R.color.system_neutral1_700)
                        Color.argb(216, Color.red(c), Color.green(c), Color.blue(c))
                    } else {
                        val tokenRes = ctx.resources.getIdentifier("system_surface_container_highest_light", "color", "android")
                        val c = if (tokenRes != 0) ctx.getColor(tokenRes) else ctx.getColor(android.R.color.system_neutral1_100)
                        Color.argb(228, Color.red(c), Color.green(c), Color.blue(c))
                    }
                    val fgColor = ctx.getColor(
                        if (isDark) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_800
                    )

                    val wPx = dp(pillView, 32f)
                    val hPx = dp(pillView, 20f)
                    val padX = dp(pillView, 3f)
                    val padY = dp(pillView, 2f)
                    if (pillView.minimumWidth != wPx) pillView.minimumWidth = wPx
                    if (pillView.minimumHeight != hPx) pillView.minimumHeight = hPx
                    if (pillView.paddingStart != padX || pillView.paddingTop != padY) {
                        pillView.setPaddingRelative(padX, padY, padX, padY)
                    }
                    (pillView.layoutParams as? ViewGroup.MarginLayoutParams)?.let { lp ->
                        val marginStart = dp(pillView, 4f)
                        if (lp.width != wPx || lp.height != hPx || lp.marginStart != marginStart) {
                            lp.width = wPx
                            lp.height = hPx
                            lp.marginStart = marginStart
                            pillView.layoutParams = lp
                        }
                    }

                    if (styledExpandPills[pillView] != pillColor || pillView.background !is RippleDrawable) {
                        val radius = dp(pillView, 20f).toFloat()
                        val bg = GradientDrawable().apply {
                            shape = GradientDrawable.RECTANGLE
                            cornerRadius = radius
                            setColor(pillColor)
                        }
                        val mask = GradientDrawable().apply {
                            shape = GradientDrawable.RECTANGLE
                            cornerRadius = radius
                            setColor(Color.WHITE)
                        }
                        val rippleColor = ColorStateList.valueOf(if (isDark) 0x33FFFFFF else 0x22000000)
                        pillView.background = RippleDrawable(rippleColor, bg, mask)
                        styledExpandPills[pillView] = pillColor
                    }

                    val iconId = res.getIdentifier("expand_button_icon", "id", "android")
                    val iconIv = (if (iconId != 0) rootOrButton.findViewById<ImageView>(iconId) ?: pillView.findViewById(iconId) else null)
                        ?: (pillView as? ImageView)
                    if (iconIv != null) {
                        val iconSize = dp(iconIv, 16f)
                        val iconPad = dp(iconIv, 2f)
                        iconIv.layoutParams?.let { lp ->
                            if (lp.width != iconSize || lp.height != iconSize) {
                                lp.width = iconSize
                                lp.height = iconSize
                                iconIv.layoutParams = lp
                            }
                        }
                        iconIv.setPadding(iconPad, iconPad, iconPad, iconPad)
                        iconIv.minimumWidth = 0
                        iconIv.minimumHeight = 0
                        iconIv.drawable?.mutate()?.let { d ->
                            d.setTint(fgColor)
                            d.setColorFilter(fgColor, PorterDuff.Mode.SRC_IN)
                        }
                        iconIv.imageTintList = ColorStateList.valueOf(fgColor)
                        iconIv.setColorFilter(fgColor, PorterDuff.Mode.SRC_IN)
                    }
                    val numId = res.getIdentifier("expand_button_number", "id", "android")
                    val numTv = if (numId != 0) (rootOrButton.findViewById<TextView>(numId) ?: pillView.findViewById(numId)) else null
                    numTv?.setTextColor(fgColor)
                }
            }

            Reflect.findClassIfExists(
                "com.android.internal.widget.NotificationExpandButton",
                loader
            )?.let { expandBtnClass ->
                expandBtnClass.declaredMethods.filter {
                    it.name == "onFinishInflate" ||
                        it.name == "updateExpandedVisibility" ||
                        it.name == "setDefaultTextColor" ||
                        it.name == "updateNumber"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-expand-btn:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let { styleExpandButtonTarget(it) }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.wrapper.ExpandButtonMaterialWrapper",
                loader
            )?.let { wrapperClass ->
                wrapperClass.declaredMethods.filter {
                    it.name == "applyMaterial" || it.name == "applyNormal"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-expand-wrapper:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.args.getOrNull(1) as? View)?.let { styleExpandButtonTarget(it) }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "android.view.NotificationHeaderView",
                loader
            )?.let { headerViewClass ->
                headerViewClass.declaredMethods.filter {
                    it.name == "onFinishInflate" || it.name == "updateExpandButton"
                }.forEach { method ->
                    ModuleRuntime.hookFast("panels:cos17-expand-pill:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let { styleExpandButtonTarget(it) }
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
