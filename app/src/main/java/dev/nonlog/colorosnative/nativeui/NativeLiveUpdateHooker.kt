package dev.nonlog.colorosnative.nativeui

import android.app.Notification
import android.content.SharedPreferences
import android.graphics.Rect
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.service.notification.StatusBarNotification
import android.view.View
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.MethodHook
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import java.lang.ref.WeakReference
import java.util.WeakHashMap

internal object NativeLiveUpdateHooker {
    private const val TAG = "ColorOSNative-LiveUpdate"
    private const val BASE = "com.oplus.systemui.statusbar."

    fun hook(loader: ClassLoader) {
        runCatching { Session(loader).install() }
            .onFailure { HookLog.w(TAG, "Native Live Update routing unavailable; retaining stock", it) }
    }

    private class Session(private val loader: ClassLoader) {
        private val main = Handler(Looper.getMainLooper())
        private val repoType = Reflect.findClass(BASE + "notification.livealert.data.repository.OplusLiveAlertNotificationsRepository", loader)
        private val filtersType = Reflect.findClass(BASE + "notification.livealert.data.repository.OplusLiveAlertFilters", loader)
        private val controllerType = Reflect.findClass(BASE + "seeding.CapsulePluginContainerController", loader)
        private val capsuleType = Reflect.findClass(BASE + "seeding.CapsulePluginContainer", loader)
        private val entryType = Reflect.findClass("com.android.systemui.statusbar.notification.collection.NotificationEntry", loader)
        private val locationType = Reflect.findClass("com.android.systemui.statusbar.phone.StatusBarLocation", loader)
        private val visibilityType = Reflect.findClass("com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel", loader)
        private val binderType = Reflect.findClass("com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl", loader)
        private val boundsType = Reflect.findClass("com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarBoundsViewModel", loader)
        private val chipVm = "com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel"
        private val chipFilterType = Reflect.findClass("$chipVm\$special\$\$inlined\$filterNot\$1\$2", loader)
        private val stateFlowType = Reflect.findClass("kotlinx.coroutines.flow.MutableStateFlow", loader)
        private val hostUnit = Reflect.findClass("kotlin.Unit", loader).getField("INSTANCE").get(null)
        private val chipModelType = Reflect.findClass("com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel", loader)
        private val activeChipType = Reflect.findClass("com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel\$Active", loader)
        private val emptyChipBundle = Reflect.findClass("$chipVm\$ChipBundle", loader)
            .getDeclaredConstructor(chipModelType, chipModelType, chipModelType, List::class.java, Int::class.javaPrimitiveType)
            .newInstance(null, null, null, null, 31)
        private val chipRelay = NativeLiveUpdateChipRelay(
            empty = emptyChipBundle,
            hasActive = ::hasActiveNativeChip,
        ) { sink, value ->
            Reflect.callMethod(sink, "setValue", value)
        }
        private val viewBounds = Reflect.findClass("com.android.systemui.util.ConvenienceExtensionsKt", loader)
            .getDeclaredMethod("getBoundsOnScreen", View::class.java).apply { isAccessible = true }
        private val adjustVisibility = binderType.getDeclaredMethod("adjustVisibility", View::class.java, visibilityType)
            .apply { isAccessible = true }
        private val hidden = visibilityType.getConstructor(Int::class.javaPrimitiveType, Boolean::class.javaPrimitiveType)
            .newInstance(View.GONE, false)

        private var repository = WeakReference<Any>(null)
        private val controllers = WeakHashMap<Any, Bundle?>()
        private val views = WeakHashMap<View, Int>()
        @Volatile private var ready = false
        @Volatile private var nativeChipActive = false
        private var replayingIcons = false
        private var applyingViews = false
        private var modeApplied = false
        private var lastContainerSuppressed = false

        private val refresh = Runnable {
            runCatching { bootstrap(); reconcile() }.onFailure {
                ready = false
                nativeChipActive = false
                runCatching { reconcile(forceStock = true) }
                HookLog.w(TAG, "Live Update refresh failed; restored stock", it)
            }
        }
        private val syncOverlay = Runnable {
            runCatching { syncCapsuleOverlay() }.onFailure {
                HookLog.w(TAG, "Live Update capsule overlay sync failed", it)
            }
        }
        private val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            if (key == null || key == PrefKeys.NATIVE_LIVE_UPDATE || key == PrefKeys.NATIVE_LIVE_UPDATE_COS_FALLBACK) {
                schedule()
            }
        }

        private val isPromotedOngoingMethod = Notification::class.java.declaredMethods.firstOrNull {
            it.name == "isPromotedOngoing" && it.parameterCount == 0
        }

