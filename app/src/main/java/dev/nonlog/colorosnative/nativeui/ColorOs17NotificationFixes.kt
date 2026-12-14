package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.content.res.Resources
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Outline
import android.graphics.PorterDuff
import android.graphics.Rect
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable
import android.graphics.drawable.RippleDrawable
import android.provider.Settings
import android.text.Editable
import android.text.TextWatcher
import android.util.TypedValue
import android.view.Gravity
import android.view.HapticFeedbackConstants
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.ViewOutlineProvider
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.ref.WeakReference
import java.lang.reflect.Executable
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.util.Collections
import java.util.WeakHashMap
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * ColorOS 17 (`CPH2573_17.0.0.100`) Android 17 M3 Expressive Notification suite (Shade + Lockscreen + HUN):
 * 1. Contrast & color mode normalization across Shade, Keyguard/Lockscreen, and Heads-Up Banner.
 * 2. Suppression of ColorOS 3D bottom stacking on Shade + unstacked flat list on Lockscreen.
 * 3. Lockscreen UDFPS fingerprint clearance (`isNeedNotificationOverlayFingerPrint -> false` + bottom padding cap)
 *    so notification cards fold cleanly into the shelf above the UDFPS icon.
 * 4. Complete suppression of ColorOS `ViewBlurProxy` / `AutoBlurDrawable` local frosted white glass blur,
 *    native Android 17 M3 Heads-Up Banner (`28dp` opaque M3 card, no bottom `zoomDragView` drag handle,
 *    M3 text/pill action buttons without ColorOS gray blur box).
 * 5. `marble` notification card & group spacing (`2.0dp` card/child gap, `16.0dp` section divider gap).
 * 6. Suppression of ColorOS touch shrink/rebound (`RowAnimationStateExImpl` + `COUISpringAnimation`) and
 *    M3 Touch Ripple hotspot/state bridge.
 * 7. Horizontal swipe 1:1 card translation & corner rounding, `32x20dp` M3 expand pill, compact `14sp` section headers,
 *    and restoration of AOSP `FooterView` (`History` / `Settings` / `Clear all`) while hiding ColorOS's round `×`.
 *
 * IMPORTANT: Never read static fields (`Field.get(null)`) on `NotificationMaterialColorConfig` during `install(loader)`
 * before `SystemUIApplication.onCreate()` initializes `DependencyEx`!
 */
internal object ColorOs17NotificationFixes {
    private const val TAG = "ColorOSNative-Panels"
    private val palettesInitialized = AtomicBoolean(false)
    private val savedClipState = Collections.synchronizedMap(WeakHashMap<View, ClipSnapshot>())
    private val styledExpandPills = Collections.synchronizedMap(WeakHashMap<View, Int>())
    private val styledActionButtons = Collections.synchronizedMap(WeakHashMap<View, Int>())
    private val touchScaleAnimators = Collections.synchronizedMap(WeakHashMap<Any, Boolean>())
    private val surfaceOwners = Collections.synchronizedMap(WeakHashMap<View, WeakReference<View>>())
    private val hunStyledRows = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val swipeThresholdArmed = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val watchedTimeViews = Collections.synchronizedMap(WeakHashMap<TextView, Boolean>())
    private val recordedDateTimeMillis = Collections.synchronizedMap(WeakHashMap<TextView, Long>())
    private val keyguardHiddenHeaders = Collections.synchronizedMap(WeakHashMap<View, Boolean>())
    private val drawingHunBg = ThreadLocal<Boolean>()

    private data class ClipSnapshot(
        val clipToOutline: Boolean,
        val clipChildren: Boolean?,
        val clipToPadding: Boolean?,
    )

    private class PillGradientDrawable : GradientDrawable() {
        override fun onBoundsChange(bounds: Rect) {
            super.onBoundsChange(bounds)
            cornerRadius = (minOf(bounds.width(), bounds.height()).coerceAtLeast(0)) / 2f
        }
    }

    private val updatingCompactTime = ThreadLocal<Boolean>()
    @Volatile private var dateTimeMillisField: Field? = null
    @Volatile private var dateTimeFieldResolved = false

