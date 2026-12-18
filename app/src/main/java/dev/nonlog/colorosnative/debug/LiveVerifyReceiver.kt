package dev.nonlog.colorosnative.debug

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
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
            "clear" -> {
                nm.cancel(ID_LIVE)
                nm.cancel(ID_HUN)
                runCatching { nm.deleteNotificationChannel(CH_LIVE) }
                runCatching { nm.deleteNotificationChannel(CH_HUN) }
            }
        }
    }

    companion object {
        private const val CH_LIVE = "verify_live_update"
        private const val CH_HUN = "verify_hun_high"
        private const val ID_LIVE = 25801
        private const val ID_HUN = 25802
    }
}