        private fun active() = ready && ModuleRuntime.getBool(PrefKeys.NATIVE_LIVE_UPDATE, false)
        private fun cosFallback() = ModuleRuntime.getBool(PrefKeys.NATIVE_LIVE_UPDATE_COS_FALLBACK, true)
        private fun suppressCosContainer() = active() && (!cosFallback() || nativeChipActive)

        private fun schedule() {
            main.removeCallbacks(refresh)
            main.post(refresh)
        }

        private fun scheduleOverlaySync() {
            main.removeCallbacks(syncOverlay)
            main.post(syncOverlay)
        }

        private val activeChipIsHiddenField = runCatching {
            activeChipType.getDeclaredField("isHidden").apply { isAccessible = true }
        }.getOrNull()
        private val activeChipManagingPkgField = runCatching {
            activeChipType.getDeclaredField("managingPackageName").apply { isAccessible = true }
        }.getOrNull()
        @Volatile private var cachedTopPkg: String? = null
        @Volatile private var cachedTopPkgAtMs: Long = 0L

        @Suppress("DEPRECATION")
        private fun resolveTopForegroundPackage(): String? {
            val now = android.os.SystemClock.uptimeMillis()
            if (now - cachedTopPkgAtMs in 0..200L) return cachedTopPkg
            val resolved = runCatching {
                val ctx = AospPanelsBridge.hostApplicationContext() ?: return@runCatching null
                val am = ctx.getSystemService(android.app.ActivityManager::class.java) ?: return@runCatching null
                am.getRunningTasks(1)?.firstOrNull()?.topActivity?.packageName
            }.getOrNull()
            cachedTopPkg = resolved
            cachedTopPkgAtMs = now
            return resolved
        }

        private fun shouldUnhideActiveChip(chip: Any): Boolean {
            val managingPkg = runCatching { activeChipManagingPkgField?.get(chip) as? String }.getOrNull()
            if (managingPkg.isNullOrEmpty()) return true
            val topPkg = resolveTopForegroundPackage()
            if (topPkg.isNullOrEmpty() || topPkg == "com.android.launcher") return true
            return topPkg != managingPkg
        }

        private fun normalizeActiveChipVisibility(chip: Any?) {
            if (chip == null || !activeChipType.isInstance(chip)) return
            runCatching {
                val f = activeChipIsHiddenField ?: return@runCatching
                if (f.getBoolean(chip) && shouldUnhideActiveChip(chip)) {
                    f.setBoolean(chip, false)
                }
            }
        }

        private fun isVisibleActiveChip(model: Any?): Boolean {
            if (!activeChipType.isInstance(model) || model == null) return false
            val hiddenFieldVal = runCatching { activeChipIsHiddenField?.getBoolean(model) }.getOrNull()
            if (hiddenFieldVal != null) return !hiddenFieldVal
            val hiddenFlag = runCatching { Reflect.callMethod(model, "isHidden") as? Boolean }.getOrNull()
            return hiddenFlag != true
        }

        private fun hasActiveNativeChip(bundle: Any): Boolean = runCatching {
            val screenRecord = Reflect.callMethod(bundle, "getScreenRecord")
            val shareToApp = Reflect.callMethod(bundle, "getShareToApp")
            val castToOther = Reflect.callMethod(bundle, "getCastToOtherDevice")
            val call = Reflect.callMethod(bundle, "getCall")
            val notifs = Reflect.callMethod(bundle, "getNotifs") as? Collection<*>
            isVisibleActiveChip(screenRecord) ||
                isVisibleActiveChip(shareToApp) ||
                isVisibleActiveChip(castToOther) ||
                isVisibleActiveChip(call) ||
                (notifs?.any { isVisibleActiveChip(it) } == true)
        }.getOrDefault(false)

        private fun isDialerOrCallSbn(sbn: StatusBarNotification, notif: Notification): Boolean {
            val template = notif.extras?.getString(Notification.EXTRA_TEMPLATE).orEmpty()
            val pkg = sbn.packageName.orEmpty()
            val isDialerOngoing = (notif.flags and Notification.FLAG_ONGOING_EVENT) != 0 &&
                (pkg == "com.android.incallui" || pkg == "com.google.android.dialer" ||
                    pkg == "com.android.dialer" || pkg == "com.android.server.telecom")
            return notif.category == Notification.CATEGORY_CALL ||
                template == Notification.CallStyle::class.java.name ||
                template.contains("CallStyle") ||
                isDialerOngoing
        }

