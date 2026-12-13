package dev.nonlog.colorosnative.nativeui

import android.app.Application
import android.content.Context
import android.content.res.Configuration
import android.graphics.Color
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModule
import java.lang.ref.WeakReference
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.abs

/**
 * Bridge, Android 17 M3 Expressive visual policy, and crash-hardening layer for the integrated
 * AOSP Panels engine (`dev.oos.nativepanels.*`):
 * - AOSP Quick Settings (`QSFragmentCompose` + combined header, brightness, media, footer & detail sheets)
 * - AOSP Notification Cards (Shade + Lockscreen, horizontal swipe sync, frosted surface & Monet tint)
 * - AOSP Status Bar Battery (`HomeBatteryHook` + `HomeStatusBattery`)
 * - AOSP Notification Channels long-press sheet & Optional Host Hooks (Bluetooth details, Permissions)
 */
object AospPanelsBridge {
    private const val TAG = "ColorOSNative-Panels"
    private val loggedWarnings = ConcurrentHashMap.newKeySet<String>()

    @Volatile private var hostAppRef: WeakReference<Application>? = null
    @Volatile private var cardsRef: WeakReference<Any>? = null
    @Volatile private var cardsSetEnabled: Method? = null
    @Volatile private var cardsUpdate: Method? = null
    @Volatile private var cardsClear: Method? = null
    @Volatile private var lastWindowDriveUptimeMs: Long = 0L

    @Volatile private var rowClassCache: Class<*>? = null
    @Volatile private var getShowingLayoutMethod: Method? = null
    @Volatile private var getTranslationMethod: Method? = null
    @Volatile private var publicLayoutField: Field? = null
    @Volatile private var privateLayoutField: Field? = null
    @Volatile private var childrenContainerField: Field? = null
    @Volatile private var rowHandlesResolved = false

