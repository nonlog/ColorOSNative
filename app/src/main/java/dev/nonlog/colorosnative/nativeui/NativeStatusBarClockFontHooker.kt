package dev.nonlog.colorosnative.nativeui

import android.content.SharedPreferences
import android.graphics.Typeface
import android.graphics.fonts.Font
import android.graphics.fonts.FontFamily
import android.graphics.fonts.FontVariationAxis
import android.os.Handler
import android.os.Looper
import android.widget.TextClock
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Executable
import java.lang.reflect.Modifier
import java.nio.ByteBuffer
import java.util.Collections
import java.util.WeakHashMap
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.ZipFile

/**
 * Applies authentic Android 17 Evolution X (`marble`) rounded Google Sans Flex typography
 * directly from module APK `DirectByteBuffer` to:
 * 1. Status Bar top-left `com.android.systemui.statusbar.policy.Clock` (`wght=600, ROND=100, opsz=14`)
 * 2. Quick Settings & Shade header small `clock` (`wght=600, ROND=100, opsz=14`),
 *    expanded `expandedClock` (`wght=600, ROND=100, opsz=36`), and `date` / `battery` (`wght=500, ROND=100, opsz=14`).
 *
 * Strips ColorOS `"tnum"` tabular numerals and positive `letterSpacing` so digit kerning,
 * weight, and rounded stroke terminals match `marble` 1:1.
 */
internal object NativeStatusBarClockFontHooker {
    private const val TAG = "ColorOSNative-ClockFont"
    private const val GOOGLE_SANS_FLEX_ASSET = "assets/clock_fonts/GoogleSansFlex.ttf"

    private data class OrigClockStyle(
        val typeface: Typeface?,
        val fontFeatures: String?,
        val letterSpacing: Float,
    )

