package dev.nonlog.colorosnative.nativeui

import android.app.Notification
import android.os.SystemClock
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Method
import java.util.concurrent.ConcurrentHashMap

internal object NativeFrameworkHooker {
    private const val TAG = "ColorOSNative-Framework"
    private val helperClassNames = listOf(
        "com.android.server.notification.OplusNotificationFixHelper",
        "com.android.server.notification.OplusNotificationManagerExtImpl",
        "com.android.server.notification.NotificationManagerServiceExtImpl",
        "com.android.server.notification.OplusNotificationManagerServiceExtImpl",
    )

    @Volatile private var bubblesEnabledAtStart = false
    private val recentChildUserSwipeMs = ConcurrentHashMap<String, Long>()

    fun hook(loader: ClassLoader) {
        val nativeIcon = ModuleRuntime.getBool(PrefKeys.NATIVE_NOTIFY_ICON, false)
        val bubbles = ModuleRuntime.getBool(PrefKeys.NATIVE_NOTIFICATION_BUBBLES, false)
        bubblesEnabledAtStart = bubbles

        runCatching { hookGroupSummaryCascadeProtection(loader) }
            .onFailure { HookLog.w(TAG, "Group summary cascade protection hook failed", it) }

        if (nativeIcon) {
            runCatching { hookNativeNotifyIcon(loader) }
                .onFailure { HookLog.w(TAG, "Native notify icon framework hook failed", it) }
        }
        if (bubbles) {
            runCatching { hookNativeNotificationBubbles(loader) }
                .onFailure { HookLog.w(TAG, "Native notification bubbles hook failed", it) }
        }
    }