    @JvmStatic
    fun isCombinedQsEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.AOSP_QS_PANEL, false)

    @JvmStatic
    fun isStatusBarBatteryEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.AOSP_STATUS_BATTERY, false)

    @JvmStatic
    fun isNotificationCardsEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.AOSP_NOTIFICATION_CARDS, false)

    @JvmStatic
    fun isLockscreenNotificationCardsEnabled(): Boolean =
        isNotificationCardsEnabled() && ModuleRuntime.getBool(PrefKeys.AOSP_LOCKSCREEN_NOTIFICATION_CARDS, true)

    @JvmStatic
    fun isNotificationExpandPillEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.AOSP_NOTIFICATION_EXPAND_PILL, true)

    @JvmStatic
    fun isQsFullActiveTilesEnabled(): Boolean =
        isCombinedQsEnabled() && ModuleRuntime.getBool(PrefKeys.AOSP_QS_FULL_ACTIVE_TILES, false)

    @JvmStatic
    fun isQsHideBuildTextEnabled(): Boolean =
        isCombinedQsEnabled() && ModuleRuntime.getBool(PrefKeys.AOSP_QS_HIDE_BUILD_TEXT, true)

    @JvmStatic
    fun isRestrictedNotificationSurface(onKeyguard: Boolean, isHeadsUp: Boolean): Boolean {
        if (isHeadsUp) return true
        if (onKeyguard && !isLockscreenNotificationCardsEnabled()) return true
        return false
    }

    @JvmStatic
    fun shouldForceSwipedOuterCorners(row: View?): Boolean {
        if (row == null) return false
        val thresholdPx = 6f * row.resources.displayMetrics.density
        return abs(computeInnerContentSwipeTx(row)) > thresholdPx || abs(row.translationX) > thresholdPx
    }

    @JvmStatic
    fun isNativeSettingsThemeEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.NATIVE_SETTINGS_THEME, true)

    @JvmStatic
    fun isPanelFeatureEnabled(feature: String?): Boolean {
        return when (feature) {
            "notification_cards" -> isNotificationCardsEnabled()
            "channels" -> ModuleRuntime.getBool(PrefKeys.AOSP_NOTIFICATION_CHANNELS, false)
            "internet", "bluetooth", "media", "modes", "flashlight", "privacy", "users" ->
                isCombinedQsEnabled() && ModuleRuntime.getBool(PrefKeys.AOSP_QS_DETAIL_PANELS, true)
            else -> false
        }
    }

    internal fun hostApplicationContext(): Context? = hostAppRef?.get()?.applicationContext

    @JvmStatic
    fun onPanelWarning(feature: String?, error: Throwable?) {
        val key = "${feature ?: "panel"}:${error?.javaClass?.name}:${error?.message}"
        if (loggedWarnings.add(key)) {
            HookLog.w(TAG, "AOSP panel fallback [$feature]", error)
        }
    }

    /**
     * Unlocks `WindowRootViewBlurInteractor.isBlurredWallpaperOnShadeSupported` on ColorOS 17 so
     * `ShadeBackdrop` activates real Android 17 frosted wallpaper blur behind Quick Settings & Shade.
     */
    @JvmStatic
    fun ensureWindowBlurSupported(supportedField: Field?, interactor: Any?): Boolean {
        if (supportedField == null || interactor == null) return false
        return runCatching {
            supportedField.isAccessible = true
            if (!supportedField.getBoolean(interactor)) {
                supportedField.setBoolean(interactor, true)
            }
            true
        }.getOrDefault(true)
    }

    /**
     * Resolves `marble` Android 17 M3 Expressive neutral notification scrim color instead of
     * ColorOS 17's saturated accent-teal `ShadeColors.classicShadeNotificationScrimBg`.
     */
    @JvmStatic
    fun resolveNotificationScrimColor(context: Context): Int {
        val isDark = (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val tokenName = if (isDark) "system_surface_container_low_dark" else "system_surface_container_low_light"
        val resId = context.resources.getIdentifier(tokenName, "color", "android")
        val base = if (resId != 0) {
            context.getColor(resId)
        } else {
            context.getColor(if (isDark) android.R.color.system_neutral1_900 else android.R.color.system_neutral1_50)
        }
        return base or -0x1000000
    }

    /**
     * Resolves Android 17 M3 Expressive frosted translucent notification card surface color
     * (`alpha = 232` dark / `226` light when cross-window blur is enabled) for both Shade & Lockscreen.
     */
    @JvmStatic
    fun resolveNotificationCardColor(context: Context, colorResId: Int): Int {
        val isDark = (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val preferredName = if (isDark) "system_surface_container_high_dark" else "system_surface_container_light"
        val prefId = context.resources.getIdentifier(preferredName, "color", "android")
        val raw = when {
            prefId != 0 -> context.getColor(prefId)
            colorResId != 0 -> context.getColor(colorResId)
            else -> context.getColor(if (isDark) android.R.color.system_neutral1_800 else android.R.color.system_neutral1_50)
        }
        val blurEnabled = runCatching {
            context.getSystemService(WindowManager::class.java)?.isCrossWindowBlurEnabled == true
        }.getOrDefault(false)
        if (!blurEnabled) {
            return raw or -0x1000000
        }
        val targetAlpha = if (isDark) 232 else 226
        return Color.argb(targetAlpha, Color.red(raw), Color.green(raw), Color.blue(raw))
    }

    /**
     * Ensures redacted/public Lockscreen notifications (`mPublicLayout`) are recognized as visible
     * card content when `mPrivateLayout` and `mChildrenContainer` are hidden on Keyguard.
     */
    @JvmStatic
    fun resolveVisibleCardContentLayout(row: View?, candidate: View?): View? {
        if (candidate != null && candidate.isShown && candidate.alpha > 0f) {
            return candidate
        }
        if (row == null) return candidate
        ensureRowHandles(row)
        val showing = runCatching { getShowingLayoutMethod?.invoke(row) as? View }.getOrNull()
        if (showing != null && showing.isShown && showing.alpha > 0f) {
            return showing
        }
        val pub = runCatching { publicLayoutField?.get(row) as? View }.getOrNull()
        if (pub != null && pub.isShown && pub.alpha > 0f) {
            return pub
        }
        return candidate
    }

    /**
     * Computes the exact horizontal canvas X translation for `NotificationCards$Card.drawInRow` so
     * horizontal swipe moves the M3 Expressive card background & ripple in 1:1 lockstep with the
     * notification content (`mPrivateLayout` / `mPublicLayout` / `mChildrenContainer`) without
     * double-translating when `mBackgroundNormal.translationX` is also synced.
     */
    @JvmStatic
    fun resolveCardCanvasLeft(row: View?, bgOrContent: View): Float {
        val baseLeft = bgOrContent.left.toFloat()
        if (row == null) return baseLeft
        val contentTx = computeInnerContentSwipeTx(row)
        val deltaTx = contentTx - bgOrContent.translationX
        return if (abs(deltaTx) > 0.05f) baseLeft + deltaTx else baseLeft
    }

    internal fun computeInnerContentSwipeTx(row: View): Float {
        ensureRowHandles(row)
        // If ExpandableNotificationRow itself is already translated by row.translationX, inner views have tx == 0
        val rowTx = row.translationX
        val logical = runCatching { (getTranslationMethod?.invoke(row) as? Number)?.toFloat() }.getOrNull()
        if (logical != null && abs(logical) > 0.05f && abs(rowTx) < 0.05f) {
            return logical
        }
        val candidates = arrayOf(
            runCatching { getShowingLayoutMethod?.invoke(row) as? View }.getOrNull(),
            runCatching { privateLayoutField?.get(row) as? View }.getOrNull(),
            runCatching { publicLayoutField?.get(row) as? View }.getOrNull(),
            runCatching { childrenContainerField?.get(row) as? View }.getOrNull(),
        )
        for (v in candidates) {
            if (v != null && v.isShown && abs(v.translationX) > 0.05f) {
                return v.translationX
            }
        }
        return 0f
    }

    private fun ensureRowHandles(row: View) {
        if (rowHandlesResolved && rowClassCache?.isInstance(row) == true) return
        synchronized(this) {
            if (rowHandlesResolved && rowClassCache?.isInstance(row) == true) return
            val loader = row.javaClass.classLoader ?: return
            val rowCls = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            ) ?: row.javaClass
            rowClassCache = rowCls
            getShowingLayoutMethod = runCatching {
                rowCls.getMethod("getShowingLayout").apply { isAccessible = true }
            }.getOrNull()
            getTranslationMethod = runCatching {
                rowCls.getMethod("getTranslation").apply { isAccessible = true }
            }.getOrNull()
            privateLayoutField = runCatching {
                rowCls.getDeclaredField("mPrivateLayout").apply { isAccessible = true }
            }.getOrNull()
            publicLayoutField = runCatching {
                rowCls.getDeclaredField("mPublicLayout").apply { isAccessible = true }
            }.getOrNull()
            childrenContainerField = runCatching {
                rowCls.getDeclaredField("mChildrenContainer").apply { isAccessible = true }
            }.getOrNull()
            rowHandlesResolved = true
        }
    }

    @JvmStatic
    fun scheduleDeferredStatusIconsDetach(statusIcons: Any?, handler: Handler?, iconsView: View?) {
        if (statusIcons == null) return
        val targetHandler = handler ?: Handler(Looper.getMainLooper())
        targetHandler.post {
            runCatching {
                if (iconsView == null || !iconsView.isAttachedToWindow) {
                    val m = statusIcons.javaClass.getDeclaredMethod("completeDeferredDetach").apply {
                        isAccessible = true
                    }
                    m.invoke(statusIcons)
                }
            }.onFailure {
                onPanelWarning("status-icons-detach", it)
            }
        }
    }

    @JvmStatic
    fun resolveSysUiGraph(app: Application, loader: ClassLoader): Any? {
        return runCatching {
            val initializerHolder = runCatching {
                val sysUiAppClass = Class.forName("com.android.systemui.SystemUIApplication", false, loader)
                val field = sysUiAppClass.declaredFields.firstOrNull {
                    it.name == "mInitializer" || it.type.name.endsWith("SystemUIInitializer")
                }?.apply { isAccessible = true }
                field?.get(app)
            }.getOrNull()

            if (initializerHolder != null) {
                val getComp = initializerHolder.javaClass.methods.firstOrNull {
                    it.name == "getSysUIComponent" && it.parameterCount == 0
                }
                getComp?.invoke(initializerHolder)?.let { return it }
            }

            val factoryProvider = Class.forName("com.android.systemui.SystemUIAppComponentFactoryBase", false, loader)
            val compField = factoryProvider.declaredFields.firstOrNull {
                it.name == "systemUIInitializer" || it.type.name.endsWith("SystemUIInitializer")
            }?.apply { isAccessible = true }
            val staticInit = compField?.get(null)
            staticInit?.javaClass?.methods?.firstOrNull {
                it.name == "getSysUIComponent" && it.parameterCount == 0
            }?.invoke(staticInit)
        }.onFailure {
            onPanelWarning("sysui-graph", it)
        }.getOrNull()
    }

    @JvmStatic
    fun onRuntimeAttached(runtime: Any, combinedQs: Any, notificationCards: Any, app: Application) {
        hostAppRef = WeakReference(app)
        runCatching {
            val cardsClass = notificationCards.javaClass
            cardsSetEnabled = cardsClass.getDeclaredMethod("setEnabled", Boolean::class.javaPrimitiveType).apply {
                isAccessible = true
            }
            cardsUpdate = cardsClass.getDeclaredMethod("update", View::class.java).apply {
                isAccessible = true
            }
            cardsClear = cardsClass.getDeclaredMethod("clear").apply {
                isAccessible = true
            }
            cardsRef = WeakReference(notificationCards)
            HookLog.i(TAG, "AOSP Panels runtime attached to ${app.packageName}")
        }.onFailure {
            HookLog.w(TAG, "Failed to bind NotificationCards reflection handles", it)
        }
    }

    internal fun driveWindowNotificationCards(shadeWindow: View) {
        val combinedQs = isCombinedQsEnabled()
        if (combinedQs && !isLockscreenNotificationCardsEnabled()) return
        val cards = cardsRef?.get() ?: return
        val enabled = isNotificationCardsEnabled()
        if (combinedQs && enabled) {
            val now = SystemClock.uptimeMillis()
            if (now - lastWindowDriveUptimeMs < 8L) return
            lastWindowDriveUptimeMs = now
        }
        runCatching {
            cardsSetEnabled?.invoke(cards, enabled)
            if (enabled) {
                cardsUpdate?.invoke(cards, shadeWindow)
            } else if (!combinedQs) {
                cardsClear?.invoke(cards)
            }
        }
    }
}

