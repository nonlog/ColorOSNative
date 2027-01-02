package dev.nonlog.colorosnative.debug

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.util.Log
import android.widget.Toast
import dev.nonlog.colorosnative.BuildConfig
import dev.nonlog.colorosnative.R
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean

internal object ShadeReport {
    const val ACTION = "dev.nonlog.colorosnative.SHADE_HISTORY"
    const val PERMISSION = "dev.nonlog.colorosnative.permission.READ_SHADE_HISTORY"
    const val WINDOW_MS = 180_000L
}

/** A momentary QS action. Reports stay in the app sandbox; only the system can bind this service. */
class ShadeReportTile : TileService() {
    override fun onStartListening() {
        super.onStartListening()
        updateTile()
    }

    private fun updateTile() {
        qsTile?.apply {
            state = if (saving.get()) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
            label = getString(if (saving.get()) R.string.shade_report_saving else R.string.shade_report)
            updateTile()
        }
    }

    override fun onClick() {
        super.onClick()
        if (!saving.compareAndSet(false, true)) return
        val trigger = System.currentTimeMillis()
        val uptime = SystemClock.uptimeMillis()
        val app = applicationContext
        updateTile()
        val main = Handler(Looper.getMainLooper())
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                val history = resultData.takeIf { resultCode == Activity.RESULT_OK }
                Thread({
                    val result = runCatching { save(app, trigger, uptime, history) }.getOrElse {
                        Log.e(TAG, "Cannot save shade report", it)
                        R.string.shade_report_failed
                    }
                    main.post {
                        saving.set(false)
                        updateTile()
                        val time = SimpleDateFormat("HH:mm:ss", Locale.ROOT).format(Date(trigger))
                        Toast.makeText(app, app.getString(result, time), Toast.LENGTH_LONG).show()
                    }
                }, "CN-SaveShadeReport").start()
            }
        }
        // Include the tail of an expansion that finished just as the tile was tapped.
        main.postDelayed({
            app.sendOrderedBroadcast(
                Intent(ShadeReport.ACTION).setPackage("com.android.systemui").addFlags(Intent.FLAG_RECEIVER_FOREGROUND),
                null, receiver, main, Activity.RESULT_CANCELED, null, null,
            )
        }, 350L)
    }

    private fun save(app: Context, trigger: Long, uptime: Long, history: String?): Int {
        val dir = File(app.filesDir, "shade-reports").apply { mkdirs() }
        val stamp = SimpleDateFormat("yyyyMMdd-HHmmss-SSSZ", Locale.ROOT).format(Date(trigger))
        val file = File(dir, "$stamp.txt")
        val temp = File(dir, "capture.tmp")
        try {
            val system = captureSystem(dir, trigger)
            if (history == null && system == null) return R.string.shade_report_failed
            temp.bufferedWriter().use { out ->
                out.appendLine("ColorOSNative ${BuildConfig.VERSION_NAME} trigger=$stamp epochMs=$trigger uptimeMs=$uptime")
                out.appendLine("[Motion and main-thread samples: epoch ms, last 180s, up to 64 records]")
                out.appendLine("motion* ends at last progress update; unprefixed stats include settle tail. FrameNs: monotonic Choreographer callback times, not display frames. 0 = no callback yet.")
                out.appendLine(history ?: "No response from SystemUI motion recorder")
                out.appendLine(system ?: "System diagnostics unavailable; check root access")
            }
            check(temp.renameTo(file))
            dir.listFiles()?.filter { it.extension == "txt" }?.sortedByDescending { it.lastModified() }
                ?.drop(10)?.forEach { it.delete() }
            Log.i(TAG, "Saved ${file.name}, motion=${history != null}, system=${system != null}")
            return if (history != null && system != null) R.string.shade_report_saved else R.string.shade_report_partial
        } finally {
            temp.delete()
        }
    }

    private fun captureSystem(dir: File, trigger: Long): String? {
        // Only retain this process's timing warnings and the NotificationShade window. No notification dump.
        val since = (trigger - ShadeReport.WINDOW_MS) / 1000
        val command = """
            pid=${'$'}(pidof com.android.systemui) || exit 1
            echo "[NotificationShade gfxinfo: cumulative counters and latest frames in monotonic ns, pid=${'$'}pid; may not overlap motion. Match IntendedVsync to FrameNs.]"
            dumpsys -t 3 gfxinfo com.android.systemui framestats | awk '
              /^Window:/ { shade = ($2 == "NotificationShade") }
              shade && /^(Stats since|Total frames|Janky frames|[0-9]+th |Number |Flags,|[0-9]+,)/ { print }'
            echo '[SystemUI timing warnings: epoch seconds]'
            logcat -d --pid="${'$'}pid" -b main -b system -v epoch -s Looper:W Choreographer:I HWUI:I OpenGLRenderer:I FrameTracker:W InteractionJankMonitor:W | awk '
              $1 >= $since && /Slow dispatch|Slow delivery|Skipped [0-9]+ frames|Davey!|Missed .*frame|JankTracker/ { print substr($0,1,512) }' | tail -150
        """.trimIndent()
        val raw = File(dir, "system.tmp")
        return try {
            val process = ProcessBuilder("su", "-c", command).redirectOutput(raw)
                .redirectError(File("/dev/null")).start()
            if (!process.waitFor(8, TimeUnit.SECONDS)) {
                process.destroyForcibly()
                return null
            }
            if (process.exitValue() != 0 || raw.length() > 512_000) return null
            raw.readText().takeIf { it.contains("Total frames rendered:") }
        } catch (e: java.io.IOException) {
            Log.w(TAG, "System diagnostics unavailable", e)
            null
        } finally {
            raw.delete()
        }
    }

    private companion object {
        const val TAG = "CN-ShadeReport"
        val saving = AtomicBoolean()
    }
}
