package dev.nonlog.colorosnative.nativeui

import android.app.Application
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.ViewGroup
import dalvik.system.InMemoryDexClassLoader
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModule
import java.io.File
import java.lang.ref.WeakReference
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.nio.ByteBuffer
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.ZipFile

/**
 * Bridge and crash-hardening layer for the integrated AOSP Panels engine (`aosp-panels.dex`):
 * - AOSP Quick Settings (`QSFragmentCompose` + combined header, brightness, media, footer & detail sheets)
 * - AOSP Notification Cards (dynamic grouped outer/inner corner radii, Monet tint & Oplus group overlay clip)
 * - AOSP Status Bar Battery (`HomeBatteryHook` + `HomeStatusBattery`)
 * - AOSP Notification Channels long-press sheet
 */
object AospPanelsBridge {
    private const val TAG = "ColorOSNative-Panels"
    private val loggedWarnings = ConcurrentHashMap.newKeySet<String>()

    @Volatile private var cardsRef: WeakReference<Any>? = null
    @Volatile private var cardsSetEnabled: Method? = null
    @Volatile private var cardsUpdate: Method? = null
    @Volatile private var cardsClear: Method? = null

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
    fun isPanelFeatureEnabled(feature: String?): Boolean {
        return when (feature) {
            "notification_cards" -> isNotificationCardsEnabled()
            "channels" -> ModuleRuntime.getBool(PrefKeys.AOSP_NOTIFICATION_CHANNELS, false)
            "internet", "bluetooth", "media", "modes", "flashlight", "privacy", "users" ->
                isCombinedQsEnabled() && ModuleRuntime.getBool(PrefKeys.AOSP_QS_DETAIL_PANELS, true)
            else -> false
        }
    }

    @JvmStatic
    fun onPanelWarning(feature: String?, error: Throwable?) {
        val key = "${feature ?: "panel"}:${error?.javaClass?.name}:${error?.message}"
        if (loggedWarnings.add(key)) {
            HookLog.w(TAG, "AOSP panel fallback [$feature]", error)
        }
    }

    /**
     * Prevents `CombinedStatusIcons` from destroying `TintedIconManager` synchronously during
     * `SplitShadeChrome.SharedHeader.place()` (`removeView` immediately followed by `addView`),
     * which previously triggered `IconManager.destroy` / `onSetIcon` NullPointerExceptions.
     */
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
        runCatching {
            var cur: Class<*>? = app.javaClass
            while (cur != null && cur != Application::class.java) {
                runCatching {
                    val f = cur.getDeclaredField("mSysUIComponent").apply { isAccessible = true }
                    f.get(app)?.let { return it }
                }
                cur = cur.superclass
            }
            val sysUiComp = Class.forName("com.android.systemui.dagger.SysUIComponent", false, loader)
            cur = app.javaClass
            while (cur != null && cur != Application::class.java) {
                for (f in cur.declaredFields) {
                    if (!Modifier.isStatic(f.modifiers) && sysUiComp.isAssignableFrom(f.type)) {
                        f.isAccessible = true
                        f.get(app)?.let { return it }
                    }
                }
                cur = cur.superclass
            }
        }.onFailure {
            HookLog.w(TAG, "Failed to resolve SysUIComponent graph", it)
        }
        return null
    }

    @JvmStatic
    fun onRuntimeAttached(runtime: Any, shadeLayout: Any, notificationCards: Any, app: Application) {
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

    internal fun driveStandaloneNotificationCards(shadeWindow: View) {
        if (isCombinedQsEnabled()) return // Driven directly by ShadeDecor when AOSP QS is active
        val cards = cardsRef?.get() ?: return
        val enabled = isNotificationCardsEnabled()
        runCatching {
            cardsSetEnabled?.invoke(cards, enabled)
            if (enabled) {
                cardsUpdate?.invoke(cards, shadeWindow)
            } else {
                cardsClear?.invoke(cards)
            }
        }
    }
}