internal object AospPanelsHooker {
    private const val TAG = "ColorOSNative-Panels"
    @Volatile private var entryInstance: Any? = null

    private fun ensureEntryInstance(): Any {
        entryInstance?.let { return it }
        synchronized(this) {
            entryInstance?.let { return it }
            val modLoader = requireNotNull(AospPanelsBridge::class.java.classLoader) {
                "Module ClassLoader unavailable"
            }
            val entryClass = Class.forName("dev.oos.nativepanels.ModuleEntry", true, modLoader)
            return entryClass
                .getConstructor(XposedModule::class.java)
                .newInstance(ModuleRuntime.requireModule())
                .also { entryInstance = it }
        }
    }

    fun hook(loader: ClassLoader) {
        installIconManagerSafetyGuard(loader)
        ColorOs17NotificationFixes.install(loader)
        ColorOs17QsFixes.install(loader)
        installDonorPanels(loader)
        installStandaloneNotificationCardsDriver(loader)
    }

    fun installOptionalHost(packageName: String, loader: ClassLoader) {
        if (!AospPanelsBridge.isNativeSettingsThemeEnabled()) return
        runCatching {
            val modLoader = requireNotNull(AospPanelsBridge::class.java.classLoader)
            val entry = ensureEntryInstance()
            val entryClass = Class.forName("dev.oos.nativepanels.ModuleEntry", true, modLoader)
            val optClass = Class.forName("dev.oos.nativepanels.OptionalHostHooks", true, modLoader)
            val installMethod = optClass.getDeclaredMethod(
                "install",
                entryClass,
                String::class.java,
                ClassLoader::class.java,
            ).apply { isAccessible = true }
            installMethod.invoke(null, entry, packageName, loader)
            HookLog.i(TAG, "Installed AOSP Panels optional host hooks for $packageName")
        }.onFailure {
            HookLog.w(TAG, "Optional host hooks skipped for $packageName", it)
        }
    }