        private fun ensureNonCallPromotedFlagIfEligible(sbn: StatusBarNotification?, notif: Notification?): Boolean {
            if (sbn == null || notif == null || isDialerOrCallSbn(sbn, notif)) return false
            if ((notif.flags and 262144) != 0) return true
            val isAlreadyPromoted = runCatching {
                (isPromotedOngoingMethod?.invoke(notif) as? Boolean) == true
            }.getOrDefault(false)
            if (isAlreadyPromoted) return true
            if ((notif.flags and Notification.FLAG_ONGOING_EVENT) == 0) return false
            val extras = notif.extras
            val reqPromo = extras?.getBoolean("android.requestPromotedOngoing", false) == true
            val hasShortCrit = runCatching {
                (Notification::class.java.getMethod("getShortCriticalText").invoke(notif) as? CharSequence)
                    ?.isNotEmpty() == true
            }.getOrDefault(false)
            val hasChrono = (extras?.getBoolean(Notification.EXTRA_SHOW_CHRONOMETER, false) == true) && notif.`when` > 0L
            val template = extras?.getString(Notification.EXTRA_TEMPLATE).orEmpty()
            val isProgressOrMetric = template.contains("ProgressStyle") || template.contains("MetricStyle")
            if (reqPromo || hasShortCrit || hasChrono || isProgressOrMetric) {
                if (active()) {
                    notif.flags = notif.flags or 262144
                }
                return true
            }
            return false
        }

        private fun isGenuineNativeChipEntry(entry: Any?): Boolean {
            if (entry == null) return false
            val sbn = runCatching {
                Reflect.callMethod(entry, "getSbn") as? StatusBarNotification
            }.getOrNull() ?: return false
            val notif = sbn.notification ?: return false
            if (isDialerOrCallSbn(sbn, notif)) {
                return true
            }
            return ensureNonCallPromotedFlagIfEligible(sbn, notif)
        }

        private fun shouldInterceptEntry(entry: Any?): Boolean {
            if (!active()) return false
            if (!cosFallback()) return true
            return isGenuineNativeChipEntry(entry)
        }

