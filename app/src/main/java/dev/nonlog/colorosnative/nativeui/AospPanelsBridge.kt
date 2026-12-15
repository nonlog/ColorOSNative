package dev.nonlog.colorosnative.nativeui

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.Rect
import android.graphics.Typeface
import android.graphics.Xfermode
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.LayerDrawable
import android.graphics.drawable.RippleDrawable
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.text.format.DateFormat
import android.view.MotionEvent
import android.view.View
import android.view.ViewConfiguration
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.TextClock
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import io.github.libxposed.api.XposedModule
import java.lang.ref.WeakReference
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.util.Collections
import java.util.Locale
import java.util.WeakHashMap
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.roundToInt

/**
 * Bridge, Android 17 M3 Expressive visual policy, and crash-hardening layer for the integrated
 * AOSP Panels engine (`dev.oos.nativepanels.*`):
 * - AOSP Quick Settings (`QSFragmentCompose` + combined header, brightness, media, footer & detail sheets)
 * - AOSP Notification Cards (Shade + Lockscreen + Heads-Up Banner, 1:1 `marble` `NotificationBackgroundView`
 *   `SRC_OVER` `25dp` `BackgroundBlurDrawable` frosted glass with 1px-inset uniform-corner `BlurRegion`
 *   decomposition, touch ripple & magnetic swipe corner sync)
 * - AOSP Status Bar Battery (`HomeBatteryHook` + `HomeStatusBattery` neighbor-aware non-overlapping slot geometry)
 * - AOSP Notification Channels long-press sheet & Optional Host Hooks (Bluetooth details, Permissions)
 */
object AospPanelsBridge {
    private const val TAG = "ColorOSNative-Panels"
    private val loggedWarnings = ConcurrentHashMap.newKeySet<String>()

    // Authentic marble (Evolution X 12.4 Android 17) SurfaceEffectColors constants:
    // system_surface_effect_1_dark  = #8a111417 (alpha = 0x8A = 138, RGB = #111417)
    // system_surface_effect_1_light = #8af8f9fe (alpha = 0x8A = 138, RGB = #F8F9FE)
    private const val MARBLE_SURFACE_EFFECT_1_DARK = -0x75EEEC00 or 0x17 // 0x8A111417
    private const val MARBLE_SURFACE_EFFECT_1_LIGHT = -0x75070602        // 0x8AF8F9FE
    private const val MARBLE_KEYGUARD_FROST_RGB_DARK = 0x12171B
    private const val MARBLE_QS_EFFECT2_RGB_DARK = 0x93A2B0
    private const val MARBLE_QS_EFFECT2_RGB_LIGHT = 0x1B2026

    private val PRESSED_ENABLED_STATE = intArrayOf(
        android.R.attr.state_enabled,
        android.R.attr.state_pressed,
    )
    private val IDLE_ENABLED_STATE = intArrayOf(
        android.R.attr.state_enabled,
    )

    internal data class CardTouchState(
        var localX: Float = 0f,
        var localY: Float = 0f,
        var downX: Float = 0f,
        var downY: Float = 0f,
        var pressed: Boolean = false,
        var suppressed: Boolean = false,
    )

    /**
     * Composite drawable placed at layer 0 of `NotificationCards$Card.art` when frosted blur is active:
     * 1. Renders hardware `BackgroundBlurDrawable` (`color = TRANSPARENT`, `radius = 25dp`, `xfermode = null`
     *    [`SRC_OVER`], matching `marble` `NotificationBackgroundView.java` lines 65-72 so it NEVER punches
     *    `PorterDuff.Mode.SRC` alpha=0 holes through `ShadeBackdrop` / `NotificationStackScrim`).
     * 2. Splits asymmetric cards (`28dp` outer vs `4dp` grouped inner) into 1 or 2 **uniform-corner**
     *    `BlurRegion`s (`TL == TR == BL == BR`) inset by `1px` inside `base` so ColorOS 17 SurfaceFlinger
     *    never falls back to sharp 90-degree blur rectangles and zero 1px halo leaks outside card corners.
     * 3. Clamps `RenderNode` blur positions strictly to `Canvas.clipRect` (`updateClipBounds`).
     * 4. Draws `base` (`GradientDrawable`) once on top with `marble` `surfaceEffect1` frosted glass tint.
     */
    private class CardBlurCompositeDrawable(
        val viewRoot: Any,
        val primaryBlur: Drawable,
        val secondaryBlur: Drawable,
        var base: GradientDrawable,
        val attachListener: View.OnAttachStateChangeListener,
    ) : Drawable() {
        private var targetRadiusPx: Int = 0
        private var fillTintColor: Int = Color.TRANSPARENT
        private var topRadius: Float = 0f
        private var bottomRadius: Float = 0f
        private var drawableAlpha: Int = 255
        private var hasExplicitClip: Boolean = false
        private val clipBoundsRect = Rect()
        private var primaryActive: Boolean = false
        private var secondaryActive: Boolean = false

        fun configure(
            baseDrawable: GradientDrawable,
            radiusPx: Int,
            surfaceEffectColor: Int,
            radii: FloatArray?,
        ) {
            base = baseDrawable
            targetRadiusPx = radiusPx
            fillTintColor = surfaceEffectColor
            if (radii != null && radii.size >= 8) {
                topRadius = maxOf(radii[0], radii[2]).coerceAtLeast(0f)
                bottomRadius = maxOf(radii[4], radii[6]).coerceAtLeast(0f)
                base.cornerRadii = radii
            }
            applyBaseTint()
            syncGeometry()
        }

        fun updateClipBounds(left: Int, top: Int, right: Int, bottom: Int) {
            hasExplicitClip = true
            if (clipBoundsRect.left != left ||
                clipBoundsRect.top != top ||
                clipBoundsRect.right != right ||
                clipBoundsRect.bottom != bottom
            ) {
                clipBoundsRect.set(left, top, right, bottom)
                syncGeometry()
            }
        }

        private fun applyBaseTint() {
            val baseAlpha = Color.alpha(fillTintColor)
            val scaledAlpha = ((baseAlpha * drawableAlpha) / 255).coerceIn(0, 255)
            val c = Color.argb(
                scaledAlpha,
                Color.red(fillTintColor),
                Color.green(fillTintColor),
                Color.blue(fillTintColor),
            )
            if (base.color?.defaultColor != c) {
                base.setColor(c)
            }
        }

        override fun onBoundsChange(bounds: Rect) {
            super.onBoundsChange(bounds)
            base.bounds = bounds
            if (!hasExplicitClip) {
                clipBoundsRect.set(bounds)
            }
            syncGeometry()
        }

        private fun syncGeometry() {
            val b = bounds
            if (base.bounds != b) {
                base.bounds = b
            }
            val l = if (hasExplicitClip) maxOf(b.left, clipBoundsRect.left) else b.left
            val t = if (hasExplicitClip) maxOf(b.top, clipBoundsRect.top) else b.top
            val r = if (hasExplicitClip) minOf(b.right, clipBoundsRect.right) else b.right
            val bot = if (hasExplicitClip) minOf(b.bottom, clipBoundsRect.bottom) else b.bottom
            val bl = l + 1
            val bt = t + 1
            val br = r - 1
            val bbot = bot - 1
            val bw = br - bl
            val bh = bbot - bt
            val scaledBlur = ((targetRadiusPx * drawableAlpha) / 255).coerceAtLeast(0)

            if (bw <= 2 || bh <= 2 || scaledBlur <= 0) {
                disableBlur(primaryBlur)
                disableBlur(secondaryBlur)
                primaryActive = false
                secondaryActive = false
                return
            }

            val topCut = (t - b.top).coerceAtLeast(0).toFloat()
            val botCut = (b.bottom - bot).coerceAtLeast(0).toFloat()
            val maxAllowedR = minOf(bw, bh) / 2f
            val effTopR = (topRadius - topCut - 1f).coerceIn(0f, maxAllowedR)
            val effBotR = (bottomRadius - botCut - 1f).coerceIn(0f, maxAllowedR)
            val maxR = maxOf(effTopR, effBotR)
            val minR = minOf(effTopR, effBotR)

            if (abs(effTopR - effBotR) <= 1.5f || bh.toFloat() < (maxR + minR + 2f)) {
                val uniformR = if (abs(effTopR - effBotR) <= 1.5f) effTopR else minR
                configureUniformBlur(primaryBlur, scaledBlur, uniformR, bl, bt, br, bbot)
                disableBlur(secondaryBlur)
                primaryActive = true
                secondaryActive = false
            } else {
                configureUniformBlur(primaryBlur, scaledBlur, maxR, bl, bt, br, bbot)
                val maxCapH = (bh - maxR.roundToInt()).coerceAtLeast(1)
                val desiredCapH = maxOf(maxR.roundToInt(), (minR * 2f).roundToInt()).coerceAtLeast(2)
                val capH = desiredCapH.coerceAtMost(maxCapH)
                if (capH >= 2) {
                    if (effTopR > effBotR) {
                        configureUniformBlur(secondaryBlur, scaledBlur, minR, bl, bbot - capH, br, bbot)
                    } else {
                        configureUniformBlur(secondaryBlur, scaledBlur, minR, bl, bt, br, bt + capH)
                    }
                    secondaryActive = true
                } else {
                    disableBlur(secondaryBlur)
                    secondaryActive = false
                }
                primaryActive = true
            }
        }

        fun release() {
            primaryActive = false
            secondaryActive = false
            disableBlur(primaryBlur)
            disableBlur(secondaryBlur)
        }

        override fun draw(canvas: Canvas) {
            if (primaryActive) {
                primaryBlur.draw(canvas)
            }
            if (secondaryActive) {
                secondaryBlur.draw(canvas)
            }
            base.draw(canvas)
        }

        override fun setAlpha(alpha: Int) {
            val clamped = alpha.coerceIn(0, 255)
            if (drawableAlpha != clamped) {
                drawableAlpha = clamped
                applyBaseTint()
                syncGeometry()
            }
        }

        override fun getAlpha(): Int = drawableAlpha

        override fun setColorFilter(colorFilter: ColorFilter?) {
            base.colorFilter = colorFilter
        }

        @Deprecated("Deprecated in Java")
        override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
    }