    private fun installIconManagerSafetyGuard(loader: ClassLoader) {
        runCatching {
            val iconManagerClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.phone.ui.IconManager",
                loader
            ) ?: return
            val statusBarIconClass = Reflect.findClassIfExists(
                "com.android.internal.statusbar.StatusBarIcon",
                loader
            ) ?: return
            val statusBarIconViewClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.StatusBarIconView",
                loader
            ) ?: return
            val groupField: Field = iconManagerClass.getDeclaredField("mGroup").apply { isAccessible = true }
            val shapeField: Field? = runCatching {
                statusBarIconClass.getDeclaredField("shape").apply { isAccessible = true }
            }.getOrNull()
            val createLpMethod: Method? = shapeField?.let { sf ->
                runCatching {
                    iconManagerClass.getDeclaredMethod("onCreateLayoutParams", sf.type).apply { isAccessible = true }
                }.getOrNull()
            }

            iconManagerClass.declaredMethods.firstOrNull {
                it.name == "onSetIcon" && it.parameterCount == 2
            }?.let { method ->
                ModuleRuntime.hookFast("panels:icon-manager-set-safe", method, XposedInterface.Hooker { chain ->
                    val mgr = chain.thisObject ?: return@Hooker null
                    val index = (chain.args.getOrNull(0) as? Int) ?: return@Hooker null
                    val icon = chain.args.getOrNull(1) ?: return@Hooker null
                    val group = groupField.get(mgr) as? ViewGroup ?: return@Hooker null
                    if (index < 0 || index >= group.childCount) return@Hooker null
                    val child = group.getChildAt(index) ?: return@Hooker null
                    if (!statusBarIconViewClass.isInstance(child)) return@Hooker null
                    if (child.layoutParams == null && shapeField != null && createLpMethod != null) {
                        runCatching {
                            val lp = createLpMethod.invoke(mgr, shapeField.get(icon)) as? ViewGroup.LayoutParams
                            if (lp != null) child.layoutParams = lp
                        }
                    }
                    if (child.layoutParams == null) return@Hooker null
                    chain.proceed()
                })
            }