    private val typefaceCache = ConcurrentHashMap<String, Typeface>()
    private val trackedStatusBarClocks = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<TextView, Boolean>()))
    private val trackedSmallHeaderClocks = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<TextView, Boolean>()))
    private val trackedHeaderMetaViews = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<TextView, Boolean>()))
    private val trackedExpandedClocks = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<TextView, Boolean>()))
    private val originalClockStyles = Collections.synchronizedMap(WeakHashMap<TextView, OrigClockStyle>())
    private val internalApplying = ThreadLocal<Boolean>()

    @Volatile private var cachedFontBytes: ByteArray? = null
    @Volatile private var prefListenerRegistered = false
    @Volatile private var defaultSansMedium: Typeface? = null

    fun isEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.STATUS_BAR_CLOCK_FONT, true)

    fun hook(loader: ClassLoader) {
        ensurePrefListener()
        hookStatusBarClock(loader)
    }

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    @Volatile private var prefListener: SharedPreferences.OnSharedPreferenceChangeListener? = null

    private fun ensurePrefListener() {
        if (prefListenerRegistered) return
        val prefs = ModuleRuntime.nativePrefs() ?: return
        prefListenerRegistered = true
        val main = Handler(Looper.getMainLooper())
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            when (key) {
                null,
                PrefKeys.STATUS_BAR_CLOCK_FONT -> {
                    main.post { refreshAllTrackedViews() }
                }
            }
        }
        prefListener = listener
        prefs.registerOnSharedPreferenceChangeListener(listener)
    }

    private fun readGoogleSansFlexBytes(): ByteArray? {
        cachedFontBytes?.let { return it }
        return synchronized(this) {
            cachedFontBytes?.let { return@synchronized it }
            runCatching {
                ZipFile(ModuleRuntime.moduleSourceDir()).use { zip ->
                    val entry = zip.getEntry(GOOGLE_SANS_FLEX_ASSET) ?: return@use null
                    zip.getInputStream(entry).use { it.readBytes() }
                }
            }.getOrNull()?.also { cachedFontBytes = it }
        }
    }

    private fun loadGoogleSansFlex(weight: Int, opsz: Float, rond: Float = 100f): Typeface? {
        val cacheKey = "$weight:$opsz:$rond"
        typefaceCache[cacheKey]?.let { return it }
        val bytes = readGoogleSansFlexBytes() ?: return null
        return runCatching {
            val direct = ByteBuffer.allocateDirect(bytes.size)
            direct.put(bytes)
            direct.flip()
            val axes = arrayOf(
                FontVariationAxis("wght", weight.toFloat()),
                FontVariationAxis("ROND", rond),
                FontVariationAxis("opsz", opsz),
                FontVariationAxis("wdth", 100f),
                FontVariationAxis("GRAD", 0f),
            )
            val font = runCatching {
                Font.Builder(direct)
                    .setWeight(weight)
                    .setFontVariationSettings(axes)
                    .build()
            }.getOrElse {
                direct.rewind()
                Font.Builder(direct)
                    .setWeight(weight)
                    .setFontVariationSettings(
                        arrayOf(
                            FontVariationAxis("wght", weight.toFloat()),
                            FontVariationAxis("ROND", rond),
                        )
                    )
                    .build()
            }
            val family = FontFamily.Builder(font).build()
            Typeface.CustomFallbackBuilder(family)
                .setStyle(font.style)
                .setSystemFallback("sans-serif")
                .build()
                .also { typefaceCache[cacheKey] = it }
        }.onFailure {
            HookLog.w(TAG, "Failed loading Google Sans Flex (wght=$weight opsz=$opsz ROND=$rond)", it)
        }.getOrNull()
    }

    private fun fallbackMedium(): Typeface =
        defaultSansMedium ?: Typeface.create("sans-serif-medium", Typeface.NORMAL).also {
            defaultSansMedium = it
        }

    fun resolveStatusBarClockTypeface(): Typeface {
        if (isEnabled()) {
            loadGoogleSansFlex(weight = 600, opsz = 14f, rond = 100f)?.let { return it }
        }
        return fallbackMedium()
    }

    fun resolveMediumTypeface(): Typeface {
        if (isEnabled()) {
            loadGoogleSansFlex(weight = 500, opsz = 14f, rond = 100f)?.let { return it }
        }
        return fallbackMedium()
    }

    fun resolveExpandedClockTypeface(): Typeface {
        if (isEnabled()) {
            loadGoogleSansFlex(weight = 600, opsz = 36f, rond = 100f)?.let { return it }
        }
        return fallbackMedium()
    }

    fun applyToShadeHeaderViews(
        clock: TextView?,
        expandedClock: TextView?,
        date: TextClock?,
        battery: TextView?,
    ) {
        ensurePrefListener()
        val smallClockTf = resolveStatusBarClockTypeface()
        val metaTf = resolveMediumTypeface()
        val bigClockTf = resolveExpandedClockTypeface()
        clock?.let { tv ->
            trackedSmallHeaderClocks.add(tv)
            applyClockTypography(tv, smallClockTf)
        }
        listOfNotNull(date, battery).forEach { tv ->
            trackedHeaderMetaViews.add(tv)
            applyClockTypography(tv, metaTf, targetLetterSpacing = if (tv === date) 0.01f else 0f)
        }
        expandedClock?.let { tv ->
            trackedExpandedClocks.add(tv)
            applyClockTypography(tv, bigClockTf)
        }
    }

    private fun applyClockTypography(tv: TextView, tf: Typeface, targetLetterSpacing: Float = 0f) {
        if (!originalClockStyles.containsKey(tv)) {
            originalClockStyles[tv] = OrigClockStyle(
                typeface = tv.typeface,
                fontFeatures = tv.fontFeatureSettings,
                letterSpacing = tv.letterSpacing,
            )
        }
        internalApplying.set(true)
        try {
            if (isEnabled()) {
                if (tv.typeface !== tf) {
                    tv.typeface = tf
                }
                // Proportional kerning (no "tnum" monospaced digit box) matches marble 1:1
                if (!tv.fontFeatureSettings.isNullOrEmpty()) {
                    tv.fontFeatureSettings = ""
                }
                if (tv.letterSpacing != targetLetterSpacing) {
                    tv.letterSpacing = targetLetterSpacing
                }
            } else {
                val orig = originalClockStyles[tv]
                val targetTf = orig?.typeface ?: tf
                if (tv.typeface !== targetTf) {
                    tv.typeface = targetTf
                }
                if (tv.fontFeatureSettings != orig?.fontFeatures) {
                    tv.fontFeatureSettings = orig?.fontFeatures
                }
                if (orig != null && tv.letterSpacing != orig.letterSpacing) {
                    tv.letterSpacing = orig.letterSpacing
                }
            }
        } finally {
            internalApplying.remove()
        }
    }

    private fun syncStatusBarClock(tv: TextView) {
        trackedStatusBarClocks.add(tv)
        if (isEnabled()) {
            if (!originalClockStyles.containsKey(tv)) {
                originalClockStyles[tv] = OrigClockStyle(
                    typeface = tv.typeface,
                    fontFeatures = tv.fontFeatureSettings,
                    letterSpacing = tv.letterSpacing,
                )
            }
            val tf = resolveStatusBarClockTypeface()
            applyClockTypography(tv, tf, targetLetterSpacing = 0f)
        } else {
            val orig = originalClockStyles.remove(tv) ?: return
            internalApplying.set(true)
            try {
                tv.typeface = orig.typeface ?: fallbackMedium()
                tv.fontFeatureSettings = orig.fontFeatures
                if (tv.letterSpacing != orig.letterSpacing) {
                    tv.letterSpacing = orig.letterSpacing
                }
            } finally {
                internalApplying.remove()
            }
        }
    }

    private fun refreshAllTrackedViews() {
        val smallClockTf = resolveStatusBarClockTypeface()
        val metaTf = resolveMediumTypeface()
        val bigClockTf = resolveExpandedClockTypeface()

        val sbSnapshot = synchronized(trackedStatusBarClocks) { trackedStatusBarClocks.toList() }
        sbSnapshot.forEach { tv ->
            runCatching {
                syncStatusBarClock(tv)
                tv.requestLayout()
                tv.invalidate()
            }
        }
        val hdrClockSnapshot = synchronized(trackedSmallHeaderClocks) { trackedSmallHeaderClocks.toList() }
        hdrClockSnapshot.forEach { tv ->
            runCatching {
                applyClockTypography(tv, smallClockTf, targetLetterSpacing = 0f)
                tv.requestLayout()
                tv.invalidate()
            }
        }
        val hdrMetaSnapshot = synchronized(trackedHeaderMetaViews) { trackedHeaderMetaViews.toList() }
        hdrMetaSnapshot.forEach { tv ->
            runCatching {
                applyClockTypography(tv, metaTf, targetLetterSpacing = if (tv is TextClock) 0.01f else 0f)
                tv.requestLayout()
                tv.invalidate()
            }
        }
        val bigSnapshot = synchronized(trackedExpandedClocks) { trackedExpandedClocks.toList() }
        bigSnapshot.forEach { tv ->
            runCatching {
                applyClockTypography(tv, bigClockTf, targetLetterSpacing = 0f)
                tv.requestLayout()
                tv.invalidate()
            }
        }
    }

    private fun hookStatusBarClock(loader: ClassLoader) {
        runCatching {
            val clockClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.policy.Clock",
                loader,
            ) ?: return

            listOf(
                "onAttachedToWindow",
                "updateClock",
                "reloadDimens",
                "onConfigurationChanged",
                "onDensityOrFontScaleChanged",
            ).forEach { mName ->
                clockClass.declaredMethods.filter { it.name == mName }.forEach { method ->
                    ModuleRuntime.hookFast("clock-font:$mName:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        val tv = chain.thisObject as? TextView
                        if (tv != null) {
                            runCatching { syncStatusBarClock(tv) }
                        }
                        res
                    })
                }
            }

            clockClass.declaredMethods.filter {
                it.name == "setTypeface" || it.name == "setFontTypeface"
            }.forEach { method ->
                val hasArgs = method.parameterCount >= 1
                ModuleRuntime.hookFast("clock-font:guard:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    if (internalApplying.get() == true) {
                        return@Hooker chain.proceed()
                    }
                    val tv = chain.thisObject as? TextView ?: return@Hooker chain.proceed()
                    trackedStatusBarClocks.add(tv)
                    val incoming = if (hasArgs) chain.getArg(0) as? Typeface else null
                    if (incoming != null && !originalClockStyles.containsKey(tv)) {
                        originalClockStyles[tv] = OrigClockStyle(incoming, tv.fontFeatureSettings, tv.letterSpacing)
                    }
                    if (!isEnabled()) {
                        return@Hooker chain.proceed()
                    }
                    val tf = resolveStatusBarClockTypeface()
                    val res = if (incoming === tf) {
                        chain.proceed()
                    } else {
                        val args = chain.args.toTypedArray()
                        if (args.isNotEmpty() && (args[0] == null || args[0] is Typeface)) {
                            args[0] = tf
                        }
                        chain.proceed(args)
                    }
                    runCatching {
                        if (!tv.fontFeatureSettings.isNullOrEmpty()) tv.fontFeatureSettings = ""
                        if (tv.letterSpacing != 0f) tv.letterSpacing = 0f
                    }
                    res
                })
            }

            HookLog.i(TAG, "Installed marble Google Sans Flex (wght=600, ROND=100, proportional) clock/date hooker")
        }.onFailure {
            HookLog.w(TAG, "Status Bar clock font hook skipped", it)
        }
    }
}