        fun install() {
            val filter = filtersType.getDeclaredMethod("filterEntry", entryType)
            val live = repoType.getDeclaredMethod("isLiveAlert", entryType, Boolean::class.javaPrimitiveType)
            val has = repoType.getDeclaredMethod("hasStatusBarLiveAlert", entryType)
            val hun = repoType.getDeclaredMethod("interceptorHun", entryType)
            val areas = controllerType.getDeclaredMethod("setHiddenIconAreas\$1", locationType, List::class.java)
            val icons = controllerType.getDeclaredMethod("hiddenStatusBarIconView", Bundle::class.java)
            val fake = controllerType.getDeclaredMethod("setCapsuleFakeContainerVisibility", Boolean::class.javaPrimitiveType)
            val chipEmission = chipFilterType.getDeclaredMethod("emit", Any::class.java, Reflect.findClass("kotlin.coroutines.Continuation", loader))

            val chipBundleCallField = runCatching {
                emptyChipBundle.javaClass.getDeclaredField("call").apply { isAccessible = true }
            }.getOrNull()
            val chipBundleNotifsField = runCatching {
                emptyChipBundle.javaClass.getDeclaredField("notifs").apply { isAccessible = true }
            }.getOrNull()

            fun findFieldAny(cls: Class<*>?, name: String): java.lang.reflect.Field? {
                var cur = cls
                while (cur != null && cur != Any::class.java) {
                    runCatching { return cur.getDeclaredField(name).apply { isAccessible = true } }
                    cur = cur.superclass
                }
                return null
            }

            fun isDialerOrCallChip(chip: Any?): Boolean {
                if (chip == null) return false
                val key = runCatching { Reflect.callMethod(chip, "getKey") as? String }.getOrNull()
                    ?: runCatching { findFieldAny(chip.javaClass, "key")?.get(chip) as? String }.getOrNull()
                    ?: chip.toString()
                return key.contains("com.google.android.dialer") ||
                    key.contains("com.android.incallui") ||
                    key.contains("com.android.dialer") ||
                    key.contains("com.android.server.telecom") ||
                    key.equals("OngoingCall", ignoreCase = true)
            }

            ModuleRuntime.hookMethod(chipEmission, object : MethodHook() {
                override fun before(param: Param) {
                    val owner = param.thisObject ?: return
                    val sink = Reflect.getObjectField(owner, "\$this_unsafeFlow") ?: return
                    if (!stateFlowType.isInstance(sink)) return
                    val bundle = param.args[0] ?: return
                    val on = active()
                    if (on) {
                        runCatching {
                            val screenRecord = Reflect.callMethod(bundle, "getScreenRecord")
                            val shareToApp = Reflect.callMethod(bundle, "getShareToApp")
                            val castToOther = Reflect.callMethod(bundle, "getCastToOtherDevice")
                            val callChip = chipBundleCallField?.get(bundle) ?: Reflect.callMethod(bundle, "getCall")
                            normalizeActiveChipVisibility(screenRecord)
                            normalizeActiveChipVisibility(shareToApp)
                            normalizeActiveChipVisibility(castToOther)
                            normalizeActiveChipVisibility(callChip)
                            val notifsList = (chipBundleNotifsField?.get(bundle) ?: Reflect.callMethod(bundle, "getNotifs")) as? List<*>
                            notifsList?.forEach { nChip ->
                                normalizeActiveChipVisibility(nChip)
                            }
                            if (activeChipType.isInstance(callChip) && callChip != null) {
                                if (!notifsList.isNullOrEmpty() && chipBundleNotifsField != null) {
                                    val filtered = notifsList.filterNot { isDialerOrCallChip(it) }
                                    if (filtered.size != notifsList.size) {
                                        chipBundleNotifsField.set(bundle, filtered)
                                    }
                                }
                            }
                        }
                    }
                    val nowActive = chipRelay.accept(sink, bundle, on)
                    if (nowActive != nativeChipActive) {
                        nativeChipActive = nowActive
                        if (on && cosFallback()) scheduleOverlaySync()
                    }
                    if (on) param.result = hostUnit
                }
            })

            listOf("getStartSideContainerBounds" to "startSideContainerView", "getClockBounds" to "clockView")
                .forEach { (getter, field) ->
                    val m = boundsType.getDeclaredMethod(getter)
                    ModuleRuntime.hookMethod(m, object : MethodHook() {
                        override fun after(param: Param) {
                            if (!active() || param.throwable != null) return
                            val owner = param.thisObject ?: return
                            val view = Reflect.getObjectField(owner, field) as? View ?: return
                            if (!view.isAttachedToWindow || view.width <= 0 || view.height <= 0) return
                            val actual = viewBounds.invoke(null, view) as Rect
                            if (actual != param.result) param.result = actual
                        }
                    })
                }

            ModuleRuntime.hookMethod(filter, object : MethodHook() {
                override fun before(param: Param) {
                    if (shouldInterceptEntry(param.args.getOrNull(0))) param.result = 0
                }
            })
            listOf(live, has, hun).forEach { m ->
                ModuleRuntime.hookMethod(m, object : MethodHook() {
                    override fun before(param: Param) {
                        param.thisObject?.let { repository = WeakReference(it) }
                        if (shouldInterceptEntry(param.args.getOrNull(0))) param.result = false
                    }
                })
            }
            ModuleRuntime.hookAllConstructors(repoType, object : MethodHook() {
                override fun after(param: Param) {
                    if (param.throwable == null) param.thisObject?.let { repository = WeakReference(it); schedule() }
                }
            })
            ModuleRuntime.hookAllConstructors(controllerType, object : MethodHook() {
                override fun after(param: Param) {
                    if (param.throwable == null) param.thisObject?.let { rememberController(it); schedule() }
                }
            })
            controllerType.declaredMethods.filter {
                it.name in setOf("onViewAttached", "onPluginAdded", "createCapsuleFakeContainer")
            }.forEach { m ->
                ModuleRuntime.hookMethod(m, object : MethodHook() {
                    override fun after(param: Param) {
                        if (param.throwable == null) param.thisObject?.let {
                            rememberController(it)
                            if (suppressCosContainer()) {
                                modeApplied = true
                                applyViews(true)
                            }
                        }
                    }
                })
            }
            ModuleRuntime.hookMethod(adjustVisibility, object : MethodHook() {
                override fun before(param: Param) {
                    val view = param.args[0] as? View ?: return
                    if (!capsuleType.isInstance(view) && !views.containsKey(view)) return
                    val orig = Reflect.callMethod(param.args[1]!!, "getVisibility") as Int
                    if (!applyingViews) views[view] = orig
                    if (suppressCosContainer()) param.args[1] = hidden
                }
            })
            ModuleRuntime.hookMethod(areas, object : MethodHook() {
                override fun before(param: Param) {
                    if (suppressCosContainer()) param.args[1] = java.util.Collections.emptyList<Any>()
                }
            })
            ModuleRuntime.hookMethod(icons, object : MethodHook() {
                override fun before(param: Param) {
                    val owner = param.thisObject ?: return
                    val orig = param.args[0] as? Bundle ?: return
                    if (!replayingIcons) controllers[owner] = Bundle(orig)
                    if (suppressCosContainer()) {
                        param.args[0] = Bundle(orig).apply { putStringArrayList("hiddenIconList", arrayListOf()) }
                    }
                }
            })
            ModuleRuntime.hookMethod(fake, object : MethodHook() {
                override fun before(param: Param) {
                    val owner = param.thisObject ?: return
                    rememberController(owner)
                    (Reflect.getObjectField(owner, "capsuleFakeContainer") as? View)?.let {
                        views[it] = if (param.args[0] == true) View.VISIBLE else View.INVISIBLE
                    }
                    if (suppressCosContainer()) param.args[0] = false
                }
            })

            // Suppress ColorOS MediaSeedling / MediaLiveAlertController punch-hole capsules only when Fluid Cloud fallback is disabled
            runCatching {
                Reflect.findClassIfExists("com.oplus.media.MediaSeedlingControlExImpl", loader)?.let { msCls ->
                    msCls.declaredMethods.filter {
                        (it.name == "isSupportMediaSeedlingByFeature" || it.name == "isSupportMediaSeedlingOnNotification" || it.name == "hasVisibleOplusSeedlingCard") &&
                            it.returnType == Boolean::class.javaPrimitiveType
                    }.forEach { m ->
                        ModuleRuntime.hookMethod(m, object : MethodHook() {
                            override fun before(param: Param) {
                                if (active() && !cosFallback()) param.result = false
                            }
                        })
                    }
                }
                listOf(
                    "com.oplus.systemui.media.seedling.OplusMediaSeedlingController",
                    "com.oplus.systemui.media.seedling.livealert.MediaLiveAlertController",
                ).forEach { fqcn ->
                    Reflect.findClassIfExists(fqcn, loader)?.declaredMethods?.filter {
                        it.returnType == Void.TYPE && (
                            it.name.contains("update", ignoreCase = true) ||
                                it.name.contains("send", ignoreCase = true) ||
                                it.name.contains("notify", ignoreCase = true) ||
                                it.name.contains("show", ignoreCase = true)
                            )
                    }?.forEach { m ->
                        ModuleRuntime.hookMethod(m, object : MethodHook() {
                            override fun before(param: Param) {
                                if (active() && !cosFallback()) param.result = null
                            }
                        })
                    }
                }
                // Restore StatusBarIconView chip icon stripped by ColorOS 17 (`IconPack.getStatusBarChipIcon() { return null; }`),
                // required by Compose `OngoingActivityChipKt.ChipIcon` -> `StatusBarNotificationIconViewStore.iconView(key)`
                // for BOTH Ongoing Call Chips (`CallChipViewModel`) and genuine Live Update Notification Chips (`NotifChipsViewModel`).
                installStatusBarChipIconPackRestore(loader)
                installOngoingCallChipRestore(loader)
            }

            ready = true
            ModuleRuntime.nativePrefs()?.registerOnSharedPreferenceChangeListener(listener)
            schedule()
            HookLog.i(TAG, "Native Live Update capsule hooks installed (cosFallback=${cosFallback()})")
        }