internal object AospPanelsHooker {
    private const val TAG = "ColorOSNative-Panels"
    @Volatile private var donorLoader: ClassLoader? = null
    @Volatile private var entryInstance: Any? = null

    fun hook(loader: ClassLoader) {
        installIconManagerSafetyGuard(loader)
        installDonorPanels(loader)
        installStandaloneNotificationCardsDriver(loader)
    }

    /**
     * Fixes ColorOS 17 `IconManager.onSetIcon` / `onRemoveIcon` NullPointerException & ClassCastException
     * triggered when `OplusStatusBarSignalPolicy` or `CombinedStatusIcons` updates slots whose view index
     * is out of bounds, non-`StatusBarIconView`, or temporarily lacks `LayoutParams`.
     */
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
            val dexBytes = ZipFile(File(ModuleRuntime.moduleSourceDir())).use { zip ->
                val entry = requireNotNull(zip.getEntry("assets/aosp-panels.dex")) {
                    "assets/aosp-panels.dex missing from module APK"
                }
                zip.getInputStream(entry).use { it.readBytes() }
            }
            val directClasses: Map<String, Class<*>> = mapOf(
                "dev.nonlog.colorosnative.nativeui.AospPanelsBridge" to AospPanelsBridge::class.java,
                "io.github.libxposed.api.XposedModule" to XposedModule::class.java,
                "io.github.libxposed.api.XposedInterface" to XposedInterface::class.java,
                "io.github.libxposed.api.XposedInterface\$Chain" to XposedInterface.Chain::class.java,
                "io.github.libxposed.api.XposedInterface\$CtorInvoker" to XposedInterface.CtorInvoker::class.java,
                "io.github.libxposed.api.XposedInterface\$ExceptionMode" to XposedInterface.ExceptionMode::class.java,
                "io.github.libxposed.api.XposedInterface\$HookBuilder" to XposedInterface.HookBuilder::class.java,
                "io.github.libxposed.api.XposedInterface\$HookHandle" to XposedInterface.HookHandle::class.java,
                "io.github.libxposed.api.XposedInterface\$Hooker" to XposedInterface.Hooker::class.java,
                "io.github.libxposed.api.XposedInterface\$Invoker" to XposedInterface.Invoker::class.java,
                "io.github.libxposed.api.XposedInterface\$Invoker\$Type" to XposedInterface.Invoker.Type::class.java,
                "io.github.libxposed.api.XposedInterface\$Invoker\$Type\$Origin" to XposedInterface.Invoker.Type.Origin::class.java,
            )
            val modLoader = AospPanelsBridge::class.java.classLoader
            val bridgeParent = object : ClassLoader(getSystemClassLoader()) {
                override fun loadClass(name: String, resolve: Boolean): Class<*> {
                    directClasses[name]?.let { return it }
                    findLoadedClass(name)?.let { return it }
                    modLoader?.let {
                        try { return Class.forName(name, false, it) } catch (_: ClassNotFoundException) {}
                    }
                    try { return Class.forName(name, false, loader) } catch (_: ClassNotFoundException) {}
                    return super.loadClass(name, resolve)
                }
            }
            val donor = InMemoryDexClassLoader(
                ByteBuffer.wrap(dexBytes),
                bridgeParent
            )
            donorLoader = donor
            val entryClass = Class.forName("dev.oos.nativepanels.ModuleEntry", true, donor)
            val instance = entryClass
                .getConstructor(XposedModule::class.java)
                .newInstance(ModuleRuntime.requireModule())
            entryInstance = instance
            entryClass.getMethod("installSystemUi", ClassLoader::class.java).invoke(instance, loader)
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
                    if (view != null && !AospPanelsBridge.isCombinedQsEnabled()) {
                        AospPanelsBridge.driveStandaloneNotificationCards(view)
                    }
                    chain.proceed()
                })
            }
        }.onFailure {
            HookLog.w(TAG, "Standalone notification cards driver skipped", it)
        }
    }
}
