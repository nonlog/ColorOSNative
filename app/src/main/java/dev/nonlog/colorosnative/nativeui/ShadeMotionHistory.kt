package dev.nonlog.colorosnative.nativeui

import android.app.Activity
import android.app.Application
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Handler
import android.os.HandlerThread
import android.os.Looper
import android.os.Process
import android.os.SystemClock
import android.os.Trace
import java.util.concurrent.atomic.AtomicInteger
import android.view.Choreographer
import dev.nonlog.colorosnative.debug.ShadeReport

/** Main-thread progress and frame callbacks, with a watchdog active only during shade motion. */
internal object ShadeMotionHistory : Choreographer.FrameCallback {
    private const val SETTLE_MS = 120L
    private const val STALL_MS = 64L
    private val main = Looper.getMainLooper().thread
    private val skipStacks = dev.nonlog.colorosnative.xposed.ModuleRuntime.skipForStudy("stacks")
    private lateinit var worker: Handler
    private var start = 0L
    private var startWall = 0L
    private var lastChange = 0L
    private var initialShade = 0f
    private var initialQs = 0f
    private var shade = 0f
    private var qs = 0f
    private var locked = false
    private var frames = 0
    private var gaps = 0
    private var peak = 0L
    private var peakAt = 0L
    private var cpuStart = 0L
    private var motionFrames = 0
    private var motionGaps = 0
    private var motionPeak = 0L
    private var motionPeakAt = 0L
    private var motionCpu = 0L
    private var firstFrameNs = 0L
    private var lastFrameNs = 0L
    private var motionEndNs = 0L
    private var motionId = 0
    private val samples = AtomicInteger()
    private var samplesBefore = 0
    private var tracing = false
    @Volatile private var sustained = false
    @Volatile private var heartbeat = 0L

    // Only the worker touches history. Cap both age and size, including stack samples.
    private val history = ArrayDeque<Pair<Long, String>>()
    private var lastSample = 0L
    private var watchdogPending = false

    fun install(app: Application) {
        if (::worker.isInitialized) return
        val handler = Handler(HandlerThread("CN-ShadeHistory", Process.THREAD_PRIORITY_BACKGROUND).apply { start() }.looper)
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                if (intent.action != ShadeReport.ACTION || !isOrderedBroadcast) return
                val cutoff = SystemClock.elapsedRealtime() - ShadeReport.WINDOW_MS
                val report = buildString {
                    appendLine("SystemUI pid=${Process.myPid()} active=${heartbeat != 0L}")
                    for ((time, line) in history) if (time >= cutoff) appendLine(line)
                }
                setResult(Activity.RESULT_OK, report, null)
            }
        }
        val flags = if (Build.VERSION.SDK_INT >= 33) Context.RECEIVER_EXPORTED else 0
        app.registerReceiver(receiver, IntentFilter(ShadeReport.ACTION), ShadeReport.PERMISSION, handler, flags)
        worker = handler
    }

    private fun record(line: String) {
        if (history.size == 64) history.removeFirst()
        history.addLast(SystemClock.elapsedRealtime() to line)
    }

    private val watchdog = object : Runnable {
        override fun run() {
            val tick = heartbeat
            if (tick == 0L) {
                watchdogPending = false
                return
            }
            val now = SystemClock.uptimeMillis()
            // A sequence of 30–60ms frames can make QS unusable without a single 64ms stall.
            val threshold = if (sustained) 24L else STALL_MS
            if (now - tick >= threshold && now - lastSample >= 500L) {
                samples.incrementAndGet()
                val trace = main.stackTrace
                if (heartbeat == tick) {
                    lastSample = now
                    val stack = trace.take(18).joinToString(" <- ") { "${it.className}.${it.methodName}:${it.lineNumber}" }
                    record("${System.currentTimeMillis()} mainGapMs=${now - tick} ${stack.take(1800)}")
                }
            }
            worker.postDelayed(this, if (sustained) 16L else STALL_MS / 2)
        }
    }

    fun changed(panel: Float, grid: Float, lockedShade: Boolean = locked) {
        if (!::worker.isInitialized || Thread.currentThread() !== main) return
        locked = lockedShade
        if (panel == shade && grid == qs) return
        val now = SystemClock.uptimeMillis()
        if (heartbeat == 0L) {
            start = now
            startWall = System.currentTimeMillis()
            cpuStart = SystemClock.currentThreadTimeMillis()
            samplesBefore = samples.get()
            motionId++
            tracing = Trace.isEnabled()
            if (tracing) Trace.beginAsyncSection("CN#ShadeMotion", motionId)
            firstFrameNs = 0L
            lastFrameNs = 0L
            initialShade = shade
            initialQs = qs
            frames = 0
            gaps = 0
            sustained = false
            peak = 0L
            peakAt = 0L
            heartbeat = now
            if (!skipStacks) worker.post {
                if (!watchdogPending) {
                    watchdogPending = true
                    worker.postDelayed(watchdog, STALL_MS)
                }
            }
            Choreographer.getInstance().postFrameCallback(this)
        }
        // Snapshot at the last actual progress update, before the 120ms settle tail.
        // Account for blocked time between the preceding frame and the update too.
        if (lastChange != now || frames != motionFrames || now == start) {
            motionFrames = frames
            motionGaps = gaps
            motionPeak = peak
            motionPeakAt = peakAt
            motionCpu = SystemClock.currentThreadTimeMillis() - cpuStart
            motionEndNs = lastFrameNs
        }
        lastChange = now
        shade = panel
        qs = grid
    }

    override fun doFrame(frameTimeNanos: Long) {
        val now = SystemClock.uptimeMillis()
        val gap = now - heartbeat
        if (frames == 0) firstFrameNs = frameTimeNanos
        lastFrameNs = frameTimeNanos
        frames++
        if (gap > 24) gaps++
        sustained = gaps >= 3 && gaps * 5 >= frames
        if (gap > peak) {
            peak = gap
            peakAt = now - start
        }
        if (now - lastChange < SETTLE_MS) {
            heartbeat = now
            Choreographer.getInstance().postFrameCallback(this)
            return
        }
        heartbeat = 0L
        if (tracing) Trace.endAsyncSection("CN#ShadeMotion", motionId)
        val summary = "$startWall uptimeMs=$start shade=$initialShade->$shade qs=$initialQs->$qs lockedShade=$locked " +
            "motionMs=${lastChange - start} observedMs=${now - start} frames=$frames gapsOver24ms=$gaps " +
            "peakGapMs=$peak peakEndOffsetMs=$peakAt mainCpuMs=${SystemClock.currentThreadTimeMillis() - cpuStart} " +
            "motionId=$motionId motionFrames=$motionFrames motionGapsOver24ms=$motionGaps " +
            "motionPeakGapMs=$motionPeak motionPeakEndOffsetMs=$motionPeakAt motionCpuMs=$motionCpu " +
            "firstFrameNs=$firstFrameNs lastMotionFrameNs=$motionEndNs lastFrameNs=$lastFrameNs " +
            "stackAttempts=${samples.get() - samplesBefore}"
        worker.post { record(summary) }
    }
}