        private fun rememberController(owner: Any) {
            if (!controllers.containsKey(owner)) controllers[owner] = runCatching {
                val dispatcher = Reflect.getObjectField(owner, "hiddenIconDispatcher") ?: return@runCatching null
                val list = Reflect.getObjectField(dispatcher, "hiddenIcons") as? List<*> ?: return@runCatching null
                Bundle().apply { putStringArrayList("hiddenIconList", ArrayList(list.filterIsInstance<String>())) }
            }.getOrNull()
            for (f in listOf("capsulePluginContainer", "capsuleFakeContainer")) {
                (Reflect.getObjectField(owner, f) as? View)?.let {
                    if (!views.containsKey(it) || (!lastContainerSuppressed && !suppressCosContainer())) {
                        views[it] = it.visibility
                    }
                }
            }
        }

        private fun bootstrap() {
            val app = Reflect.callStaticMethod(Reflect.findClass("android.app.ActivityThread", loader), "currentApplication") ?: return
            val comp = Reflect.getObjectField(app, "mSysUIComponent") ?: return
            val dump = Reflect.callMethod(comp, "createDumpManager") ?: return
            val entries = Reflect.callMethod(dump, "getDumpables") as? Collection<*> ?: return
            for (entry in entries.toList()) {
                val owner = entry?.let { Reflect.callMethod(it, "getDumpable") } ?: continue
                when {
                    repoType.isInstance(owner) -> repository = WeakReference(owner)
                    controllerType.isInstance(owner) -> rememberController(owner)
                }
            }
        }

        private fun applyViews(suppress: Boolean) {
            for ((view, original) in views.entries.toList()) {
                val vis = if (suppress) View.GONE else original
                val alpha = if (vis == View.VISIBLE) 1f else 0f
                if (view.visibility == vis && view.alpha == alpha) continue
                applyingViews = true
                try {
                    val model = if (suppress) hidden else Reflect.newInstance(visibilityType, vis, false)
                    adjustVisibility.invoke(null, view, model)
                } finally { applyingViews = false }
            }
        }