    private data class ShelfBlurEntry(
        val viewRoot: Any,
        val blurDrawable: Drawable,
        val attachListener: View.OnAttachStateChangeListener,
    )

    private data class CachedPalette(
        val key: Long,
        val shadeBackdropBlur: Int,
        val shadeBackdropOpaque: Int,
        val notifScrim: Int,
        val opaqueSurface: Int,
        val qsEffect1: Int,
        val qsEffect2: Int,
        val frostedShade: Int,
        val frostedKeyguard: Int,
    )

    private val cardTouchStates = Collections.synchronizedMap(WeakHashMap<View, CardTouchState>())
    private val configuredRipples = Collections.synchronizedMap(WeakHashMap<RippleDrawable, Int>())
    private val blurCardEntries = Collections.synchronizedMap(WeakHashMap<View, CardBlurCompositeDrawable>())
    private val shelfBlurEntries = Collections.synchronizedMap(WeakHashMap<View, ShelfBlurEntry>())
    private val trackedCardRows = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))
    private val trackedShelves = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))
    private val pendingBatteryRelayout = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))

    @Volatile private var blurHandlesResolved = false
    @Volatile private var getViewRootImplMethod: Method? = null
    @Volatile private var createBlurDrawableMethod: Method? = null
    @Volatile private var blurSetRadiusMethod: Method? = null
    @Volatile private var blurSetColorMethod: Method? = null
    @Volatile private var blurSetCornerRadiusMethod: Method? = null
    @Volatile private var blurSetXfermodeMethod: Method? = null
    @Volatile private var blurPaintField: Field? = null
    @Volatile private var cachedSurfaceLowestLightId: Int = -1
    @Volatile private var cachedPalette: CachedPalette? = null
    @Volatile private var cachedCrossBlurCheckMs: Long = 0L
    @Volatile private var cachedCrossBlurValue: Boolean = true
    @Volatile private var headerMediumTypeface: Typeface? = null

    @Volatile private var hostAppRef: WeakReference<Application>? = null
    @Volatile private var cardsRef: WeakReference<Any>? = null
    @Volatile private var cardsSetEnabled: Method? = null
    @Volatile private var cardsUpdate: Method? = null
    @Volatile private var cardsClear: Method? = null
    @Volatile private var lastStandaloneDriveUptimeMs: Long = 0L
    @Volatile private var lastSyncedCardsEnabled: Boolean? = null

    @Volatile private var rowClassCache: Class<*>? = null
    @Volatile private var getShowingLayoutMethod: Method? = null
    @Volatile private var getTranslationMethod: Method? = null
    @Volatile private var publicLayoutField: Field? = null
    @Volatile private var privateLayoutField: Field? = null
    @Volatile private var childrenContainerField: Field? = null
    @Volatile private var onKeyguardField: Field? = null
    @Volatile private var stackStatusBarStateField: Field? = null
    @Volatile private var rowHandlesResolved = false
    @Volatile private var statusIconGetSlotMethod: Method? = null
    @Volatile private var statusIconGetVisibleStateMethod: Method? = null
    @Volatile private var statusIconSlotResolved = false
    @Volatile private var transparencyPrefListener: SharedPreferences.OnSharedPreferenceChangeListener? = null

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
    fun isLockscreenNotificationCardsEnabled(): Boolean =
        isNotificationCardsEnabled()

    @JvmStatic
    fun isShadeCardTransparencyEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.AOSP_NOTIF_TRANSPARENCY_SHADE, true)

    @JvmStatic
    fun isLockscreenCardTransparencyEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.AOSP_NOTIF_TRANSPARENCY_LOCKSCREEN, true)

    @JvmStatic
    fun portraitQsPullAlpha(progress: Float): Float {
        if (!progress.isFinite()) return 1f
        return ((progress - 0.08f) / 0.62f).coerceIn(0f, 1f)
    }

    @JvmStatic
    fun resolveStockPaneQsPullAlpha(stockAlpha: Float, progress: Float): Float {
        val safeStock = if (stockAlpha.isFinite()) stockAlpha else 0f
        return maxOf(safeStock, portraitQsPullAlpha(progress)).coerceIn(0f, 1f)
    }

    @JvmStatic
    fun resolveFullShadeQsAlpha(stockAlpha: Float, progress: Float): Float {
        if (!progress.isFinite() || progress >= 0.98f) return 1f
        val safeStock = if (stockAlpha.isFinite()) stockAlpha else 0f
        return maxOf(safeStock, portraitQsPullAlpha(progress)).coerceIn(0f, 1f)
    }

    @JvmStatic
    fun styleShadeHeaderViews(
        clock: TextView?,
        expandedClock: TextView?,
        date: TextClock?,
        battery: TextView?,
        locale: Locale?,
    ) {
        val tf = headerMediumTypeface ?: Typeface.create("sans-serif-medium", Typeface.NORMAL).also {
            headerMediumTypeface = it
        }
        clock?.typeface = tf
        expandedClock?.typeface = tf
        date?.typeface = tf
        battery?.typeface = tf
        if (date != null && locale != null) {
            val pattern = if (locale.language.equals("en", ignoreCase = true)) {
                "EEE, MMM d"
            } else {
                DateFormat.getBestDateTimePattern(locale, "MMMEd")
            }
            if (date.format12Hour?.toString() != pattern) {
                date.format12Hour = pattern
            }
            if (date.format24Hour?.toString() != pattern) {
                date.format24Hour = pattern
            }
        }
    }

    @JvmStatic
    fun isNotificationExpandPillEnabled(): Boolean =
        isNotificationCardsEnabled()

    @JvmStatic
    fun isQsHideBuildTextEnabled(): Boolean =
        isCombinedQsEnabled()

    @JvmStatic
    fun isRestrictedNotificationSurface(onKeyguard: Boolean, isHeadsUp: Boolean): Boolean {
        if (isHeadsUp) return true
        if (onKeyguard && !isNotificationCardsEnabled()) return true
        return false
    }

    @JvmStatic
    fun shouldForceSwipedOuterCorners(row: View?): Boolean {
        if (row == null) return false
        // 12dp threshold keeps magnetic neighbor pull (<= 8.6dp) grouped at 4dp while swiped row rounds to 28dp
        val thresholdPx = 12f * row.resources.displayMetrics.density
        return abs(computeInnerContentSwipeTx(row)) > thresholdPx || abs(row.translationX) > thresholdPx
    }

    @JvmStatic
    fun isNativeSettingsThemeEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.NATIVE_SETTINGS_THEME, true)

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

    internal fun hostApplicationContext(): Context? = hostAppRef?.get()?.applicationContext

    @JvmStatic
    fun onPanelWarning(feature: String?, error: Throwable?) {
        val key = "${feature ?: "panel"}:${error?.javaClass?.name}:${error?.message}"
        if (loggedWarnings.add(key)) {
            HookLog.w(TAG, "AOSP panel fallback [$feature]", error)
        }
    }

    @JvmStatic
    fun ensureWindowBlurSupported(supportedField: Field?, interactor: Any?): Boolean {
        if (supportedField == null || interactor == null) return false
        return runCatching {
            supportedField.isAccessible = true
            if (!supportedField.getBoolean(interactor)) {
                supportedField.setBoolean(interactor, true)
            }
            true
        }.getOrDefault(true)
    }

    private fun blendRgb(c1: Int, c2: Int, ratioC1: Float): Int {
        val r1 = ratioC1.coerceIn(0f, 1f)
        val r2 = 1f - r1
        val r = (Color.red(c1) * r1 + Color.red(c2) * r2).roundToInt().coerceIn(0, 255)
        val g = (Color.green(c1) * r1 + Color.green(c2) * r2).roundToInt().coerceIn(0, 255)
        val b = (Color.blue(c1) * r1 + Color.blue(c2) * r2).roundToInt().coerceIn(0, 255)
        return Color.rgb(r, g, b)
    }

    private fun isCrossWindowBlurActive(context: Context): Boolean {
        val now = SystemClock.uptimeMillis()
        if (now - cachedCrossBlurCheckMs < 500L) {
            return cachedCrossBlurValue
        }
        val active = runCatching {
            context.getSystemService(WindowManager::class.java)?.isCrossWindowBlurEnabled == true
        }.getOrDefault(false)
        cachedCrossBlurValue = active
        cachedCrossBlurCheckMs = now
        return active
    }

    private fun resolvePalette(context: Context): CachedPalette {
        val nightBits = context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        val isDark = nightBits == Configuration.UI_MODE_NIGHT_YES
        val seedN1 = context.getColor(
            if (isDark) android.R.color.system_neutral1_900 else android.R.color.system_neutral1_50
        )
        val seedA1 = context.getColor(android.R.color.system_accent1_500)
        val key = (nightBits.toLong() shl 48) or
            ((seedN1.toLong() and 0xFFFFFFL) shl 24) or
            (seedA1.toLong() and 0xFFFFFFL)
        cachedPalette?.let { if (it.key == key) return it }

        val backdropRgb = if (isDark) {
            val n2_800 = context.getColor(android.R.color.system_neutral2_800)
            val n2_700 = context.getColor(android.R.color.system_neutral2_700)
            blendRgb(n2_800, n2_700, 0.58f)
        } else {
            val n1 = context.getColor(android.R.color.system_neutral1_100)
            val n2 = context.getColor(android.R.color.system_neutral2_100)
            blendRgb(n1, n2, 0.65f)
        }
        val backdropBlurAlpha = if (isDark) 0xB9 else 0xC6
        val shadeBackdropBlur = Color.argb(
            backdropBlurAlpha,
            Color.red(backdropRgb),
            Color.green(backdropRgb),
            Color.blue(backdropRgb),
        )
        val shadeBackdropOpaque = backdropRgb or -0x1000000

        val scrimBase = if (isDark) {
            val n2 = context.getColor(android.R.color.system_neutral2_700)
            val a2 = context.getColor(android.R.color.system_accent2_700)
            blendRgb(n2, a2, 0.55f)
        } else {
            // marble Evolution X res/values/colors.xml notification_scrim_base (@android:color/system_accent1_200)
            // blended softly with system_neutral1_100 so white frosted cards stand out cleanly on Light Shade
            val n1 = context.getColor(android.R.color.system_neutral1_100)
            val a1 = context.getColor(android.R.color.system_accent1_200)
            blendRgb(n1, a1, 0.66f)
        }
        val notifScrim = scrimBase or -0x1000000

        val opaqueSurface = if (isDark) {
            val n2 = context.getColor(android.R.color.system_neutral2_900)
            blendRgb(seedN1, n2, 0.72f) or -0x1000000
        } else {
            var prefId = cachedSurfaceLowestLightId
            if (prefId == -1) {
                prefId = context.resources.getIdentifier("system_surface_container_lowest_light", "color", "android")
                cachedSurfaceLowestLightId = prefId
            }
            val raw = if (prefId != 0) {
                context.getColor(prefId)
            } else {
                blendRgb(Color.WHITE, seedN1, 0.75f)
            }
            raw or -0x1000000
        }

        val qsEffect1 = if (isDark) {
            val rgb = blendRgb(MARBLE_SURFACE_EFFECT_1_DARK, seedN1, 0.85f)
            Color.argb(0x8A, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
        } else {
            val rgb = blendRgb(MARBLE_SURFACE_EFFECT_1_LIGHT, seedN1, 0.88f)
            Color.argb(0x98, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
        }

        val qsEffect2 = if (isDark) {
            val monet = context.getColor(android.R.color.system_neutral2_200)
            val rgb = blendRgb(MARBLE_QS_EFFECT2_RGB_DARK, monet, 0.72f)
            Color.argb(0x38, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
        } else {
            val monet = context.getColor(android.R.color.system_neutral2_700)
            val rgb = blendRgb(MARBLE_QS_EFFECT2_RGB_LIGHT, monet, 0.72f)
            Color.argb(0x22, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
        }

        // Frosted glass card tints over 25dp SRC_OVER BackgroundBlurDrawable (1:1 marble Evolution X):
        val frostedShade = if (isDark) {
            val rgb = blendRgb(MARBLE_SURFACE_EFFECT_1_DARK, seedN1, 0.85f)
            Color.argb(0x8A, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
        } else {
            val rgb = blendRgb(MARBLE_SURFACE_EFFECT_1_LIGHT, seedN1, 0.88f)
            Color.argb(0x9E, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
        }

        val frostedKeyguard = if (isDark) {
            val rgb = blendRgb(MARBLE_KEYGUARD_FROST_RGB_DARK, seedN1, 0.80f)
            Color.argb(0x9C, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
        } else {
            val rgb = blendRgb(MARBLE_SURFACE_EFFECT_1_LIGHT, seedN1, 0.88f)
            Color.argb(0xA8, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
        }

        return CachedPalette(
            key = key,
            shadeBackdropBlur = shadeBackdropBlur,
            shadeBackdropOpaque = shadeBackdropOpaque,
            notifScrim = notifScrim,
            opaqueSurface = opaqueSurface,
            qsEffect1 = qsEffect1,
            qsEffect2 = qsEffect2,
            frostedShade = frostedShade,
            frostedKeyguard = frostedKeyguard,
        ).also { cachedPalette = it }
    }

    @JvmStatic
    fun resolveShadeBackdropColor(context: Context, blurSupported: Boolean): Int {
        val p = resolvePalette(context)
        return if (blurSupported) p.shadeBackdropBlur else p.shadeBackdropOpaque
    }

    @JvmStatic
    fun resolveNotificationScrimColor(context: Context): Int =
        resolvePalette(context).notifScrim

    @JvmStatic
    fun resolveOpaqueNotificationSurfaceColor(context: Context, colorResId: Int = 0): Int =
        resolvePalette(context).opaqueSurface

    @JvmStatic
    fun resolveMarbleQsSurfaceEffect1(context: Context): Int =
        resolvePalette(context).qsEffect1

    @JvmStatic
    fun resolveMarbleQsSurfaceEffect2(context: Context): Int =
        resolvePalette(context).qsEffect2

    internal fun resolveFrostedCardTintColor(context: Context, onKeyguard: Boolean): Int {
        val p = resolvePalette(context)
        return if (onKeyguard) p.frostedKeyguard else p.frostedShade
    }

    @JvmStatic
    fun resolveCardColorForSurface(context: Context, onKeyguard: Boolean, colorResId: Int = 0): Int {
        val p = resolvePalette(context)
        val wantTranslucent = if (onKeyguard) {
            isLockscreenCardTransparencyEnabled()
        } else {
            isShadeCardTransparencyEnabled()
        }
        if (!wantTranslucent) {
            return p.opaqueSurface
        }
        if (isCrossWindowBlurActive(context)) {
            return if (onKeyguard) p.frostedKeyguard else p.frostedShade
        }
        val isDark = (context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val fallbackAlpha = if (isDark) 0xCC else 0xD8
        val raw = p.opaqueSurface
        return Color.argb(fallbackAlpha, Color.red(raw), Color.green(raw), Color.blue(raw))
    }

    internal fun isRowOnKeyguard(row: View): Boolean {
        ensureRowHandles(row)
        if (runCatching { onKeyguardField?.getBoolean(row) == true }.getOrDefault(false)) {
            return true
        }
        var p = row.parent
        while (p is View) {
            if (p.javaClass.name.endsWith("NotificationStackScrollLayout")) {
                val sf = stackStatusBarStateField ?: runCatching {
                    generateSequence<Class<*>>(p.javaClass) { it.superclass }
                        .mapNotNull { c -> runCatching { c.getDeclaredField("mStatusBarState") }.getOrNull() }
                        .firstOrNull()?.apply { isAccessible = true }
                }.getOrNull().also { stackStatusBarStateField = it }
                val state = runCatching { sf?.getInt(p) }.getOrNull()
                if (state != null) return state == 1
                break
            }
            p = p.parent
        }
        return false
    }

    @JvmStatic
    fun resolveCardColorForRow(row: View): Int =
        resolveCardColorForSurface(row.context, isRowOnKeyguard(row))

    @JvmStatic
    fun resolveNotificationCardColor(context: Context, colorResId: Int): Int =
        resolveCardColorForSurface(context, onKeyguard = false, colorResId = colorResId)

    @android.annotation.SuppressLint("BlockedPrivateApi", "PrivateApi", "DiscouragedPrivateApi")
    private fun ensureBlurDrawableHandles() {
        if (blurHandlesResolved) return
        synchronized(this) {
            if (blurHandlesResolved) return
            runCatching {
                getViewRootImplMethod = View::class.java.getMethod("getViewRootImpl").apply {
                    isAccessible = true
                }
                val vriClass = Class.forName("android.view.ViewRootImpl")
                createBlurDrawableMethod = vriClass.getDeclaredMethod("createBackgroundBlurDrawable").apply {
                    isAccessible = true
                }
                val blurClass = Class.forName("com.android.internal.graphics.drawable.BackgroundBlurDrawable")
                blurSetRadiusMethod = blurClass.getMethod("setBlurRadius", Int::class.javaPrimitiveType).apply {
                    isAccessible = true
                }
                blurSetColorMethod = blurClass.getMethod("setColor", Int::class.javaPrimitiveType).apply {
                    isAccessible = true
                }
                blurSetCornerRadiusMethod = blurClass.getMethod(
                    "setCornerRadius",
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                    Float::class.javaPrimitiveType,
                ).apply { isAccessible = true }
                blurSetXfermodeMethod = runCatching {
                    blurClass.getMethod("setXfermode", Xfermode::class.java).apply { isAccessible = true }
                }.getOrNull()
                blurPaintField = runCatching {
                    blurClass.getDeclaredField("mPaint").apply { isAccessible = true }
                }.getOrNull()
            }.onFailure {
                onPanelWarning("background-blur-drawable", it)
            }
            blurHandlesResolved = true
        }
    }

    /**
     * Switches `BackgroundBlurDrawable` from stock `PorterDuff.Mode.SRC` to `SRC_OVER` (`setXfermode(null)`),
     * matching `marble` `NotificationBackgroundView.java` line 71 so per-card `25dp` blur composites cleanly
     * without punching `alpha = 0` holes through `ShadeBackdrop` or `NotificationStackScrim`.
     */
    private fun applySrcOverBlurMode(drawable: Drawable) {
        runCatching {
            val m = blurSetXfermodeMethod
            if (m != null) {
                m.invoke(drawable, null as Xfermode?)
            } else {
                (blurPaintField?.get(drawable) as? Paint)?.xfermode = null
            }
        }
    }

    private fun configureUniformBlur(
        drawable: Drawable,
        radiusPx: Int,
        uniformCornerRadius: Float,
        left: Int,
        top: Int,
        right: Int,
        bottom: Int,
    ) {
        runCatching {
            applySrcOverBlurMode(drawable)
            blurSetRadiusMethod?.invoke(drawable, radiusPx)
            blurSetColorMethod?.invoke(drawable, Color.TRANSPARENT)
            blurSetCornerRadiusMethod?.invoke(
                drawable,
                uniformCornerRadius,
                uniformCornerRadius,
                uniformCornerRadius,
                uniformCornerRadius,
            )
            drawable.setBounds(left, top, right, bottom)
            drawable.setVisible(true, false)
        }
    }

    private fun disableBlur(drawable: Drawable) {
        runCatching {
            blurSetRadiusMethod?.invoke(drawable, 0)
            blurSetColorMethod?.invoke(drawable, Color.TRANSPARENT)
            drawable.setBounds(0, 0, 0, 0)
            drawable.setVisible(false, false)
        }
    }

    private fun releaseBlurCardEntry(row: View) {
        blurCardEntries.remove(row)?.let { entry ->
            runCatching { row.removeOnAttachStateChangeListener(entry.attachListener) }
            runCatching { entry.release() }
        }
    }

    private fun obtainConfiguredBlurComposite(
        row: View,
        base: GradientDrawable,
        radii: FloatArray?,
        onKeyguard: Boolean,
    ): CardBlurCompositeDrawable? {
        if (!row.isAttachedToWindow) {
            releaseBlurCardEntry(row)
            return null
        }
        val ctx = row.context
        if (!isCrossWindowBlurActive(ctx)) {
            releaseBlurCardEntry(row)
            return null
        }
        ensureBlurDrawableHandles()
        val getVri = getViewRootImplMethod ?: return null
        val createBlur = createBlurDrawableMethod ?: return null
        val vri = runCatching { getVri.invoke(row) }.getOrNull() ?: return null

        var entry = blurCardEntries[row]
        if (entry != null && entry.viewRoot !== vri) {
            releaseBlurCardEntry(row)
            entry = null
        }
        if (entry == null) {
            val primary = runCatching { createBlur.invoke(vri) as? Drawable }.getOrNull() ?: return null
            val secondary = runCatching { createBlur.invoke(vri) as? Drawable }.getOrNull() ?: run {
                disableBlur(primary)
                return null
            }
            applySrcOverBlurMode(primary)
            applySrcOverBlurMode(secondary)
            val listener = object : View.OnAttachStateChangeListener {
                override fun onViewAttachedToWindow(v: View) {}
                override fun onViewDetachedFromWindow(v: View) {
                    releaseBlurCardEntry(v)
                }
            }
            row.addOnAttachStateChangeListener(listener)
            entry = CardBlurCompositeDrawable(vri, primary, secondary, base, listener)
            blurCardEntries[row] = entry
        }

        // marble notification_background_blur_radius = 25.0dp (100px on 4.0x OnePlus 12)
        val radiusPx = (25f * ctx.resources.displayMetrics.density).roundToInt().coerceAtLeast(1)
        val tintColor = resolveFrostedCardTintColor(ctx, onKeyguard)
        runCatching {
            entry.configure(base, radiusPx, tintColor, radii)
        }.onFailure {
            onPanelWarning("configure-blur-composite", it)
            releaseBlurCardEntry(row)
            return null
        }
        return entry
    }

    @JvmStatic
    fun applyCardClipBounds(row: View?, left: Int, top: Int, right: Int, bottom: Int) {
        if (row == null) return
        blurCardEntries[row]?.updateClipBounds(left, top, right, bottom)
    }

    /**
     * Styles `NotificationShelf` (`mBackgroundNormal`) with `25dp` `SRC_OVER` uniform-pill `BackgroundBlurDrawable`
     * + `marble` frosted glass tint when Lockscreen/Shade card translucency is active, or opaque surface otherwise.
     */
    internal fun syncShelfSurface(shelf: View, bgNormal: View, customBgField: Field?) {
        val rawDrawable = runCatching { customBgField?.get(bgNormal) as? Drawable }.getOrNull()
        val grad = when (rawDrawable) {
            is GradientDrawable -> rawDrawable
            is LayerDrawable -> (0 until rawDrawable.numberOfLayers)
                .asSequence()
                .mapNotNull { rawDrawable.getDrawable(it) as? GradientDrawable }
                .firstOrNull()
            else -> null
        } ?: return

        trackedShelves.add(shelf)
        val ctx = shelf.context
        val onKg = isRowOnKeyguard(shelf)
        val wantTranslucent = if (onKg) isLockscreenCardTransparencyEnabled() else isShadeCardTransparencyEnabled()
        val crossBlur = wantTranslucent && isCrossWindowBlurActive(ctx)
        val h = (if (bgNormal.height > 0) bgNormal.height else shelf.height).coerceAtLeast(2)
        val w = (if (bgNormal.width > 0) bgNormal.width else shelf.width).coerceAtLeast(2)
        val pillR = (minOf(w, h) / 2f).coerceAtMost(28f * ctx.resources.displayMetrics.density)

        if (!crossBlur || !shelf.isAttachedToWindow) {
            shelfBlurEntries.remove(shelf)?.let { old ->
                runCatching { shelf.removeOnAttachStateChangeListener(old.attachListener) }
                disableBlur(old.blurDrawable)
            }
            if (rawDrawable is LayerDrawable && rawDrawable.numberOfLayers == 2 && rawDrawable.getDrawable(1) === grad) {
                runCatching { customBgField?.set(bgNormal, grad) }
            }
            grad.cornerRadius = pillR
            grad.setColor(resolveCardColorForSurface(ctx, onKeyguard = onKg))
            return
        }

        ensureBlurDrawableHandles()
        val vri = runCatching { getViewRootImplMethod?.invoke(shelf) }.getOrNull()
        val createBlur = createBlurDrawableMethod
        if (vri == null || createBlur == null) {
            grad.cornerRadius = pillR
            grad.setColor(resolveCardColorForSurface(ctx, onKeyguard = onKg))
            return
        }

        var entry = shelfBlurEntries[shelf]
        if (entry != null && entry.viewRoot !== vri) {
            runCatching { shelf.removeOnAttachStateChangeListener(entry.attachListener) }
            disableBlur(entry.blurDrawable)
            shelfBlurEntries.remove(shelf)
            entry = null
        }
        if (entry == null) {
            val bd = runCatching { createBlur.invoke(vri) as? Drawable }.getOrNull()
            if (bd != null) {
                applySrcOverBlurMode(bd)
                val l = object : View.OnAttachStateChangeListener {
                    override fun onViewAttachedToWindow(v: View) {}
                    override fun onViewDetachedFromWindow(v: View) {
                        shelfBlurEntries.remove(v)?.let { removed ->
                            disableBlur(removed.blurDrawable)
                        }
                    }
                }
                shelf.addOnAttachStateChangeListener(l)
                entry = ShelfBlurEntry(vri, bd, l)
                shelfBlurEntries[shelf] = entry
            }
        }

        val activeEntry = entry
        if (activeEntry != null) {
            val radiusPx = (25f * ctx.resources.displayMetrics.density).roundToInt().coerceAtLeast(1)
            val insetR = (pillR - 1f).coerceAtLeast(0f)
            if (w > 3 && h > 3) {
                configureUniformBlur(activeEntry.blurDrawable, radiusPx, insetR, 1, 1, w - 1, h - 1)
            } else {
                disableBlur(activeEntry.blurDrawable)
            }
            grad.cornerRadius = pillR
            grad.setColor(resolveFrostedCardTintColor(ctx, onKeyguard = onKg))
            if (rawDrawable !is LayerDrawable || rawDrawable.getDrawable(0) !== activeEntry.blurDrawable) {
                val layered = LayerDrawable(arrayOf(activeEntry.blurDrawable, grad))
                layered.setBounds(0, 0, w, h)
                layered.callback = bgNormal
                runCatching { customBgField?.set(bgNormal, layered) }
            }
        } else {
            grad.cornerRadius = pillR
            grad.setColor(resolveCardColorForSurface(ctx, onKeyguard = onKg))
        }
    }

    @JvmStatic
    fun syncCardSurfaceAndRipple(ripple: RippleDrawable?, row: View?) {
        val content = ripple?.let { if (it.numberOfLayers > 0) it.getDrawable(0) else null }
        val art = content as? LayerDrawable
        val base = when (content) {
            is GradientDrawable -> content
            is LayerDrawable -> {
                if (content.numberOfLayers > 0) {
                    when (val d0 = content.getDrawable(0)) {
                        is GradientDrawable -> d0
                        is CardBlurCompositeDrawable -> d0.base
                        else -> null
                    }
                } else null
            }
            else -> null
        }
        syncCardSurfaceAndRipple(ripple, row, art, base, base?.cornerRadii)
    }

    @JvmStatic
    fun syncCardSurfaceAndRipple(
        ripple: RippleDrawable?,
        row: View?,
        art: LayerDrawable?,
        base: GradientDrawable?,
        radii: FloatArray?,
    ) {
        if (ripple == null || row == null) return
        ensureRowHandles(row)
        trackedCardRows.add(row)
        val ctx = row.context
        val isDark = (ctx.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) ==
            Configuration.UI_MODE_NIGHT_YES
        val onKeyguard = isRowOnKeyguard(row)
        val wantTranslucent = if (onKeyguard) {
            isLockscreenCardTransparencyEnabled()
        } else {
            isShadeCardTransparencyEnabled()
        }

        // Sync RippleDrawable rounded mask so ripple clips identically on opaque & frosted-blur cards
        (ripple.findDrawableByLayerId(android.R.id.mask) as? GradientDrawable)?.let { maskDrawable ->
            if (radii != null && radii.size >= 8) {
                maskDrawable.cornerRadii = radii
            }
        }

        val blurComposite = if (wantTranslucent && art != null && base != null) {
            obtainConfiguredBlurComposite(row, base, radii, onKeyguard)
        } else {
            releaseBlurCardEntry(row)
            null
        }

        if (blurComposite != null && art != null && art.numberOfLayers > 0) {
            if (art.getDrawable(0) !== blurComposite) {
                art.setDrawable(0, blurComposite)
                blurComposite.callback = art
            }
            if (blurComposite.bounds != art.bounds) {
                blurComposite.bounds = art.bounds
            }
        } else {
            if (art != null && base != null && art.numberOfLayers > 0 && art.getDrawable(0) !== base) {
                art.setDrawable(0, base)
                base.callback = art
                base.bounds = art.bounds
            }
            val targetFillColor = resolveCardColorForSurface(ctx, onKeyguard)
            val baseFill = base ?: run {
                val content = if (ripple.numberOfLayers > 0) ripple.getDrawable(0) else null
                when (content) {
                    is GradientDrawable -> content
                    is LayerDrawable -> if (content.numberOfLayers > 0) content.getDrawable(0) as? GradientDrawable else null
                    else -> null
                }
            }
            if (baseFill != null) {
                if (radii != null && radii.size >= 8) {
                    baseFill.cornerRadii = radii
                }
                if (baseFill.color?.defaultColor != targetFillColor) {
                    baseFill.setColor(targetFillColor)
                }
            }
        }

        val rippleColor = if (isDark) 0x33FFFFFF else 0x22000000
        if (configuredRipples[ripple] != rippleColor) {
            ripple.setColor(ColorStateList.valueOf(rippleColor))
            configuredRipples[ripple] = rippleColor
        }

        val touch = cardTouchStates[row]
        val swiping = shouldForceSwipedOuterCorners(row)
        if (touch != null && touch.pressed && !touch.suppressed && !swiping) {
            ripple.setHotspot(touch.localX, touch.localY)
            ripple.state = PRESSED_ENABLED_STATE
        } else {
            if (touch != null && swiping && touch.pressed) {
                touch.pressed = false
            }
            val rowState = row.drawableState
            val hasPressed = rowState.any { it == android.R.attr.state_pressed }
            ripple.state = if (hasPressed && (touch?.suppressed == true || swiping)) {
                IDLE_ENABLED_STATE
            } else {
                rowState
            }
        }
    }

    /**
     * Inspects `StatusIconContainer` immediately preceding `HomeStatusBattery` (with fallback to
     * `adjacentSlot` / `mobileAdjacent`) so `OplusSingleBindableStatusBarComposeIconView` (`stacked_mobile`
     * `5G SA !!!!`), `ModernStatusBarWifiView` (`wifi`), and `StatusBarIconView` (`bluetooth`, `zen`, etc.)
     * each receive the exact leading gap needed for a uniform `4.5dp` (`18px`) visual glyph-to-battery gap.
     */
    private fun resolveBatteryLeadingAndTrailingPx(
        host: View,
        adjacentSlot: String?,
        mobileAdjacent: Boolean,
        keyguard: Boolean,
    ): Pair<Int, Int> {
        val density = host.resources.displayMetrics.density
        val trailPx = ((if (keyguard) 1.5f else 0.5f) * density).roundToInt()

        var detectedKind: String? = null
        val parent = host.parent as? ViewGroup
        if (parent != null) {
            val hostIdx = parent.indexOfChild(host)
            var iconGroup: ViewGroup? = null
            val searchStart = if (hostIdx > 0) hostIdx - 1 else parent.childCount - 1
            for (i in searchStart downTo 0) {
                val sib = parent.getChildAt(i) ?: continue
                if (sib === host || sib.visibility != View.VISIBLE) continue
                if (sib is ViewGroup && (sib.javaClass.name.endsWith("StatusIconContainer") || sib.childCount > 3)) {
                    iconGroup = sib
                    break
                }
            }
            if (iconGroup != null && iconGroup.visibility == View.VISIBLE) {
                if (!statusIconSlotResolved && iconGroup.childCount > 0) {
                    synchronized(this) {
                        if (!statusIconSlotResolved) {
                            val displayable = Reflect.findClassIfExists(
                                "com.android.systemui.statusbar.StatusIconDisplayable",
                                iconGroup.javaClass.classLoader
                            )
                            statusIconGetSlotMethod = runCatching {
                                displayable?.getMethod("getSlot")?.apply { isAccessible = true }
                            }.getOrNull()
                            statusIconGetVisibleStateMethod = runCatching {
                                displayable?.getMethod("getVisibleState")?.apply { isAccessible = true }
                            }.getOrNull()
                            statusIconSlotResolved = true
                        }
                    }
                }
                var rightmost: View? = null
                for (i in iconGroup.childCount - 1 downTo 0) {
                    val child = iconGroup.getChildAt(i) ?: continue
                    if (child.visibility != View.VISIBLE || child.alpha <= 0.05f) continue
                    val w = if (child.width > 0) child.width else child.measuredWidth
                    if (w <= 0) continue
                    val visState = runCatching {
                        (statusIconGetVisibleStateMethod?.invoke(child) as? Number)?.toInt()
                    }.getOrNull()
                    if (visState == 2) continue // STATE_HIDDEN
                    rightmost = child
                    break
                }
                if (rightmost == null) {
                    detectedKind = "none"
                } else {
                    val clsName = rightmost.javaClass.name
                    val slot = (runCatching { statusIconGetSlotMethod?.invoke(rightmost) as? String }.getOrNull())
                        ?.lowercase().orEmpty()
                    detectedKind = when {
                        clsName.contains("Wifi", ignoreCase = true) || slot == "wifi" -> "wifi"
                        clsName.contains("Mobile", ignoreCase = true) ||
                            clsName.contains("ComposeIconView", ignoreCase = true) ||
                            slot.contains("mobile") ||
                            slot == "stacked_mobile" -> "mobile"
                        else -> "standard"
                    }
                }
            }
        }

        val kind = detectedKind ?: run {
            val s = adjacentSlot?.lowercase().orEmpty()
            when {
                s.isEmpty() || s == "none" -> "none"
                mobileAdjacent || s.contains("mobile") -> "mobile"
                s == "wifi" -> "wifi"
                else -> "standard"
            }
        }

        val leadDp = when (kind) {
            "none" -> 0f
            "wifi" -> 0.25f     // ModernStatusBarWifiView already carries ~17px (4.25dp) trailing padding -> 18px gap
            "mobile" -> 4.25f   // stacked_mobile / mobile draws bars flush to right edge (~1px) -> 18px gap
            else -> 2.25f       // StatusBarIconView (bluetooth, zen, vpn, etc.) carries ~9px (2.25dp) trailing -> 18px gap
        }
        return ((leadDp * density).roundToInt()) to trailPx
    }

    @JvmStatic
    fun measureStatusBatterySlotWidth(
        host: View,
        original: View,
        batteryView: View,
        adjacentSlot: String?,
        mobileAdjacent: Boolean,
        keyguard: Boolean,
        failed: Boolean,
    ): Int {
        val density = host.resources.displayMetrics.density
        val origW = original.measuredWidth
        if (failed) return origW
        val bw = batteryView.measuredWidth
        val bh = batteryView.measuredHeight
        if (bw <= 0 || bh <= 0) {
            val fallbackTrim = ((if (keyguard) 12.5f else 11.5f) * density).roundToInt()
            return (origW - fallbackTrim).coerceAtLeast(0)
        }
        val scale = ((12.8f * density) / bh.toFloat()).coerceIn(0.5f, 2.0f)
        val renderedW = ceil((bw * scale).toDouble()).toInt()
        val (leadPx, trailPx) = resolveBatteryLeadingAndTrailingPx(host, adjacentSlot, mobileAdjacent, keyguard)
        return (leadPx + renderedW + trailPx).coerceAtLeast(renderedW)
    }

    @JvmStatic
    fun positionStatusBatteryArtwork(
        host: View,
        iconView: View,
        batteryView: View,
        adjacentSlot: String?,
        mobileAdjacent: Boolean,
        keyguard: Boolean,
    ): Boolean {
        val bw = batteryView.width
        val bh = batteryView.height
        if (bw <= 0 || bh <= 0) return false
        val density = host.resources.displayMetrics.density
        val scale = ((12.8f * density) / bh.toFloat()).coerceIn(0.5f, 2.0f)
        val renderedWf = bw * scale
        val renderedW = ceil(renderedWf.toDouble()).toInt()
        val (leadPx, trailPx) = resolveBatteryLeadingAndTrailingPx(host, adjacentSlot, mobileAdjacent, keyguard)
        val expectedW = (leadPx + renderedW + trailPx).coerceAtLeast(renderedW)

        if (host.width > 0 && abs(host.width - expectedW) > 1) {
            if (pendingBatteryRelayout.add(host)) {
                host.post {
                    pendingBatteryRelayout.remove(host)
                    host.requestLayout()
                }
            }
        }

        batteryView.pivotX = 0f
        batteryView.pivotY = 0f
        batteryView.scaleX = scale
        batteryView.scaleY = scale

        val hostW = if (host.width > 0) host.width else expectedW
        val isRtl = host.layoutDirection == View.LAYOUT_DIRECTION_RTL
        val tx = if (isRtl) {
            trailPx.toFloat()
        } else {
            (hostW - trailPx - renderedWf).coerceAtLeast(0f)
        }
        val hostH = when {
            host.height > 0 -> host.height.toFloat()
            iconView.height > 0 -> (iconView.top + iconView.bottom).toFloat()
            else -> bh * scale
        }
        val ty = ((hostH - bh * scale) / 2f)
        batteryView.translationX = tx
        batteryView.translationY = ty
        return true
    }

    internal fun onCardTouchEvent(row: View, ev: MotionEvent, hitChildControl: Boolean) {
        val state = cardTouchStates.getOrPut(row) { CardTouchState() }
        when (ev.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                state.downX = ev.x
                state.downY = ev.y
                state.localX = ev.x
                state.localY = ev.y
                state.suppressed = hitChildControl
                state.pressed = !hitChildControl
                updateHunForegroundRipple(row, state)
                row.invalidate()
                (row.parent as? View)?.invalidate()
            }
            MotionEvent.ACTION_MOVE -> {
                state.localX = ev.x
                state.localY = ev.y
                if (state.pressed) {
                    val slop = ViewConfiguration.get(row.context).scaledTouchSlop * 1.25f
                    if (abs(ev.x - state.downX) > slop || abs(ev.y - state.downY) > slop || shouldForceSwipedOuterCorners(row)) {
                        state.pressed = false
                        updateHunForegroundRipple(row, state)
                        row.invalidate()
                        (row.parent as? View)?.invalidate()
                    } else {
                        updateHunForegroundRipple(row, state)
                    }
                }
            }
            MotionEvent.ACTION_UP,
            MotionEvent.ACTION_CANCEL -> {
                if (state.pressed) {
                    state.pressed = false
                    updateHunForegroundRipple(row, state)
                    row.invalidate()
                    (row.parent as? View)?.invalidate()
                }
                state.suppressed = false
            }
        }
    }

    internal fun onSystemClickAnimation(row: View, reverse: Boolean) {
        val state = cardTouchStates.getOrPut(row) {
            CardTouchState(
                localX = row.width / 2f,
                localY = row.height / 2f,
            )
        }
        if (state.suppressed) return
        val nextPressed = !reverse && !shouldForceSwipedOuterCorners(row)
        if (state.pressed != nextPressed) {
            state.pressed = nextPressed
            updateHunForegroundRipple(row, state)
            row.invalidate()
            (row.parent as? View)?.invalidate()
        }
    }

    internal fun clearCardTouchState(row: View) {
        cardTouchStates.remove(row)?.let { state ->
            state.pressed = false
            updateHunForegroundRipple(row, state)
        }
    }

    private fun updateHunForegroundRipple(row: View, state: CardTouchState) {
        val fg = row.foreground as? RippleDrawable ?: return
        if (state.pressed && !state.suppressed) {
            fg.setHotspot(state.localX, state.localY)
            fg.state = PRESSED_ENABLED_STATE
        } else {
            fg.state = IDLE_ENABLED_STATE
        }
        fg.invalidateSelf()
    }

    @JvmStatic
    fun resolveVisibleCardContentLayout(row: View?, candidate: View?): View? {
        if (candidate != null && candidate.isShown && candidate.alpha > 0f) {
            return candidate
        }
        if (row == null) return candidate
        ensureRowHandles(row)
        val showing = runCatching { getShowingLayoutMethod?.invoke(row) as? View }.getOrNull()
        if (showing != null && showing.isShown && showing.alpha > 0f) {
            return showing
        }
        val pub = runCatching { publicLayoutField?.get(row) as? View }.getOrNull()
        if (pub != null && pub.isShown && pub.alpha > 0f) {
            return pub
        }
        return candidate
    }

    @JvmStatic
    fun resolveCardCanvasLeft(row: View?, bgOrContent: View): Float {
        val baseLeft = bgOrContent.left.toFloat()
        if (row == null) return baseLeft
        val contentTx = computeInnerContentSwipeTx(row)
        val deltaTx = contentTx - bgOrContent.translationX
        return if (abs(deltaTx) > 0.05f) baseLeft + deltaTx else baseLeft
    }

    internal fun computeInnerContentSwipeTx(row: View): Float {
        ensureRowHandles(row)
        val rowTx = row.translationX
        val logical = runCatching { (getTranslationMethod?.invoke(row) as? Number)?.toFloat() }.getOrNull()
        if (logical != null && abs(logical) > 0.05f && abs(rowTx) < 0.05f) {
            return logical
        }
        val candidates = arrayOf(
            runCatching { getShowingLayoutMethod?.invoke(row) as? View }.getOrNull(),
            runCatching { privateLayoutField?.get(row) as? View }.getOrNull(),
            runCatching { publicLayoutField?.get(row) as? View }.getOrNull(),
            runCatching { childrenContainerField?.get(row) as? View }.getOrNull(),
        )
        for (v in candidates) {
            if (v != null && v.isShown && abs(v.translationX) > 0.05f) {
                return v.translationX
            }
        }
        return 0f
    }

    private fun ensureRowHandles(row: View) {
        if (rowHandlesResolved && rowClassCache?.isInstance(row) == true) return
        synchronized(this) {
            if (rowHandlesResolved && rowClassCache?.isInstance(row) == true) return
            val loader = row.javaClass.classLoader ?: return
            val rowCls = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.notification.row.ExpandableNotificationRow",
                loader
            ) ?: row.javaClass
            rowClassCache = rowCls
            getShowingLayoutMethod = runCatching {
                rowCls.getMethod("getShowingLayout").apply { isAccessible = true }
            }.getOrNull()
            getTranslationMethod = runCatching {
                rowCls.getMethod("getTranslation").apply { isAccessible = true }
            }.getOrNull()
            privateLayoutField = runCatching {
                rowCls.getDeclaredField("mPrivateLayout").apply { isAccessible = true }
            }.getOrNull()
            publicLayoutField = runCatching {
                rowCls.getDeclaredField("mPublicLayout").apply { isAccessible = true }
            }.getOrNull()
            childrenContainerField = runCatching {
                rowCls.getDeclaredField("mChildrenContainer").apply { isAccessible = true }
            }.getOrNull()
            onKeyguardField = runCatching {
                rowCls.getDeclaredField("mOnKeyguard").apply { isAccessible = true }
            }.getOrNull()
            rowHandlesResolved = true
        }
    }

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
        return runCatching {
            val initializerHolder = runCatching {
                val sysUiAppClass = Class.forName("com.android.systemui.SystemUIApplication", false, loader)
                val field = sysUiAppClass.declaredFields.firstOrNull {
                    it.name == "mInitializer" || it.type.name.endsWith("SystemUIInitializer")
                }?.apply { isAccessible = true }
                field?.get(app)
            }.getOrNull()

            if (initializerHolder != null) {
                val getComp = initializerHolder.javaClass.methods.firstOrNull {
                    it.name == "getSysUIComponent" && it.parameterCount == 0
                }
                getComp?.invoke(initializerHolder)?.let { return it }
            }

            val factoryProvider = Class.forName("com.android.systemui.SystemUIAppComponentFactoryBase", false, loader)
            val compField = factoryProvider.declaredFields.firstOrNull {
                it.name == "systemUIInitializer" || it.type.name.endsWith("SystemUIInitializer")
            }?.apply { isAccessible = true }
            val staticInit = compField?.get(null)
            staticInit?.javaClass?.methods?.firstOrNull {
                it.name == "getSysUIComponent" && it.parameterCount == 0
            }?.invoke(staticInit)
        }.onFailure {
            onPanelWarning("sysui-graph", it)
        }.getOrNull()
    }

    @JvmStatic
    fun onRuntimeAttached(runtime: Any, combinedQs: Any, notificationCards: Any, app: Application) {
        hostAppRef = WeakReference(app)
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
            if (transparencyPrefListener == null) {
                ModuleRuntime.nativePrefs()?.let { prefs ->
                    val l = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
                        if (key == null ||
                            key == PrefKeys.AOSP_NOTIFICATION_CARDS ||
                            key == PrefKeys.AOSP_NOTIF_TRANSPARENCY_SHADE ||
                            key == PrefKeys.AOSP_NOTIF_TRANSPARENCY_LOCKSCREEN
                        ) {
                            lastStandaloneDriveUptimeMs = 0L
                            lastSyncedCardsEnabled = null
                            Handler(Looper.getMainLooper()).post {
                                val activeRows = synchronized(trackedCardRows) { trackedCardRows.toList() }
                                activeRows.forEach { r ->
                                    r.invalidate()
                                    (r.parent as? View)?.invalidate()
                                }
                                val activeShelves = synchronized(trackedShelves) { trackedShelves.toList() }
                                activeShelves.forEach { s ->
                                    s.invalidate()
                                    (s.parent as? View)?.invalidate()
                                }
                            }
                        }
                    }
                    transparencyPrefListener = l
                    prefs.registerOnSharedPreferenceChangeListener(l)
                }
            }
            HookLog.i(TAG, "AOSP Panels runtime attached to ${app.packageName}")
        }.onFailure {
            HookLog.w(TAG, "Failed to bind NotificationCards reflection handles", it)
        }
    }

    /**
     * Drives `NotificationCards` ONLY when `CombinedQs` (`ShadeDecor.onPreDraw`) is disabled so
     * `ShadeDecor` + `dispatchDraw` never double-traverse the notification view hierarchy per frame.
     */
    internal fun driveWindowNotificationCards(shadeWindow: View) {
        if (isCombinedQsEnabled()) return
        val cards = cardsRef?.get() ?: return
        val enabled = isNotificationCardsEnabled()
        val now = SystemClock.uptimeMillis()
        if (enabled && now - lastStandaloneDriveUptimeMs < 7L) return
        lastStandaloneDriveUptimeMs = now
        val root = shadeWindow.rootView ?: shadeWindow
        runCatching {
            if (lastSyncedCardsEnabled != enabled) {
                cardsSetEnabled?.invoke(cards, enabled)
                lastSyncedCardsEnabled = enabled
            }
            if (enabled) {
                cardsUpdate?.invoke(cards, root)
            } else {
                cardsClear?.invoke(cards)
            }
        }
    }
}

internal object AospPanelsHooker {
    private const val TAG = "ColorOSNative-Panels"
    @Volatile private var entryInstance: Any? = null

    private fun ensureEntryInstance(): Any {
        entryInstance?.let { return it }
        synchronized(this) {
            entryInstance?.let { return it }
            val modLoader = requireNotNull(AospPanelsBridge::class.java.classLoader) {
                "Module ClassLoader unavailable"
            }
            val entryClass = Class.forName("dev.oos.nativepanels.ModuleEntry", true, modLoader)
            return entryClass
                .getConstructor(XposedModule::class.java)
                .newInstance(ModuleRuntime.requireModule())
                .also { entryInstance = it }
        }
    }

    fun hook(loader: ClassLoader) {
        installIconManagerSafetyGuard(loader)
        ColorOs17NotificationFixes.install(loader)
        ColorOs17QsFixes.install(loader)
        installDonorPanels(loader)
        installStandaloneNotificationCardsDriver(loader)
    }

    fun installOptionalHost(packageName: String, loader: ClassLoader) {
        if (!AospPanelsBridge.isNativeSettingsThemeEnabled()) return
        runCatching {
            val modLoader = requireNotNull(AospPanelsBridge::class.java.classLoader)
            val entry = ensureEntryInstance()
            val entryClass = Class.forName("dev.oos.nativepanels.ModuleEntry", true, modLoader)
            val optClass = Class.forName("dev.oos.nativepanels.OptionalHostHooks", true, modLoader)
            val installMethod = optClass.getDeclaredMethod(
                "install",
                entryClass,
                String::class.java,
                ClassLoader::class.java,
            ).apply { isAccessible = true }
            installMethod.invoke(null, entry, packageName, loader)
            HookLog.i(TAG, "Installed AOSP Panels optional host hooks for $packageName")
        }.onFailure {
            HookLog.w(TAG, "Optional host hooks skipped for $packageName", it)
        }
    }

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
            val entry = ensureEntryInstance()
            entry.javaClass.getMethod("installSystemUi", ClassLoader::class.java).invoke(entry, loader)
            HookLog.i(TAG, "Integrated AOSP Panels engine installed")
        }.onFailure {
            HookLog.e(TAG, "Failed to install integrated AOSP Panels engine", it)
        }
    }

    private fun installStandaloneNotificationCardsDriver(loader: ClassLoader) {
        runCatching {
            val cls = Reflect.findClassIfExists(
                "com.android.systemui.shade.NotificationShadeWindowView",
                loader,
            ) ?: return
            cls.declaredMethods.firstOrNull {
                it.name == "dispatchDraw" && it.parameterCount == 1
            }?.let { method ->
                ModuleRuntime.hookFast("panels:standalone-notif-cards:${cls.simpleName}", method, XposedInterface.Hooker { chain ->
                    val view = chain.thisObject as? View
                    if (view != null && !AospPanelsBridge.isCombinedQsEnabled()) {
                        AospPanelsBridge.driveWindowNotificationCards(view)
                    }
                    chain.proceed()
                })
            }
        }.onFailure {
            HookLog.w(TAG, "Standalone notification cards driver skipped", it)
        }
    }
}