    private fun hookGroupSummaryCascadeProtection(loader: ClassLoader) {
        val cancelRunnableCls = Reflect.findClassIfExists(
            "com.android.server.notification.NotificationManagerService\$CancelNotificationRunnable",
            loader
        ) ?: return
        val nmsCls = Reflect.findClassIfExists(
            "com.android.server.notification.NotificationManagerService",
            loader
        ) ?: return
        val runMethod = runCatching { cancelRunnableCls.getDeclaredMethod("run") }.getOrNull() ?: return

        val outerField = runCatching { cancelRunnableCls.getDeclaredField("this\$0").apply { isAccessible = true } }.getOrNull() ?: return
        val reasonField = runCatching { cancelRunnableCls.getDeclaredField("mReason").apply { isAccessible = true } }.getOrNull() ?: return
        val pkgField = runCatching { cancelRunnableCls.getDeclaredField("mPkg").apply { isAccessible = true } }.getOrNull() ?: return
        val tagField = runCatching { cancelRunnableCls.getDeclaredField("mTag").apply { isAccessible = true } }.getOrNull() ?: return
        val idField = runCatching { cancelRunnableCls.getDeclaredField("mId").apply { isAccessible = true } }.getOrNull() ?: return
        val userIdField = runCatching { cancelRunnableCls.getDeclaredField("mUserId").apply { isAccessible = true } }.getOrNull() ?: return

        val lockField = runCatching { nmsCls.getDeclaredField("mNotificationLock").apply { isAccessible = true } }.getOrNull() ?: return
        val listField = runCatching { nmsCls.getDeclaredField("mNotificationList").apply { isAccessible = true } }.getOrNull() ?: return
        val findLockedMethod = runCatching {
            nmsCls.getDeclaredMethod(
                "findNotificationLocked",
                String::class.java,
                String::class.java,
                Int::class.javaPrimitiveType,
                Int::class.javaPrimitiveType,
            ).apply { isAccessible = true }
        }.getOrNull() ?: return

        if (ModuleRuntime.hookFast("fw:nms:guard-spurious-summary-app-cancel", runMethod, XposedInterface.Hooker { chain ->
                val runnable = chain.thisObject ?: return@Hooker chain.proceed()
                if (!ModuleRuntime.getBool(PrefKeys.AOSP_NOTIFICATION_CARDS, false)) {
                    return@Hooker chain.proceed()
                }
                val reason = runCatching { reasonField.getInt(runnable) }.getOrDefault(-1)
                // 2 = REASON_CANCEL (user single swipe), 1 = REASON_CLICK, 8 = REASON_APP_CANCEL
                if (reason != 2 && reason != 1 && reason != 8) {
                    return@Hooker chain.proceed()
                }
                if (reason == 8 && recentChildUserSwipeMs.isEmpty()) {
                    return@Hooker chain.proceed()
                }
                var vetoSummaryCancel = false
                runCatching {
                    val nms = outerField.get(runnable) ?: return@runCatching
                    val pkg = pkgField.get(runnable) as? String ?: return@runCatching
                    val tag = tagField.get(runnable) as? String
                    val id = idField.getInt(runnable)
                    val userId = userIdField.getInt(runnable)
                    val lock = lockField.get(nms) ?: return@runCatching
                    val now = SystemClock.elapsedRealtime()
                    synchronized(lock) {
                        val rec = findLockedMethod.invoke(nms, pkg, tag, id, userId) ?: return@synchronized
                        val notif = Reflect.callMethod(rec, "getNotification") as? Notification ?: return@synchronized
                        val groupKey = Reflect.callMethod(rec, "getGroupKey") as? String
                        if (groupKey.isNullOrEmpty()) return@synchronized
                        val mapKey = "$userId|$pkg|$groupKey"
                        val isSummary = (notif.flags and Notification.FLAG_GROUP_SUMMARY) != 0
                        when (reason) {
                            2 -> {
                                if (!isSummary) {
                                    if (recentChildUserSwipeMs.size > 64) {
                                        val cutoff = now - 10_000L
                                        recentChildUserSwipeMs.entries.removeIf { it.value < cutoff }
                                    }
                                    recentChildUserSwipeMs[mapKey] = now
                                } else {
                                    recentChildUserSwipeMs.remove(mapKey)
                                }
                            }
                            1 -> {
                                recentChildUserSwipeMs.remove(mapKey)
                            }
                            8 -> {
                                if (isSummary) {
                                    val lastSwipe = recentChildUserSwipeMs[mapKey] ?: 0L
                                    val ageMs = now - lastSwipe
                                    if (ageMs in 0L..3200L) {
                                        val list = listField.get(nms) as? List<*>
                                        var activeSiblings = 0
                                        if (list != null) {
                                            for (idx in list.indices) {
                                                val item = list[idx] ?: continue
                                                if (item === rec) continue
                                                val cNotif = Reflect.callMethod(item, "getNotification") as? Notification ?: continue
                                                if ((cNotif.flags and Notification.FLAG_GROUP_SUMMARY) != 0) continue
                                                val cGroupKey = Reflect.callMethod(item, "getGroupKey") as? String ?: continue
                                                if (cGroupKey != groupKey) continue
                                                val cSbn = Reflect.callMethod(item, "getSbn") ?: continue
                                                val cPkg = Reflect.callMethod(cSbn, "getPackageName") as? String ?: continue
                                                val cUid = (Reflect.callMethod(cSbn, "getUserId") as? Number)?.toInt() ?: continue
                                                if (cUid == userId && cPkg == pkg) {
                                                    activeSiblings++
                                                }
                                            }
                                        }
                                        if (activeSiblings >= 1) {
                                            vetoSummaryCancel = true
                                            HookLog.i(
                                                TAG,
                                                "Blocked spurious REASON_APP_CANCEL on group summary ${ageMs}ms after single-child user swipe (remaining=$activeSiblings, pkg=$pkg, tag=$tag)"
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (vetoSummaryCancel) null else chain.proceed()
            })) {
            HookLog.i(TAG, "Framework group summary cascade protection hook installed")
        }
    }

    private fun hookNativeNotifyIcon(loader: ClassLoader) {
        var count = 0
        helperClassNames.forEach { className ->
            val clazz = Reflect.findClassIfExists(className, loader) ?: return@forEach
            clazz.declaredMethods.filter { m ->
                m.name.equals("fixSmallIcon", ignoreCase = true) &&
                    m.parameterCount == 4 &&
                    m.parameterTypes[0] == Notification::class.java
            }.forEach { method ->
                if (ModuleRuntime.hookFast("fw:fixSmallIcon:${method.toGenericString()}", method, XposedInterface.Hooker { chain ->
                        val pkg = chain.args.firstOrNull { it is String } as? String
                        val isGooglePkg = pkg != null && (
                            pkg.startsWith("com.google.") ||
                                pkg == "com.android.vending" ||
                                pkg == "com.android.chrome"
                            )
                        if (!ModuleRuntime.getBool(PrefKeys.NATIVE_NOTIFY_ICON, false)) {
                            chain.proceed()
                        } else if (isGooglePkg) {
                            defaultResult(method.returnType)
                        } else {
                            defaultResult(method.returnType)
                        }
                    })) {
                    count++
                }
            }
        }
        HookLog.i(TAG, "Framework native notify icon hooks installed: $count")
    }

    private fun hookNativeNotificationBubbles(loader: ClassLoader) {
        var count = 0
        fun hookExact(className: String, methodName: String, params: Array<Any>, intercept: (XposedInterface.Chain) -> Any?) {
            val clazz = Reflect.findClassIfExists(className, loader) ?: return
            val paramTypes = params.map { p ->
                when (p) {
                    is Class<*> -> p
                    is String -> Reflect.findClassIfExists(p, loader) ?: return
                    else -> return
                }
            }.toTypedArray()
            val method: Method = runCatching { Reflect.findMethodExact(clazz, methodName, *paramTypes) }.getOrNull() ?: return
            if (ModuleRuntime.hookFast("fw:bubble:$className#$methodName", method, XposedInterface.Hooker(intercept))) {
                count++
            }
        }

        val prefHelper = "com.android.server.notification.PreferencesHelper"
        val extractor = "com.android.server.notification.BubbleExtractor"
        val recordCls = "com.android.server.notification.NotificationRecord"
        val channelCls = "android.app.NotificationChannel"

        hookExact(prefHelper, "bubblesEnabled", arrayOf("android.os.UserHandle")) { true }
        hookExact(prefHelper, "getBubblePreference", arrayOf(String::class.java, Int::class.javaPrimitiveType!!)) { chain ->
            val orig = chain.proceed()
            if ((orig as? Int ?: 0) == 0) 1 else orig
        }
        hookExact(extractor, "canPresentAsBubble", arrayOf(recordCls)) { chain ->
            if (shouldForceBubbleRecord(chain.getArg(0))) true else chain.proceed()
        }
        hookExact(extractor, "process", arrayOf(recordCls)) { chain ->
            val rec = chain.getArg(0)
            if (shouldForceBubbleRecord(rec)) {
                forceBubbleRecord(rec)
                null
            } else {
                chain.proceed()
            }
        }
        val trueOneArg = arrayOf<Any?>(true)
        hookExact(recordCls, "setAllowBubble", arrayOf(Boolean::class.javaPrimitiveType!!)) { chain ->
            if (shouldForceBubbleRecord(chain.thisObject) && chain.getArg(0) != true) chain.proceed(trueOneArg) else chain.proceed()
        }
        hookExact(recordCls, "canBubble", emptyArray()) { chain ->
            if (shouldForceBubbleRecord(chain.thisObject)) true else chain.proceed()
        }
        hookExact(recordCls, "isConversation", emptyArray()) { chain ->
            if (shouldForceBubbleRecord(chain.thisObject)) true else chain.proceed()
        }
        hookExact(channelCls, "canBubble", emptyArray()) { true }
        hookExact(channelCls, "getAllowBubbles", emptyArray()) { chain ->
            val orig = chain.proceed()
            if ((orig as? Int ?: 0) == 0) 1 else orig
        }
        HookLog.i(TAG, "Framework native notification bubbles hooks installed: $count")
    }

    private fun shouldForceBubbleRecord(record: Any?): Boolean {
        if (!bubblesEnabledAtStart || record == null) return false
        val notif = runCatching { Reflect.callMethod(record, "getNotification") }.getOrNull() ?: return false
        val isFgs = runCatching { Reflect.callMethod(notif, "isFgsOrUij") as? Boolean == true }.getOrDefault(false)
        if (isFgs) return false
        return runCatching { Reflect.callMethod(notif, "getBubbleMetadata") }.getOrNull() != null
    }

    private fun forceBubbleRecord(record: Any?) {
        if (record == null) return
        runCatching { Reflect.callMethod(record, "setAllowBubble", true) }
        val notif = runCatching { Reflect.callMethod(record, "getNotification") as? Notification }.getOrNull() ?: return
        notif.flags = notif.flags or Notification.FLAG_BUBBLE
    }

    private fun defaultResult(returnType: Class<*>): Any? = when (returnType) {
        Boolean::class.javaPrimitiveType -> false
        Int::class.javaPrimitiveType -> 0
        Long::class.javaPrimitiveType -> 0L
        Float::class.javaPrimitiveType -> 0f
        Double::class.javaPrimitiveType -> 0.0
        else -> null
    }
}
