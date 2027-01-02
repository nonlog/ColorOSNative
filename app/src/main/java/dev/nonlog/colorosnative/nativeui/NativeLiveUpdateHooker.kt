package dev.nonlog.colorosnative.nativeui

import android.app.Notification
import android.content.ComponentName
import android.content.SharedPreferences
import android.graphics.Rect
import android.media.projection.MediaProjectionManager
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
import io.github.libxposed.api.XposedInterface
import java.lang.ref.WeakReference
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.util.WeakHashMap

internal object NativeLiveUpdateHooker {
    private const val TAG = "ColorOSNative-LiveUpdate"
    private const val BASE = "com.oplus.systemui.statusbar."

    fun hook(loader: ClassLoader) {
        NativeFluidCardHooker.install(loader)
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
        // Resolve only the instance getter getSbn(): StatusBarNotification. The icon and
        // promoted-content hooks may receive a different entry class on another ROM.
        private val sbnGetters = object : ClassValue<Method?>() {
            override fun computeValue(type: Class<*>): Method? = runCatching {
                Reflect.findMethodExact(type, "getSbn").takeIf {
                    !Modifier.isStatic(it.modifiers) && StatusBarNotification::class.java.isAssignableFrom(it.returnType)
                }
            }.getOrNull()
        }
        private val entrySbnGetter = sbnGetters.get(entryType)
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
        private val activeChipKeyField = runCatching {
            activeChipType.getDeclaredField("key").apply { isAccessible = true }
        }.getOrNull()
        private val activeChipImportantPrivacyField = runCatching {
            activeChipType.getDeclaredField("isImportantForPrivacy").apply { isAccessible = true }
        }.getOrNull()
        private val activeChipCopyMethod = runCatching {
            activeChipType.declaredMethods.firstOrNull { it.name == "copy" && it.parameterCount == 14 }
                ?.apply { isAccessible = true }
        }.getOrNull()
        private val activeChipFieldsForCopy = listOf(
            "key",
            "notificationKey",
            "isScreenShareNotification",
            "managingPackageName",
            "isImportantForPrivacy",
            "icon",
            "content",
            "colors",
            "clickBehavior",
            "transitionManager",
            "isHidden",
            "shouldAnimate",
            "decorativeIcon",
            "instanceId",
        ).map { fieldName ->
            runCatching { activeChipType.getDeclaredField(fieldName).apply { isAccessible = true } }.getOrNull()
        }
        private val chipBundleCopyMethod = runCatching {
            emptyChipBundle.javaClass.declaredMethods.firstOrNull { it.name == "copy" && it.parameterCount == 5 }
                ?.apply { isAccessible = true }
        }.getOrNull()
        @Volatile private var cachedTopComponent: ComponentName? = null
        @Volatile private var cachedTopAtMs: Long = 0L

        private val refreshForeground = Runnable {
            runCatching {
                if (!active()) return@runCatching
                cachedTopAtMs = 0L
                val nowActive = chipRelay.reconcile(true, ::transformChipBundle)
                if (nowActive != nativeChipActive) {
                    nativeChipActive = nowActive
                    scheduleOverlaySync()
                }
            }
        }

        private fun scheduleForegroundRefresh() {
            cachedTopAtMs = 0L
            main.removeCallbacks(refreshForeground)
            main.post(refreshForeground)
            main.postDelayed(refreshForeground, 140L)
        }

        @Suppress("DEPRECATION")
        private fun resolveTopForegroundComponent(): ComponentName? {
            val now = android.os.SystemClock.uptimeMillis()
            if (now - cachedTopAtMs in 0..80L) return cachedTopComponent
            val resolved = runCatching {
                val atmCls = Reflect.findClassIfExists("android.app.ActivityTaskManager", loader)
                val atmInst = atmCls?.getMethod("getInstance")?.invoke(null)
                val tasks = atmInst?.javaClass?.getMethod("getTasks", Int::class.javaPrimitiveType)
                    ?.invoke(atmInst, 1) as? List<*>
                val topInfo = tasks?.firstOrNull() as? android.app.TaskInfo
                topInfo?.topActivity
            }.getOrNull() ?: runCatching {
                val ctx = AospPanelsBridge.hostApplicationContext() ?: return@runCatching null
                val am = ctx.getSystemService(android.app.ActivityManager::class.java) ?: return@runCatching null
                am.getRunningTasks(1)?.firstOrNull()?.topActivity
            }.getOrNull()
            cachedTopComponent = resolved
            cachedTopAtMs = now
            return resolved
        }

        private fun isInCallScreenForeground(callPkg: String?): Boolean {
            val top = resolveTopForegroundComponent() ?: return false
            val topPkg = top.packageName.orEmpty()
            val topCls = top.className.orEmpty()
            if (topPkg.isEmpty() || topPkg == "com.android.launcher" || topPkg == "com.android.systemui") {
                return false
            }
            if (topPkg == "com.android.incallui" ||
                topPkg == "com.oplus.incallui" ||
                topCls.contains("InCall", ignoreCase = true) ||
                topCls.contains("CallActivity", ignoreCase = true) ||
                topCls.contains("CallScreen", ignoreCase = true) ||
                topCls.contains("Voip", ignoreCase = true)
            ) {
                return true
            }
            val pkg = callPkg.orEmpty()
            if (pkg.isEmpty() || topPkg != pkg) return false
            val isSystemOrGoogleDialer = pkg == "com.google.android.dialer" ||
                pkg == "com.android.dialer" ||
                pkg == "com.oplus.dialer"
            if (isSystemOrGoogleDialer) {
                val isNonCallDialerPage = topCls.contains("Dialtacts", ignoreCase = true) ||
                    topCls.contains("MainActivity", ignoreCase = true) ||
                    topCls.contains("PeopleActivity", ignoreCase = true) ||
                    topCls.contains("CallDetails", ignoreCase = true) ||
                    topCls.contains("Settings", ignoreCase = true)
                return !isNonCallDialerPage
            }
            return true
        }

        private fun isChipCallKind(chip: Any): Boolean {
            val key = (runCatching { activeChipKeyField?.get(chip) as? String }.getOrNull()
                ?: runCatching { Reflect.callMethod(chip, "getKey") as? String }.getOrNull()).orEmpty()
            return key.startsWith("callChip-") ||
                key.contains("com.google.android.dialer") ||
                key.contains("com.android.incallui") ||
                key.contains("com.android.dialer") ||
                key.equals("OngoingCall", ignoreCase = true)
        }

        private fun shouldHideActiveChip(chip: Any, isCallChip: Boolean = isChipCallKind(chip)): Boolean {
            val key = (runCatching { activeChipKeyField?.get(chip) as? String }.getOrNull()).orEmpty()
            if (key == "ScreenRecord" || key == "ShareToApp" || key == "CastToOtherDevice") {
                return false
            }
            val importantPrivacy = runCatching { activeChipImportantPrivacyField?.getBoolean(chip) }.getOrNull() == true
            if (importantPrivacy && !isCallChip) return false
            val managingPkg = runCatching { activeChipManagingPkgField?.get(chip) as? String }.getOrNull()
            if (isCallChip) {
                return isInCallScreenForeground(managingPkg)
            }
            if (managingPkg.isNullOrEmpty()) return false
            val topPkg = resolveTopForegroundComponent()?.packageName.orEmpty()
            if (topPkg.isEmpty() || topPkg == "com.android.launcher" || topPkg == "com.android.systemui") {
                return false
            }
            return topPkg == managingPkg
        }

        private fun copyActiveChipWithDesiredVisibility(chip: Any?, isCallChip: Boolean): Any? {
            if (chip == null || !activeChipType.isInstance(chip)) return chip
            val desiredHidden = shouldHideActiveChip(chip, isCallChip)
            val curHidden = !isVisibleActiveChip(chip)
            if (curHidden == desiredHidden) return chip
            val copyM = activeChipCopyMethod
            if (copyM != null && activeChipFieldsForCopy.all { it != null }) {
                val copied = runCatching {
                    val args = Array<Any?>(14) { idx ->
                        if (idx == 10) desiredHidden else activeChipFieldsForCopy[idx]!!.get(chip)
                    }
                    copyM.invoke(chip, *args)?.also { fresh ->
                        runCatching {
                            val card = Reflect.callMethod(chip, "getChipCardModel")
                            if (card != null) Reflect.callMethod(fresh, "setChipCardModel", card)
                        }
                    }
                }.getOrNull()
                if (copied != null) return copied
            }
            runCatching { activeChipIsHiddenField?.setBoolean(chip, desiredHidden) }
            return chip
        }

        private fun transformChipBundle(bundle: Any): Any {
            if (!active()) return bundle
            return runCatching {
                val sr = Reflect.callMethod(bundle, "getScreenRecord")
                val share = Reflect.callMethod(bundle, "getShareToApp")
                val cast = Reflect.callMethod(bundle, "getCastToOtherDevice")
                val callOrig = Reflect.callMethod(bundle, "getCall")
                val notifsOrig = (Reflect.callMethod(bundle, "getNotifs") as? List<*>).orEmpty()

                val srOut = copyActiveChipWithDesiredVisibility(sr, isCallChip = false)
                val shareOut = copyActiveChipWithDesiredVisibility(share, isCallChip = false)
                val castOut = copyActiveChipWithDesiredVisibility(cast, isCallChip = false)
                val callOut = copyActiveChipWithDesiredVisibility(callOrig, isCallChip = true)
                val hasCallModel = activeChipType.isInstance(callOut) && callOut != null

                var notifsChanged = false
                val notifsOut = ArrayList<Any>(notifsOrig.size)
                for (item in notifsOrig) {
                    if (item == null) continue
                    if (hasCallModel && isChipCallKind(item)) {
                        notifsChanged = true
                        continue
                    }
                    val updatedItem = copyActiveChipWithDesiredVisibility(item, isCallChip = isChipCallKind(item)) ?: item
                    if (updatedItem !== item) notifsChanged = true
                    notifsOut.add(updatedItem)
                }

                val anyChanged = srOut !== sr || shareOut !== share || castOut !== cast || callOut !== callOrig || notifsChanged
                val copyBundle = chipBundleCopyMethod
                if (anyChanged && copyBundle != null) {
                    copyBundle.invoke(bundle, srOut, shareOut, castOut, callOut, notifsOut) ?: bundle
                } else {
                    bundle
                }
            }.getOrDefault(bundle)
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

        private fun entrySbn(entry: Any?): StatusBarNotification? {
            if (entry == null) return null
            val getter = if (entry.javaClass === entryType) entrySbnGetter else sbnGetters.get(entry.javaClass)
            return runCatching { getter?.invoke(entry) as? StatusBarNotification }.getOrNull()
        }

        private fun isGenuineNativeChip(sbn: StatusBarNotification): Boolean {
            if (sbn.packageName == "com.oplus.screenrecorder") {
                scheduleOplusScreenRecordSync()
                return true
            }
            if (sbn.packageName == "com.oplus.cast") {
                return true
            }
            val notif = sbn.notification ?: return false
            if (isDialerOrCallSbn(sbn, notif)) {
                return true
            }
            return ensureNonCallPromotedFlagIfEligible(sbn, notif)
        }

        private enum class EntryRoute { STOCK, INTERCEPT, AOSP_ROW }

        private fun entryRoute(entry: Any?, checkShade: Boolean = false): EntryRoute {
            val enabled = active()
            if (enabled && !cosFallback()) return EntryRoute.INTERCEPT
            val useCards = checkShade && AospPanelsBridge.isNotificationCardsEnabled()
            if (!enabled && !useCards) return EntryRoute.STOCK
            // Read once per callback, never across callbacks: an entry can be rebound in place.
            val sbn = entrySbn(entry) ?: return EntryRoute.STOCK
            if (enabled && isGenuineNativeChip(sbn)) return EntryRoute.INTERCEPT
            if (useCards && shouldUseAospShadeRowForLiveAlert(sbn)) return EntryRoute.AOSP_ROW
            return EntryRoute.STOCK
        }

        // Standard Android 16/17 ProgressStyle / Promoted ongoing notifications (e.g. Tern)
        // have full native notification layouts. When AOSP Notification Cards is on and ColorOS
        // Fluid Cloud status bar capsules remain enabled, keep only bit 1 (status bar capsule)
        // and let the notification shade/lockscreen render the genuine AOSP notification row.
        private fun shouldUseAospShadeRowForLiveAlert(sbn: StatusBarNotification): Boolean {
            val notif = sbn.notification ?: return false
            val extras = notif.extras
            // Respect OEM/third-party apps explicitly providing a ColorOS-only Fluid Cloud config
            // when they are not using standard Android ProgressStyle.
            val template = extras?.getString(Notification.EXTRA_TEMPLATE).orEmpty()
            val isStandardProgress = template.contains("ProgressStyle") || template.contains("MetricStyle")
            if (isStandardProgress) return true
            val hasOplusConfig = !extras?.getString("oplusLiveAlertAppConfig").isNullOrEmpty()
            if (hasOplusConfig) return false
            val isPromoted = (notif.flags and 262144) != 0 ||
                runCatching { (isPromotedOngoingMethod?.invoke(notif) as? Boolean) == true }.getOrDefault(false) ||
                extras?.getBoolean("android.requestPromotedOngoing", false) == true
            return isPromoted && !isDialerOrCallSbn(sbn, notif)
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
                    val nowActive = chipRelay.accept(sink, bundle, on, ::transformChipBundle)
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
                    if (entryRoute(param.args.getOrNull(0)) == EntryRoute.INTERCEPT) param.result = 0
                }

                override fun after(param: Param) {
                    val flags = (param.result as? Int) ?: return
                    if ((flags and 6) != 0 &&
                        entryRoute(param.args.getOrNull(0), checkShade = true) == EntryRoute.AOSP_ROW
                    ) {
                        // Strip shade (bit 2) and lockscreen/AoD custom card (bit 4); retain status bar capsule (bit 1).
                        param.result = flags and 1
                    }
                }
            })
            listOf(live, has, hun).forEach { m ->
                ModuleRuntime.hookMethod(m, object : MethodHook() {
                    override fun before(param: Param) {
                        param.thisObject?.let { repository = WeakReference(it) }
                        val entry = param.args.getOrNull(0)
                        if (entryRoute(entry, checkShade = m === live) != EntryRoute.STOCK) {
                            param.result = false
                        }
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
                installForegroundTaskSwitchHook(loader)
                installScreenRecordNativeChipBridge(loader)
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
            (app as? android.content.Context)?.let { ensureOplusScreenRecordObserver(it) }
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
            scheduleOplusScreenRecordSync()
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

                var cachedGetIconsMethod: java.lang.reflect.Method? = null
                var cachedGetAreIconsAvailMethod: java.lang.reflect.Method? = null

                fun buildChipIconView(mgr: Any, entry: Any): View? = runCatching {
                    if (!isGenuineNativeChip(entrySbn(entry) ?: return@runCatching null)) return@runCatching null
                    val getIconsM = cachedGetIconsMethod ?: entry.javaClass.getMethod("getIcons").also { cachedGetIconsMethod = it }
                    val icons = getIconsM.invoke(entry) ?: return@runCatching null
                    val getAvailM = cachedGetAreIconsAvailMethod ?: icons.javaClass.getMethod("getAreIconsAvailable").also { cachedGetAreIconsAvailMethod = it }
                    val avail = (getAvailM.invoke(icons) as? Boolean) ?: false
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
                    ModuleRuntime.hookFast("liveupdate:iconpack-get-chip", getChipMethod, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (res != null) return@Hooker res
                        val pack = chain.thisObject ?: return@Hooker null
                        restoredChipIcons[pack]
                    })
                }

                iconMgrClass.declaredMethods.filter {
                    (it.name == "createIcons" || it.name == "updateIcons") && it.parameterCount >= 1
                }.forEach { m ->
                    val isCreate = m.name == "createIcons"
                    ModuleRuntime.hookFast("liveupdate:iconmgr-${m.name}:${m.parameterCount}", m, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val mgr = chain.thisObject ?: return@Hooker res
                        latestNotifIconMgrRef = WeakReference(mgr)
                        val entry = chain.args.getOrNull(0) ?: return@Hooker res
                        if (isCreate) {
                            buildChipIconView(mgr, entry)
                        } else if (isGenuineNativeChip(entrySbn(entry) ?: return@Hooker res)) {
                            val icons = runCatching {
                                val getIconsM = cachedGetIconsMethod ?: entry.javaClass.getMethod("getIcons").also { cachedGetIconsMethod = it }
                                getIconsM.invoke(entry)
                            }.getOrNull()
                            if (icons != null && restoredChipIcons[icons] == null) {
                                buildChipIconView(mgr, entry)
                            }
                        }
                        res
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

                val pkgField = runCatching {
                    inCallClass.getDeclaredField("packageName").apply { isAccessible = true }
                }.getOrNull()

                fun normalizeInCallModel(model: Any?) {
                    if (model == null || !inCallClass.isInstance(model)) return
                    runCatching { promoContentField?.set(model, null) }
                    runCatching { reqPromoField?.setBoolean(model, false) }
                    val callPkg = runCatching { pkgField?.get(model) as? String }.getOrNull()
                    val fgVisible = isInCallScreenForeground(callPkg)
                    runCatching { appVisField?.setBoolean(model, fgVisible) }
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
                            if (active() && param.throwable == null) {
                                val callPkg = runCatching { pkgField?.get(param.thisObject) as? String }.getOrNull()
                                param.result = isInCallScreenForeground(callPkg)
                            }
                        }
                    })
                }

                // Hook OngoingActivityChipModel$Active constructors directly so newly built chips match live foreground visibility.
                ModuleRuntime.hookAllConstructors(activeChipType, object : MethodHook() {
                    override fun after(param: Param) {
                        if (active() && param.throwable == null) {
                            val chip = param.thisObject ?: return
                            val desiredHidden = shouldHideActiveChip(chip)
                            runCatching { activeChipIsHiddenField?.setBoolean(chip, desiredHidden) }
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
                            val sbn = entrySbn(entry) ?: return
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
                                if (!active() || param.throwable != null) return
                                val chip = param.thisObject ?: return
                                param.result = shouldHideActiveChip(chip)
                            }
                        })
                    }
                }
                HookLog.i(TAG, "Installed OngoingCallModel.InCall foreground-aware CallChip & StatusBarVisibilityInteractor hooks")
            }.onFailure {
                HookLog.w(TAG, "OngoingCallModel.InCall CallChip restore skipped", it)
            }
        }

        private fun installForegroundTaskSwitchHook(loader: ClassLoader) {
            runCatching {
                val tsclImpl = Reflect.findClassIfExists(
                    "com.android.systemui.shared.system.TaskStackChangeListeners\$Impl",
                    loader
                ) ?: return
                tsclImpl.declaredMethods.firstOrNull {
                    it.name == "handleMessage" && it.parameterCount == 1
                }?.let { handleMsg ->
                    ModuleRuntime.hookMethod(handleMsg, object : MethodHook() {
                        override fun after(param: Param) {
                            if (active()) {
                                scheduleForegroundRefresh()
                            }
                        }
                    })
                    HookLog.i(TAG, "Installed TaskStackChangeListeners foreground transition hook for Live Update chips")
                }
            }.onFailure {
                HookLog.w(TAG, "TaskStackChangeListeners hook skipped", it)
            }
        }

        @Volatile private var recordingControllerRef = WeakReference<Any>(null)
        @Volatile private var srObserverRegistered = false
        @Volatile private var bridgedOplusRecording = false

        private val syncOplusScreenRecordRunnable = Runnable {
            syncOplusScreenRecordState()
        }

        private fun scheduleOplusScreenRecordSync() {
            main.removeCallbacks(syncOplusScreenRecordRunnable)
            main.post(syncOplusScreenRecordRunnable)
            main.postDelayed(syncOplusScreenRecordRunnable, 350L)
        }

        private fun resolveSystemUiContext(): android.content.Context? {
            return AospPanelsBridge.hostApplicationContext()
                ?: runCatching {
                    Reflect.callStaticMethod(
                        Reflect.findClass("android.app.ActivityThread", loader),
                        "currentApplication"
                    ) as? android.content.Context
                }.getOrNull()
        }

        private fun ensureOplusScreenRecordObserver(ctx: android.content.Context) {
            if (srObserverRegistered) return
            runCatching {
                val observer = object : android.database.ContentObserver(main) {
                    override fun onChange(selfChange: Boolean) {
                        scheduleOplusScreenRecordSync()
                    }
                }
                val cr = ctx.contentResolver
                cr.registerContentObserver(
                    android.provider.Settings.System.getUriFor("record_tile_service_state"),
                    false,
                    observer
                )
                cr.registerContentObserver(
                    android.provider.Settings.System.getUriFor("recorder_status"),
                    false,
                    observer
                )
                srObserverRegistered = true
            }
        }

        private fun queryOplusScreenRecorderRunning(ctx: android.content.Context): Boolean {
            if (!active()) return false
            val cr = ctx.contentResolver
            val tileState = runCatching {
                android.provider.Settings.System.getInt(cr, "record_tile_service_state", 0)
            }.getOrDefault(0)
            val recStatus = runCatching {
                android.provider.Settings.System.getInt(cr, "recorder_status", 3)
            }.getOrDefault(3)
            if (tileState != 1 && recStatus != 2) return false
            val providerRunning = runCatching {
                val uri = android.net.Uri.parse("content://com.oplus.screenrecorder.CommandRecorderProvider/call")
                val res = cr.call(uri, "isRunning", null as String?, Bundle())
                res?.getBoolean("isRunning", false)
            }.getOrNull()
            if (providerRunning != null) {
                return providerRunning
            }
            val am = ctx.getSystemService(android.app.ActivityManager::class.java)
            val alive = runCatching {
                am?.runningAppProcesses?.any { it.processName == "com.oplus.screenrecorder" } == true
            }.getOrDefault(false)
            return alive && (recStatus == 2 || tileState == 1)
        }

        private fun stopOplusScreenRecorderFromNativeDialog() {
            val ctx = resolveSystemUiContext()
            if (ctx != null) {
                runCatching {
                    val uri = android.net.Uri.parse("content://com.oplus.screenrecorder.CommandRecorderProvider/call")
                    val stopBundle = Bundle().apply {
                        putString("recorder_entrance", "SystemUIControl")
                    }
                    ctx.contentResolver.call(uri, "stopScreenRecord", null as String?, stopBundle)
                }
            }
            applyRecordingControllerState(false)
        }

        private fun applyRecordingControllerState(isRecordingNow: Boolean) {
            val rc = recordingControllerRef.get() ?: return
            runCatching {
                val isRecField = rc.javaClass.getDeclaredField("mIsRecording").apply { isAccessible = true }
                val stopField = rc.javaClass.getDeclaredField("mStop").apply { isAccessible = true }
                val listenersField = rc.javaClass.getDeclaredField("mListeners").apply { isAccessible = true }
                var changed = false
                val listenersSnapshot: List<Any?>
                synchronized(rc) {
                    val prev = isRecField.getBoolean(rc)
                    if (isRecordingNow) {
                        stopField.set(rc, Runnable { stopOplusScreenRecorderFromNativeDialog() })
                    }
                    if (prev != isRecordingNow) {
                        if (isRecordingNow || bridgedOplusRecording) {
                            isRecField.setBoolean(rc, isRecordingNow)
                            bridgedOplusRecording = isRecordingNow
                            changed = true
                        }
                    }
                    listenersSnapshot = (listenersField.get(rc) as? Collection<*>)?.toList().orEmpty()
                }
                if (changed) {
                    for (cb in listenersSnapshot) {
                        if (cb == null) continue
                        runCatching {
                            Reflect.callMethod(cb, if (isRecordingNow) "onRecordingStart" else "onRecordingEnd")
                        }
                    }
                }
            }
        }

        private fun syncOplusScreenRecordState() {
            val ctx = resolveSystemUiContext() ?: return
            ensureOplusScreenRecordObserver(ctx)
            val running = queryOplusScreenRecorderRunning(ctx)
            applyRecordingControllerState(running)
        }

        private fun installScreenRecordNativeChipBridge(loader: ClassLoader) {
            runCatching {
                // 0) Bridge ColorOS 17 com.oplus.screenrecorder (which uses SurfaceControl + Settings.System["record_tile_service_state"/"recorder_status"]
                //    + CommandRecorderProvider instead of MediaProjectionManager) directly into AOSP RecordingController!
                Reflect.findClassIfExists(
                    "com.android.systemui.screenrecord.RecordingController",
                    loader
                )?.let { rcCls ->
                    ModuleRuntime.hookAllConstructors(rcCls, object : MethodHook() {
                        override fun after(param: Param) {
                            if (param.throwable == null && param.thisObject != null) {
                                recordingControllerRef = WeakReference(param.thisObject)
                                scheduleOplusScreenRecordSync()
                            }
                        }
                    })
                }
                Reflect.findClassIfExists(
                    "com.android.systemui.screenrecord.ScreenRecordLegacyUxControllerImpl",
                    loader
                )?.let { uxCls ->
                    ModuleRuntime.hookAllConstructors(uxCls, object : MethodHook() {
                        override fun after(param: Param) {
                            if (param.throwable == null && param.thisObject != null) {
                                runCatching {
                                    Reflect.getObjectField(param.thisObject, "recordingController")?.let { rc ->
                                        recordingControllerRef = WeakReference(rc)
                                        scheduleOplusScreenRecordSync()
                                    }
                                }
                            }
                        }
                    })
                }

                // 1) ColorOS 17 blacklists com.oplus.screenrecorder & com.oplus.cast in
                //    MediaProjectionManagerRepository.access$notFlowOplusSharingAndRecorder, dropping MediaProjectionState!
                Reflect.findClassIfExists(
                    "com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository",
                    loader
                )?.declaredMethods?.firstOrNull {
                    it.name == "access\$notFlowOplusSharingAndRecorder" && it.parameterCount == 2
                }?.let { blockCheck ->
                    ModuleRuntime.hookMethod(blockCheck, object : MethodHook() {
                        override fun before(param: Param) {
                            if (!active()) return
                            val info = param.args.getOrNull(1) ?: return
                            val pkg = (runCatching { Reflect.callMethod(info, "getPackageName") as? String }.getOrNull()).orEmpty()
                            if (pkg == "com.oplus.screenrecorder" || pkg == "com.oplus.cast") {
                                param.result = false
                            }
                        }
                    })
                }

                val mpProjectingType = Reflect.findClassIfExists(
                    "com.android.systemui.mediaprojection.data.model.MediaProjectionState\$Projecting",
                    loader
                )
                val mpSingleTaskType = Reflect.findClassIfExists(
                    "com.android.systemui.mediaprojection.data.model.MediaProjectionState\$Projecting\$SingleTask",
                    loader
                )
                val mpNotProjectingInstance = Reflect.findClassIfExists(
                    "com.android.systemui.mediaprojection.data.model.MediaProjectionState\$NotProjecting",
                    loader
                )?.getField("INSTANCE")?.get(null)
                val getHostPkgMethod = mpProjectingType?.methods?.firstOrNull {
                    it.name == "getHostPackage" && it.parameterCount == 0
                }
                val getTaskMethod = mpSingleTaskType?.methods?.firstOrNull {
                    it.name == "getTask" && it.parameterCount == 0
                }
                val srDoingNothingType = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.chips.screenrecord.domain.model.ScreenRecordChipModel\$DoingNothing",
                    loader
                )
                val srRecordingCtor = Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.chips.screenrecord.domain.model.ScreenRecordChipModel\$Recording",
                    loader
                )?.constructors?.firstOrNull { it.parameterCount == 2 }?.apply { isAccessible = true }

                // 2) Bridge com.oplus.screenrecorder MediaProjectionState.Projecting -> ScreenRecordChipModel.Recording
                //    so ScreenRecordChipViewModel emits the native Android 17 red ScreenRecord capsule with live timer.
                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor\$screenRecordState\$1",
                    loader
                )?.let { srStateLambda ->
                    val l1Field = runCatching {
                        srStateLambda.getDeclaredField("L\$1").apply { isAccessible = true }
                    }.getOrNull()
                    srStateLambda.declaredMethods.firstOrNull {
                        it.name == "invokeSuspend" && it.parameterCount == 1
                    }?.let { invokeSuspend ->
                        ModuleRuntime.hookMethod(invokeSuspend, object : MethodHook() {
                            override fun after(param: Param) {
                                if (!active() || param.throwable != null) return
                                if (srDoingNothingType == null || !srDoingNothingType.isInstance(param.result)) return
                                val mpState = runCatching { l1Field?.get(param.thisObject) }.getOrNull() ?: return
                                if (mpProjectingType == null || !mpProjectingType.isInstance(mpState)) return
                                val hostPkg = runCatching { getHostPkgMethod?.invoke(mpState) as? String }.getOrNull()
                                if (hostPkg == "com.oplus.screenrecorder" && srRecordingCtor != null) {
                                    val task = if (mpSingleTaskType?.isInstance(mpState) == true) {
                                        runCatching { getTaskMethod?.invoke(mpState) }.getOrNull()
                                    } else null
                                    runCatching {
                                        param.result = srRecordingCtor.newInstance(hostPkg, task)
                                    }
                                }
                            }
                        })
                    }
                }

                // 3) Suppress ShareToAppChipViewModel duplicate projection chip when com.oplus.screenrecorder is handled by ScreenRecordChip
                Reflect.findClassIfExists(
                    "com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor\$special\$\$inlined\$map\$1\$2",
                    loader
                )?.declaredMethods?.firstOrNull {
                    it.name == "emit" && it.parameterCount == 2
                }?.let { mpEmit ->
                    ModuleRuntime.hookMethod(mpEmit, object : MethodHook() {
                        override fun before(param: Param) {
                            if (!active() || mpNotProjectingInstance == null || mpProjectingType == null) return
                            val state = param.args.getOrNull(0) ?: return
                            if (!mpProjectingType.isInstance(state)) return
                            val hostPkg = runCatching { getHostPkgMethod?.invoke(state) as? String }.getOrNull()
                            if (hostPkg == "com.oplus.screenrecorder") {
                                param.args[0] = mpNotProjectingInstance
                            }
                        }
                    })
                }

                // 4) Prevent OplusLiveAlertViewModel from forwarding ScreenRecord/ShareToApp/CastToOtherDevice back into ColorOS Seedling
                Reflect.findClassIfExists(
                    "com.oplus.systemui.statusbar.seeding.OplusLiveAlertViewModel\$internalChips\$1",
                    loader
                )?.declaredMethods?.firstOrNull {
                    it.name == "invokeSuspend" && it.parameterCount == 1
                }?.let { oplusChipsInvoke ->
                    ModuleRuntime.hookMethod(oplusChipsInvoke, object : MethodHook() {
                        override fun before(param: Param) {
                            if (active()) {
                                param.result = java.util.Collections.emptyList<Any>()
                            }
                        }
                    })
                }

                // 5) Wire native EndScreenRecordingDialogDelegate "Stop recording" action to stop com.oplus.screenrecorder
                //    via ColorOS CommandRecorderProvider ("stopScreenRecord") as well as MediaProjection fallback.
                Reflect.findClassIfExists(
                    "com.android.systemui.screenrecord.data.repository.ScreenRecordRepositoryImpl",
                    loader
                )?.let { repoCls ->
                    ModuleRuntime.hookAllConstructors(repoCls, object : MethodHook() {
                        override fun after(param: Param) {
                            if (param.throwable == null && param.thisObject != null && recordingControllerRef.get() == null) {
                                runCatching {
                                    val ux = Reflect.getObjectField(param.thisObject, "screenRecordUxController")
                                    val rc = ux?.let { Reflect.getObjectField(it, "recordingController") }
                                    if (rc != null) {
                                        recordingControllerRef = WeakReference(rc)
                                        scheduleOplusScreenRecordSync()
                                    }
                                }
                            }
                        }
                    })
                    repoCls.declaredMethods.firstOrNull {
                        it.name == "stopRecording" && it.parameterCount == 1
                    }?.let { stopRecM ->
                        ModuleRuntime.hookMethod(stopRecM, object : MethodHook() {
                            override fun before(param: Param) {
                                if (!active()) return
                                if (bridgedOplusRecording) {
                                    stopOplusScreenRecorderFromNativeDialog()
                                }
                            }

                            override fun after(param: Param) {
                                if (!active()) return
                                runCatching {
                                    val ctx = resolveSystemUiContext() ?: return@runCatching
                                    val mpm = ctx.getSystemService(MediaProjectionManager::class.java) ?: return@runCatching
                                    val activeInfo = mpm.javaClass.methods.firstOrNull {
                                        it.name == "getActiveProjectionInfo" && it.parameterCount == 0
                                    }?.invoke(mpm)
                                    val activePkg = activeInfo?.let {
                                        runCatching { Reflect.callMethod(it, "getPackageName") as? String }.getOrNull()
                                    }
                                    if (activePkg == "com.oplus.screenrecorder") {
                                        val stopReason = (param.args.getOrNull(0) as? Int) ?: 4
                                        val stopWithReason = mpm.javaClass.methods.firstOrNull {
                                            it.name == "stopActiveProjection" && it.parameterCount == 1
                                        }
                                        if (stopWithReason != null) {
                                            stopWithReason.invoke(mpm, stopReason)
                                        } else {
                                            mpm.javaClass.methods.firstOrNull {
                                                it.name == "stopActiveProjection" && it.parameterCount == 0
                                            }?.invoke(mpm)
                                        }
                                    }
                                }
                            }
                        })
                    }
                }

                HookLog.i(TAG, "Installed ColorOS 17 com.oplus.screenrecorder -> native red ScreenRecord Live Update capsule bridge")
            }.onFailure {
                HookLog.w(TAG, "ScreenRecord native capsule bridge skipped", it)
            }
        }

        private fun reconcile(forceStock: Boolean = false) {
            val on = !forceStock && active()
            if (!on && !modeApplied) return
            if (on) modeApplied = true
            nativeChipActive = chipRelay.reconcile(on, ::transformChipBundle)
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
