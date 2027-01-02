package dev.nonlog.colorosnative.debug

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Person
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.graphics.drawable.Icon
import android.os.Binder
import android.os.Bundle
import android.os.Process
import dev.nonlog.colorosnative.MainActivity

/**
 * Shell / root-only hardware verification receiver for testing native Android 17
 * `PromotedOngoing` Live Update status-bar capsules and silent `IMPORTANCE_HIGH`
 * peeking Heads-Up banners without third-party helper apps.
 */
class LiveVerifyReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val caller = Binder.getCallingUid()
        if (caller != 0 && caller != Process.SHELL_UID && caller != Process.myUid()) return
        val nm = context.getSystemService(NotificationManager::class.java) ?: return
        when (intent?.getStringExtra("mode")) {
            "live_timer" -> {
                val ch = NotificationChannel(
                    CH_LIVE,
                    "Live Update Verification",
                    NotificationManager.IMPORTANCE_DEFAULT,
                ).apply {
                    setSound(null, null)
                    enableVibration(false)
                }
                nm.createNotificationChannel(ch)
                val durationSec = intent.getIntExtra("seconds", 299).coerceAtLeast(15)
                val targetWhen = System.currentTimeMillis() + durationSec * 1000L
                val pi = PendingIntent.getActivity(
                    context,
                    101,
                    Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                    PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
                )
                val builder = Notification.Builder(context, CH_LIVE)
                    .setSmallIcon(Icon.createWithResource("android", android.R.drawable.ic_lock_idle_alarm))
                    .setContentTitle(intent.getStringExtra("title") ?: "Timer")
                    .setContentText(intent.getStringExtra("text") ?: "Countdown active")
                    .setOngoing(true)
                    .setOnlyAlertOnce(true)
                    .setShowWhen(true)
                    .setWhen(targetWhen)
                    .setUsesChronometer(true)
                    .setChronometerCountDown(true)
                    .setContentIntent(pi)
                    .addExtras(Bundle().apply {
                        putBoolean("android.requestPromotedOngoing", true)
                    })
                runCatching {
                    Notification.Builder::class.java
                        .getMethod("setRequestPromotedOngoing", Boolean::class.javaPrimitiveType)
                        .invoke(builder, true)
                }
                intent.getStringExtra("short_text")?.takeIf { it.isNotEmpty() }?.let { st ->
                    runCatching {
                        Notification.Builder::class.java
                            .getMethod("setShortCriticalText", String::class.java)
                            .invoke(builder, st)
                    }
                }
                val notif = builder.build()
                notif.flags = notif.flags or 262144 // Notification.FLAG_PROMOTED_ONGOING
                nm.notify(ID_LIVE, notif)
            }
            "hun_test" -> {
                val ch = NotificationChannel(
                    CH_HUN,
                    "Heads-Up Contrast Check",
                    NotificationManager.IMPORTANCE_HIGH,
                ).apply {
                    setSound(null, null)
                    enableVibration(false)
                }
                nm.createNotificationChannel(ch)
                val pi = PendingIntent.getActivity(
                    context,
                    102,
                    Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                    PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
                )
                val actMark = Notification.Action.Builder(
                    null,
                    "Mark as read",
                    pi,
                ).build()
                val actReply = Notification.Action.Builder(
                    null,
                    "Reply",
                    pi,
                ).build()
                val title = intent.getStringExtra("title") ?: "Messages"
                val body = intent.getStringExtra("text") ?: "Native Material 3 Heads-Up contrast verification banner"
                val notif = Notification.Builder(context, CH_HUN)
                    .setSmallIcon(Icon.createWithResource("android", android.R.drawable.stat_notify_chat))
                    .setContentTitle(title)
                    .setContentText(body)
                    .setStyle(Notification.BigTextStyle().bigText(body))
                    .setCategory(Notification.CATEGORY_MESSAGE)
                    .setAutoCancel(true)
                    .setContentIntent(pi)
                    .addAction(actMark)
                    .addAction(actReply)
                    .build()
                nm.notify(ID_HUN, notif)
            }
            "hun_conv_test" -> {
                val ch = NotificationChannel(
                    CH_HUN,
                    "Heads-Up Contrast Check",
                    NotificationManager.IMPORTANCE_HIGH,
                ).apply {
                    setSound(null, null)
                    enableVibration(false)
                }
                nm.createNotificationChannel(ch)
                val pi = PendingIntent.getActivity(
                    context,
                    104,
                    Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                    PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
                )
                val actView = Notification.Action.Builder(
                    null,
                    "查看",
                    pi,
                ).build()
                val convTitle = intent.getStringExtra("title") ?: "Conversation"
                val senderName = intent.getStringExtra("sender") ?: "开发环境运行验证完成"
                val body = intent.getStringExtra("text")
                    ?: "暗色模式下浅色前台页面弹出悬浮横幅与展开对话卡片对比度验证。"
                val selfPerson = Person.Builder().setName("Me").build()
                val senderPerson = Person.Builder().setName(senderName).build()
                val msgStyle = Notification.MessagingStyle(selfPerson)
                    .setConversationTitle(convTitle)
                    .addMessage(body, System.currentTimeMillis(), senderPerson)
                val notif = Notification.Builder(context, CH_HUN)
                    .setSmallIcon(Icon.createWithResource("android", android.R.drawable.stat_notify_chat))
                    .setContentTitle(convTitle)
                    .setContentText(body)
                    .setStyle(msgStyle)
                    .setShowWhen(true)
                    .setWhen(System.currentTimeMillis())
                    .setCategory(Notification.CATEGORY_MESSAGE)
                    .setAutoCancel(true)
                    .setContentIntent(pi)
                    .addAction(actView)
                    .build()
                nm.notify(ID_HUN, notif)
            }
            "icon_test", "icon_update" -> {
                val channel = NotificationChannel(CH_ICONS, "Notification icon check", NotificationManager.IMPORTANCE_DEFAULT)
                channel.setSound(null, null)
                channel.enableVibration(false)
                nm.createNotificationChannel(channel)
                val sysui = "com.android.systemui"
                val res = context.packageManager.getResourcesForApplication(sysui)
                val samples = if (intent.getStringExtra("mode") == "icon_test") {
                    listOf("adb_notification_icon", "usb_notification_icon", "oplus_night_light_notification_icon")
                } else {
                    listOf("oplus_stat_notify_usb_storage_normal", "adb_notification_icon", "usb_notification_icon")
                }
                samples.forEachIndexed { i, name ->
                    val id = res.getIdentifier(name, "drawable", sysui)
                    if (id != 0) {
                        val n = Notification.Builder(context, CH_ICONS)
                            .setSmallIcon(Icon.createWithResource(sysui, id))
                            .setContentTitle(name)
                            .setContentText("SystemUI icon check")
                            .setOnlyAlertOnce(true)
                            .setTimeoutAfter(180_000L)
                            .setVisibility(Notification.VISIBILITY_PUBLIC)
                            .build()
                        n.extras.putBoolean("android.app.preferSmallIcon", true)
                        nm.notify(ID_ICONS + i, n)
                    }
                }
            }
            "group_test" -> {
                val ch = NotificationChannel(
                    CH_HUN,
                    "Heads-Up Contrast Check",
                    NotificationManager.IMPORTANCE_HIGH,
                ).apply {
                    setSound(null, null)
                    enableVibration(false)
                    lockscreenVisibility = Notification.VISIBILITY_PUBLIC
                }
                nm.createNotificationChannel(ch)
                val pi = PendingIntent.getActivity(
                    context,
                    103,
                    Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                    PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
                )
                val items = listOf(
                    Triple(ID_GRP_CHILD_1, "Verify Alpha", "Expanded group swipe test child alpha line one and line two"),
                    Triple(ID_GRP_CHILD_2, "Verify Beta", "Expanded group swipe test child beta line one and line two"),
                    Triple(ID_GRP_CHILD_3, "Verify Gamma", "Expanded group swipe test child gamma remaining standalone check"),
                )
                val now = System.currentTimeMillis()
                items.forEachIndexed { idx, (id, title, body) ->
                    val child = Notification.Builder(context, CH_HUN)
                        .setSmallIcon(Icon.createWithResource("android", android.R.drawable.stat_notify_chat))
                        .setContentTitle(title)
                        .setContentText(body)
                        .setStyle(Notification.BigTextStyle().bigText(body))
                        .setGroup(GRP_KEY)
                        .setSortKey("0$idx")
                        .setShowWhen(true)
                        .setWhen(now - (3 - idx) * 1000L)
                        .setVisibility(Notification.VISIBILITY_PUBLIC)
                        .setCategory(Notification.CATEGORY_MESSAGE)
                        .setAutoCancel(true)
                        .setContentIntent(pi)
                        .build()
                    nm.notify(id, child)
                }
                val summary = Notification.Builder(context, CH_HUN)
                    .setSmallIcon(Icon.createWithResource("android", android.R.drawable.stat_notify_chat))
                    .setContentTitle("Verify Group")
                    .setContentText("3 verification messages")
                    .setStyle(
                        Notification.InboxStyle()
                            .addLine("Verify Alpha: Expanded group swipe test")
                            .addLine("Verify Beta: Expanded group swipe test")
                            .addLine("Verify Gamma: Remaining standalone check")
                            .setSummaryText("Verify Group"),
                    )
                    .setGroup(GRP_KEY)
                    .setGroupSummary(true)
                    .setVisibility(Notification.VISIBILITY_PUBLIC)
                    .setCategory(Notification.CATEGORY_MESSAGE)
                    .setAutoCancel(true)
                    .setContentIntent(pi)
                    .build()
                nm.notify(ID_GRP_SUMMARY, summary)
            }
            "progress_test" -> {
                val ch = NotificationChannel(
                    CH_HUN,
                    "Heads-Up Contrast Check",
                    NotificationManager.IMPORTANCE_HIGH,
                ).apply {
                    setSound(null, null)
                    enableVibration(false)
                }
                nm.createNotificationChannel(ch)
                val pi = PendingIntent.getActivity(
                    context,
                    105,
                    Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                    PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
                )
                val actPause = Notification.Action.Builder(null, "Pause", pi).build()
                val actCancel = Notification.Action.Builder(null, "Cancel", pi).build()
                val notif = Notification.Builder(context, CH_HUN)
                    .setSmallIcon(Icon.createWithResource("android", android.R.drawable.stat_sys_download))
                    .setContentTitle("Downloading System Update")
                    .setContentText("62% • 1.24 GB of 2.00 GB")
                    .setProgress(100, 62, false)
                    .setOnlyAlertOnce(true)
                    .setAutoCancel(true)
                    .setContentIntent(pi)
                    .addAction(actPause)
                    .addAction(actCancel)
                    .build()
                nm.notify(ID_PROGRESS, notif)
            }
            "clip_test" -> {
                val cm = context.getSystemService(android.content.ClipboardManager::class.java)
                val text = intent.getStringExtra("text") ?: "ColorOSNative M3 Clipboard Minimized Tab Test"
                cm?.setPrimaryClip(android.content.ClipData.newPlainText("verify", text))
            }
            "share_test" -> {
                val url = intent.getStringExtra("text") ?: "https://t3os.dev/"
                val send = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, url)
                    putExtra(Intent.EXTRA_TITLE, "t3os is not for you")
                }
                val chooser = Intent.createChooser(send, "Share link").apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(chooser)
            }
            "clear" -> {
                repeat(3) { nm.cancel(ID_ICONS + it) }
                nm.deleteNotificationChannel(CH_ICONS)
                nm.cancel(ID_LIVE)
                nm.cancel(ID_HUN)
                nm.cancel(ID_PROGRESS)
                nm.cancel(ID_GRP_CHILD_1)
                nm.cancel(ID_GRP_CHILD_2)
                nm.cancel(ID_GRP_CHILD_3)
                nm.cancel(ID_GRP_SUMMARY)
                runCatching { nm.deleteNotificationChannel(CH_LIVE) }
                runCatching { nm.deleteNotificationChannel(CH_HUN) }
            }
        }
    }

    companion object {
        private const val CH_ICONS = "verify_system_icons"
        private const val ID_ICONS = 25910
        private const val CH_LIVE = "verify_live_update"
        private const val CH_HUN = "verify_hun_high"
        private const val GRP_KEY = "dev.nonlog.colorosnative.VERIFY_GROUP"
        private const val ID_LIVE = 25801
        private const val ID_HUN = 25802
        private const val ID_PROGRESS = 25803
        private const val ID_GRP_SUMMARY = 25900
        private const val ID_GRP_CHILD_1 = 25901
        private const val ID_GRP_CHILD_2 = 25902
        private const val ID_GRP_CHILD_3 = 25903
    }
}