    fun install(loader: ClassLoader) {
        installNotificationContrastFix(loader)
        installShadeAndKeyguardStackingFix(loader)
        installLockscreenUdfpsCutoffFix(loader)
        installLockscreenVisibilityAndShelfFix(loader)
        installFlashlightNotificationSuppression(loader)
        installLocalBlurSuppressionAndHunFix(loader)
        installNotificationSpacingFix(loader)
        installPressBounceSuppressionAndRippleBridge(loader)
        installHorizontalSwipeAndCornerFix(loader)
        installExpandPillAndSectionHeaderFix(loader)
        installNativeFooterAndHideOplusClearAll(loader)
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

    private fun setNumericFieldInHierarchy(target: Any, fieldName: String, value: Int) {
        var cls: Class<*>? = target.javaClass
        while (cls != null && cls != Any::class.java) {
            val f = runCatching { cls.getDeclaredField(fieldName) }.getOrNull()
            if (f != null) {
                runCatching {
                    f.isAccessible = true
                    when (f.type) {
                        Int::class.javaPrimitiveType, Int::class.javaObjectType -> {
                            if (f.getInt(target) != value) f.setInt(target, value)
                        }
                        Float::class.javaPrimitiveType, Float::class.javaObjectType -> {
                            val fv = value.toFloat()
                            if (f.getFloat(target) != fv) f.setFloat(target, fv)
                        }
                    }
                }
                return
            }
            cls = cls.superclass
        }
    }

    private fun getObjectFieldInHierarchy(target: Any, fieldName: String): Any? {
        var cls: Class<*>? = target.javaClass
        while (cls != null && cls != Any::class.java) {
            val f = runCatching { cls.getDeclaredField(fieldName) }.getOrNull()
            if (f != null) {
                return runCatching {
                    f.isAccessible = true
                    f.get(target)
                }.getOrNull()
            }
            cls = cls.superclass
        }
        return null
    }

    private fun resolvePrimaryAccentColor(ctx: Context): Int {
        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val token = if (isDark) "system_primary_dark" else "system_primary_light"
        val id = ctx.resources.getIdentifier(token, "color", "android")
        if (id != 0) return ctx.getColor(id)
        return ctx.getColor(
            if (isDark) android.R.color.system_accent1_200 else android.R.color.system_accent1_600
        )
    }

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

            ctrlClass.declaredMethods.firstOrNull {
                it.name == "access\$updateMaterialColorMode" && it.parameterCount == 5
            }?.let { method ->
                ModuleRuntime.hookFast("panels:cos17-notif-colormode", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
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
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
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
                    if (!AospPanelsBridge.isNotificationCardsEnabled() || res == null) return@Hooker res
                    val modeAod = enumConst(modeClass, "PANORAMIC_AOD")
                    if (res !== modeAod) {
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
                    if (!AospPanelsBridge.isNotificationCardsEnabled() || res == null) return@Hooker res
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
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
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
            HookLog.i(TAG, "Installed ColorOS 17 Shade + Lockscreen + HUN notification contrast hooks")
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 notification contrast hook skipped", it)
        }
    }

    private fun installShadeAndKeyguardStackingFix(loader: ClassLoader) {
        runCatching {
            listOf(
                "com.oplus.systemui.notification.stackednotification.ruler.ShadeNotificationStackedRuler",
            ).forEach { rulerFqcn ->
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
                "com.oplus.systemui.statusbar.observer.LockScreenNotificationEnableSinkingObserver",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "getLockScreenNotificationEnableSinking" && it.parameterCount == 0
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-ls-sinking-off", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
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
                    if (AospPanelsBridge.isNotificationCardsEnabled() && style == 1) {
                        0
                    } else {
                        style
                    }
                })
            }

            // Never shrink Lockscreen / Shade notification cards to 0.9x / 0.8x width
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.stackednotification.NotificationStackedRuler\$Companion",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "requestStackedScale" && it.parameterCount == 2
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-flat-card-scale", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                    val modified = chain.args.toTypedArray()
                    modified[1] = 1.0f
                    chain.proceed(modified)
                })
            }

            // Keep OplusStackedNotificationExImpl & KeyguardNotificationStackedRuler.shelfPosition intact
            // (so StackScrollAlgorithm never traps Lockscreen cards behind a y=893 shelf), while bypassing
            // TopStackUpdater / SinkingStackUpdater 3D card tucking and cleanly hiding overflowing cards
            // whose bottom would cross stackedBottomBorder (UDFPS clearance) on Lockscreen.
            val stackTypeClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.lockscreen.stack.StackCardControl\$StackType",
                loader
            )
            val notStackEnum = enumConst(stackTypeClass, "NOT_STACK")

            fun syncSectionHeaderKeyguardVisibility(headerView: View, hideOnKeyguard: Boolean) {
                keyguardHiddenHeaders[headerView] = hideOnKeyguard
                val contents = getObjectFieldInHierarchy(headerView, "mContents") as? View
                if (hideOnKeyguard) {
                    contents?.visibility = View.INVISIBLE
                    contents?.alpha = 0f
                    headerView.alpha = 0f
                } else {
                    if (contents?.visibility == View.INVISIBLE) {
                        contents.visibility = View.VISIBLE
                    }
                    if ((contents?.alpha ?: 1f) < 1f) {
                        contents?.alpha = 1f
                    }
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.stackednotification.ruler.KeyguardNotificationStackedRuler",
                loader
            )?.let { kgRulerClass ->
                val shadeTransField = runCatching {
                    kgRulerClass.getDeclaredField("shadeTransitionControllerEx").apply { isAccessible = true }
                }.getOrNull()
                kgRulerClass.declaredMethods.firstOrNull {
                    it.name == "fixSectionHeaderPosition" && it.parameterCount == 3
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-kg-hide-section-header", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker res
                        val self = chain.thisObject
                        val dragAmount = runCatching {
                            val ctrl = if (self != null) shadeTransField?.get(self) else null
                            val m = ctrl?.javaClass?.methods?.firstOrNull {
                                it.name == "getNotificationDragAmount" && it.parameterCount == 0
                            }
                            (m?.invoke(ctrl) as? Number)?.toFloat() ?: 0f
                        }.getOrDefault(0f)
                        val list = chain.args.getOrNull(1) as? Iterable<*>
                        val hideHdr = dragAmount < 0.35f
                        list?.forEach { item ->
                            val v = item as? View ?: return@forEach
                            if (v.javaClass.simpleName.contains("SectionHeader")) {
                                syncSectionHeaderKeyguardVisibility(v, hideHdr)
                                runCatching {
                                    val vs = v.javaClass.getMethod("getViewState").invoke(v)
                                    if (hideHdr && vs != null) {
                                        setViewStateAlpha(vs, 0f)
                                    }
                                }
                            }
                        }
                        res
                    })
                }
            }

            listOf(
                "com.oplus.systemui.notification.lockscreen.stack.updater.TopStackUpdater",
                "com.oplus.systemui.notification.lockscreen.stack.updater.SinkingStackUpdater",
            ).forEach { updaterFqcn ->
                val updaterClass = Reflect.findClassIfExists(updaterFqcn, loader) ?: return@forEach
                val isStackedField = runCatching {
                    updaterClass.getDeclaredField("isStacked").apply { isAccessible = true }
                }.getOrNull()
                val setStackTypeMethod = updaterClass.declaredMethods.firstOrNull {
                    it.name == "setStackType" && it.parameterCount == 1
                }
                val overlayField = runCatching {
                    updaterClass.getDeclaredField("overlayInteractor").apply { isAccessible = true }
                }.getOrNull()
                val nsslExtLazyField = runCatching {
                    updaterClass.getDeclaredField("nsslExt").apply { isAccessible = true }
                }.getOrNull()
                val shadeTransField = runCatching {
                    updaterClass.getDeclaredField("shadeTransitionControllerEx").apply { isAccessible = true }
                }.getOrNull()

                updaterClass.declaredMethods.firstOrNull {
                    it.name == "updateToExt" && it.parameterCount == 1
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-ls-flat-updater:${updaterClass.simpleName}", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val self = chain.thisObject
                        if (self != null) {
                            runCatching { isStackedField?.setBoolean(self, false) }
                            if (notStackEnum != null) {
                                runCatching { setStackTypeMethod?.invoke(self, notStackEnum) }
                            }
                            runCatching {
                                val overlay = overlayField?.get(self)
                                overlay?.javaClass?.methods?.firstOrNull {
                                    it.name == "setOverlayInfo" && it.parameterCount == 2
                                }?.invoke(overlay, null, null)
                            }
                            runCatching {
                                val lazyObj = nsslExtLazyField?.get(self)
                                val nsslExt = lazyObj?.javaClass?.methods?.firstOrNull {
                                    it.name == "get" && it.parameterCount == 0
                                }?.invoke(lazyObj)
                                val bottomBorder = (nsslExt?.javaClass?.methods?.firstOrNull {
                                    it.name == "getStackedBottomBorder" && it.parameterCount == 0
                                }?.invoke(nsslExt) as? Number)?.toFloat() ?: 0f

                                val shadeCtrl = shadeTransField?.get(self)
                                val dragAmount = (shadeCtrl?.javaClass?.methods?.firstOrNull {
                                    it.name == "getNotificationDragAmount" && it.parameterCount == 0
                                }?.invoke(shadeCtrl) as? Number)?.toFloat() ?: 0f

                                val list = chain.args.getOrNull(0) as? Iterable<*>
                                if (list != null && bottomBorder > 100f && dragAmount < 0.95f) {
                                    var visibleCardCount = 0
                                    for (item in list) {
                                        val view = item as? View ?: continue
                                        val simple = view.javaClass.simpleName
                                        if (simple == "EmptyShadeView") continue
                                        val vs = runCatching { view.javaClass.getMethod("getViewState").invoke(view) }.getOrNull()
                                            ?: continue
                                        if (simple.contains("SectionHeader")) {
                                            val hideHdr = dragAmount < 0.35f
                                            syncSectionHeaderKeyguardVisibility(view, hideHdr)
                                            if (hideHdr) {
                                                setViewStateAlpha(vs, 0f)
                                            }
                                            continue
                                        }
                                        val hiddenField = findFieldInHierarchy(vs.javaClass, "hidden")
                                        if (hiddenField?.getBoolean(vs) == true) continue
                                        val yTrans = (vs.javaClass.methods.firstOrNull {
                                            it.name == "getYTranslation" && it.parameterCount == 0
                                        }?.invoke(vs) as? Number)?.toFloat() ?: 0f
                                        val h = (findFieldInHierarchy(vs.javaClass, "height")?.getInt(vs) ?: view.height).toFloat()
                                        if (visibleCardCount > 0 && (yTrans + h) > bottomBorder) {
                                            if (dragAmount < 0.08f) {
                                                hiddenField?.setBoolean(vs, true)
                                                setViewStateAlpha(vs, 0f)
                                            } else {
                                                val fade = ((dragAmount - 0.08f) / 0.55f).coerceIn(0f, 1f)
                                                setViewStateAlpha(vs, fade)
                                            }
                                        }
                                        visibleCardCount++
                                    }
                                }
                            }
                        }
                        null
                    })
                }
            }

            HookLog.i(TAG, "Installed ColorOS 17 flat full-width Lockscreen & Shade stack with clean UDFPS boundary")
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 stacking suppression hook skipped", it)
        }
    }

    /**
     * Prevents flat Lockscreen notification cards from overlapping the white optical UDFPS circle
     * by disabling ColorOS's `isNeedNotificationOverlayFingerPrint()` bypass. ColorOS's own
     * `getUdfpsIconPadding()` already includes `keyguard_notification_margin_bottom_with_udfps` when
     * `isNeedNotificationOverlayFingerPrint == false` — we intentionally do NOT add extra bottom
     * padding in `getKeyguardNotificationBottomPadding` and NEVER touch `stackScrollerPadding` or
     * `getMaxVerticalSpaceForLockScreenNotification` (`Pixel AOD` zero-conflict contract).
     */
    private fun installLockscreenUdfpsCutoffFix(loader: ClassLoader) {
        runCatching {
            listOf(
                "com.oplus.systemui.biometrics.OplusBiometricAuthController",
                "com.oplus.systemui.biometrics.OplusBiometricAuthControllerImpl",
                "com.oplus.systemui.keyguard.biometrics.OplusBiometricAuthController",
                "com.oplus.systemui.keyguard.biometrics.OplusBiometricAuthControllerImpl",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.declaredMethods?.filter {
                    it.name == "isNeedNotificationOverlayFingerPrint" &&
                        it.parameterCount == 0 &&
                        it.returnType == Boolean::class.javaPrimitiveType
                }?.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-udfps-no-overlay:${method.declaringClass.simpleName}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            false
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }
            HookLog.i(TAG, "Installed ColorOS 17 Lockscreen UDFPS overlay suppression (zero-conflict)")
        }.onFailure {
            HookLog.w(TAG, "Lockscreen UDFPS cutoff hook skipped", it)
        }
    }

    private fun findFieldInHierarchy(startClass: Class<*>?, fieldName: String): Field? {
        var cur = startClass
        while (cur != null && cur != Any::class.java) {
            runCatching { cur.getDeclaredField(fieldName).apply { isAccessible = true } }.getOrNull()?.let { return it }
            cur = cur.superclass
        }
        return null
    }

    private fun setViewStateAlpha(viewState: Any, alpha: Float) {
        runCatching {
            val m2 = viewState.javaClass.methods.firstOrNull {
                it.name == "setAlpha" && it.parameterCount == 2 && it.parameterTypes[0] == Float::class.javaPrimitiveType
            }
            if (m2 != null) {
                m2.invoke(viewState, alpha, "ColorOSNative")
                return
            }
            val m1 = viewState.javaClass.methods.firstOrNull {
                it.name == "setAlpha" && it.parameterCount == 1 && it.parameterTypes[0] == Float::class.javaPrimitiveType
            }
            if (m1 != null) {
                m1.invoke(viewState, alpha)
                return
            }
            findFieldInHierarchy(viewState.javaClass, "mAlpha")?.setFloat(viewState, alpha)
        }
    }

    /**
     * Suppresses ColorOS's non-AOSP `FlashlightNotification` & Fluid Cloud `FlashlightSeedlingChecker`
     * ("On / Torch" giant dark-teal banner card on Lockscreen/Shade) when AOSP Notification Cards are
     * active, matching stock Android 17 (`marble`) where Torch is controlled strictly via QS tile / lockscreen shortcut.
     */
    private fun installFlashlightNotificationSuppression(loader: ClassLoader) {
        runCatching {
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.flashlight.FlashlightNotification",
                loader
            )?.let { flashNotifClass ->
                val cancelMethod = flashNotifClass.declaredMethods.firstOrNull {
                    it.name.startsWith("cancelNotification") && it.parameterCount == 0
                }?.apply { isAccessible = true }

                flashNotifClass.declaredMethods.filter {
                    it.name == "onFlashlightChanged" || it.name.startsWith("sendNotification")
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-suppress-torch-notif:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        runCatching {
                            chain.thisObject?.let { cancelMethod?.invoke(it) }
                        }
                        null
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.flashlight.FlashlightSeedlingChecker",
                loader
            )?.declaredMethods?.filter {
                it.name == "triggerFlashlightSeedling"
            }?.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-suppress-torch-seedling:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) false else chain.proceed()
                })
            }
            HookLog.i(TAG, "Installed ColorOS FlashlightNotification / Torch Fluid Cloud card suppression")
        }.onFailure {
            HookLog.w(TAG, "FlashlightNotification suppression hook skipped", it)
        }
    }

    /**
     * 1. Styles `NotificationShelf` (`mBackgroundNormal`) with Android 17 M3 surface tint.
     * 2. Stops ColorOS ROM from hiding Lockscreen notifications after unlock/re-lock
     *    (`OplusNotificationDebug.getSkipCheckPostedBeforeLock -> true`) and respects AOSP
     *    `lock_screen_show_silent_notifications` (`OplusKeyguardNotificationVisibilityProviderExImpl`).
     */
    private fun installLockscreenVisibilityAndShelfFix(loader: ClassLoader) {
        runCatching {
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.NotificationShelf",
                loader
            )?.let { shelfClass ->
                val customBgField = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.row.NotificationBackgroundView",
                    loader
                )?.let { bgCls ->
                    runCatching { bgCls.getDeclaredField("mBackground").apply { isAccessible = true } }.getOrNull()
                }

                fun styleShelfSurface(shelf: View) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    val bgNormal = getObjectFieldInHierarchy(shelf, "mBackgroundNormal") as? View ?: return
                    AospPanelsBridge.syncShelfSurface(shelf, bgNormal, customBgField)
                }

                shelfClass.declaredMethods.filter {
                    it.name == "updateAppearance" || it.name == "onFinishInflate"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-shelf-style:${method.name}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let { styleShelfSurface(it) }
                        res
                    })
                }
            }

            // 2. Prevent ColorOS from hiding Lockscreen notifications posted before unlock/re-lock
            listOf(
                "com.oplus.systemui.statusbar.notification.OplusNotificationDebug",
                "com.oplus.systemui.statusbar.notification.OplusNotificationDebug\$Companion",
                "com.oplusos.systemui.notification.util.OplusNotificationDebug",
                "com.oplusos.systemui.notification.util.OplusNotificationDebug\$Companion",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.declaredMethods?.filter {
                    it.name == "getSkipCheckPostedBeforeLock" &&
                        it.parameterCount == 0 &&
                        it.returnType == Boolean::class.javaPrimitiveType
                }?.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-ls-keep-before-lock:${method.declaringClass.simpleName}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) true else chain.proceed()
                    })
                }
            }

            listOf(
                "com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper",
                "com.oplusos.systemui.notification.helper.NotificationKeyguardHelper",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.declaredMethods?.filter {
                    it.name.contains("Keyguard", ignoreCase = true) ||
                        it.name.contains("Lock", ignoreCase = true) ||
                        it.name.contains("Show", ignoreCase = true)
                }?.forEach { deoptimizeSafe(it) }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.interruption.OplusKeyguardNotificationVisibilityProviderExImpl",
                loader
            )?.let { visExClass ->
                val ctxField = runCatching {
                    visExClass.getDeclaredField("context").apply { isAccessible = true }
                }.getOrNull()

                visExClass.declaredMethods.filter {
                    it.name == "shouldHideNotification" || it.name == "shouldForceHideNotification"
                }.forEach { deoptimizeSafe(it) }

                visExClass.declaredMethods.firstOrNull {
                    it.name == "shouldShowSilentNotification" && it.parameterCount == 0
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-ls-show-silent", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled()) true else chain.proceed()
                    })
                }

                visExClass.declaredMethods.firstOrNull {
                    it.name == "shouldHideSilentNotification" && it.parameterCount == 1
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-ls-hide-silent-setting", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val ctx = (chain.thisObject?.let { runCatching { ctxField?.get(it) as? Context }.getOrNull() })
                            ?: AospPanelsBridge.hostApplicationContext()
                            ?: return@Hooker false
                        val showSilent = runCatching {
                            Settings.Secure.getInt(ctx.contentResolver, "lock_screen_show_silent_notifications", 1)
                        }.getOrDefault(1)
                        showSilent == 0
                    })
                }
            }
            HookLog.i(TAG, "Installed AOSP NotificationShelf restore + Lockscreen notification persistence hooks")
        }.onFailure {
            HookLog.w(TAG, "Lockscreen visibility / NotificationShelf hook skipped", it)
        }
    }

    /**
     * Strips ColorOS `ViewBlurProxy` / `AutoBlurDrawable` local frosted white glass blur across ALL
     * notification surfaces (HUN, Lockscreen, Shade group overlays) and renders native Android 17 M3
     * Heads-Up Notification cards (`28dp` corners, opaque M3 surface, no bottom `zoomDragView` bar,
     * M3 text/pill action buttons).
     */
    private fun installLocalBlurSuppressionAndHunFix(loader: ClassLoader) {
        runCatching {
            val rowClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            ) ?: return
            val bgViewClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.NotificationBackgroundView",
                loader
            )
            val blurProxyClass = Reflect.findClassIfExists(
                "com.oplusos.systemui.common.blurability.ViewBlurProxy",
                loader
            )
            val headsUpLayoutClass = Reflect.findClassIfExists(
                "com.oplus.systemui.notification.headsup.windowframe.HeadsUpLayout",
                loader
            )

            val isHeadsUpField = runCatching {
                rowClass.getDeclaredField("mIsHeadsUp").apply { isAccessible = true }
            }.getOrNull()
            val isPinnedField = runCatching {
                rowClass.getDeclaredField("mIsPinned").apply { isAccessible = true }
            }.getOrNull()
            val headsUpAnimAwayField = runCatching {
                rowClass.getDeclaredField("mHeadsUpAnimatingAway").apply { isAccessible = true }
            }.getOrNull()
            val isHeadsUpStateMethod = runCatching {
                rowClass.getMethod("isHeadsUpState").apply { isAccessible = true }
            }.getOrNull()
            val customBgField = runCatching {
                bgViewClass?.getDeclaredField("mBackground")?.apply { isAccessible = true }
            }.getOrNull()
            val tintColorField = runCatching {
                bgViewClass?.getDeclaredField("mTintColor")?.apply { isAccessible = true }
            }.getOrNull()

            fun findOwningRow(view: View?): View? {
                var cur: View? = view
                while (cur != null) {
                    if (rowClass.isInstance(cur)) return cur
                    surfaceOwners[cur]?.get()?.let { return it }
                    cur = cur.parent as? View
                }
                return null
            }

            fun isNotificationBlurTarget(view: View?): Boolean {
                if (view == null || !AospPanelsBridge.isNotificationCardsEnabled()) return false
                if (findOwningRow(view) != null) return true
                if (headsUpLayoutClass != null) {
                    var cur: View? = view
                    while (cur != null) {
                        if (headsUpLayoutClass.isInstance(cur)) return true
                        cur = cur.parent as? View
                    }
                }
                return view.javaClass.simpleName == "GroupOverlayContainer"
            }

            fun isHeadsUpRow(row: View): Boolean {
                if (runCatching { isHeadsUpStateMethod?.invoke(row) as? Boolean == true }.getOrDefault(false)) return true
                if (runCatching { isHeadsUpField?.getBoolean(row) == true }.getOrDefault(false)) return true
                if (runCatching { isPinnedField?.getBoolean(row) == true }.getOrDefault(false)) return true
                if (runCatching { headsUpAnimAwayField?.getBoolean(row) == true }.getOrDefault(false)) return true
                var p = row.parent
                while (p is View) {
                    if (headsUpLayoutClass?.isInstance(p) == true || p.javaClass.name.endsWith("HeadsUpLayout")) {
                        return true
                    }
                    p = p.parent
                }
                return false
            }

            fun extractDealiasedGradient(bgView: View): GradientDrawable? {
                val drawable = runCatching { customBgField?.get(bgView) as? Drawable }.getOrNull() ?: return null
                val fill = (if (drawable is LayerDrawable && drawable.numberOfLayers > 0) drawable.getDrawable(0) else drawable)
                    as? GradientDrawable ?: return null
                if (drawable is LayerDrawable && drawable.numberOfLayers > 1 && drawable.getDrawable(1) === fill) {
                    val feedback = (fill.constantState?.newDrawable(bgView.resources)?.mutate() as? GradientDrawable)
                        ?.takeUnless { it === fill } ?: GradientDrawable()
                    feedback.cornerRadii = fill.cornerRadii
                    if (fill.cornerRadii == null) feedback.cornerRadius = fill.cornerRadius
                    feedback.setColor(Color.TRANSPARENT)
                    drawable.setDrawable(1, feedback)
                    fill.callback = drawable
                }
                return fill
            }

            fun ensureFallbackRowSurfaceFill(row: View, bgView: View? = null) {
                if (!AospPanelsBridge.isNotificationCardsEnabled() || isHeadsUpRow(row)) return
                val surfaceColor = AospPanelsBridge.resolveCardColorForRow(row)
                val targets = if (bgView != null) {
                    listOf(bgView)
                } else {
                    listOfNotNull(
                        getObjectFieldInHierarchy(row, "mBackgroundNormal") as? View,
                        getObjectFieldInHierarchy(row, "mBackgroundDimmed") as? View,
                    )
                }
                for (t in targets) {
                    t.isForceDarkAllowed = false
                    val fill = extractDealiasedGradient(t)
                    if (fill != null) {
                        fill.clearColorFilter()
                        fill.setTintList(null)
                        if (fill.color?.defaultColor != surfaceColor) {
                            fill.setColor(surfaceColor)
                        }
                    }
                    runCatching { tintColorField?.setInt(t, surfaceColor) }
                }
            }

            fun styleHunRowAndBackground(row: View, bgView: View? = null): Boolean {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return false
                if (!isHeadsUpRow(row)) {
                    if (hunStyledRows.remove(row) == true) {
                        row.elevation = 0f
                        if (row.foreground is RippleDrawable) {
                            row.foreground = null
                        }
                    }
                    return false
                }
                val ctx = row.context
                val radiusPx = dp(row, 28f).toFloat()
                val surfaceColor = AospPanelsBridge.resolveOpaqueNotificationSurfaceColor(ctx)
                val targetBg = bgView ?: (getObjectFieldInHierarchy(row, "mBackgroundNormal") as? View)
                if (targetBg != null) {
                    targetBg.isForceDarkAllowed = false
                    val fill = extractDealiasedGradient(targetBg)
                    if (fill != null) {
                        fill.clearColorFilter()
                        fill.setTintList(null)
                        fill.cornerRadii = null
                        fill.cornerRadius = radiusPx
                        if (fill.color?.defaultColor != surfaceColor) {
                            fill.setColor(surfaceColor)
                        }
                    }
                    runCatching { tintColorField?.setInt(targetBg, surfaceColor) }
                }

                // Apply crisp 28dp outline clipping, subtle HUN elevation, and M3 touch ripple foreground
                val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                    Configuration.UI_MODE_NIGHT_YES
                if (hunStyledRows[row] != true || row.foreground !is RippleDrawable) {
                    row.outlineProvider = object : ViewOutlineProvider() {
                        override fun getOutline(view: View, outline: Outline) {
                            val bottom = (targetBg?.bottom?.takeIf { it > 0 } ?: view.height).coerceAtLeast(1)
                            outline.setRoundRect(0, 0, view.width.coerceAtLeast(1), bottom, radiusPx)
                        }
                    }
                    row.clipToOutline = true
                    row.elevation = dp(row, 6f).toFloat()
                    val mask = GradientDrawable().apply {
                        shape = GradientDrawable.RECTANGLE
                        cornerRadius = radiusPx
                        setColor(Color.WHITE)
                    }
                    val rippleColor = ColorStateList.valueOf(if (isDark) 0x33FFFFFF else 0x22000000)
                    row.foreground = RippleDrawable(rippleColor, null, mask)
                    hunStyledRows[row] = true
                }
                return true
            }

            // 1. Suppress ViewBlurProxy local white glass blur on ALL notification rows & overlays
            if (blurProxyClass != null) {
                val getViewMethod = runCatching {
                    blurProxyClass.getDeclaredMethod("getView").apply { isAccessible = true }
                }.getOrNull()
                val getBlurEnabledMethod = runCatching {
                    blurProxyClass.getDeclaredMethod("getBlurEnabled").apply { isAccessible = true }
                }.getOrNull()
                val setBlurEnabledMethod = runCatching {
                    blurProxyClass.getDeclaredMethod("setBlurEnabled", Boolean::class.javaPrimitiveType).apply { isAccessible = true }
                }.getOrNull()

                fun disableProxy(proxy: Any?) {
                    if (proxy == null || getBlurEnabledMethod == null || setBlurEnabledMethod == null) return
                    runCatching {
                        if (getBlurEnabledMethod.invoke(proxy) == true) {
                            setBlurEnabledMethod.invoke(proxy, false)
                        }
                    }
                }

                setBlurEnabledMethod?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-no-local-blur", method, XposedInterface.Hooker { chain ->
                        val view = runCatching { getViewMethod?.invoke(chain.thisObject) as? View }.getOrNull()
                        if (isNotificationBlurTarget(view)) {
                            chain.proceed(arrayOf<Any?>(false))
                        } else {
                            chain.proceed()
                        }
                    })
                }

                blurProxyClass.declaredMethods.firstOrNull {
                    it.name == "getBlurDrawable" && it.parameterCount == 1
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-no-blur-drawable", method, XposedInterface.Hooker { chain ->
                        val proxy = chain.thisObject
                        val view = runCatching { getViewMethod?.invoke(proxy) as? View }.getOrNull()
                        if (!isNotificationBlurTarget(view)) return@Hooker chain.proceed()
                        disableProxy(proxy)
                        val fallback = chain.args.getOrNull(0) as? Drawable
                        val owner = findOwningRow(view)
                        if (owner != null) {
                            val color = if (isHeadsUpRow(owner)) {
                                AospPanelsBridge.resolveOpaqueNotificationSurfaceColor(owner.context)
                            } else {
                                AospPanelsBridge.resolveCardColorForRow(owner)
                            }
                            val grad = when (fallback) {
                                is GradientDrawable -> fallback
                                is LayerDrawable -> if (fallback.numberOfLayers > 0) fallback.getDrawable(0) as? GradientDrawable else null
                                else -> null
                            }
                            if (grad != null) {
                                grad.setTintList(null)
                                grad.clearColorFilter()
                                grad.setColor(color)
                            }
                            if (view != null && bgViewClass?.isInstance(view) == true) {
                                if (!styleHunRowAndBackground(owner, view)) {
                                    ensureFallbackRowSurfaceFill(owner, view)
                                }
                            }
                        }
                        fallback
                    })
                }

                Reflect.findClassIfExists(
                    "com.oplus.systemui.notification.blur.ViewBlurManager",
                    loader
                )?.let { mgrClass ->
                    mgrClass.declaredMethods.filter {
                        it.name == "getBlurProxyForView" || it.name == "requireBlurProxyForView"
                    }.forEach { method ->
                        deoptimizeSafe(method)
                        ModuleRuntime.hookFast("panels:cos17-blur-mgr:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                            val proxy = chain.proceed()
                            val view = chain.args.getOrNull(0) as? View
                            if (proxy != null && isNotificationBlurTarget(view)) {
                                disableProxy(proxy)
                            }
                            proxy
                        })
                    }
                    mgrClass.declaredMethods.filter {
                        it.name == "refreshCardBlurType" || it.name == "updateRowsBlur" || it.name == "blurForHeadsUp"
                    }.forEach { deoptimizeSafe(it) }
                }
            }

            // 2. Suppress HeadsUpLayout.setHeadsUpBlur directly
            headsUpLayoutClass?.declaredMethods?.filter {
                it.name == "setHeadsUpBlur"
            }?.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-hun-no-blur:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                    val args = chain.args.toTypedArray()
                    if (args.size >= 2 && args[1] is Boolean) {
                        args[1] = false
                    }
                    val res = chain.proceed(args)
                    (args.getOrNull(0) as? View)?.let { styleHunRowAndBackground(it) }
                    res
                })
            }

            // 3. Suppress group transition RenderEffect / blur radio & spotlight
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "setupBlurRadio" && it.parameterCount == 2
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-group-no-blur-radio", method, XposedInterface.Hooker { chain ->
                    val view = chain.args.getOrNull(1) as? View
                    if (isNotificationBlurTarget(view)) {
                        chain.proceed(arrayOf(0f, view))
                    } else {
                        chain.proceed()
                    }
                })
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.oplusgroup.OplusNotificationGroupExtImpl",
                loader
            )?.let { grpClass ->
                val headerField = runCatching { grpClass.getDeclaredField("oplusExpandHeader").apply { isAccessible = true } }.getOrNull()
                grpClass.declaredMethods.firstOrNull {
                    it.name == "updateSummaryHeaderBlurRadius" && it.parameterCount == 1
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-group-hdr-no-rendereffect", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            runCatching { (headerField?.get(chain.thisObject) as? View)?.setRenderEffect(null) }
                        }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl",
                loader
            )?.let { overlayClass ->
                val autoBlurClass = Reflect.findClassIfExists(
                    "com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable",
                    loader
                )
                val getDefaultDrawable = runCatching { autoBlurClass?.getMethod("getDefaultDrawable") }.getOrNull()
                overlayClass.declaredMethods.firstOrNull {
                    it.name == "flushBackground" && it.parameterCount == 3
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-group-overlay-flush", method, XposedInterface.Hooker { chain ->
                        val view = chain.args.getOrNull(0) as? View
                        val owner = chain.args.getOrNull(1) as? View
                        if (view != null && owner != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            surfaceOwners[view] = WeakReference(owner)
                            val res = chain.proceed()
                            val bg = view.background
                            val unwrapped = if (autoBlurClass?.isInstance(bg) == true) {
                                runCatching { getDefaultDrawable?.invoke(bg) as? Drawable }.getOrNull()
                            } else bg
                            if (unwrapped is GradientDrawable) {
                                unwrapped.setTintList(null)
                                unwrapped.clearColorFilter()
                                unwrapped.setColor(AospPanelsBridge.resolveOpaqueNotificationSurfaceColor(owner.context))
                                if (view.background !== unwrapped) {
                                    view.background = unwrapped
                                }
                            }
                            res
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.material.NotificationSpotLightDelegate\$Companion",
                loader
            )?.declaredMethods?.filter { it.name == "draw" }?.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-no-spotlight:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val view = chain.args.getOrNull(0) as? View
                    if (isNotificationBlurTarget(view)) null else chain.proceed()
                })
            }

            // 4. Hide ColorOS HUN bottom gray drag bar (zoomDragView) completely
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl",
                loader
            )?.let { rowExClass ->
                val zoomDragField = runCatching {
                    rowExClass.getDeclaredField("zoomDragView").apply { isAccessible = true }
                }.getOrNull()
                rowExClass.declaredMethods.filter {
                    it.name == "onFinishInflate" ||
                        it.name == "reInflateViews" ||
                        it.name == "updateDragViewState" ||
                        it.name == "updateZoomViewVisible"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-hide-hun-drag:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            runCatching {
                                val drag = zoomDragField?.get(chain.thisObject) as? View ?: return@runCatching
                                drag.alpha = 0f
                                drag.visibility = View.GONE
                            }
                        }
                        res
                    })
                }
            }

            // 5. Paint opaque M3 HUN card surface on NotificationBackgroundView & suppress Oplus material overwrite
            if (bgViewClass != null) {
                bgViewClass.declaredMethods.firstOrNull {
                    it.name == "onDraw" && it.parameterCount == 1 && it.parameterTypes[0] == Canvas::class.java
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-hun-bg-draw", method, XposedInterface.Hooker { chain ->
                        val bgView = chain.thisObject as? View ?: return@Hooker chain.proceed()
                        val owner = findOwningRow(bgView)
                        val isHun = owner != null && styleHunRowAndBackground(owner, bgView)
                        if (!isHun && owner != null) {
                            ensureFallbackRowSurfaceFill(owner, bgView)
                        }
                        val prev = drawingHunBg.get()
                        drawingHunBg.set(isHun || (owner != null && AospPanelsBridge.isNotificationCardsEnabled()))
                        try {
                            chain.proceed()
                        } finally {
                            if (prev == null) drawingHunBg.remove() else drawingHunBg.set(prev)
                        }
                    })
                }

                bgViewClass.declaredMethods.filter {
                    it.name == "setCustomBackground" || it.name == "setTint"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-hun-bg-${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val bgView = chain.thisObject as? View
                        val owner = findOwningRow(bgView)
                        if (method.name == "setTint" && owner != null && bgView != null && AospPanelsBridge.isNotificationCardsEnabled() && isHeadsUpRow(owner)) {
                            val color = AospPanelsBridge.resolveOpaqueNotificationSurfaceColor(owner.context)
                            val res = chain.proceed(arrayOf<Any?>(color))
                            styleHunRowAndBackground(owner, bgView)
                            return@Hooker res
                        }
                        val res = chain.proceed()
                        if (owner != null && bgView != null) {
                            if (!styleHunRowAndBackground(owner, bgView)) {
                                ensureFallbackRowSurfaceFill(owner, bgView)
                            }
                        }
                        res
                    })
                }

                Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp",
                    loader
                )?.declaredMethods?.firstOrNull {
                    it.name == "setDrawableMaterialColor" && it.parameterCount == 0
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-hun-no-oplus-matcolor", method, XposedInterface.Hooker { chain ->
                        if (drawingHunBg.get() == true) null else chain.proceed()
                    })
                }
            }

            rowClass.declaredMethods.filter {
                it.name == "setHeadsUp" || it.name == "setPinned" || it.name == "onFinishInflate"
            }.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-hun-state:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    (chain.thisObject as? View)?.let {
                        if (!styleHunRowAndBackground(it)) {
                            ensureFallbackRowSurfaceFill(it)
                        }
                    }
                    res
                })
            }

            // 6. Style notification action buttons (strip ColorOS frosted gray box -> M3 transparent pill ripple + Monet accent text)
            fun styleActionButton(btn: TextView) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                if (btn.text.isNullOrBlank()) return
                val ctx = btn.context
                val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                    Configuration.UI_MODE_NIGHT_YES
                val accent = resolvePrimaryAccentColor(ctx)
                btn.isForceDarkAllowed = false
                btn.setTextColor(accent)
                btn.setShadowLayer(0f, 0f, 0f, Color.TRANSPARENT)
                btn.backgroundTintList = null
                if (styledActionButtons[btn] != accent || btn.background !is RippleDrawable) {
                    val content = PillGradientDrawable().apply {
                        setColor(Color.TRANSPARENT)
                    }
                    val mask = PillGradientDrawable().apply {
                        setColor(Color.WHITE)
                    }
                    val rippleTint = ColorStateList.valueOf(
                        Color.argb(if (isDark) 42 else 30, Color.red(accent), Color.green(accent), Color.blue(accent))
                    )
                    btn.background = RippleDrawable(rippleTint, content, mask)
                    val padH = dp(btn, 12f)
                    if (btn.paddingStart < padH || btn.paddingEnd < padH) {
                        btn.setPaddingRelative(padH, btn.paddingTop, padH, btn.paddingBottom)
                    }
                    styledActionButtons[btn] = accent
                }
            }

            fun styleActionsInTree(root: View?) {
                if (root == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
                val res = root.resources
                for (idName in arrayOf("action0", "action1", "action2", "action3", "action4")) {
                    val id = res.getIdentifier(idName, "id", "android")
                    if (id != 0) {
                        (root.findViewById<View>(id) as? TextView)?.let { styleActionButton(it) }
                    }
                }
                val actionsId = res.getIdentifier("actions", "id", "android")
                val actionsGroup = (if (actionsId != 0) root.findViewById<View>(actionsId) else null) as? ViewGroup
                if (actionsGroup != null) {
                    for (i in 0 until actionsGroup.childCount) {
                        (actionsGroup.getChildAt(i) as? Button)?.let { styleActionButton(it) }
                    }
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.row.material.wrapper.ButtonMaterialWrapper",
                loader
            )?.let { wrapperClass ->
                wrapperClass.methods.filter {
                    (it.name == "applyMaterial" || it.name == "applyNormal") && it.parameterCount >= 2
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-btn-wrapper:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.args.getOrNull(1) as? TextView)?.let { styleActionButton(it) }
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.NotificationContentView",
                loader
            )?.let { contentViewClass ->
                contentViewClass.declaredMethods.filter {
                    (it.name == "setContractedChild" || it.name == "setExpandedChild" || it.name == "setHeadsUpChild") &&
                        it.parameterCount == 1
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-content-actions:${method.name}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        styleActionsInTree(chain.args.getOrNull(0) as? View)
                        (chain.thisObject as? View)?.let { cv ->
                            findOwningRow(cv)?.let { styleHunRowAndBackground(it) }
                        }
                        res
                    })
                }
            }

            HookLog.i(TAG, "Installed ColorOS 17 local blur suppression + Android 17 M3 Heads-Up Banner hooks")
        }.onFailure {
            HookLog.w(TAG, "Local blur suppression / HUN hook skipped", it)
        }
    }

    /**
     * Enforces `marble` Android 17 M3 notification spacing:
     * - `2.0dp` between adjacent notification cards (`mPaddingBetweenElements = 2dp`)
     * - `16.0dp` between Alerting and Silent sections (`mGapHeight = 16dp`)
     * - `2.0dp` between expanded group children (`mChildPadding = 2dp`, `mDividerHeight = 2dp`)
     */
    private fun installNotificationSpacingFix(loader: ClassLoader) {
        runCatching {
            fun applyAlgorithmDimens(algo: Any, density: Float) {
                val cardGap = (2f * density).roundToInt()
                val sectionGap = (16f * density).roundToInt()
                val lsSectionGap = (12f * density).roundToInt()
                setNumericFieldInHierarchy(algo, "mPaddingBetweenElements", cardGap)
                setNumericFieldInHierarchy(algo, "mGapHeight", sectionGap)
                setNumericFieldInHierarchy(algo, "mGapHeightOnLockscreen", lsSectionGap)
                setNumericFieldInHierarchy(algo, "mBundleGapHeight", cardGap)
                setNumericFieldInHierarchy(algo, "mBundleExpandedGapHeight", cardGap)
                setNumericFieldInHierarchy(algo, "mGroupingDisabledSectionGapHeight", sectionGap)
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout",
                loader
            )?.let { nsslClass ->
                fun applyStackSpacing(nssl: View) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    val density = nssl.resources.displayMetrics.density
                    val cardGap = (2f * density).roundToInt()
                    val sectionGap = (16f * density).roundToInt()
                    setNumericFieldInHierarchy(nssl, "mPaddingBetweenElements", cardGap)
                    setNumericFieldInHierarchy(nssl, "mGapHeight", sectionGap)
                    getObjectFieldInHierarchy(nssl, "mStackScrollAlgorithm")?.let { algo ->
                        applyAlgorithmDimens(algo, density)
                    }
                }

                nsslClass.declaredMethods.filter {
                    it.name == "initView" || it.name == "onConfigurationChanged" || it.name == "onMeasure"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    val isMeasure = method.name == "onMeasure"
                    ModuleRuntime.hookFast("panels:cos17-stack-spacing:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (isMeasure) {
                            (chain.thisObject as? View)?.let { applyStackSpacing(it) }
                            chain.proceed()
                        } else {
                            val res = chain.proceed()
                            (chain.thisObject as? View)?.let {
                                applyStackSpacing(it)
                                it.requestLayout()
                            }
                            res
                        }
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm",
                loader
            )?.let { algoClass ->
                algoClass.declaredMethods.filter {
                    it.name == "updatePositionsForState" || it.name == "resetViewStates"
                }.forEach { deoptimizeSafe(it) }

                algoClass.declaredMethods.filter {
                    it.name == "initView" && it.parameterCount >= 1 && Context::class.java.isAssignableFrom(it.parameterTypes[0])
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-algo-init:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            val ctx = chain.args.getOrNull(0) as? Context
                            val self = chain.thisObject
                            if (ctx != null && self != null) {
                                applyAlgorithmDimens(self, ctx.resources.displayMetrics.density)
                            }
                        }
                        res
                    })
                }

                algoClass.declaredMethods.firstOrNull {
                    it.name == "getGapHeightForChild" && it.parameterCount == 6
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-algo-section-gap", method, XposedInterface.Hooker { chain ->
                        val rawGap = (chain.proceed() as? Number)?.toFloat() ?: 0f
                        if (!AospPanelsBridge.isNotificationCardsEnabled() || rawGap > 0.5f) {
                            return@Hooker rawGap
                        }
                        val sectionProvider = chain.args.getOrNull(0) ?: return@Hooker rawGap
                        val visibleIdx = (chain.args.getOrNull(1) as? Number)?.toInt() ?: 0
                        val curr = chain.args.getOrNull(2) as? View ?: return@Hooker rawGap
                        val prev = chain.args.getOrNull(3) as? View ?: return@Hooker rawGap
                        if (visibleIdx <= 0) return@Hooker rawGap
                        val prevName = prev.javaClass.simpleName
                        val currName = curr.javaClass.simpleName
                        if (prevName.contains("SectionHeader") || currName.contains("FooterView")) {
                            return@Hooker rawGap
                        }
                        if (currName.contains("SectionHeader")) {
                            val density = curr.resources.displayMetrics.density
                            val fractionToShade = ((chain.args.getOrNull(4) as? Number)?.toFloat() ?: 0f).coerceIn(0f, 1f)
                            val onKeyguard = (chain.args.getOrNull(5) as? Boolean) ?: false
                            // On Lockscreen (fractionToShade == 0), 0f extra gap ensures KeyguardNotificationStackedRuler
                            // shifts Silent cards to exact 2.0dp below Alerting cards (unified marble M3 card stack!)
                            return@Hooker if (onKeyguard) (16f * density * fractionToShade) else (16f * density)
                        }
                        val begins = runCatching {
                            sectionProvider.javaClass.methods.firstOrNull {
                                it.name == "beginsSection" && it.parameterCount == 2
                            }?.invoke(sectionProvider, curr, prev) as? Boolean
                        }.getOrDefault(false) ?: false
                        if (!begins) return@Hooker rawGap
                        val fractionToShade = ((chain.args.getOrNull(4) as? Number)?.toFloat() ?: 0f).coerceIn(0f, 1f)
                        val onKeyguard = (chain.args.getOrNull(5) as? Boolean) ?: false
                        val density = curr.resources.displayMetrics.density
                        val shadeGap = 16f * density
                        if (onKeyguard) shadeGap * fractionToShade else shadeGap
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer",
                loader
            )?.let { childrenClass ->
                fun applyGroupSpacing(container: View) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    val gap = dp(container, 2f)
                    setNumericFieldInHierarchy(container, "mChildPadding", gap)
                    setNumericFieldInHierarchy(container, "mDividerHeight", gap)
                }

                childrenClass.declaredMethods.filter {
                    it.name.startsWith("initDimens") || it.name == "onConfigurationChanged"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-group-spacing:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let {
                            applyGroupSpacing(it)
                            it.requestLayout()
                        }
                        res
                    })
                }
            }
            HookLog.i(TAG, "Installed Android 17 2dp card / 16dp section notification spacing hooks")
        }.onFailure {
            HookLog.w(TAG, "Notification spacing hook skipped", it)
        }
    }

    /**
     * Suppresses ColorOS's notification card touch shrink/rebound bounce (`scale_for_touch` +
     * `COUISpringAnimation` + `setClickEffectAlpha`) and bridges touch coordinates & press state
     * into `AospPanelsBridge` so every card tap emits a crisp Android 17 M3 `RippleDrawable` wave.
     */
    private fun installPressBounceSuppressionAndRippleBridge(loader: ClassLoader) {
        runCatching {
            val rowClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            ) ?: return

            // 1. Block RowAnimationStateExImpl.requestRowScale("scale_for_touch", ...) -> ScaleState(1f, 1f)
            val scaleStateClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.animation.ScaleState",
                loader
            )
            val identityScaleState = runCatching {
                scaleStateClass?.getConstructor(Float::class.javaPrimitiveType, Float::class.javaPrimitiveType)
                    ?.newInstance(1.0f, 1.0f)
            }.getOrNull()

            if (identityScaleState != null) {
                Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.notification.animation.RowAnimationStateExImpl",
                    loader
                )?.declaredMethods?.filter {
                    it.name == "requestRowScale" && it.parameterCount >= 2
                }?.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-no-row-touch-scale:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (AospPanelsBridge.isNotificationCardsEnabled() && chain.args.getOrNull(0) == "scale_for_touch") {
                            val args = chain.args.toTypedArray()
                            args[1] = identityScaleState
                            chain.proceed(args)
                        } else {
                            chain.proceed()
                        }
                    })
                }
            }

            // 2. Clamp OplusExpandableViewExImpl.getTouchScaleAnimator -> COUISpringAnimation.animateToFinalPosition(1f)
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.row.OplusExpandableViewExImpl",
                loader
            )?.declaredMethods?.filter {
                it.name == "getTouchScaleAnimator"
            }?.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-track-touch-spring:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val anim = chain.proceed()
                    if (anim != null) {
                        touchScaleAnimators[anim] = true
                    }
                    anim
                })
            }

            Reflect.findClassIfExists(
                "com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation",
                loader
            )?.declaredMethods?.firstOrNull {
                it.name == "animateToFinalPosition" && it.parameterCount == 1
            }?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-clamp-touch-spring", method, XposedInterface.Hooker { chain ->
                    val self = chain.thisObject
                    val target = (chain.args.getOrNull(0) as? Number)?.toFloat()
                    if (self != null &&
                        target != null &&
                        target < 1.0f &&
                        AospPanelsBridge.isNotificationCardsEnabled() &&
                        touchScaleAnimators.containsKey(self)
                    ) {
                        chain.proceed(arrayOf<Any?>(1.0f))
                    } else {
                        chain.proceed()
                    }
                })
            }

            // 3. Suppress ColorOS flat gray click alpha overlay
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp",
                loader
            )?.declaredMethods?.filter {
                it.name == "setClickEffectAlpha" && it.parameterCount == 1
            }?.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-no-click-alpha", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        chain.proceed(arrayOf<Any?>(0))
                    } else {
                        chain.proceed()
                    }
                })
            }

            // 4. Touch hotspot & ripple state bridge on ExpandableNotificationRow
            fun hitsInteractiveChildControl(parent: View, x: Float, y: Float): Boolean {
                if (parent !is ViewGroup) return false
                for (i in parent.childCount - 1 downTo 0) {
                    val child = parent.getChildAt(i) ?: continue
                    if (child.visibility != View.VISIBLE || child.alpha <= 0.01f) continue
                    val cx = x + parent.scrollX - child.left - child.translationX
                    val cy = y + parent.scrollY - child.top - child.translationY
                    if (cx < 0f || cy < 0f || cx >= child.width || cy >= child.height) continue
                    val clsName = child.javaClass.name
                    if (child is Button ||
                        clsName.endsWith("NotificationExpandButton") ||
                        clsName.contains("ExpandGroupHeader", ignoreCase = true) ||
                        (child.isClickable && (child is ImageView || (child is TextView && child !is ViewGroup)))
                    ) {
                        return true
                    }
                    if (hitsInteractiveChildControl(child, cx, cy)) return true
                }
                return false
            }

            val dispatchTouch: Method? = generateSequence<Class<*>>(rowClass) { it.superclass }
                .mapNotNull { c ->
                    runCatching { c.getDeclaredMethod("dispatchTouchEvent", MotionEvent::class.java) }.getOrNull()
                }.firstOrNull()

            dispatchTouch?.let { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-row-ripple-touch", method, XposedInterface.Hooker { chain ->
                    val view = chain.thisObject as? View
                    val ev = chain.args.getOrNull(0) as? MotionEvent
                    if (view != null && ev != null && rowClass.isInstance(view) && AospPanelsBridge.isNotificationCardsEnabled()) {
                        val hitControl = if (ev.actionMasked == MotionEvent.ACTION_DOWN) {
                            hitsInteractiveChildControl(view, ev.x, ev.y)
                        } else {
                            false
                        }
                        AospPanelsBridge.onCardTouchEvent(view, ev, hitControl)
                    }
                    chain.proceed()
                })
            }

            generateSequence<Class<*>>(rowClass) { it.superclass }
                .mapNotNull { c -> runCatching { c.getDeclaredMethod("onDetachedFromWindow") }.getOrNull() }
                .firstOrNull()?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-row-ripple-detach", method, XposedInterface.Hooker { chain ->
                        (chain.thisObject as? View)?.let {
                            if (rowClass.isInstance(it)) AospPanelsBridge.clearCardTouchState(it)
                        }
                        chain.proceed()
                    })
                }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.clickeffect.NotificationClickEffectControllerImpl",
                loader
            )?.declaredMethods?.filter {
                it.name == "startClickAnimation" && it.parameterCount >= 2
            }?.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-click-ripple-bridge:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        val target = chain.args.getOrNull(0) as? View
                        val reverse = chain.args.getOrNull(1) as? Boolean
                        if (target != null && reverse != null && rowClass.isInstance(target)) {
                            AospPanelsBridge.onSystemClickAnimation(target, reverse)
                        }
                    }
                    res
                })
            }

            HookLog.i(TAG, "Installed ColorOS 17 touch bounce suppression + M3 touch ripple bridge")
        }.onFailure {
            HookLog.w(TAG, "Press bounce suppression / ripple bridge skipped", it)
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

                val showingLayout = runCatching { getShowingLayoutMethod?.invoke(row) as? View }.getOrNull()
                val stack = findNotificationStack(row)
                val absTx = maxOf(abs(rawTx), abs(row.translationX))
                val swiping = absTx > 0.5f

                // Android 17 magnetic detach / re-attach horizontal swipe haptics
                val density = row.resources.displayMetrics.density
                val detachThresholdPx = if (row.width > 0) {
                    minOf(96f * density, row.width * 0.28f).coerceAtLeast(64f * density)
                } else {
                    84f * density
                }
                val reattachThresholdPx = detachThresholdPx * 0.70f
                val wasArmed = swipeThresholdArmed[row] == true
                if (!wasArmed && absTx >= detachThresholdPx) {
                    swipeThresholdArmed[row] = true
                    val ok = row.performHapticFeedback(
                        HapticFeedbackConstants.GESTURE_THRESHOLD_ACTIVATE,
                        HapticFeedbackConstants.FLAG_IGNORE_VIEW_SETTING,
                    )
                    if (!ok) {
                        row.performHapticFeedback(
                            HapticFeedbackConstants.CLOCK_TICK,
                            HapticFeedbackConstants.FLAG_IGNORE_VIEW_SETTING,
                        )
                    }
                } else if (wasArmed && absTx <= 2f * density) {
                    swipeThresholdArmed[row] = false
                } else if (wasArmed && absTx < reattachThresholdPx && row.isPressed) {
                    swipeThresholdArmed[row] = false
                    val ok = row.performHapticFeedback(
                        HapticFeedbackConstants.GESTURE_THRESHOLD_DEACTIVATE,
                        HapticFeedbackConstants.FLAG_IGNORE_VIEW_SETTING,
                    )
                    if (!ok) {
                        row.performHapticFeedback(
                            HapticFeedbackConstants.CLOCK_TICK,
                            HapticFeedbackConstants.FLAG_IGNORE_VIEW_SETTING,
                        )
                    }
                }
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

    private val RELATIVE_EN_REGEX = Regex(
        """^\s*(\d+)\s*(?:m|min|mins|minute|minutes|h|hr|hrs|hour|hours|d|day|days)(?:\.)?\s*ago\s*$""",
        RegexOption.IGNORE_CASE,
    )
    private val RELATIVE_EN_UNIT_REGEX = Regex(
        """^\s*(\d+)\s*([mhd])""",
        RegexOption.IGNORE_CASE,
    )
    private val RELATIVE_ZH_REGEX = Regex(
        """^\s*(\d+)\s*(分钟|小时|天)前\s*$"""
    )

    private fun formatCompactFromDiffMs(diffMs: Long, isZh: Boolean): String? {
        if (diffMs < -60_000L || diffMs >= 7L * 86_400_000L) return null
        return when {
            diffMs < 60_000L -> if (isZh) "刚刚" else "now"
            diffMs < 3_600_000L -> {
                val m = (diffMs / 60_000L).coerceAtLeast(1L)
                if (isZh) "${m}分钟" else "${m}m"
            }
            diffMs < 86_400_000L -> {
                val h = (diffMs / 3_600_000L).coerceAtLeast(1L)
                if (isZh) "${h}小时" else "${h}h"
            }
            else -> {
                val d = (diffMs / 86_400_000L).coerceAtLeast(1L)
                if (isZh) "${d}天" else "${d}d"
            }
        }
    }

    private fun formatCompactNotificationTime(timeTv: TextView): String? {
        val lang = timeTv.resources.configuration.locales.let {
            if (!it.isEmpty) it[0].language else "en"
        }
        val isZh = lang.startsWith("zh", ignoreCase = true)

        recordedDateTimeMillis[timeTv]?.takeIf { it > 0L }?.let { recordedMs ->
            formatCompactFromDiffMs(System.currentTimeMillis() - recordedMs, isZh)?.let { return it }
        }

        if (!dateTimeFieldResolved) {
            synchronized(this) {
                if (!dateTimeFieldResolved) {
                    dateTimeMillisField = runCatching {
                        Class.forName("android.widget.DateTimeView")
                            .getDeclaredField("mTimeMillis")
                            .apply { isAccessible = true }
                    }.getOrNull()
                    dateTimeFieldResolved = true
                }
            }
        }
        dateTimeMillisField?.let { field ->
            if (field.declaringClass.isInstance(timeTv)) {
                val timeMs = runCatching { field.getLong(timeTv) }.getOrDefault(0L)
                if (timeMs > 0L) {
                    formatCompactFromDiffMs(System.currentTimeMillis() - timeMs, isZh)?.let { return it }
                }
            }
        }

        // Fallback parser for pre-formatted strings ("Just now", "3 minutes ago", "42 mins ago", "3 分钟前")
        val raw = timeTv.text?.toString()?.trim().orEmpty()
        if (raw.isEmpty()) return null
        if (raw.equals("just now", ignoreCase = true) || raw.equals("now", ignoreCase = true)) {
            return if (isZh) "刚刚" else "now"
        }
        if (raw == "刚刚") return "刚刚"
        if (RELATIVE_EN_REGEX.matches(raw)) {
            val unitMatch = RELATIVE_EN_UNIT_REGEX.find(raw) ?: return null
            val num = unitMatch.groupValues[1]
            val unit = unitMatch.groupValues[2].lowercase()
            return "$num$unit"
        }
        RELATIVE_ZH_REGEX.matchEntire(raw)?.let { m ->
            return "${m.groupValues[1]}${m.groupValues[2]}"
        }
        return null
    }

    private fun applyCompactTimeIfPossible(timeTv: TextView) {
        if (updatingCompactTime.get() == true) return
        val compact = formatCompactNotificationTime(timeTv) ?: return
        if (timeTv.text?.toString() != compact) {
            updatingCompactTime.set(true)
            try {
                timeTv.text = compact
            } finally {
                updatingCompactTime.remove()
            }
        }
    }

    private fun installExpandPillAndSectionHeaderFix(loader: ClassLoader) {
        runCatching {
            val mediumTf = Typeface.create("sans-serif-medium", Typeface.NORMAL)

            // 1. Android 17 M3 SectionHeaderView ("Silent" / "Alerting") aligned to 32dp card icon column
            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.notification.stack.SectionHeaderViewExImpl",
                loader
            )?.let { headerExClass ->
                val labelField = runCatching { headerExClass.getDeclaredField("labelView").apply { isAccessible = true } }.getOrNull()
                val clearBtnField = runCatching { headerExClass.getDeclaredField("clearButton").apply { isAccessible = true } }.getOrNull()
                val ctxField = runCatching { headerExClass.getDeclaredField("context").apply { isAccessible = true } }.getOrNull()

                fun applySectionHeaderStyle(self: Any?) {
                    if (self == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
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
                        label.typeface = mediumTf
                        label.setShadowLayer(0f, 0f, 0f, 0)
                        label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)

                        val contents = label.parent as? ViewGroup
                        if (contents != null) {
                            val existingMarginStart = (contents.layoutParams as? ViewGroup.MarginLayoutParams)?.marginStart ?: 0
                            val targetStart = (dp(label, 24f) - existingMarginStart).coerceAtLeast(dp(label, 12f))
                            val targetEnd = (dp(label, 20f) - existingMarginStart).coerceAtLeast(dp(label, 10f))
                            val padTop = dp(label, 6f)
                            val padBottom = dp(label, 6f)
                            if (contents.paddingStart != targetStart || contents.paddingEnd != targetEnd ||
                                contents.paddingTop != padTop || contents.paddingBottom != padBottom
                            ) {
                                contents.setPaddingRelative(targetStart, padTop, targetEnd, padBottom)
                            }
                            label.setPaddingRelative(0, 0, 0, 0)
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

            // Hide SectionHeaderView ("Silent" + "X") completely on Lockscreen & block invisible touch hits
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.stack.SectionHeaderView",
                loader
            )?.let { sectionHeaderClass ->
                val contentsField = runCatching {
                    sectionHeaderClass.getDeclaredField("mContents").apply { isAccessible = true }
                }.getOrNull()

                fun isHiddenOnKeyguard(hdr: View): Boolean =
                    AospPanelsBridge.isNotificationCardsEnabled() &&
                        (keyguardHiddenHeaders[hdr] == true || (AospPanelsBridge.isRowOnKeyguard(hdr) && hdr.alpha < 0.1f))

                sectionHeaderClass.declaredMethods.firstOrNull {
                    it.name == "setAlpha" && it.parameterCount == 1 && it.parameterTypes[0] == Float::class.javaPrimitiveType
                }?.let { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-section-hdr-alpha", method, XposedInterface.Hooker { chain ->
                        val hdr = chain.thisObject as? View ?: return@Hooker chain.proceed()
                        val reqAlpha = (chain.args.getOrNull(0) as? Number)?.toFloat() ?: 1f
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val onKg = AospPanelsBridge.isRowOnKeyguard(hdr)
                        if (!onKg && keyguardHiddenHeaders[hdr] == true) {
                            keyguardHiddenHeaders[hdr] = false
                        }
                        val hide = onKg && (keyguardHiddenHeaders[hdr] == true || reqAlpha <= 0.05f)
                        val contents = runCatching { contentsField?.get(hdr) as? View }.getOrNull()
                        if (hide) {
                            contents?.visibility = View.INVISIBLE
                            contents?.alpha = 0f
                            return@Hooker chain.proceed(arrayOf<Any?>(0f))
                        } else {
                            if (contents?.visibility == View.INVISIBLE) {
                                contents.visibility = View.VISIBLE
                            }
                            contents?.alpha = 1f
                        }
                        chain.proceed()
                    })
                }

                generateSequence<Class<*>>(sectionHeaderClass) { it.superclass }
                    .mapNotNull { c -> runCatching { c.getDeclaredMethod("dispatchTouchEvent", MotionEvent::class.java) }.getOrNull() }
                    .firstOrNull()?.let { method ->
                        ModuleRuntime.hookFast("panels:cos17-section-hdr-touch-guard", method, XposedInterface.Hooker { chain ->
                            val hdr = chain.thisObject as? View
                            if (hdr != null && sectionHeaderClass.isInstance(hdr) && isHiddenOnKeyguard(hdr)) {
                                return@Hooker false
                            }
                            chain.proceed()
                        })
                    }
            }

            // Compact Android 17 relative timestamps (`now`, `1m`, `13m`, `3h`, `2d`) on DateTimeView
            Reflect.findClassIfExists(
                "android.widget.DateTimeView",
                loader
            )?.let { dtClass ->
                val timeResId = Resources.getSystem().getIdentifier("time", "id", "android")

                dtClass.declaredMethods.firstOrNull {
                    it.name == "setTime" && it.parameterCount == 1 && it.parameterTypes[0] == Long::class.javaPrimitiveType
                }?.let { setTimeMethod ->
                    ModuleRuntime.hookFast("panels:cos17-datetime-record", setTimeMethod, XposedInterface.Hooker { chain ->
                        val tv = chain.thisObject as? TextView
                        val ms = (chain.args.getOrNull(0) as? Number)?.toLong() ?: 0L
                        if (tv != null && ms > 0L) {
                            recordedDateTimeMillis[tv] = ms
                        }
                        val res = chain.proceed()
                        if (tv != null && (timeResId == 0 || tv.id == timeResId) && AospPanelsBridge.isNotificationCardsEnabled()) {
                            applyCompactTimeIfPossible(tv)
                        }
                        res
                    })
                }

                dtClass.declaredMethods.firstOrNull {
                    it.name == "update" && it.parameterCount == 0
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-compact-datetime", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val tv = chain.thisObject as? TextView
                        if (tv != null && (timeResId == 0 || tv.id == timeResId) && AospPanelsBridge.isNotificationCardsEnabled()) {
                            applyCompactTimeIfPossible(tv)
                        }
                        res
                    })
                }
            }

            // 2. Android 17 M3 inline timestamp (`Title • 4m`) across BOTH NotificationTopLineView AND ConversationLayout/NotificationHeaderView
            fun bindDividerStyleAndWatcher(dividerTv: TextView, timeTv: TextView, hostGroup: ViewGroup) {
                if (dividerTv.text?.toString() != "•") {
                    dividerTv.text = "•"
                }
                val pad4 = dp(hostGroup, 4f)
                (dividerTv.layoutParams as? ViewGroup.MarginLayoutParams)?.let { dlp ->
                    if (dlp.leftMargin != pad4 || dlp.rightMargin != pad4) {
                        dlp.leftMargin = pad4
                        dlp.rightMargin = pad4
                        dlp.marginStart = pad4
                        dlp.marginEnd = pad4
                        dividerTv.layoutParams = dlp
                    }
                }
                dividerTv.setPaddingRelative(0, 0, 0, 0)
                dividerTv.setTextColor(timeTv.currentTextColor)
                dividerTv.setTextSize(TypedValue.COMPLEX_UNIT_PX, timeTv.textSize)
                dividerTv.typeface = timeTv.typeface
                applyCompactTimeIfPossible(timeTv)
                val shouldShow = timeTv.visibility == View.VISIBLE && !timeTv.text.isNullOrBlank()
                val targetVis = if (shouldShow) View.VISIBLE else View.GONE
                if (dividerTv.visibility != targetVis) {
                    dividerTv.visibility = targetVis
                }
                if (watchedTimeViews[timeTv] != true) {
                    watchedTimeViews[timeTv] = true
                    timeTv.addTextChangedListener(object : TextWatcher {
                        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                        override fun afterTextChanged(s: Editable?) {
                            applyCompactTimeIfPossible(timeTv)
                            val vis = if (timeTv.visibility == View.VISIBLE && !timeTv.text.isNullOrBlank()) View.VISIBLE else View.GONE
                            if (dividerTv.visibility != vis) dividerTv.visibility = vis
                        }
                    })
                }
            }

            fun syncInlineTimestampInContainer(anchorView: View) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                runCatching {
                    val res = anchorView.resources
                    val topLineId = res.getIdentifier("notification_top_line", "id", "android")
                    val timeId = res.getIdentifier("time", "id", "android")
                    val dividerId = res.getIdentifier("time_divider", "id", "android")
                    val headerDividerId = res.getIdentifier("header_text_divider", "id", "android")
                    if (timeId == 0) return@runCatching

                    var topLineHost: ViewGroup? = null
                    var fallbackRoot: ViewGroup? = null
                    var cur: Any? = anchorView
                    var steps = 0
                    while (cur is View && steps < 7) {
                        if (cur is ViewGroup && cur.findViewById<View>(timeId) != null) {
                            if (fallbackRoot == null) fallbackRoot = cur
                            if (topLineId != 0 && cur.findViewById<View>(topLineId) != null) {
                                topLineHost = cur
                                break
                            }
                        }
                        val sName = cur.javaClass.simpleName
                        if (sName.endsWith("ExpandableNotificationRow") || sName.endsWith("NotificationContentView")) break
                        cur = cur.parent
                        steps++
                    }

                    val host = topLineHost
                    if (host != null && topLineId != 0) {
                        val topLine = host.findViewById<View>(topLineId) as? ViewGroup ?: return@runCatching
                        val timeTv = host.findViewById<View>(timeId) as? TextView ?: return@runCatching

                        val headerlessRowId = res.getIdentifier("notification_headerless_view_row", "id", "android")
                        if (headerlessRowId != 0 && (host.id == headerlessRowId || host.findViewById<View>(headerlessRowId) != null)) {
                            (topLine.layoutParams as? ViewGroup.MarginLayoutParams)?.let { tlp ->
                                val minEnd = dp(topLine, 44f)
                                if (tlp.marginEnd < minEnd) {
                                    tlp.marginEnd = minEnd
                                    topLine.layoutParams = tlp
                                }
                            }
                        }

                        var dividerTv = topLine.findViewWithTag<View>("cosnative_time_divider") as? TextView
                            ?: (if (dividerId != 0) topLine.findViewById<View>(dividerId) as? TextView else null)

                        if (timeTv.parent !== topLine) {
                            (timeTv.parent as? ViewGroup)?.removeView(timeTv)
                            if (dividerTv == null) {
                                dividerTv = TextView(topLine.context).apply {
                                    tag = "cosnative_time_divider"
                                    text = "•"
                                    isSingleLine = true
                                    includeFontPadding = false
                                }
                            } else {
                                dividerTv.tag = "cosnative_time_divider"
                                (dividerTv.parent as? ViewGroup)?.removeView(dividerTv)
                            }
                            val pad4 = dp(topLine, 4f)
                            val divLp = ViewGroup.MarginLayoutParams(
                                ViewGroup.LayoutParams.WRAP_CONTENT,
                                ViewGroup.LayoutParams.WRAP_CONTENT,
                            ).apply {
                                leftMargin = pad4
                                rightMargin = pad4
                                marginStart = pad4
                                marginEnd = pad4
                            }
                            topLine.addView(dividerTv, divLp)
                            timeTv.setPaddingRelative(0, 0, 0, 0)
                            timeTv.isSingleLine = true
                            val timeLp = ViewGroup.MarginLayoutParams(
                                ViewGroup.LayoutParams.WRAP_CONTENT,
                                ViewGroup.LayoutParams.WRAP_CONTENT,
                            )
                            topLine.addView(timeTv, timeLp)
                        }

                        dividerTv?.let { bindDividerStyleAndWatcher(it, timeTv, topLine) }
                        return@runCatching
                    }

                    // ConversationLayout / MessagingLayout / NotificationHeaderView branch (e.g. Gemini, Gmail, Messages)
                    val convRoot = fallbackRoot ?: return@runCatching
                    val timeTv = convRoot.findViewById<View>(timeId) as? TextView ?: return@runCatching
                    applyCompactTimeIfPossible(timeTv)
                    val timeParent = timeTv.parent as? ViewGroup ?: return@runCatching
                    var dividerTv = timeParent.findViewWithTag<View>("cosnative_time_divider") as? TextView
                        ?: (if (dividerId != 0) timeParent.findViewById<View>(dividerId) as? TextView else null)

                    if (dividerTv == null) {
                        val timeIdx = timeParent.indexOfChild(timeTv)
                        val prevChild = if (timeIdx > 0) timeParent.getChildAt(timeIdx - 1) as? TextView else null
                        if (prevChild != null && (prevChild.id == headerDividerId || prevChild.text?.toString()?.trim() == "•")) {
                            dividerTv = prevChild.also { it.tag = "cosnative_time_divider" }
                        } else if (timeIdx > 0 && (timeParent is LinearLayout || timeParent.javaClass.name.endsWith("NotificationHeaderView"))) {
                            val pad4 = dp(timeParent, 4f)
                            val created = TextView(timeParent.context).apply {
                                tag = "cosnative_time_divider"
                                text = "•"
                                isSingleLine = true
                                includeFontPadding = false
                            }
                            val lp = if (timeParent is LinearLayout) {
                                LinearLayout.LayoutParams(
                                    ViewGroup.LayoutParams.WRAP_CONTENT,
                                    ViewGroup.LayoutParams.WRAP_CONTENT,
                                ).apply {
                                    gravity = Gravity.CENTER_VERTICAL
                                    leftMargin = pad4
                                    rightMargin = pad4
                                    marginStart = pad4
                                    marginEnd = pad4
                                }
                            } else {
                                ViewGroup.MarginLayoutParams(
                                    ViewGroup.LayoutParams.WRAP_CONTENT,
                                    ViewGroup.LayoutParams.WRAP_CONTENT,
                                ).apply {
                                    leftMargin = pad4
                                    rightMargin = pad4
                                    marginStart = pad4
                                    marginEnd = pad4
                                }
                            }
                            timeTv.setPaddingRelative(0, 0, 0, 0)
                            timeParent.addView(created, timeIdx, lp)
                            dividerTv = created
                        }
                    }
                    dividerTv?.let { bindDividerStyleAndWatcher(it, timeTv, timeParent) }
                }
            }

            fun styleExpandButtonTarget(rootOrButton: View) {
                if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                syncInlineTimestampInContainer(rootOrButton)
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
                    val accentTone = ctx.getColor(
                        if (isDark) android.R.color.system_accent2_100 else android.R.color.system_accent2_800
                    )
                    val pillColor = Color.argb(
                        if (isDark) 44 else 30,
                        Color.red(accentTone),
                        Color.green(accentTone),
                        Color.blue(accentTone),
                    )
                    val fgColor = ctx.getColor(
                        if (isDark) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_800
                    )

                    val numId = res.getIdentifier("expand_button_number", "id", "android")
                    val numTv = if (numId != 0) (rootOrButton.findViewById<TextView>(numId) ?: pillView.findViewById(numId)) else null
                    val hasNumberBadge = numTv != null && numTv.visibility == View.VISIBLE && !numTv.text.isNullOrBlank()

                    val minWPx = dp(pillView, 26f)
                    val hPx = dp(pillView, 18f)
                    val padX = if (hasNumberBadge) dp(pillView, 5f) else 0
                    if (pillView is LinearLayout && pillView.gravity != Gravity.CENTER) {
                        pillView.gravity = Gravity.CENTER
                    }
                    if (pillView.minimumWidth != minWPx) pillView.minimumWidth = minWPx
                    if (pillView.minimumHeight != hPx) pillView.minimumHeight = hPx
                    if (pillView.paddingStart != padX || pillView.paddingTop != 0 || pillView.paddingEnd != padX || pillView.paddingBottom != 0) {
                        pillView.setPaddingRelative(padX, 0, padX, 0)
                    }
                    (pillView.layoutParams as? ViewGroup.MarginLayoutParams)?.let { lp ->
                        val targetW = if (hasNumberBadge) ViewGroup.LayoutParams.WRAP_CONTENT else minWPx
                        val marginStart = dp(pillView, 2f)
                        if (lp.width != targetW || lp.height != hPx || lp.marginStart != marginStart) {
                            lp.width = targetW
                            lp.height = hPx
                            lp.marginStart = marginStart
                            pillView.layoutParams = lp
                        }
                    }

                    if (styledExpandPills[pillView] != pillColor || pillView.background !is RippleDrawable) {
                        val bg = PillGradientDrawable().apply {
                            setColor(pillColor)
                        }
                        val mask = PillGradientDrawable().apply {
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
                        val iconSize = dp(iconIv, 15f)
                        val iconPad = dp(iconIv, 1.5f)
                        (iconIv.layoutParams as? LinearLayout.LayoutParams)?.let { ilp ->
                            if (ilp.width != iconSize || ilp.height != iconSize || ilp.gravity != Gravity.CENTER) {
                                ilp.width = iconSize
                                ilp.height = iconSize
                                ilp.gravity = Gravity.CENTER
                                iconIv.layoutParams = ilp
                            }
                        } ?: iconIv.layoutParams?.let { lp ->
                            if (lp.width != iconSize || lp.height != iconSize) {
                                lp.width = iconSize
                                lp.height = iconSize
                                iconIv.layoutParams = lp
                            }
                        }
                        iconIv.scaleType = ImageView.ScaleType.FIT_CENTER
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
                        it.name == "setExpanded" ||
                        it.name == "updateColors" ||
                        it.name == "setHighlighted" ||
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
                "android.view.NotificationTopLineView",
                loader
            )?.let { topLineClass ->
                topLineClass.declaredMethods.firstOrNull {
                    it.name == "onMeasure" && it.parameterCount == 2
                }?.let { method ->
                    ModuleRuntime.hookFast("panels:cos17-topline-measure", method, XposedInterface.Hooker { chain ->
                        val topLine = chain.thisObject as? ViewGroup
                        if (topLine != null && AospPanelsBridge.isNotificationCardsEnabled()) {
                            syncInlineTimestampInContainer(topLine)
                            val timeId = topLine.resources.getIdentifier("time", "id", "android")
                            val timeTv = if (timeId != 0) topLine.findViewById<View>(timeId) as? TextView else null
                            val div = topLine.findViewWithTag<View>("cosnative_time_divider") as? TextView
                            if (div != null && timeTv != null) {
                                val vis = if (timeTv.visibility == View.VISIBLE && !timeTv.text.isNullOrBlank()) View.VISIBLE else View.GONE
                                if (div.visibility != vis) div.visibility = vis
                            }
                        }
                        chain.proceed()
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

            listOf(
                "com.android.internal.widget.ConversationLayout",
                "com.android.internal.widget.MessagingLayout",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.let { convClass ->
                    convClass.declaredMethods.filter {
                        it.name == "onFinishInflate" || it.name == "onLayout"
                    }.forEach { method ->
                        ModuleRuntime.hookFast("panels:cos17-conv-header:${convClass.simpleName}:${method.name}", method, XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            (chain.thisObject as? View)?.let { styleExpandButtonTarget(it) }
                            res
                        })
                    }
                }
            }
        }.onFailure {
            HookLog.w(TAG, "ColorOS 17 expand pill / section header hook skipped", it)
        }
    }

    /**
     * Un-hides native AOSP `FooterView` (`History` + `Settings` + `Clear all` pills at the bottom of
     * the notification list, matching `marble`) while hiding ColorOS's floating bottom-center round `×`
     * button (`ClearAllController` / `OplusCloseAllController`).
     */
    private fun installNativeFooterAndHideOplusClearAll(loader: ClassLoader) {
        runCatching {
            // 1. Short-circuit OplusNotificationFooterViewExImpl.hideFooterView -> return false
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.container.OplusNotificationFooterViewExImpl",
                loader
            )?.declaredMethods?.filter {
                it.name == "hideFooterView"
            }?.forEach { method ->
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("panels:cos17-unhide-aosp-footer:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    if (AospPanelsBridge.isNotificationCardsEnabled()) {
                        false
                    } else {
                        chain.proceed()
                    }
                })
            }

            // Deoptimize FooterViewBinder callers so hideFooterView is never AOT-inlined
            listOf(
                "com.android.systemui.statusbar.notification.footer.ui.viewbinder.FooterViewBinder",
                "com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.let { cls ->
                    cls.declaredMethods.forEach { deoptimizeSafe(it) }
                    cls.declaredClasses.forEach { inner ->
                        inner.declaredMethods.filter { it.name == "invokeSuspend" || it.name == "emit" }
                            .forEach { deoptimizeSafe(it) }
                    }
                }
            }

            // Style AOSP FooterView pills cleanly for Android 17 M3 contrast
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.footer.ui.view.FooterView",
                loader
            )?.let { footerClass ->
                fun styleFooterButtons(footer: View) {
                    if (!AospPanelsBridge.isNotificationCardsEnabled()) return
                    val ctx = footer.context
                    val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
                        Configuration.UI_MODE_NIGHT_YES
                    val pillBg = AospPanelsBridge.resolveOpaqueNotificationSurfaceColor(ctx, 0)
                    val fgColor = ctx.getColor(
                        if (isDark) android.R.color.system_neutral1_100 else android.R.color.system_neutral1_900
                    )
                    val res = footer.resources
                    for (btnName in arrayOf("manage_text", "history_button", "settings_button", "dismiss_text")) {
                        val id = res.getIdentifier(btnName, "id", "com.android.systemui")
                        val btn = (if (id != 0) footer.findViewById<View>(id) else null) ?: continue
                        val fill = PillGradientDrawable().apply { setColor(pillBg) }
                        val mask = PillGradientDrawable().apply { setColor(Color.WHITE) }
                        val ripple = ColorStateList.valueOf(if (isDark) 0x33FFFFFF else 0x22000000)
                        btn.background = RippleDrawable(ripple, fill, mask)
                        if (btn is TextView) {
                            btn.setTextColor(fgColor)
                        }
                    }
                }

                footerClass.declaredMethods.filter {
                    it.name == "onFinishInflate" || it.name == "updateColors"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-footer-style:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        (chain.thisObject as? View)?.let { styleFooterButtons(it) }
                        res
                    })
                }
            }

            // 2. Hide ColorOS floating bottom-center round `x` button (ClearAllController & OplusCloseAllController)
            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.clearall.ClearAllController",
                loader
            )?.let { clearClass ->
                val clearAllField = runCatching {
                    clearClass.getDeclaredField("clearAll").apply { isAccessible = true }
                }.getOrNull()

                fun hideOplusClearAll(ctrl: Any?) {
                    if (ctrl == null || !AospPanelsBridge.isNotificationCardsEnabled()) return
                    runCatching {
                        val btn = clearAllField?.get(ctrl) as? View ?: return@runCatching
                        btn.alpha = 0f
                        btn.visibility = View.GONE
                        btn.isClickable = false
                    }
                }

                clearClass.declaredMethods.filter {
                    it.name == "bindViews" ||
                        it.name == "onHeightUpdated" ||
                        it.name == "updatePlatformBlurDrawable" ||
                        it.name == "updatePlatformBlurDrawable\$default" ||
                        it.name == "updateClearAllBackgroundTint"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-hide-clearall:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val ctrl = chain.thisObject ?: chain.args.firstOrNull()
                        hideOplusClearAll(ctrl)
                        res
                    })
                }

                clearClass.declaredMethods.filter {
                    it.name == "setShowDismiss" || it.name == "setVisible"
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-block-clearall:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        if (!AospPanelsBridge.isNotificationCardsEnabled()) return@Hooker chain.proceed()
                        val args = chain.args.toTypedArray()
                        if (args.isNotEmpty() && args[0] is Boolean) {
                            args[0] = false
                        }
                        val res = chain.proceed(args)
                        hideOplusClearAll(chain.thisObject)
                        res
                    })
                }
            }

            Reflect.findClassIfExists(
                "com.oplus.systemui.notification.closeall.OplusCloseAllController",
                loader
            )?.let { closeClass ->
                val btnFields = closeClass.declaredFields.filter { View::class.java.isAssignableFrom(it.type) }
                    .onEach { it.isAccessible = true }
                closeClass.declaredMethods.filter {
                    it.name.contains("Visible", ignoreCase = true) ||
                        it.name.contains("bind", ignoreCase = true) ||
                        it.name.contains("update", ignoreCase = true)
                }.forEach { method ->
                    deoptimizeSafe(method)
                    ModuleRuntime.hookFast("panels:cos17-hide-closeall:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (AospPanelsBridge.isNotificationCardsEnabled()) {
                            val self = chain.thisObject ?: return@Hooker res
                            btnFields.forEach { f ->
                                runCatching {
                                    (f.get(self) as? View)?.apply {
                                        alpha = 0f
                                        visibility = View.GONE
                                        isClickable = false
                                    }
                                }
                            }
                        }
                        res
                    })
                }
            }

            HookLog.i(TAG, "Installed native AOSP FooterView restore + ColorOS ClearAll round X button suppression")
        }.onFailure {
            HookLog.w(TAG, "Native FooterView / ClearAll suppression hook skipped", it)
        }
    }
}