        private fun applyControllers(suppress: Boolean) {
            controllers.keys.toList().forEach(::rememberController)
            applyViews(suppress)
            for ((owner, saved) in controllers.entries.toList()) {
                replayingIcons = true
                try {
                    if (suppress || saved != null) {
                        Reflect.callMethod(
                            owner,
                            "hiddenStatusBarIconView",
                            if (suppress) Bundle().apply { putStringArrayList("hiddenIconList", arrayListOf()) } else Bundle(saved!!)
                        )
                    }
                } finally { replayingIcons = false }
                locationType.enumConstants.orEmpty().forEach { Reflect.callMethod(owner, "notifyRect", it) }
            }
            lastContainerSuppressed = suppress
        }

        private fun syncCapsuleOverlay() {
            val suppress = suppressCosContainer()
            if (suppress == lastContainerSuppressed) return
            if (suppress) modeApplied = true
            applyControllers(suppress)
        }

        private val restoredChipIcons = java.util.Collections.synchronizedMap(WeakHashMap<Any, View>())
        @Volatile private var latestNotifIconMgrRef = WeakReference<Any>(null)

        private fun installStatusBarChipIconPackRestore(loader: ClassLoader) {
            runCatching {
                val iconPackClass = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.icon.IconPack",
                    loader
                ) ?: return
                val iconMgrClass = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.icon.IconManager",
                    loader
                ) ?: return
                val iconBuilderField = runCatching {
                    iconMgrClass.getDeclaredField("iconBuilder").apply { isAccessible = true }
                }.getOrNull()
                val getDescriptorsMethod = iconMgrClass.declaredMethods.firstOrNull {
                    it.name == "getIconDescriptors" && it.parameterCount == 1 && !java.lang.reflect.Modifier.isStatic(it.modifiers)
                }?.apply { isAccessible = true }
                val setIcon3Method = iconMgrClass.declaredMethods.firstOrNull {
                    it.name == "setIcon" && it.parameterCount == 3
                }?.apply { isAccessible = true }
                val createSbIconViewMethod = iconMgrClass.declaredMethods.firstOrNull {
                    it.name == "createSbIconView" && it.parameterCount == 2
                }?.apply { isAccessible = true }

                fun buildChipIconView(mgr: Any, entry: Any): View? = runCatching {
                    if (!isGenuineNativeChipEntry(entry)) return@runCatching null
                    val icons = entry.javaClass.getMethod("getIcons").invoke(entry) ?: return@runCatching null
                    val avail = (icons.javaClass.getMethod("getAreIconsAvailable").invoke(icons) as? Boolean) ?: false
                    if (!avail) return@runCatching null
                    restoredChipIcons[icons]?.let { return@runCatching it }
                    val builder = iconBuilderField?.get(mgr)
                    val ctx = (builder?.let { runCatching { Reflect.getObjectField(it, "context") as? android.content.Context }.getOrNull() })
                        ?: AospPanelsBridge.hostApplicationContext()
                    val created = if (createSbIconViewMethod != null && ctx != null) {
                        createSbIconViewMethod.invoke(mgr, ctx, entry) as? android.widget.ImageView
                    } else if (builder != null) {
                        val createM = builder.javaClass.methods.firstOrNull { it.name == "createIconView" && it.parameterCount == 1 }
                        (createM?.invoke(builder, entry) as? android.widget.ImageView)?.also { iv ->
                            iv.scaleType = android.widget.ImageView.ScaleType.CENTER_INSIDE
                            val pair = getDescriptorsMethod?.invoke(mgr, entry)
                            val desc1 = pair?.javaClass?.getMethod("component1")?.invoke(pair)
                            if (desc1 != null) setIcon3Method?.invoke(mgr, entry, desc1, iv)
                        }
                    } else null
                    if (created != null) {
                        created.visibility = View.VISIBLE
                        restoredChipIcons[icons] = created
                    }
                    created
                }.getOrNull()

                iconPackClass.declaredMethods.firstOrNull {
                    it.name == "getStatusBarChipIcon" && it.parameterCount == 0
                }?.let { getChipMethod ->
                    ModuleRuntime.hookMethod(getChipMethod, object : MethodHook() {
                        override fun after(param: Param) {
                            if (param.result != null) return
                            val pack = param.thisObject ?: return
                            restoredChipIcons[pack]?.let { param.result = it }
                        }
                    })
                }

                iconMgrClass.declaredMethods.filter {
                    (it.name == "createIcons" || it.name == "updateIcons") && it.parameterCount >= 1
                }.forEach { m ->
                    ModuleRuntime.hookMethod(m, object : MethodHook() {
                        override fun after(param: Param) {
                            if (param.throwable != null) return
                            val mgr = param.thisObject ?: return
                            latestNotifIconMgrRef = WeakReference(mgr)
                            val entry = param.args.getOrNull(0) ?: return
                            if (m.name == "createIcons") {
                                buildChipIconView(mgr, entry)
                            } else {
                                val icons = runCatching { entry.javaClass.getMethod("getIcons").invoke(entry) }.getOrNull()
                                if (icons != null && restoredChipIcons[icons] == null) {
                                    buildChipIconView(mgr, entry)
                                }
                            }
                        }
                    })
                }

