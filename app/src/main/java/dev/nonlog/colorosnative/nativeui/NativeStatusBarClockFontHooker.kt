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
 * Applies Google Sans Flex (or user-selected Inter / Manrope / Figtree) directly from module APK
 * DirectByteBuffer to:
 * 1. Status Bar top-left `com.android.systemui.statusbar.policy.Clock` (Home, Shade & Lockscreen status bar)
 * 2. Quick Settings & Shade header clocks (`clock`, `expandedClock`), `date` (`TextClock`), and `battery` text.
 *
 * Uses `Typeface.CustomFallbackBuilder` so it remains 100% immune to ColorOS `OplusFontUtils`
 * and custom global fonts, and updates all live views immediately on preference change.
 */
internal object NativeStatusBarClockFontHooker {
    private const val TAG = "ColorOSNative-ClockFont"

    const val STYLE_GOOGLE_SANS_FLEX = 1
    const val STYLE_INTER = 2
    const val STYLE_MANROPE = 3
    const val STYLE_FIGTREE = 4

    private val typefaceCache = ConcurrentHashMap<String, Typeface>()
    private val trackedStatusBarClocks = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<TextView, Boolean>()))
    private val trackedHeaderViews = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<TextView, Boolean>()))
    private val trackedExpandedClocks = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<TextView, Boolean>()))
    private val originalClockTypefaces = Collections.synchronizedMap(WeakHashMap<TextView, Typeface>())
    private val internalApplying = ThreadLocal<Boolean>()

    @Volatile private var prefListenerRegistered = false
    @Volatile private var defaultSansMedium: Typeface? = null

    fun isEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.STATUS_BAR_CLOCK_FONT, true)

    fun currentStyle(): Int =
        ModuleRuntime.getInt(PrefKeys.STATUS_BAR_CLOCK_FONT_STYLE, STYLE_GOOGLE_SANS_FLEX)
            .coerceIn(STYLE_GOOGLE_SANS_FLEX, STYLE_FIGTREE)

    fun hook(loader: ClassLoader) {
        ensurePrefListener()
        hookStatusBarClock(loader)
    }

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    private fun ensurePrefListener() {
        if (prefListenerRegistered) return
        val prefs = ModuleRuntime.nativePrefs() ?: return
        prefListenerRegistered = true
        val main = Handler(Looper.getMainLooper())
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            when (key) {
                null,
                PrefKeys.STATUS_BAR_CLOCK_FONT,
                PrefKeys.STATUS_BAR_CLOCK_FONT_STYLE -> {
                    main.post { refreshAllTrackedViews() }
                }
            }
        }
        prefs.registerOnSharedPreferenceChangeListener(listener)
    }

    private fun assetForStyle(style: Int): String = when (style) {
        STYLE_INTER -> "assets/clock_fonts/Inter.ttf"
        STYLE_MANROPE -> "assets/clock_fonts/Manrope.ttf"
        STYLE_FIGTREE -> "assets/clock_fonts/Figtree.ttf"
        else -> "assets/clock_fonts/GoogleSansFlex.ttf"
    }

    private fun loadClockTypeface(style: Int, weight: Int): Typeface? {
        val cacheKey = "$style:$weight"
        typefaceCache[cacheKey]?.let { return it }
        val assetPath = assetForStyle(style)
        return runCatching {
            ZipFile(ModuleRuntime.moduleSourceDir()).use { zip ->
                val entry = zip.getEntry(assetPath) ?: return null
                val bytes = zip.getInputStream(entry).use { it.readBytes() }
                val direct = ByteBuffer.allocateDirect(bytes.size)
                direct.put(bytes)
                direct.flip()
                val axes = if (style == STYLE_GOOGLE_SANS_FLEX) {
                    arrayOf(
                        FontVariationAxis("wght", weight.toFloat()),
                        FontVariationAxis("ROND", 0f),
                    )
                } else {
                    arrayOf(FontVariationAxis("wght", weight.toFloat()))
                }
                val font = runCatching {
                    Font.Builder(direct)
                        .setWeight(weight)
                        .setFontVariationSettings(axes)
                        .build()
                }.getOrElse {
                    direct.rewind()
                    Font.Builder(direct).setWeight(weight).build()
                }
                val family = FontFamily.Builder(font).build()
                Typeface.CustomFallbackBuilder(family)
                    .setStyle(font.style)
                    .setSystemFallback("sans-serif")
                    .build()
                    .also { typefaceCache[cacheKey] = it }
            }
        }.onFailure {
            HookLog.w(TAG, "Failed loading clock typeface ($assetPath wght=$weight)", it)
        }.getOrNull()
    }

    fun resolveMediumTypeface(): Typeface {
        if (isEnabled()) {
            loadClockTypeface(currentStyle(), 500)?.let { return it }
        }
        return defaultSansMedium ?: Typeface.create("sans-serif-medium", Typeface.NORMAL).also {
            defaultSansMedium = it
        }
    }

    fun resolveExpandedClockTypeface(): Typeface {
        if (isEnabled()) {
            loadClockTypeface(currentStyle(), 500)?.let { return it }
        }
        return resolveMediumTypeface()
    }

    fun applyToShadeHeaderViews(
        clock: TextView?,
        expandedClock: TextView?,
        date: TextClock?,
        battery: TextView?,
    ) {
        ensurePrefListener()
        val medTf = resolveMediumTypeface()
        val bigTf = resolveExpandedClockTypeface()
        listOfNotNull(clock, date, battery).forEach { tv ->
            trackedHeaderViews.add(tv)
            applyTypefaceInternal(tv, medTf, tabular = tv === clock || tv === battery)
        }
        expandedClock?.let { tv ->
            trackedExpandedClocks.add(tv)
            applyTypefaceInternal(tv, bigTf, tabular = true)
        }
    }

    private fun applyTypefaceInternal(tv: TextView, tf: Typeface, tabular: Boolean) {
        internalApplying.set(true)
        try {
            if (tv.typeface !== tf) {
                tv.typeface = tf
            }
            if (tabular && isEnabled()) {
                val desiredFeatures = "tnum"
                if (tv.fontFeatureSettings != desiredFeatures) {
                    tv.fontFeatureSettings = desiredFeatures
                }
            }
        } finally {
            internalApplying.remove()
        }
    }

    private fun syncStatusBarClock(tv: TextView) {
        trackedStatusBarClocks.add(tv)
        if (!originalClockTypefaces.containsKey(tv) && tv.typeface != null) {
            originalClockTypefaces[tv] = tv.typeface
        }
        if (isEnabled()) {
            val tf = loadClockTypeface(currentStyle(), 500) ?: return
            applyTypefaceInternal(tv, tf, tabular = true)
        } else {
            val orig = originalClockTypefaces[tv] ?: defaultSansMedium
                ?: Typeface.create("sans-serif-medium", Typeface.NORMAL)
            applyTypefaceInternal(tv, orig, tabular = false)
        }
    }

    private fun refreshAllTrackedViews() {
        val medTf = resolveMediumTypeface()
        val bigTf = resolveExpandedClockTypeface()
        val sbSnapshot = synchronized(trackedStatusBarClocks) { trackedStatusBarClocks.toList() }
        sbSnapshot.forEach { tv ->
            runCatching {
                syncStatusBarClock(tv)
                tv.requestLayout()
                tv.invalidate()
            }
        }
        val hdrSnapshot = synchronized(trackedHeaderViews) { trackedHeaderViews.toList() }
        hdrSnapshot.forEach { tv ->
            runCatching {
                applyTypefaceInternal(tv, medTf, tabular = tv !is TextClock)
                tv.requestLayout()
                tv.invalidate()
            }
        }
        val bigSnapshot = synchronized(trackedExpandedClocks) { trackedExpandedClocks.toList() }
        bigSnapshot.forEach { tv ->
            runCatching {
                applyTypefaceInternal(tv, bigTf, tabular = true)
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

            listOf("onAttachedToWindow", "updateClock", "reloadDimens").forEach { mName ->
                clockClass.declaredMethods.filter { it.name == mName }.forEach { method ->
                    deoptimizeSafe(method)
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
                deoptimizeSafe(method)
                ModuleRuntime.hookFast("clock-font:guard:${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    if (internalApplying.get() == true) {
                        return@Hooker chain.proceed()
                    }
                    val tv = chain.thisObject as? TextView ?: return@Hooker chain.proceed()
                    trackedStatusBarClocks.add(tv)
                    val incoming = chain.args.firstOrNull() as? Typeface
                    if (incoming != null) {
                        originalClockTypefaces[tv] = incoming
                    }
                    if (!isEnabled()) {
                        return@Hooker chain.proceed()
                    }
                    val tf = loadClockTypeface(currentStyle(), 500) ?: return@Hooker chain.proceed()
                    val args = chain.args.toTypedArray()
                    if (args.isNotEmpty() && (args[0] == null || args[0] is Typeface)) {
                        args[0] = tf
                    }
                    chain.proceed(args)
                })
            }

            HookLog.i(TAG, "Installed Status Bar & Header Google Sans Flex clock/date font hooker")
        }.onFailure {
            HookLog.w(TAG, "Status Bar clock font hook skipped", it)
        }
    }
}