            iconManagerClass.declaredMethods.firstOrNull {
                it.name == "onRemoveIcon" && it.parameterCount == 1
            }?.let { method ->
                ModuleRuntime.hookFast("panels:icon-manager-remove-safe", method, XposedInterface.Hooker { chain ->
                    val mgr = chain.thisObject ?: return@Hooker null
                    val index = (chain.args.getOrNull(0) as? Int) ?: return@Hooker null
                    val group = groupField.get(mgr) as? ViewGroup ?: return@Hooker null
                    if (index < 0 || index >= group.childCount) return@Hooker null
                    if (group.getChildAt(index) == null) return@Hooker null
                    chain.proceed()
                })
            }
            HookLog.i(TAG, "Installed IconManager null/bounds crash guard")
        }.onFailure {
            HookLog.w(TAG, "IconManager safety guard skipped", it)
        }
    }

    private fun installDonorPanels(loader: ClassLoader) {
        runCatching {
            val entry = ensureEntryInstance()
            entry.javaClass.getMethod("installSystemUi", ClassLoader::class.java).invoke(entry, loader)
            HookLog.i(TAG, "Integrated AOSP Panels engine installed")
        }.onFailure {
            HookLog.e(TAG, "Failed to install integrated AOSP Panels engine", it)
        }
    }

    private fun installStandaloneNotificationCardsDriver(loader: ClassLoader) {
        runCatching {
            val shadeWindowClass = Reflect.findClassIfExists(
                "com.android.systemui.shade.NotificationShadeWindowView",
                loader
            ) ?: return
            shadeWindowClass.declaredMethods.firstOrNull {
                it.name == "dispatchDraw" && it.parameterCount == 1
            }?.let { method ->
                ModuleRuntime.hookFast("panels:standalone-notif-cards", method, XposedInterface.Hooker { chain ->
                    val view = chain.thisObject as? View
                    if (view != null && (!AospPanelsBridge.isCombinedQsEnabled() || AospPanelsBridge.isLockscreenNotificationCardsEnabled())) {
                        AospPanelsBridge.driveWindowNotificationCards(view)
                    }
                    chain.proceed()
                })
            }
        }.onFailure {
            HookLog.w(TAG, "Standalone notification cards driver skipped", it)
        }
    }
}