                // Fallback for entries created before IconManager hook or queried lazily by StatusBarNotificationIconViewStore
                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinderKt\$iconViewStoreBy\$1",
                    loader
                )?.declaredMethods?.firstOrNull {
                    it.name == "iconView" && it.parameterCount == 1
                }?.let { iconViewMethod ->
                    ModuleRuntime.hookMethod(iconViewMethod, object : MethodHook() {
                        override fun after(param: Param) {
                            if (param.result != null) return
                            val self = param.thisObject ?: return
                            val key = param.args.getOrNull(0) as? String ?: return
                            val mgr = latestNotifIconMgrRef.get() ?: return
                            runCatching {
                                val pipeline = Reflect.getObjectField(self, "\$this_iconViewStoreBy") ?: return@runCatching
                                val entry = pipeline.javaClass.getMethod("getEntry", String::class.java).invoke(pipeline, key)
                                    ?: return@runCatching
                                val created = buildChipIconView(mgr, entry)
                                if (created != null) {
                                    param.result = created
                                }
                            }
                        }
                    })
                }
                HookLog.i(TAG, "Installed ColorOS 17 IconPack.getStatusBarChipIcon restore for Ongoing Call & Live Update chips")
            }.onFailure {
                HookLog.w(TAG, "IconPack.getStatusBarChipIcon restore skipped", it)
            }
        }

        private fun installOngoingCallChipRestore(loader: ClassLoader) {
            runCatching {
                // On ColorOS 17:
                // 1) Dialer sets requestedPromotion=true AND PromotedNotificationContentExtractor populates promotedContent != null,
                //    causing CallChipInteractor to emit Call=Inactive (delegating to Notifs, which fails when startTime=0 -> 1970 countdown).
                // 2) ColorOS UidObserver keeps com.google.android.dialer isAppVisible=true even on Launcher Home screen,
                //    setting OngoingActivityChipModel.Active.isHidden=true and hiding ongoing_activity_chip_primary (View.GONE).
                // Clear promotedContent=null, requestedPromotion=false, and isAppVisible=false on OngoingCallModel.InCall
                // so CallChipViewModel always drives ongoing_activity_chip_primary 1:1 with stock Android 17 (marble).
                val inCallClass = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel\$InCall",
                    loader
                ) ?: return
                val getPromoContent = inCallClass.declaredMethods.firstOrNull {
                    it.name == "getPromotedContent" && it.parameterCount == 0
                }?.apply { isAccessible = true }
                val getReqPromo = inCallClass.declaredMethods.firstOrNull {
                    it.name == "getRequestedPromotion" && it.parameterCount == 0
                }?.apply { isAccessible = true }
                val getAppVis = inCallClass.declaredMethods.firstOrNull {
                    (it.name == "isAppVisible" || it.name == "getIsAppVisible") && it.parameterCount == 0
                }?.apply { isAccessible = true }

                val promoContentField = runCatching {
                    inCallClass.getDeclaredField("promotedContent").apply { isAccessible = true }
                }.getOrNull()
                val reqPromoField = runCatching {
                    inCallClass.getDeclaredField("requestedPromotion").apply { isAccessible = true }
                }.getOrNull()
                val appVisField = runCatching {
                    inCallClass.getDeclaredField("isAppVisible").apply { isAccessible = true }
                }.getOrNull()

                fun normalizeInCallModel(model: Any?) {
                    if (model == null || !inCallClass.isInstance(model)) return
                    runCatching { promoContentField?.set(model, null) }
                    runCatching { reqPromoField?.setBoolean(model, false) }
                    runCatching { appVisField?.setBoolean(model, false) }
                }

                ModuleRuntime.hookAllConstructors(inCallClass, object : MethodHook() {
                    override fun after(param: Param) {
                        if (active() && param.throwable == null) {
                            normalizeInCallModel(param.thisObject)
                        }
                    }
                })

                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.pipeline.shared.domain.interactor.StatusBarVisibilityInteractor\$canShowOngoingActivityChips\$1",
                    loader
                )?.declaredMethods?.firstOrNull { it.name == "invoke" && it.parameterCount == 6 }?.let { visInvoke ->
                    ModuleRuntime.hookMethod(visInvoke, object : MethodHook() {
                        override fun before(param: Param) {
                            if (active() && param.args.getOrNull(3) == true) {
                                param.args[3] = false
                            }
                        }
                    })
                }
                Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel.OplusHomeStatusBarViewModelImpl\$isNotificationIconContainerVisible\$1",
                    loader
                )?.declaredMethods?.firstOrNull { it.name == "invoke" && it.parameterCount == 3 }?.let { notifVisInvoke ->
                    ModuleRuntime.hookMethod(notifVisInvoke, object : MethodHook() {
                        override fun before(param: Param) {
                            if (suppressCosContainer() && param.args.getOrNull(1) == true) {
                                param.args[1] = false
                            }
                        }
                    })
                }

                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.chips.call.domain.interactor.CallChipInteractor\$special\$\$inlined\$map\$1\$2",
                    loader
                )?.declaredMethods?.firstOrNull { it.name == "emit" && it.parameterCount == 2 }?.let { emitM ->
                    ModuleRuntime.hookMethod(emitM, object : MethodHook() {
                        override fun before(param: Param) {
                            if (!active()) return
                            normalizeInCallModel(param.args.getOrNull(0))
                        }
                    })
                }

                if (getPromoContent != null) {
                    ModuleRuntime.hookMethod(getPromoContent, object : MethodHook() {
                        override fun after(param: Param) {
                            if (active() && param.throwable == null) param.result = null
                        }
                    })
                }
                if (getReqPromo != null) {
                    ModuleRuntime.hookMethod(getReqPromo, object : MethodHook() {
                        override fun after(param: Param) {
                            if (active() && param.throwable == null) param.result = false
                        }
                    })
                }
                if (getAppVis != null) {
                    ModuleRuntime.hookMethod(getAppVis, object : MethodHook() {
                        override fun after(param: Param) {
                            if (active() && param.throwable == null) param.result = false
                        }
                    })
                }

                // Hook OngoingActivityChipModel$Active constructors directly because Compose OngoingActivityChipsKt
                // reads the public final instance field `active2.isHidden` (`iget-boolean`), not `isHidden()`.
                ModuleRuntime.hookAllConstructors(activeChipType, object : MethodHook() {
                    override fun after(param: Param) {
                        if (active() && param.throwable == null) {
                            normalizeActiveChipVisibility(param.thisObject)
                        }
                    }
                })

                // Ensure ColorOS 17 promotes eligible non-call ongoing Live Update notifications (timers, chronometers,
                // requestPromotedOngoing, ProgressStyle) before PromotedNotificationContentExtractorImpl checks isPromotedOngoing().
                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.notification.promoted.PromotedNotificationContentExtractorImpl",
                    loader
                )?.declaredMethods?.filter {
                    it.name == "extractContent" && it.parameterCount >= 1
                }?.forEach { extractM ->
                    ModuleRuntime.hookMethod(extractM, object : MethodHook() {
                        override fun before(param: Param) {
                            if (!active()) return
                            val entry = param.args.getOrNull(0) ?: return
                            val sbn = runCatching {
                                Reflect.callMethod(entry, "getSbn") as? StatusBarNotification
                            }.getOrNull() ?: return
                            ensureNonCallPromotedFlagIfEligible(sbn, sbn.notification)
                        }
                    })
                }

                listOf(
                    "com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel\$Active",
                    "com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel\$Active\$IconOnly",
                    "com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel\$Active\$Timer",
                    "com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel\$Active\$Countdown",
                ).forEach { fqcn ->
                    Reflect.findClassIfExists(fqcn, loader)?.declaredMethods?.firstOrNull {
                        it.name == "isHidden" && it.parameterCount == 0
                    }?.let { isHiddenM ->
                        ModuleRuntime.hookMethod(isHiddenM, object : MethodHook() {
                            override fun after(param: Param) {
                                if (!active() || param.throwable != null || param.result != true) return
                                val chip = param.thisObject ?: return
                                if (shouldUnhideActiveChip(chip)) {
                                    param.result = false
                                }
                            }
                        })
                    }
                }
                HookLog.i(TAG, "Installed OngoingCallModel.InCall CallChip (isAppVisible/promotedContent reset) & StatusBarVisibilityInteractor restore hooks")
            }.onFailure {
                HookLog.w(TAG, "OngoingCallModel.InCall CallChip restore skipped", it)
            }
        }

        private fun reconcile(forceStock: Boolean = false) {
            val on = !forceStock && active()
            if (!on && !modeApplied) return
            if (on) modeApplied = true
            nativeChipActive = chipRelay.reconcile(on)
            val suppress = on && (!cosFallback() || nativeChipActive)
            applyControllers(suppress)
            repository.get()?.let { repo ->
                Reflect.callMethod(repo, "reInitLiveAlert")
                val col = Reflect.getObjectField(repo, "notifCollection") ?: return@let
                Reflect.callMethod(col, "dispatchEventsAndRebuildList", "ColorOSNative Live Update", false)
            }
            modeApplied = on
        }
    }
}
