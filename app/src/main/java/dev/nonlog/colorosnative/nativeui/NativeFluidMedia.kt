package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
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
import android.graphics.BitmapFactory
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.media.MediaMetadata
import android.media.session.MediaController
import android.media.session.MediaSessionManager
import android.media.session.PlaybackState as AndroidPlaybackState
import android.net.Uri
import android.os.SystemClock
import android.text.TextUtils
import android.util.TypedValue
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.ViewOutlineProvider
import android.view.ViewTreeObserver
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.Reflect
import java.lang.reflect.Field
import java.lang.reflect.Method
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

    fun attachOrUpdate(content: ViewGroup, density: Float): Boolean {
        val mediaRoot = findBySimpleName(content, "MediaPlayerCardPageRootView") as? ViewGroup ?: return false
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
            }
        }
        if (overlay == null) {
            overlay = AospFloatingMediaOverlay(mediaRoot.context, mediaRoot).apply {
                tag = OVERLAY_TAG
            }
            mediaRoot.addView(
                overlay,
                FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT,
                ),
            )
        }
        overlay.bringToFront()
        overlay.refreshTheme()
        overlay.syncFromSource(force = true)
        return true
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

    private fun findBySimpleName(root: View, simpleName: String): View? {
        if (root.javaClass.simpleName == simpleName) return root
        if (root is ViewGroup) {
            for (i in 0 until root.childCount) {
                findBySimpleName(root.getChildAt(i), simpleName)?.let { return it }
            }
        }
        return null
    }

    private fun findByEntryName(root: View, entryName: String): View? {
        if (root.id != View.NO_ID && (root.id ushr 24) != 0) {
            val name = runCatching { root.resources.getResourceEntryName(root.id) }.getOrNull()
            if (name == entryName) return root
        }
        if (root is ViewGroup) {
            for (i in 0 until root.childCount) {
                findByEntryName(root.getChildAt(i), entryName)?.let { return it }
            }
        }
        return null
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
        private var lastTitle: CharSequence? = null
        private var lastArtist: CharSequence? = null
        private var lastPlaying: Boolean? = null
        private var lastArtBitmap: Bitmap? = null
        private var lastArtDrawable: Drawable? = null
        private var lastAppDrawable: Drawable? = null
        private var lastAudioCheckMs: Long = 0L
        private var lastOutputIsBt: Boolean? = null
        private var lastOutputLabel: String? = null
        private var lastSecondaryVisible: Boolean? = null
        private var lastSecondaryDrawable: Drawable? = null
        private var lastHighResBitmap: Bitmap? = null
        private var lastHighResKey: String? = null
        private var lastHighResUri: String? = null
        private var lastHighResCheckMs: Long = 0L
        private var syncQueued = false

        private val targetHeightPx = (176f * d).roundToInt()
        private val mediaOutline = NativeFluidCardHooker.roundRectOutline(28f * d)

        private val preDrawListener = ViewTreeObserver.OnPreDrawListener {
            // Re-hide any newly re-animated ColorOS child alpha
            for (i in 0 until sourceRoot.childCount) {
                val c = sourceRoot.getChildAt(i)
                if (c !== this && c.alpha != 0f) c.alpha = 0f
            }
            // Enforce consistent 28dp circular outline & suppress CardBackgroundView hardware blur
            // in case ColorOS's async SingleCardPage flow or CardView animation re-applies SmoothRoundRect/blur.
            enforceAncestorChrome()
            if (!syncQueued) {
                syncQueued = true
                post {
                    syncQueued = false
                    if (isAttachedToWindow) syncFromSource(force = false)
                }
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
                setPadding(dp(16f), dp(14f), dp(16f), dp(12f))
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
                setPadding(dp(10f), dp(5f), dp(12f), dp(5f))
                isClickable = true
                isFocusable = true
                addView(outputIconView, LinearLayout.LayoutParams(dp(15f), dp(15f)).apply {
                    marginEnd = dp(5f)
                })
                addView(outputLabelView, LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT))
                setOnClickListener { fireClick(srcBtnRight) }
            }
            headerRow.addView(outputChip, LinearLayout.LayoutParams(LayoutParams.WRAP_CONTENT, dp(28f)))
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
                    postDelayed({ if (isAttachedToWindow) syncFromSource(force = true) }, 80L)
                    postDelayed({ if (isAttachedToWindow) syncFromSource(force = true) }, 260L)
                }
            }
            middleRow.addView(playPauseBtn, LinearLayout.LayoutParams(dp(70f), dp(48f)))
            contentCol.addView(middleRow, LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, 0, 1f).apply {
                topMargin = dp(6f)
            })

            // 2c. Bottom Row: Prev | Squiggly SeekBar | Next | Optional Secondary Action
            val transportRow = LinearLayout(context).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }
            prevBtn = makeTransportButton(MediaVectorDrawable(MediaVectorDrawable.Glyph.PREV, Color.WHITE)) {
                fireClick(srcBtnPrev, srcBtnPrevContainer)
                postDelayed({ if (isAttachedToWindow) syncFromSource(force = true) }, 160L)
            }
            nextBtn = makeTransportButton(MediaVectorDrawable(MediaVectorDrawable.Glyph.NEXT, Color.WHITE)) {
                fireClick(srcBtnNext, srcBtnNextContainer)
                postDelayed({ if (isAttachedToWindow) syncFromSource(force = true) }, 160L)
            }
            secondaryBtn = makeTransportButton(null) {
                fireClick(srcBtnLeft)
            }.apply { visibility = View.GONE }

            seekBarView = AospSquigglySeekBarView(context) { seekEvent ->
                forwardSeekTouch(seekEvent)
            }

            transportRow.addView(prevBtn, LinearLayout.LayoutParams(dp(40f), dp(40f)))
            transportRow.addView(seekBarView, LinearLayout.LayoutParams(0, dp(36f), 1f).apply {
                marginStart = dp(4f)
                marginEnd = dp(4f)
            })
            transportRow.addView(nextBtn, LinearLayout.LayoutParams(dp(40f), dp(40f)))
            transportRow.addView(secondaryBtn, LinearLayout.LayoutParams(dp(40f), dp(40f)).apply {
                marginStart = dp(4f)
            })
            contentCol.addView(transportRow, LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, dp(42f)))

            // Tapping the card opens the media player app (same as tapping album art / header)
            setOnClickListener {
                fireClick(srcAlbumArt, srcHeader)
            }

            resolveSources()
            refreshTheme()
        }

        private fun makeTransportButton(glyph: Drawable?, onClick: () -> Unit): ImageView =
            ImageView(context).apply {
                scaleType = ImageView.ScaleType.FIT_CENTER
                val pad = dp(9f)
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

        override fun onAttachedToWindow() {
            super.onAttachedToWindow()
            sourceRoot.viewTreeObserver.addOnPreDrawListener(preDrawListener)
            syncFromSource(force = true)
        }

        override fun onDetachedFromWindow() {
            sourceRoot.viewTreeObserver.removeOnPreDrawListener(preDrawListener)
            super.onDetachedFromWindow()
        }

        private fun paletteCtx(): Context = AospPanelsBridge.hostApplicationContext() ?: context

        fun refreshTheme() {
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
            val playing = lastPlaying ?: true
            updatePlayPauseGlyph(playing, onContainerColor)
        }

        private fun resolveSources() {
            srcAlbumArt = findByEntryName(sourceRoot, "img_album_art")
            srcAppIcon = findByEntryName(sourceRoot, "img_top_right_icon")
            srcHeader = findByEntryName(sourceRoot, "header_container")
            srcTitleA = findByEntryName(sourceRoot, "title_text_a") as? TextView
            srcTitleB = findByEntryName(sourceRoot, "title_text_b") as? TextView
            srcArtistA = findByEntryName(sourceRoot, "content_text_a") as? TextView
            srcArtistB = findByEntryName(sourceRoot, "content_text_b") as? TextView
            srcSeekBar = findByEntryName(sourceRoot, "seekbar_progress")
            srcBtnPrev = findByEntryName(sourceRoot, "btn_prev")
            srcBtnPrevContainer = findByEntryName(sourceRoot, "btn_prev_container")
            srcBtnPlayPause = findByEntryName(sourceRoot, "btn_play_pause")
            srcBtnPlayPauseContainer = findByEntryName(sourceRoot, "btn_play_pause_container")
            srcBtnNext = findByEntryName(sourceRoot, "btn_next")
            srcBtnNextContainer = findByEntryName(sourceRoot, "btn_next_container")
            srcBtnLeft = findByEntryName(sourceRoot, "btn_left")
            srcBtnRight = findByEntryName(sourceRoot, "btn_right")
        }

        fun syncFromSource(force: Boolean) {
            if (srcAlbumArt == null || srcSeekBar == null) resolveSources()

            // 1. Metadata text
            val title = pickActiveText(srcTitleA, srcTitleB)
            val artist = pickActiveText(srcArtistA, srcArtistB)
            if (force || title != lastTitle) {
                lastTitle = title
                titleView.text = title
            }
            if (force || artist != lastArtist) {
                lastArtist = artist
                artistView.text = artist
                artistView.visibility = if (artist.isNullOrEmpty()) View.GONE else View.VISIBLE
            }

            // 2. Album art bitmap / drawable — prefer full-res MediaMetadata artwork over ColorOS's small thumbnail
            val thumbBmp = readAlbumBitmap(srcAlbumArt)
            val hiResBmp = resolveHighResAlbumBitmap(title?.toString(), artist?.toString(), force)
            val chosenBmp = pickSharperBitmap(hiResBmp, thumbBmp)
            val artDrw = if (chosenBmp == null) findFirstDrawable(srcAlbumArt) else null
            if (force || chosenBmp !== lastArtBitmap || artDrw !== lastArtDrawable) {
                lastArtBitmap = chosenBmp
                lastArtDrawable = artDrw
                artBgView.setArt(chosenBmp, artDrw)
            }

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
            val maxVal = (pb?.max ?: 100).coerceAtLeast(1)
            val curVal = (pb?.progress ?: 0).coerceIn(0, maxVal)
            seekBarView.updateState(
                fraction = curVal.toFloat() / maxVal.toFloat(),
                playing = playing,
                wavyEnabled = AospPanelsBridge.isMediaWaveformEnabled(),
            )

            // 5. Secondary action button (e.g. Heart/Favorite if shown by player)
            val secVis = srcBtnLeft != null && srcBtnLeft!!.visibility == View.VISIBLE && srcBtnLeft!!.width > 0
            val secDrw = if (secVis) findFirstDrawable(srcBtnLeft) else null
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

            // 6. Audio output device pill (rate-limited to every 1.2s)
            val now = SystemClock.uptimeMillis()
            if (force || now - lastAudioCheckMs > 1200L) {
                lastAudioCheckMs = now
                val (isBt, label) = resolveActiveAudioOutput()
                if (force || isBt != lastOutputIsBt || label != lastOutputLabel) {
                    lastOutputIsBt = isBt
                    lastOutputLabel = label
                    outputLabelView.text = label
                    val onContainerColor = runCatching {
                        paletteCtx().getColor(android.R.color.system_accent1_900)
                    }.getOrDefault(0xFF0E1F1C.toInt())
                    outputIconView.setImageDrawable(
                        MediaVectorDrawable(
                            if (isBt) MediaVectorDrawable.Glyph.HEADPHONES else MediaVectorDrawable.Glyph.SPEAKER,
                            onContainerColor,
                        ),
                    )
                }
            }
        }

        private fun updatePlayPauseGlyph(playing: Boolean, tint: Int) {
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
            return active(a) ?: active(b)
                ?: a?.text?.takeIf { it.isNotBlank() }
                ?: b?.text?.takeIf { it.isNotBlank() }
        }

        private fun pickSharperBitmap(a: Bitmap?, b: Bitmap?): Bitmap? {
            val validA = a?.takeIf { !it.isRecycled && it.width > 0 && it.height > 0 }
            val validB = b?.takeIf { !it.isRecycled && it.width > 0 && it.height > 0 }
            if (validA == null) return validB
            if (validB == null) return validA
            val areaA = validA.width.toLong() * validA.height.toLong()
            val areaB = validB.width.toLong() * validB.height.toLong()
            return if (areaA >= areaB) validA else validB
        }

        private fun resolveHighResAlbumBitmap(title: String?, artist: String?, force: Boolean): Bitmap? {
            val key = "${title.orEmpty().trim()}|${artist.orEmpty().trim()}"
            val now = SystemClock.uptimeMillis()
            val cached = lastHighResBitmap?.takeIf { !it.isRecycled && it.width > 0 }
            if (!force && key == lastHighResKey && cached != null && now - lastHighResCheckMs < 1500L) {
                return cached
            }
            if (!force && key == lastHighResKey && now - lastHighResCheckMs < 1200L) {
                return cached
            }
            lastHighResCheckMs = now
            val meta = findMatchingSessionMetadata(title, artist) ?: return cached
            val direct = pickSharperBitmap(
                pickSharperBitmap(
                    meta.getBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART),
                    meta.getBitmap(MediaMetadata.METADATA_KEY_ART),
                ),
                meta.description?.iconBitmap,
            )
            if (direct != null) {
                lastHighResKey = key
                lastHighResUri = null
                lastHighResBitmap = direct
                return direct
            }
            val uriStr = meta.getString(MediaMetadata.METADATA_KEY_ALBUM_ART_URI)
                ?: meta.getString(MediaMetadata.METADATA_KEY_ART_URI)
                ?: meta.getString(MediaMetadata.METADATA_KEY_DISPLAY_ICON_URI)
            if (!uriStr.isNullOrBlank() && (uriStr != lastHighResUri || key != lastHighResKey || cached == null)) {
                lastHighResKey = key
                lastHighResUri = uriStr
                decodeArtUriAsync(uriStr, key)
            }
            return lastHighResBitmap?.takeIf { !it.isRecycled && it.width > 0 }
        }

        private fun findMatchingSessionMetadata(title: String?, artist: String?): MediaMetadata? {
            val ctx = paletteCtx()
            val controllers: List<MediaController> = runCatching {
                val msm = ctx.getSystemService(MediaSessionManager::class.java) ?: return@runCatching emptyList()
                msm.getActiveSessions(null).orEmpty()
            }.getOrDefault(emptyList())
            if (controllers.isEmpty()) return null

            val normTitle = title?.trim()?.lowercase().orEmpty()
            val normArtist = artist?.trim()?.lowercase().orEmpty()
            var best: MediaMetadata? = null
            var bestScore = Int.MIN_VALUE
            for (c in controllers) {
                val m = c.metadata ?: continue
                var score = 0
                val mt = m.getString(MediaMetadata.METADATA_KEY_TITLE)?.trim()?.lowercase().orEmpty()
                val ma = (m.getString(MediaMetadata.METADATA_KEY_ARTIST)
                    ?: m.getString(MediaMetadata.METADATA_KEY_ALBUM_ARTIST))?.trim()?.lowercase().orEmpty()
                if (normTitle.isNotEmpty() && mt == normTitle) score += 100
                else if (normTitle.isNotEmpty() && mt.isNotEmpty() && (mt.contains(normTitle) || normTitle.contains(mt))) score += 50
                if (normArtist.isNotEmpty() && ma == normArtist) score += 40
                else if (normArtist.isNotEmpty() && ma.isNotEmpty() && (ma.contains(normArtist) || normArtist.contains(ma))) score += 20
                if (c.playbackState?.state == AndroidPlaybackState.STATE_PLAYING) score += 15
                if (m.getBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART) != null ||
                    m.getBitmap(MediaMetadata.METADATA_KEY_ART) != null
                ) score += 10
                if (score > bestScore) {
                    bestScore = score
                    best = m
                }
            }
            return best
        }

        private fun decodeArtUriAsync(uriStr: String, key: String) {
            val appCtx = paletteCtx().applicationContext ?: paletteCtx()
            Thread {
                val decoded = runCatching {
                    val uri = Uri.parse(uriStr)
                    if (uri.scheme != "content" && uri.scheme != "file") return@runCatching null
                    appCtx.contentResolver.openInputStream(uri)?.use { stream ->
                        BitmapFactory.decodeStream(stream)
                    }
                }.getOrNull()
                if (decoded != null && !decoded.isRecycled && decoded.width > 0 && decoded.height > 0) {
                    post {
                        if (isAttachedToWindow && lastHighResKey == key && lastHighResUri == uriStr) {
                            lastHighResBitmap = decoded
                            lastArtBitmap = decoded
                            lastArtDrawable = null
                            artBgView.setArt(decoded, null)
                        }
                    }
                }
            }.apply {
                isDaemon = true
                name = "CN-FluidArtDecode"
            }.start()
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
            return runCatching {
                val msm = context.getSystemService(MediaSessionManager::class.java)
                val sessions = msm?.getActiveSessions(null).orEmpty()
                sessions.any { it.playbackState?.state == AndroidPlaybackState.STATE_PLAYING }
            }.getOrDefault(AospPanelsBridge.isAnyMediaCurrentlyPlaying())
        }

        private fun resolveActiveAudioOutput(): Pair<Boolean, String> {
            return runCatching {
                val am = context.getSystemService(AudioManager::class.java)
                val devices = am?.getDevices(AudioManager.GET_DEVICES_OUTPUTS).orEmpty()
                val bt = devices.firstOrNull {
                    it.type == AudioDeviceInfo.TYPE_BLUETOOTH_A2DP ||
                        it.type == AudioDeviceInfo.TYPE_BLE_HEADSET ||
                        it.type == AudioDeviceInfo.TYPE_BLE_SPEAKER ||
                        it.type == AudioDeviceInfo.TYPE_HEARING_AID
                }
                if (bt != null) {
                    val name = bt.productName?.toString()?.trim().takeUnless { it.isNullOrEmpty() } ?: "Bluetooth"
                    return@runCatching true to name
                }
                val wired = devices.firstOrNull {
                    it.type == AudioDeviceInfo.TYPE_WIRED_HEADSET ||
                        it.type == AudioDeviceInfo.TYPE_WIRED_HEADPHONES ||
                        it.type == AudioDeviceInfo.TYPE_USB_HEADSET
                }
                if (wired != null) {
                    val name = wired.productName?.toString()?.trim().takeUnless { it.isNullOrEmpty() } ?: "Headphones"
                    return@runCatching true to name
                }
                val isZh = context.resources.configuration.locales[0]?.language == "zh"
                false to if (isZh) "扬声器" else "Speaker"
            }.getOrDefault(false to "Speaker")
        }

        private fun forwardSeekTouch(event: MotionEvent) {
            val orig = srcSeekBar ?: return
            if (orig.width <= 0 || orig.height <= 0 || seekBarView.width <= 0) return
            val frac = (event.x / seekBarView.width.toFloat()).coerceIn(0f, 1f)
            val usable = (orig.width - orig.paddingLeft - orig.paddingRight).coerceAtLeast(1)
            val mappedX = orig.paddingLeft + frac * usable
            val mappedY = orig.height * 0.5f
            val copy = MotionEvent.obtain(event)
            try {
                copy.setLocation(mappedX, mappedY)
                orig.dispatchTouchEvent(copy)
            } finally {
                copy.recycle()
            }
            if (event.actionMasked == MotionEvent.ACTION_UP || event.actionMasked == MotionEvent.ACTION_CANCEL) {
                postDelayed({ if (isAttachedToWindow) syncFromSource(force = true) }, 120L)
            }
        }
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
        private val onSeekTouch: (MotionEvent) -> Unit,
    ) : View(context) {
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
                    onSeekTouch(event)
                    return true
                }
                MotionEvent.ACTION_MOVE -> {
                    updateTouchFraction(event.x)
                    onSeekTouch(event)
                    return true
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    updateTouchFraction(event.x)
                    onSeekTouch(event)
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
