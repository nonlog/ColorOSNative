package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.ImageDecoder
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PixelFormat
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.media.AudioDeviceCallback
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.media.MediaMetadata
import android.media.session.MediaController
import android.media.session.MediaSession
import android.media.session.MediaSessionManager
import android.media.session.PlaybackState as AndroidPlaybackState
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.HandlerThread
import android.os.Looper
import android.os.SystemClock
import android.text.TextUtils
import android.util.TypedValue
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.ViewOutlineProvider
import android.view.ViewTreeObserver
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.Reflect
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit
import kotlin.math.max
import kotlin.math.roundToInt

/**
 * Renders the floating MediaLiveAlert (`MediaPlayerCardPageRootView`) with an AOSP Android 17
 * full-art media player facade (full-bleed album art + dark scrim, top-left app icon, top-right
 * audio output chip, left metadata + right M3 Expressive 72x48dp play/pause button, and bottom
 * transport bar with animated SquigglyProgress waveform seekbar) while keeping every real plugin
 * view intact underneath (`alpha = 0f`) to preserve session binding, clicks, seeking, and dismissal.
 */
internal object NativeFluidMedia {
    private const val OVERLAY_TAG = "colorosnative_aosp_media_overlay"

    fun attachOrUpdate(content: ViewGroup, mediaRoot: ViewGroup, density: Float, token: MediaSession.Token?) {
        val radius = 28f * density
        val targetHeightPx = (176f * density).roundToInt() // Matches AOSP 17 QS media card (704px @ 640dpi)
        val outline = NativeFluidCardHooker.roundRectOutline(radius)
        content.background = null
        content.foreground = null
        // Match QS media card height (176dp) and unify circular M3 outlines across CardView wrappers
        enforceHeight(mediaRoot, targetHeightPx)
        var cur: View? = mediaRoot
        while (cur != null) {
            if (cur !== mediaRoot) {
                val lp = cur.layoutParams
                if (lp != null && lp.height > 0 && lp.height < targetHeightPx) {
                    lp.height = ViewGroup.LayoutParams.WRAP_CONTENT
                    cur.layoutParams = lp
                }
            }
            if (cur === mediaRoot || cur === content || cur.javaClass.simpleName == "CardView") {
                if (cur !== mediaRoot) {
                    cur.background = null
                    cur.foreground = null
                }
                cur.outlineProvider = outline
                cur.clipToOutline = true
                cur.invalidateOutline()
            } else {
                cur.outlineProvider = ViewOutlineProvider.BOUNDS
                cur.clipToOutline = false
            }
            if (cur.javaClass.simpleName == "CardView") break
            cur = cur.parent as? View
        }
        mediaRoot.background = GradientDrawable().apply {
            cornerRadius = radius
            setColor((AospPanelsBridge.hostApplicationContext() ?: content.context).getColor(android.R.color.system_neutral1_900))
        }
        mediaRoot.outlineProvider = outline
        mediaRoot.clipToOutline = true

        var overlay = mediaRoot.findViewWithTag<AospFloatingMediaOverlay>(OVERLAY_TAG)
        // Hide original ColorOS media children visually without removing or GONE-ing them so
        // MediaPlayerSection & vs0 keep updating album art, text, progress, and playback state.
        for (i in 0 until mediaRoot.childCount) {
            val child = mediaRoot.getChildAt(i)
            if (child !== overlay) {
                child.alpha = 0f
                child.importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS
            }
        }
        if (overlay == null) {
            overlay = AospFloatingMediaOverlay(mediaRoot.context, mediaRoot, token).apply {
                tag = OVERLAY_TAG
            }
            mediaRoot.addView(
                overlay,
                FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT,
                ),
            )
        } else {
            if (mediaRoot.getChildAt(mediaRoot.childCount - 1) !== overlay) overlay.bringToFront()
            overlay.bind(token)
        }
    }

    private fun enforceHeight(view: View, targetHeightPx: Int) {
        if (view.minimumHeight != targetHeightPx) {
            view.minimumHeight = targetHeightPx
        }
        val lp = view.layoutParams
        if (lp != null && lp.height != targetHeightPx) {
            lp.height = targetHeightPx
            view.layoutParams = lp
        }
    }

    private val main = Handler(Looper.getMainLooper())
    private val overlays = mutableSetOf<AospFloatingMediaOverlay>()
    private var monitor: SessionMonitor? = null

    private data class ArtKey(
        val token: MediaSession.Token,
        val mediaId: String?,
        val title: String,
        val artist: String,
        val album: String?,
        val uri: String?,
    )

    private data class Session(
        val key: ArtKey,
        val displayTitle: String?,
        val subtitle: String?,
        val bitmap: Bitmap?,
        val playing: Boolean,
    ) {
        fun matches(title: String, artist: String): Boolean =
            title.isNotEmpty() && (key.title.equals(title, true) || displayTitle.equals(title, true)) &&
                (artist.isEmpty() || key.artist.equals(artist, true) || subtitle.equals(artist, true) ||
                    (key.artist.isEmpty() && subtitle.isNullOrEmpty()))
    }

    // All controller calls and listener registration run on one looper, never on a drawing path.
    // A shade row and a floating card share the same subscriptions until the last overlay detaches.
    private class SessionMonitor(private val context: Context) {
        private val thread = HandlerThread("CN-FluidSessions").apply { start() }
        private val worker = Handler(thread.looper)
        private val entries = mutableMapOf<MediaSession.Token, Entry>()
        private var manager: MediaSessionManager? = null
        private var audio: AudioManager? = null
        private var closed = false
        private val changes = MediaSessionManager.OnActiveSessionsChangedListener { controllers ->
            if (!closed) updateControllers(controllers.orEmpty())
        }
        private val devices = object : AudioDeviceCallback() {
            override fun onAudioDevicesAdded(addedDevices: Array<out AudioDeviceInfo>) = updateOutput()
            override fun onAudioDevicesRemoved(removedDevices: Array<out AudioDeviceInfo>) = updateOutput()
        }
        // Published and read only on the main looper.
        var sessions: List<Session> = emptyList()
            private set
        var output: Pair<Boolean, String>? = null
            private set

        fun start() {
            worker.post {
                manager = context.getSystemService(MediaSessionManager::class.java)
                manager?.let { service ->
                    runCatching { service.addOnActiveSessionsChangedListener(changes, null, worker) }
                    android.util.Log.i("CN-FrameStudy", "media seed " + Thread.currentThread().name)
                    updateControllers(runCatching { service.getActiveSessions(null) }.getOrNull().orEmpty())
                }
                audio = context.getSystemService(AudioManager::class.java)
                runCatching { audio?.registerAudioDeviceCallback(devices, worker) }.onFailure { updateOutput() }
            }
        }

        fun stop() {
            worker.post {
                closed = true
                android.util.Log.i("CN-FrameStudy", "media detach")
                runCatching { manager?.removeOnActiveSessionsChangedListener(changes) }
                runCatching { audio?.unregisterAudioDeviceCallback(devices) }
                entries.values.forEach { it.release() }
                entries.clear()
                thread.quitSafely()
            }
        }

        private fun updateOutput() {
            if (closed) return
            val result = resolveActiveAudioOutput(context)
            main.post {
                if (monitor === this && output != result) {
                    output = result
                    overlays.forEach { it.updateOutput(result) }
                }
            }
        }

        private inner class Entry(private val controller: MediaController) : MediaController.Callback() {
            private val token = controller.sessionToken
            var session: Session
                private set

            init {
                runCatching { controller.registerCallback(this, worker) }
                val playing = runCatching { controller.playbackState?.state }.getOrNull() == AndroidPlaybackState.STATE_PLAYING
                session = snapshot(runCatching { controller.metadata }.getOrNull(), playing)
            }

            fun release() {
                runCatching { controller.unregisterCallback(this) }
            }

            private fun snapshot(meta: MediaMetadata?, playing: Boolean): Session {
                fun text(key: String) = meta?.getString(key)?.trim()?.takeIf { it.isNotEmpty() }
                val displayTitle = text(MediaMetadata.METADATA_KEY_DISPLAY_TITLE)
                val subtitle = text(MediaMetadata.METADATA_KEY_DISPLAY_SUBTITLE)
                val key = ArtKey(
                    token, text(MediaMetadata.METADATA_KEY_MEDIA_ID),
                    text(MediaMetadata.METADATA_KEY_TITLE) ?: displayTitle.orEmpty(),
                    text(MediaMetadata.METADATA_KEY_ARTIST) ?: text(MediaMetadata.METADATA_KEY_ALBUM_ARTIST) ?: subtitle.orEmpty(),
                    text(MediaMetadata.METADATA_KEY_ALBUM),
                    text(MediaMetadata.METADATA_KEY_ALBUM_ART_URI) ?: text(MediaMetadata.METADATA_KEY_ART_URI)
                        ?: text(MediaMetadata.METADATA_KEY_DISPLAY_ICON_URI),
                )
                val bitmap = pickSharperBitmap(
                    pickSharperBitmap(meta?.getBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART), meta?.getBitmap(MediaMetadata.METADATA_KEY_ART)),
                    meta?.getBitmap(MediaMetadata.METADATA_KEY_DISPLAY_ICON),
                )
                return Session(key, displayTitle, subtitle, bitmap, playing)
            }

            override fun onMetadataChanged(metadata: MediaMetadata?) {
                if (entries[token] !== this) return
                session = snapshot(metadata, session.playing)
                publish()
            }

            override fun onPlaybackStateChanged(state: AndroidPlaybackState?) {
                val current = session
                val playing = state?.state == AndroidPlaybackState.STATE_PLAYING
                if (entries[token] !== this || current.playing == playing) return
                session = current.copy(playing = playing)
                publish()
            }

            override fun onSessionDestroyed() {
                if (entries[token] !== this) return
                entries.remove(token)
                release()
                publish()
            }
        }

        private fun updateControllers(controllers: List<MediaController>) {
            val iterator = entries.iterator()
            while (iterator.hasNext()) {
                val entry = iterator.next()
                if (controllers.none { it.sessionToken == entry.key }) {
                    iterator.remove()
                    entry.value.release()
                }
            }
            for (controller in controllers) entries.getOrPut(controller.sessionToken) { Entry(controller) }
            publish()
        }

        private fun publish() {
            val snapshot = entries.values.map { it.session }
            main.post {
                if (monitor !== this || sessions == snapshot) return@post
                sessions = snapshot
                overlays.forEach { it.syncFromSource(force = false) }
            }
        }
    }

    private val decoder = ThreadPoolExecutor(
        1, 1, 20L, TimeUnit.SECONDS, LinkedBlockingQueue<Runnable>(),
        java.util.concurrent.ThreadFactory { work -> Thread(work, "CN-FluidArtDecode").apply { isDaemon = true } },
    ).apply { allowCoreThreadTimeOut(true) }
    private val pending = mutableMapOf<ArtKey, Decode>()

    // Only the main thread owns subscribers. Removing the last one invalidates even A -> B -> A
    // with an identical URI, without retaining a detached overlay in the worker's message queue.
    private class Decode(val key: ArtKey, val context: Context, val width: Int, val height: Int) : Runnable {
        val subscribers = mutableSetOf<AospFloatingMediaOverlay>()

        fun unsubscribe(view: AospFloatingMediaOverlay) {
            if (subscribers.remove(view) && subscribers.isEmpty()) {
                pending.remove(key)
                decoder.remove(this)
            }
        }

        override fun run() {
            val bitmap = runCatching {
                val uri = Uri.parse(key.uri ?: return@runCatching null)
                if (uri.scheme != "content" && uri.scheme != "file") return@runCatching null
                val source = ImageDecoder.createSource(context.contentResolver, uri)
                ImageDecoder.decodeBitmap(source) { image, info, _ ->
                    val w = info.size.width
                    val h = info.size.height
                    val cropScale = max(width.toFloat() / w, height.toFloat() / h)
                    val scale = minOf(1f, cropScale, 2048f / max(w, h))
                    if (scale < 1f) image.setTargetSize(max(1, (w * scale).roundToInt()), max(1, (h * scale).roundToInt()))
                }
            }.getOrNull()
            main.post {
                if (pending[key] !== this) return@post
                pending.remove(key)
                for (view in subscribers) view.onDecoded(this, bitmap)
            }
        }
    }

    private fun pickSharperBitmap(a: Bitmap?, b: Bitmap?): Bitmap? {
        if (a == null || a.isRecycled) return b?.takeUnless { it.isRecycled }
        if (b == null || b.isRecycled) return a
        return if (a.width.toLong() * a.height >= b.width.toLong() * b.height) a else b
    }

    private fun fireClick(primary: View?, fallback: View? = null) {
        when {
            primary != null && primary.hasOnClickListeners() -> primary.performClick()
            fallback != null && fallback.hasOnClickListeners() -> fallback.performClick()
            primary != null -> primary.performClick()
            else -> fallback?.performClick()
        }
    }

    private class AospFloatingMediaOverlay(
        context: Context,
        private val sourceRoot: ViewGroup,
        private var boundToken: MediaSession.Token?,
    ) : FrameLayout(context) {
        private val d = context.resources.displayMetrics.density
        private fun dp(v: Float): Int = (v * d).roundToInt()

        // Cached source plugin views
        private var srcAlbumArt: View? = null
        private var srcAppIcon: View? = null
        private var srcHeader: View? = null
        private var srcTitleA: TextView? = null
        private var srcTitleB: TextView? = null
        private var srcArtistA: TextView? = null
        private var srcArtistB: TextView? = null
        private var srcSeekBar: View? = null
        private var srcBtnPrev: View? = null
        private var srcBtnPrevContainer: View? = null
        private var srcBtnPlayPause: View? = null
        private var srcBtnPlayPauseContainer: View? = null
        private var srcBtnNext: View? = null
        private var srcBtnNextContainer: View? = null
        private var srcBtnLeft: View? = null
        private var srcBtnRight: View? = null

        private var albumBitmapField: Field? = null
        private var albumBitmapFieldResolved = false
        private var playbackStateMethod: Method? = null
        private var playbackStateMethodResolved = false

        // AOSP UI Views
        private val artBgView: FullArtBackdropView
        private val appIconView: ImageView
        private val outputChip: LinearLayout
        private val outputIconView: ImageView
        private val outputLabelView: TextView
        private val titleView: TextView
        private val artistView: TextView
        private val playPauseBtn: FrameLayout
        private val playPauseBg: GradientDrawable
        private val playPauseIcon: ImageView
        private val prevBtn: ImageView
        private val nextBtn: ImageView
        private val secondaryBtn: ImageView
        private val seekBarView: AospSquigglySeekBarView

        // Change tracking to avoid redundant allocations on preDraw
        private var lastTitle: String? = null
        private var lastArtist: String? = null
        private var lastPlaying: Boolean? = null
        private var lastArtBitmap: Bitmap? = null
        private var lastArtDrawable: Drawable? = null
        private var lastAppDrawable: Drawable? = null
        private var lastSecondaryVisible: Boolean? = null
        private var lastSecondaryDrawable: Drawable? = null
        private var snapshots: List<Session>? = null
        private var selected: Session? = null
        private var request: Decode? = null
        private var decodedArt: Bitmap? = null
        private var triedUri = false
        private var previousThumb: Bitmap? = null
        private var previousDrawable: Drawable? = null
        private var staleThumb: Bitmap? = null
        private var staleDrawable: Drawable? = null
        private var syncQueued = false
        private var lastSync = 0L
        private val sync = Runnable {
            syncQueued = false
            if (isAttachedToWindow) syncFromSource(force = false)
        }
        private val zh get() = resources.configuration.locales[0]?.language == "zh"
        private val layoutListener = ViewTreeObserver.OnGlobalLayoutListener {
            if (sourcesChanged()) resolveSources()
            enforceAncestorChrome()
        }

        private val targetHeightPx = (176f * d).roundToInt()
        private val mediaOutline = NativeFluidCardHooker.roundRectOutline(28f * d)

        private val preDrawListener = ViewTreeObserver.OnPreDrawListener {
            if (!isShown) return@OnPreDrawListener true
            // Re-hide any newly re-animated ColorOS child alpha
            for (i in 0 until sourceRoot.childCount) {
                val c = sourceRoot.getChildAt(i)
                if (c !== this && c.alpha != 0f) c.alpha = 0f
            }
            // The waveform invalidates each frame. Queue one trailing update even for the final
            // paused frame, but clear a previous track immediately when the plugin swaps text.
            if (!TextUtils.equals(lastTitle, pickActiveText(srcTitleA, srcTitleB)) ||
                !TextUtils.equals(lastArtist, pickActiveText(srcArtistA, srcArtistB))) {
                syncFromSource(force = false)
            } else if (!syncQueued) {
                syncQueued = true
                postDelayed(sync, (lastSync + 100L - SystemClock.uptimeMillis()).coerceAtLeast(0L))
            }
            true
        }

        private fun enforceAncestorChrome() {
            enforceHeight(sourceRoot, targetHeightPx)
            if (sourceRoot.outlineProvider !== mediaOutline) {
                sourceRoot.outlineProvider = mediaOutline
                sourceRoot.clipToOutline = true
                sourceRoot.invalidateOutline()
            }
            var cur = sourceRoot.parent as? ViewGroup
            var depth = 0
            while (cur != null && depth < 6) {
                val simple = cur.javaClass.simpleName
                if (simple == "CardView") {
                    for (i in 0 until cur.childCount) {
                        val sibling = cur.getChildAt(i)
                        val sibName = sibling.javaClass.simpleName
                        if (sibName == "CardBackgroundView" || sibName == "CardGradientOverlayView") {
                            if (sibling.visibility != View.GONE || sibling.background != null || sibling.alpha != 0f) {
                                NativeFluidCardHooker.disableFloatingCardBgView(sibling)
                            }
                        }
                    }
                    if (cur.background != null) cur.background = null
                    if (cur.foreground != null) cur.foreground = null
                    if (cur.outlineProvider !== mediaOutline) {
                        cur.outlineProvider = mediaOutline
                        cur.invalidateOutline()
                    }
                    if (!cur.clipToOutline) cur.clipToOutline = true
                    break
                } else {
                    if (cur.foreground != null) cur.foreground = null
                    if (cur.clipToOutline && cur.outlineProvider !== mediaOutline) {
                        cur.outlineProvider = mediaOutline
                        cur.invalidateOutline()
                    }
                }
                cur = cur.parent as? ViewGroup
                depth++
            }
        }

        init {
            isClickable = true
            isFocusable = true
            outlineProvider = mediaOutline
            clipToOutline = true

            // 1. Full-bleed album art + AOSP dark gradient scrim
            artBgView = FullArtBackdropView(context)
            addView(artBgView, LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT))

            // 2. Foreground column (matches Android 17 MediaKt 176dp CardForegroundContent proportions)
            val contentCol = LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(16f), dp(4f), dp(16f), dp(8f))
            }
            addView(contentCol, LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT))

            // 2a. Header Row: Top-left App Icon + Top-right Output Switcher Pill
            val headerRow = LinearLayout(context).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }
            appIconView = ImageView(context).apply {
                scaleType = ImageView.ScaleType.FIT_CENTER
                outlineProvider = object : ViewOutlineProvider() {
                    override fun getOutline(view: View, outline: android.graphics.Outline) {
                        outline.setOval(0, 0, view.width, view.height)
                    }
                }
                clipToOutline = true
            }
            headerRow.addView(appIconView, LinearLayout.LayoutParams(dp(24f), dp(24f)))
            headerRow.addView(View(context), LinearLayout.LayoutParams(0, 1, 1f))

            outputIconView = ImageView(context).apply {
                scaleType = ImageView.ScaleType.FIT_CENTER
            }
            outputLabelView = TextView(context).apply {
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f)
                typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                isSingleLine = true
                ellipsize = TextUtils.TruncateAt.END
                maxWidth = dp(132f)
            }
            outputChip = LinearLayout(context).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(10f), 0, dp(12f), 0)
                isDuplicateParentStateEnabled = true
                importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS
                addView(outputIconView, LinearLayout.LayoutParams(dp(15f), dp(15f)).apply {
                    marginEnd = dp(5f)
                })
                addView(outputLabelView, LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT))
            }
            val outputTarget = FrameLayout(context).apply {
                isFocusable = true
                minimumWidth = dp(48f)
                setOnClickListener { fireClick(srcBtnRight) }
                outputChip.minimumHeight = dp(28f)
                addView(outputChip, LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT, Gravity.CENTER))
            }
            headerRow.addView(outputTarget, LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, dp(48f)))
            contentCol.addView(headerRow, LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT))

            // 2b. Middle Row: Title + Artist (left) & M3 Expressive 72x48dp Play/Pause (right)
            val middleRow = LinearLayout(context).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }
            val metaCol = LinearLayout(context).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER_VERTICAL
            }
            titleView = TextView(context).apply {
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
                typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                setTextColor(Color.WHITE)
                isSingleLine = true
                ellipsize = TextUtils.TruncateAt.END
            }
            artistView = TextView(context).apply {
                setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f)
                typeface = Typeface.create("sans-serif", Typeface.NORMAL)
                setTextColor(0xD9FFFFFF.toInt())
                isSingleLine = true
                ellipsize = TextUtils.TruncateAt.END
            }
            metaCol.addView(titleView, LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT))
            metaCol.addView(artistView, LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT).apply {
                topMargin = dp(2f)
            })
            middleRow.addView(metaCol, LinearLayout.LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f).apply {
                marginEnd = dp(12f)
            })

            playPauseBg = GradientDrawable().apply {
                cornerRadius = 16f * d
            }
            playPauseIcon = ImageView(context).apply {
                scaleType = ImageView.ScaleType.FIT_CENTER
            }
            playPauseBtn = FrameLayout(context).apply {
                isClickable = true
                isFocusable = true
                background = RippleDrawable(ColorStateList.valueOf(0x28000000), playPauseBg, null)
                addView(playPauseIcon, LayoutParams(dp(24f), dp(24f), Gravity.CENTER))
                setOnClickListener {
                    fireClick(srcBtnPlayPause, srcBtnPlayPauseContainer)
                    scheduleSync(80L)
                }
            }
            middleRow.addView(playPauseBtn, LinearLayout.LayoutParams(dp(70f), dp(48f)))
            contentCol.addView(middleRow, LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, 0, 1f))

            // 2c. Bottom Row: Prev | Squiggly SeekBar | Next | Optional Secondary Action
            val transportRow = LinearLayout(context).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }
            prevBtn = makeTransportButton(MediaVectorDrawable(MediaVectorDrawable.Glyph.PREV, Color.WHITE)) {
                fireClick(srcBtnPrev, srcBtnPrevContainer)
                scheduleSync(160L)
            }
            nextBtn = makeTransportButton(MediaVectorDrawable(MediaVectorDrawable.Glyph.NEXT, Color.WHITE)) {
                fireClick(srcBtnNext, srcBtnNextContainer)
                scheduleSync(160L)
            }
            secondaryBtn = makeTransportButton(null) {
                fireClick(srcBtnLeft)
            }.apply { visibility = View.GONE }

            seekBarView = AospSquigglySeekBarView(context, ::forwardSeekTouch)

            transportRow.addView(prevBtn, LinearLayout.LayoutParams(dp(48f), dp(48f)))
            transportRow.addView(seekBarView, LinearLayout.LayoutParams(0, dp(48f), 1f))
            transportRow.addView(nextBtn, LinearLayout.LayoutParams(dp(48f), dp(48f)))
            transportRow.addView(secondaryBtn, LinearLayout.LayoutParams(dp(48f), dp(48f)))
            contentCol.addView(transportRow, LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, dp(48f)))

            // Tapping the card opens the media player app (same as tapping album art / header)
            setOnClickListener {
                fireClick(srcAlbumArt, srcHeader)
            }

        }

        private fun makeTransportButton(glyph: Drawable?, onClick: () -> Unit): ImageView =
            ImageView(context).apply {
                scaleType = ImageView.ScaleType.FIT_CENTER
                val pad = dp(13f)
                setPadding(pad, pad, pad, pad)
                setImageDrawable(glyph)
                isClickable = true
                isFocusable = true
                background = RippleDrawable(
                    ColorStateList.valueOf(0x38FFFFFF),
                    null,
                    GradientDrawable().apply {
                        shape = GradientDrawable.OVAL
                        setColor(Color.WHITE)
                    },
                )
                setOnClickListener { onClick() }
            }

        private fun scheduleSync(delay: Long) {
            removeCallbacks(sync)
            syncQueued = true
            postDelayed(sync, delay)
        }

        fun bind(token: MediaSession.Token?) {
            if (boundToken != token) {
                staleThumb = previousThumb
                staleDrawable = previousDrawable
                clearRequest()
            }
            boundToken = token
            snapshots = null
            resolveSources()
            refreshTheme()
            syncFromSource(force = true)
        }

        override fun onAttachedToWindow() {
            super.onAttachedToWindow()
            viewTreeObserver.addOnPreDrawListener(preDrawListener)
            viewTreeObserver.addOnGlobalLayoutListener(layoutListener)
            overlays.add(this)
            if (monitor == null) {
                monitor = SessionMonitor(paletteCtx().applicationContext ?: paletteCtx()).also { it.start() }
            }
            bind(boundToken)
        }

        override fun onDetachedFromWindow() {
            viewTreeObserver.removeOnPreDrawListener(preDrawListener)
            viewTreeObserver.removeOnGlobalLayoutListener(layoutListener)
            removeCallbacks(sync)
            syncQueued = false
            overlays.remove(this)
            if (overlays.isEmpty()) {
                monitor?.stop()
                monitor = null
            }
            clearRequest()
            snapshots = null
            selected = null
            previousThumb = null
            previousDrawable = null
            staleThumb = null
            staleDrawable = null
            lastArtBitmap = null
            lastArtDrawable = null
            artBgView.setArt(null, null)
            super.onDetachedFromWindow()
        }

        private fun paletteCtx(): Context = AospPanelsBridge.hostApplicationContext() ?: context

        private fun refreshTheme() {
            prevBtn.contentDescription = if (zh) "上一首" else "Previous track"
            nextBtn.contentDescription = if (zh) "下一首" else "Next track"
            seekBarView.contentDescription = if (zh) "播放进度" else "Playback position"
            val pCtx = paletteCtx()
            val containerColor = runCatching {
                pCtx.getColor(android.R.color.system_accent1_100)
            }.getOrDefault(0xFFE4EEEC.toInt())
            val onContainerColor = runCatching {
                pCtx.getColor(android.R.color.system_accent1_900)
            }.getOrDefault(0xFF0E1F1C.toInt())
            val fallbackStart = runCatching {
                pCtx.getColor(android.R.color.system_neutral1_800)
            }.getOrDefault(0xFF232B2A.toInt())
            val fallbackEnd = runCatching {
                pCtx.getColor(android.R.color.system_neutral1_900)
            }.getOrDefault(0xFF141818.toInt())

            artBgView.setFallbackColors(fallbackStart, fallbackEnd)
            playPauseBg.setColor(containerColor)
            val chipBg = GradientDrawable().apply {
                cornerRadius = 14f * d
                setColor(Color.argb(235, Color.red(containerColor), Color.green(containerColor), Color.blue(containerColor)))
            }
            outputChip.background = RippleDrawable(ColorStateList.valueOf(0x28000000), chipBg, null)
            outputLabelView.setTextColor(onContainerColor)
            outputIconView.imageTintList = ColorStateList.valueOf(onContainerColor)
            updateOutput(monitor?.output ?: (false to if (zh) "扬声器" else "Speaker"))
        }

        private val sources = HashMap<String, View>()
        private val sourceGroups = ArrayList<ViewGroup>()
        private var groupSizes = IntArray(0)

        private fun sourcesChanged(): Boolean {
            for (i in sourceGroups.indices) {
                val group = sourceGroups[i]
                if (group.childCount != groupSizes[i] || !group.isAttachedToWindow) return true
            }
            return sources.values.any { !it.isAttachedToWindow }
        }

        private fun resolveSources() {
            // Resource names belong to the plugin APK. Index one pass per binding, excluding our
            // own subtree, rather than restarting DFS for each missing optional control.
            sources.clear()
            sourceGroups.clear()
            fun index(view: View) {
                if (view === this) return
                if (view.id != View.NO_ID && view.id ushr 24 != 0) {
                    val name = runCatching { view.resources.getResourceEntryName(view.id) }.getOrNull()
                    if (name != null) sources.putIfAbsent(name, view)
                }
                if (view is ViewGroup) {
                    sourceGroups.add(view)
                    for (i in 0 until view.childCount) index(view.getChildAt(i))
                }
            }
            index(sourceRoot)
            groupSizes = IntArray(sourceGroups.size) { sourceGroups[it].childCount }
            for (i in 0 until sourceRoot.childCount) {
                val child = sourceRoot.getChildAt(i)
                if (child !== this) child.importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS
            }
            srcAlbumArt = sources["img_album_art"]
            srcAppIcon = sources["img_top_right_icon"]
            srcHeader = sources["header_container"]
            srcTitleA = sources["title_text_a"] as? TextView
            srcTitleB = sources["title_text_b"] as? TextView
            srcArtistA = sources["content_text_a"] as? TextView
            srcArtistB = sources["content_text_b"] as? TextView
            srcSeekBar = sources["seekbar_progress"]
            seekBarView.source = srcSeekBar as? ProgressBar
            srcBtnPrev = sources["btn_prev"]
            srcBtnPrevContainer = sources["btn_prev_container"]
            srcBtnPlayPause = sources["btn_play_pause"]
            srcBtnPlayPauseContainer = sources["btn_play_pause_container"]
            srcBtnNext = sources["btn_next"]
            srcBtnNextContainer = sources["btn_next_container"]
            srcBtnLeft = sources["btn_left"]
            srcBtnRight = sources["btn_right"]
            albumBitmapFieldResolved = false
            playbackStateMethodResolved = false
        }

        fun syncFromSource(force: Boolean) {
            lastSync = SystemClock.uptimeMillis()
            val title = pickActiveText(srcTitleA, srcTitleB)
            val artist = pickActiveText(srcArtistA, srcArtistB)
            val changed = !TextUtils.equals(lastTitle, title) || !TextUtils.equals(lastArtist, artist)
            if (changed || force) {
                lastTitle = title?.toString()
                lastArtist = artist?.toString()
                titleView.text = title
                artistView.text = artist
                artistView.visibility = if (artist.isNullOrEmpty()) View.GONE else View.VISIBLE
            }
            syncArt(changed)

            // 3. Top-left app icon
            val appDrw = findFirstDrawable(srcAppIcon)
            if (force || appDrw !== lastAppDrawable) {
                lastAppDrawable = appDrw
                if (appDrw != null) {
                    appIconView.setImageDrawable(appDrw.constantState?.newDrawable(resources)?.mutate() ?: appDrw)
                    appIconView.visibility = View.VISIBLE
                } else {
                    appIconView.setImageDrawable(MediaVectorDrawable(MediaVectorDrawable.Glyph.MUSIC_NOTE, Color.WHITE))
                    appIconView.visibility = View.VISIBLE
                }
            }

            // 4. Playback state & progress
            val playing = resolveIsPlaying()
            if (force || playing != lastPlaying) {
                lastPlaying = playing
                val onContainerColor = runCatching {
                    paletteCtx().getColor(android.R.color.system_accent1_900)
                }.getOrDefault(0xFF0E1F1C.toInt())
                updatePlayPauseGlyph(playing, onContainerColor)
            }
            val pb = srcSeekBar as? ProgressBar
            val minVal = pb?.min ?: 0
            val span = ((pb?.max ?: 100) - minVal).coerceAtLeast(1)
            seekBarView.updateState(
                fraction = ((pb?.progress ?: 0) - minVal).toFloat() / span,
                playing = playing,
                wavyEnabled = AospPanelsBridge.isMediaWaveformEnabled(),
            )

            // 5. Secondary action button (e.g. Heart/Favorite if shown by player)
            val secVis = srcBtnLeft != null && srcBtnLeft!!.visibility == View.VISIBLE && srcBtnLeft!!.width > 0
            val secDrw = if (secVis) findFirstDrawable(srcBtnLeft) else null
            if (secVis) {
                val label = actionDescription(srcBtnLeft)
                    ?: if (zh) "更多播放操作" else "Additional playback action"
                if (!TextUtils.equals(secondaryBtn.contentDescription, label)) secondaryBtn.contentDescription = label
            }
            if (force || secVis != lastSecondaryVisible || secDrw !== lastSecondaryDrawable) {
                lastSecondaryVisible = secVis
                lastSecondaryDrawable = secDrw
                if (secVis && secDrw != null) {
                    val copy = secDrw.constantState?.newDrawable(resources)?.mutate() ?: secDrw
                    copy.colorFilter = PorterDuffColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN)
                    secondaryBtn.setImageDrawable(copy)
                    secondaryBtn.visibility = View.VISIBLE
                } else {
                    secondaryBtn.visibility = View.GONE
                }
            }

        }

        fun updateOutput(output: Pair<Boolean, String>) {
            val (headphones, label) = output
            outputLabelView.text = label
            (outputChip.parent as View).contentDescription = if (zh) "切换音频输出，$label" else "Switch audio output, $label"
            outputIconView.setImageDrawable(MediaVectorDrawable(
                if (headphones) MediaVectorDrawable.Glyph.HEADPHONES else MediaVectorDrawable.Glyph.SPEAKER,
                outputLabelView.currentTextColor,
            ))
        }

        private fun updatePlayPauseGlyph(playing: Boolean, tint: Int) {
            playPauseBtn.contentDescription = when {
                playing -> if (zh) "暂停" else "Pause"
                else -> if (zh) "播放" else "Play"
            }
            playPauseBg.cornerRadius = (if (playing) 16f else 24f) * d
            playPauseIcon.setImageDrawable(
                MediaVectorDrawable(
                    if (playing) MediaVectorDrawable.Glyph.PAUSE else MediaVectorDrawable.Glyph.PLAY,
                    tint,
                ),
            )
        }

        private fun pickActiveText(a: TextView?, b: TextView?): CharSequence? {
            fun active(tv: TextView?): CharSequence? {
                if (tv == null || tv.visibility != View.VISIBLE || tv.alpha < 0.1f) return null
                val t = tv.text
                return if (t.isNullOrBlank()) null else t
            }
            // During the plugin's cross-fade neither label may yet exceed the alpha threshold.
            return active(a) ?: active(b)
                ?: a?.takeIf { it.visibility == View.VISIBLE }?.text?.takeIf { it.isNotBlank() }
                ?: b?.takeIf { it.visibility == View.VISIBLE }?.text?.takeIf { it.isNotBlank() }
        }

        private fun matchingSession(sessions: List<Session>): Session? {
            val title = lastTitle.orEmpty().trim()
            val artist = lastArtist.orEmpty().trim()
            var best: Session? = null
            var ambiguous = false
            for (session in sessions) {
                if (boundToken != null && session.key.token != boundToken) continue
                if (!session.matches(title, artist)) continue
                val current = best
                if (current == null || (session.playing && !current.playing)) {
                    best = session
                    ambiguous = false
                } else if (session.playing == current.playing) {
                    ambiguous = true
                }
            }
            // Never prefer an unrelated controller just because it has an image.
            if (ambiguous || (boundToken == null && best?.playing == false && sessions.any { it.playing })) return null
            return best
        }

        private fun clearRequest() {
            request?.unsubscribe(this)
            request = null
            decodedArt = null
            triedUri = false
        }

        fun onDecoded(source: Decode, bitmap: Bitmap?) {
            if (request !== source) return
            request = null
            decodedArt = bitmap
            // Re-read the plugin's live title first: it may have changed since the last pre-draw.
            syncFromSource(force = false)
        }

        private fun syncArt(textChanged: Boolean) {
            val sessions = monitor?.sessions.orEmpty()
            if (textChanged || snapshots !== sessions) {
                snapshots = sessions
                val old = selected
                selected = matchingSession(sessions)
                if (textChanged || selected?.key != old?.key) {
                    clearRequest()
                    // The plugin can replace its text one frame before its RotatableImageView.
                    // Do not let the old thumbnail reappear after the high-res image is cleared.
                    if (textChanged || old != null) {
                        staleThumb = previousThumb
                        staleDrawable = previousDrawable
                    }
                }
            }
            val session = selected
            val key = session?.key
            val thumb = readAlbumBitmap(srcAlbumArt)
            val drawable = if (thumb == null) findFirstDrawable(srcAlbumArt) else null
            previousThumb = thumb
            previousDrawable = drawable
            if (thumb !== staleThumb) staleThumb = null
            if (drawable !== staleDrawable) staleDrawable = null
            val direct = pickSharperBitmap(session?.bitmap, if (thumb !== staleThumb) thumb else null)
            val chosen = pickSharperBitmap(decodedArt, direct)
            val fallback = if (chosen == null && drawable !== staleDrawable) drawable else null
            if (chosen !== lastArtBitmap || fallback !== lastArtDrawable) {
                lastArtBitmap = chosen
                lastArtDrawable = fallback
                artBgView.setArt(chosen, fallback)
            }
            // triedUri represents both an in-flight and a completed (possibly empty) result.
            // Neither a play/pause refresh nor a repeated metadata object invalidates it.
            if (key?.uri == null || triedUri || width <= 0 || height <= 0 || !isShown) return
            if (direct != null && direct.width >= width && direct.height >= height) return
            triedUri = true
            val work = pending[key] ?: Decode(key, paletteCtx().applicationContext ?: paletteCtx(), width, height).also {
                pending[key] = it
                decoder.execute(it)
            }
            work.subscribers.add(this)
            request = work
        }

        private fun readAlbumBitmap(view: View?): Bitmap? {
            if (view == null) return null
            if (!albumBitmapFieldResolved) {
                albumBitmapFieldResolved = true
                albumBitmapField = runCatching {
                    // RotatableImageView stores current album art in a Bitmap field (f21148m)
                    var cur: Class<*>? = view.javaClass
                    var found: Field? = null
                    while (cur != null && cur != View::class.java && found == null) {
                        found = cur.declaredFields.firstOrNull { it.type == Bitmap::class.java }
                            ?.apply { isAccessible = true }
                        cur = cur.superclass
                    }
                    found
                }.getOrNull()
            }
            val direct = runCatching { albumBitmapField?.get(view) as? Bitmap }.getOrNull()
            if (direct != null && !direct.isRecycled && direct.width > 0 && direct.height > 0) return direct
            val iv = view as? ImageView ?: return null
            return (iv.drawable as? BitmapDrawable)?.bitmap?.takeIf { !it.isRecycled && it.width > 0 }
        }

        private fun actionDescription(view: View?): CharSequence? {
            if (view == null || view.visibility != View.VISIBLE) return null
            view.contentDescription?.takeUnless { it.isBlank() }?.let { return it }
            if (view is ViewGroup) {
                for (i in 0 until view.childCount) actionDescription(view.getChildAt(i))?.let { return it }
            }
            return null
        }

        private fun findFirstDrawable(view: View?): Drawable? {
            if (view == null) return null
            if (view is ImageView) {
                val drw = view.drawable
                if (drw != null && drw.intrinsicWidth != 0) return drw
            }
            if (view is ViewGroup) {
                for (i in 0 until view.childCount) {
                    findFirstDrawable(view.getChildAt(i))?.let { return it }
                }
            }
            return null
        }

        private fun resolveIsPlaying(): Boolean {
            val sb = srcSeekBar
            if (sb != null) {
                if (!playbackStateMethodResolved) {
                    playbackStateMethodResolved = true
                    playbackStateMethod = runCatching {
                        Reflect.findMethodExact(sb.javaClass, "getPlaybackState")
                    }.getOrNull()
                }
                val stateName = runCatching { playbackStateMethod?.invoke(sb)?.toString() }.getOrNull()
                if (stateName == "PLAYING") return true
                if (stateName == "PAUSED" || stateName == "IDLE") return false
            }
            val sessions = snapshots.orEmpty()
            return selected?.playing ?: if (boundToken != null) {
                sessions.firstOrNull { it.key.token == boundToken }?.playing == true
            } else {
                sessions.singleOrNull()?.playing == true
            }
        }

        private fun forwardSeekTouch(event: MotionEvent, fraction: Float) {
            val orig = srcSeekBar ?: return
            if (orig.width <= 0 || orig.height <= 0) return
            val usable = (orig.width - orig.paddingLeft - orig.paddingRight).coerceAtLeast(1)
            val position = if (orig.layoutDirection == LAYOUT_DIRECTION_RTL) 1f - fraction else fraction
            val copy = MotionEvent.obtain(event)
            try {
                copy.setLocation(orig.paddingLeft + position * usable, orig.height * 0.5f)
                orig.dispatchTouchEvent(copy)
            } finally {
                copy.recycle()
            }
            if (event.actionMasked == MotionEvent.ACTION_UP || event.actionMasked == MotionEvent.ACTION_CANCEL) {
                scheduleSync(120L)
            }
        }
    }

    private fun resolveActiveAudioOutput(context: Context): Pair<Boolean, String> {
        val devices = runCatching {
            context.getSystemService(AudioManager::class.java)?.getDevices(AudioManager.GET_DEVICES_OUTPUTS)
        }.getOrNull().orEmpty()
        val bt = devices.firstOrNull {
            it.type == AudioDeviceInfo.TYPE_BLUETOOTH_A2DP || it.type == AudioDeviceInfo.TYPE_BLE_HEADSET ||
                it.type == AudioDeviceInfo.TYPE_BLE_SPEAKER || it.type == AudioDeviceInfo.TYPE_HEARING_AID
        }
        if (bt != null) return true to (bt.productName?.toString()?.trim()?.takeIf { it.isNotEmpty() } ?: "Bluetooth")
        val wired = devices.firstOrNull {
            it.type == AudioDeviceInfo.TYPE_WIRED_HEADSET || it.type == AudioDeviceInfo.TYPE_WIRED_HEADPHONES ||
                it.type == AudioDeviceInfo.TYPE_USB_HEADSET
        }
        val zh = context.resources.configuration.locales[0]?.language == "zh"
        if (wired != null) {
            val name = wired.productName?.toString()?.trim()?.takeIf { it.isNotEmpty() }
            return true to (name ?: if (zh) "耳机" else "Headphones")
        }
        return false to if (zh) "扬声器" else "Speaker"
    }

    /** Full-bleed CENTER_CROP album art with AOSP Android 17 dark scrim gradient. */
    private class FullArtBackdropView(context: Context) : View(context) {
        private var bitmap: Bitmap? = null
        private var drawable: Drawable? = null
        private var fallbackStart: Int = 0xFF232B2A.toInt()
        private var fallbackEnd: Int = 0xFF141818.toInt()
        private val imgPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        private val fallbackPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        private val scrimPaint = Paint(Paint.ANTI_ALIAS_FLAG)
        private val matrix = Matrix()
        private var lastW = 0
        private var lastH = 0

        fun setFallbackColors(start: Int, end: Int) {
            if (fallbackStart != start || fallbackEnd != end) {
                fallbackStart = start
                fallbackEnd = end
                lastW = 0
                invalidate()
            }
        }

        fun setArt(bmp: Bitmap?, drw: Drawable?) {
            bitmap = bmp
            drawable = drw
            invalidate()
        }

        private fun ensureShaders(w: Int, h: Int) {
            if (w == lastW && h == lastH) return
            lastW = w
            lastH = h
            fallbackPaint.shader = LinearGradient(
                0f, 0f, w.toFloat(), h.toFloat(),
                fallbackStart, fallbackEnd,
                Shader.TileMode.CLAMP,
            )
            // Rich AOSP-style dark tonal scrim: darkens edges & text side while letting cover art glow through
            scrimPaint.shader = LinearGradient(
                0f, 0f, 0f, h.toFloat(),
                intArrayOf(0xAD0D1111.toInt(), 0x8A0D1111.toInt(), 0xC40D1111.toInt()),
                floatArrayOf(0f, 0.48f, 1f),
                Shader.TileMode.CLAMP,
            )
        }

        override fun onDraw(canvas: Canvas) {
            val w = width
            val h = height
            if (w <= 0 || h <= 0) return
            ensureShaders(w, h)
            canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fallbackPaint)

            val bmp = bitmap?.takeIf { !it.isRecycled && it.width > 0 && it.height > 0 }
            if (bmp != null) {
                val scale = max(w.toFloat() / bmp.width.toFloat(), h.toFloat() / bmp.height.toFloat())
                val dx = (w - bmp.width * scale) * 0.5f
                val dy = (h - bmp.height * scale) * 0.5f
                matrix.setScale(scale, scale)
                matrix.postTranslate(dx, dy)
                canvas.drawBitmap(bmp, matrix, imgPaint)
                canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), scrimPaint)
                return
            }

            val drw = drawable
            if (drw != null) {
                val dw = drw.intrinsicWidth
                val dh = drw.intrinsicHeight
                if (dw > 0 && dh > 0) {
                    val scale = max(w.toFloat() / dw.toFloat(), h.toFloat() / dh.toFloat())
                    val sw = (dw * scale).roundToInt()
                    val sh = (dh * scale).roundToInt()
                    val left = (w - sw) / 2
                    val top = (h - sh) / 2
                    drw.setBounds(left, top, left + sw, top + sh)
                } else {
                    drw.setBounds(0, 0, w, h)
                }
                drw.draw(canvas)
                canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), scrimPaint)
            }
        }
    }

    /** Native AOSP SquigglyProgress-style animated media waveform seekbar. */
    private class AospSquigglySeekBarView(
        context: Context,
        private val onSeekTouch: (MotionEvent, Float) -> Unit,
    ) : View(context) {
        var source: ProgressBar? = null

        init {
            isFocusable = true
            importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_YES
        }

        override fun getAccessibilityClassName(): CharSequence = android.widget.SeekBar::class.java.name

        override fun onInitializeAccessibilityNodeInfo(info: AccessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(info)
            val bar = source ?: return
            if (bar.isIndeterminate || bar.max <= bar.min) return
            info.rangeInfo = AccessibilityNodeInfo.RangeInfo(
                AccessibilityNodeInfo.RangeInfo.RANGE_TYPE_INT, bar.min.toFloat(), bar.max.toFloat(), bar.progress.toFloat(),
            )
            info.isEnabled = bar.isEnabled
            if (!bar.isEnabled) return
            info.isScrollable = true
            info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS)
            if (bar.progress < bar.max) info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD)
            if (bar.progress > bar.min) info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD)
        }

        override fun performAccessibilityAction(action: Int, arguments: Bundle?): Boolean {
            if (action == AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS.id ||
                action == AccessibilityNodeInfo.ACTION_SCROLL_FORWARD || action == AccessibilityNodeInfo.ACTION_SCROLL_BACKWARD) {
                val bar = source ?: return false
                if (!bar.isEnabled || bar.isIndeterminate || bar.max <= bar.min) return false
                if (!bar.performAccessibilityAction(action, arguments)) return false
                progressFraction = (bar.progress - bar.min).toFloat() / (bar.max - bar.min)
                invalidate()
                return true
            }
            return super.performAccessibilityAction(action, arguments)
        }
        private val d = context.resources.displayMetrics.density
        private val wavePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeWidth = 3f * d
            color = Color.WHITE
        }
        private val trackPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeWidth = 2.8f * d
            color = 0x5CFFFFFF
        }
        private val thumbPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = Color.WHITE
        }
        private val path = Path()
        private val thumbRect = RectF()
        private var progressFraction = 0f
        private var isPlaying = false
        private var wavyEnabled = true
        private var tracking = false
        private var phase = 0f
        private var lastFrameMs = 0L
        private var animPosted = false

        private val waveLength = 22f * d
        private val waveAmplitude = 2.7f * d
        private val phaseSpeed = 24f * d
        private val thumbW = 4f * d
        private val thumbH = 16f * d
        private val padX = 6f * d

        override fun onDetachedFromWindow() {
            removeCallbacks(tick)
            tracking = false
            animPosted = false
            lastFrameMs = 0L
            super.onDetachedFromWindow()
        }

        private val tick = Runnable {
            animPosted = false
            if (isAttachedToWindow && isShown && isPlaying && wavyEnabled) {
                invalidate()
            }
        }

        fun updateState(fraction: Float, playing: Boolean, wavyEnabled: Boolean) {
            val changed = (!tracking && fraction != progressFraction) ||
                playing != isPlaying ||
                wavyEnabled != this.wavyEnabled
            if (!tracking) progressFraction = fraction.coerceIn(0f, 1f)
            this.isPlaying = playing
            this.wavyEnabled = wavyEnabled
            if (changed) invalidate()
        }

        override fun onTouchEvent(event: MotionEvent): Boolean {
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    parent?.requestDisallowInterceptTouchEvent(true)
                    tracking = true
                    updateTouchFraction(event.x)
                    onSeekTouch(event, progressFraction)
                    return true
                }
                MotionEvent.ACTION_MOVE -> {
                    updateTouchFraction(event.x)
                    onSeekTouch(event, progressFraction)
                    return true
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    updateTouchFraction(event.x)
                    onSeekTouch(event, progressFraction)
                    tracking = false
                    parent?.requestDisallowInterceptTouchEvent(false)
                    return true
                }
            }
            return super.onTouchEvent(event)
        }

        private fun updateTouchFraction(x: Float) {
            val span = (width - padX * 2f).coerceAtLeast(1f)
            progressFraction = ((x - padX) / span).coerceIn(0f, 1f)
            invalidate()
        }

        override fun onDraw(canvas: Canvas) {
            val w = width.toFloat()
            val h = height.toFloat()
            if (w <= padX * 2f || h <= 0f) return
            val cy = h * 0.5f
            val startX = padX
            val endX = w - padX
            val span = endX - startX
            val thumbX = startX + span * progressFraction

            val shouldAnimate = isPlaying && wavyEnabled
            if (shouldAnimate) {
                val now = SystemClock.uptimeMillis()
                if (lastFrameMs > 0L) {
                    val dt = ((now - lastFrameMs).coerceIn(0L, 64L)) / 1000f
                    phase = (phase + dt * phaseSpeed) % waveLength
                }
                lastFrameMs = now
                if (!animPosted && isAttachedToWindow && isShown) {
                    animPosted = true
                    postOnAnimation(tick)
                }
            } else {
                lastFrameMs = 0L
            }

            // Remaining inactive track (with M3 gap after thumb)
            val trackStart = (thumbX + thumbW * 0.5f + 5f * d).coerceAtMost(endX)
            if (trackStart < endX) {
                canvas.drawLine(trackStart, cy, endX, cy, trackPaint)
            }

            // Active played track (squiggly wave when playing, clean line when paused)
            val waveEnd = (thumbX - thumbW * 0.5f - 4f * d).coerceAtLeast(startX)
            if (waveEnd > startX) {
                if (shouldAnimate) {
                    path.rewind()
                    val halfWave = waveLength * 0.5f
                    var x = startX - phase - halfWave
                    var sign = 1f
                    fun ampAt(px: Float): Float {
                        val fadeStart = (waveEnd - waveLength).coerceAtLeast(startX)
                        val t = if (px >= fadeStart && waveEnd > fadeStart) {
                            1f - ((px - fadeStart) / (waveEnd - fadeStart)).coerceIn(0f, 1f)
                        } else 1f
                        return waveAmplitude * t
                    }
                    path.moveTo(x, cy + sign * ampAt(x))
                    while (x < waveEnd + halfWave) {
                        val nextX = x + halfWave
                        val midX = x + halfWave * 0.5f
                        val y0 = cy + sign * ampAt(x)
                        sign = -sign
                        val y1 = cy + sign * ampAt(nextX)
                        path.cubicTo(midX, y0, midX, y1, nextX, y1)
                        x = nextX
                    }
                    val save = canvas.save()
                    canvas.clipRect(startX - wavePaint.strokeWidth, 0f, waveEnd, h)
                    canvas.drawPath(path, wavePaint)
                    canvas.restoreToCount(save)
                } else {
                    canvas.drawLine(startX, cy, waveEnd, cy, wavePaint)
                }
            }

            // Vertical M3 pill thumb (4dp x 16dp)
            thumbRect.set(
                thumbX - thumbW * 0.5f,
                cy - thumbH * 0.5f,
                thumbX + thumbW * 0.5f,
                cy + thumbH * 0.5f,
            )
            canvas.drawRoundRect(thumbRect, thumbW * 0.5f, thumbW * 0.5f, thumbPaint)
        }
    }

    /** Crisp vector Material glyphs so buttons never depend on ColorOS Lottie themes. */
    private class MediaVectorDrawable(
        private val glyph: Glyph,
        color: Int,
    ) : Drawable() {
        enum class Glyph { PLAY, PAUSE, PREV, NEXT, SPEAKER, HEADPHONES, MUSIC_NOTE }

        private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            this.color = color
        }
        private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            this.color = color
        }
        private val path = Path()
        private val rect = RectF()

        override fun draw(canvas: Canvas) {
            val b = bounds
            val s = minOf(b.width(), b.height()).toFloat()
            if (s <= 0f) return
            val cx = b.exactCenterX()
            val cy = b.exactCenterY()
            val u = s / 24f

            when (glyph) {
                Glyph.PLAY -> {
                    path.rewind()
                    path.moveTo(cx - 4.5f * u, cy - 7f * u)
                    path.lineTo(cx + 7.5f * u, cy)
                    path.lineTo(cx - 4.5f * u, cy + 7f * u)
                    path.close()
                    canvas.drawPath(path, fillPaint)
                }
                Glyph.PAUSE -> {
                    val barW = 3.6f * u
                    val barH = 13.2f * u
                    val gap = 2.4f * u
                    val r = 1.2f * u
                    rect.set(cx - gap - barW, cy - barH * 0.5f, cx - gap, cy + barH * 0.5f)
                    canvas.drawRoundRect(rect, r, r, fillPaint)
                    rect.set(cx + gap, cy - barH * 0.5f, cx + gap + barW, cy + barH * 0.5f)
                    canvas.drawRoundRect(rect, r, r, fillPaint)
                }
                Glyph.PREV -> {
                    rect.set(cx - 7f * u, cy - 6.5f * u, cx - 4.8f * u, cy + 6.5f * u)
                    canvas.drawRoundRect(rect, 1f * u, 1f * u, fillPaint)
                    path.rewind()
                    path.moveTo(cx - 3.5f * u, cy)
                    path.lineTo(cx + 6.5f * u, cy - 6.5f * u)
                    path.lineTo(cx + 6.5f * u, cy + 6.5f * u)
                    path.close()
                    canvas.drawPath(path, fillPaint)
                }
                Glyph.NEXT -> {
                    path.rewind()
                    path.moveTo(cx - 6.5f * u, cy - 6.5f * u)
                    path.lineTo(cx + 3.5f * u, cy)
                    path.lineTo(cx - 6.5f * u, cy + 6.5f * u)
                    path.close()
                    canvas.drawPath(path, fillPaint)
                    rect.set(cx + 4.8f * u, cy - 6.5f * u, cx + 7f * u, cy + 6.5f * u)
                    canvas.drawRoundRect(rect, 1f * u, 1f * u, fillPaint)
                }
                Glyph.SPEAKER -> {
                    // Output broadcast waves + speaker dot (matches AOSP output switcher glyph)
                    strokePaint.strokeWidth = 1.8f * u
                    canvas.drawCircle(cx, cy + 0.5f * u, 2.2f * u, fillPaint)
                    rect.set(cx - 5.2f * u, cy - 4.7f * u, cx + 5.2f * u, cy + 5.7f * u)
                    canvas.drawArc(rect, 150f, 240f, false, strokePaint)
                    rect.set(cx - 8.6f * u, cy - 8.1f * u, cx + 8.6f * u, cy + 9.1f * u)
                    canvas.drawArc(rect, 145f, 250f, false, strokePaint)
                    path.rewind()
                    path.moveTo(cx - 3.2f * u, cy + 8.2f * u)
                    path.lineTo(cx, cy + 4.2f * u)
                    path.lineTo(cx + 3.2f * u, cy + 8.2f * u)
                    path.close()
                    canvas.drawPath(path, fillPaint)
                }
                Glyph.HEADPHONES -> {
                    strokePaint.strokeWidth = 2f * u
                    rect.set(cx - 7.5f * u, cy - 7.5f * u, cx + 7.5f * u, cy + 7.5f * u)
                    canvas.drawArc(rect, 180f, 180f, false, strokePaint)
                    rect.set(cx - 8.5f * u, cy, cx - 4.5f * u, cy + 7.5f * u)
                    canvas.drawRoundRect(rect, 2f * u, 2f * u, fillPaint)
                    rect.set(cx + 4.5f * u, cy, cx + 8.5f * u, cy + 7.5f * u)
                    canvas.drawRoundRect(rect, 2f * u, 2f * u, fillPaint)
                }
                Glyph.MUSIC_NOTE -> {
                    strokePaint.strokeWidth = 2f * u
                    canvas.drawCircle(cx - 3f * u, cy + 4.5f * u, 3.2f * u, fillPaint)
                    canvas.drawLine(cx - 0.5f * u, cy + 4.5f * u, cx - 0.5f * u, cy - 6.5f * u, strokePaint)
                    canvas.drawLine(cx - 0.5f * u, cy - 6.5f * u, cx + 5.5f * u, cy - 4.5f * u, strokePaint)
                }
            }
        }

        override fun setAlpha(alpha: Int) {
            fillPaint.alpha = alpha
            strokePaint.alpha = alpha
        }

        override fun setColorFilter(colorFilter: ColorFilter?) {
            fillPaint.colorFilter = colorFilter
            strokePaint.colorFilter = colorFilter
        }

        @Deprecated("Deprecated in Java")
        override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
    }
}
