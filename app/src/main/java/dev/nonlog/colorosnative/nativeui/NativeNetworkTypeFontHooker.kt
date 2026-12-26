package dev.nonlog.colorosnative.nativeui

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.graphics.Rect
import android.graphics.Typeface
import android.graphics.fonts.Font
import android.graphics.fonts.FontFamily
import android.os.SystemClock
import android.telephony.SubscriptionManager
import android.telephony.TelephonyManager
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ReplacementSpan
import android.util.LruCache
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Constructor
import java.lang.reflect.Executable
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.lang.reflect.Proxy
import java.nio.ByteBuffer
import java.util.Collections
import java.util.WeakHashMap
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.ZipFile
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.roundToInt

/**
 * Restores authentic Android 17 `5G` / `4G` / `LTE` network-type rendering on ColorOS 17 across BOTH:
 * 1. Dual-SIM Compose stacked mobile indicators (`OplusStackedMobileIconLayoutStrategyKt#NetworkTypeText-*`)
 * 2. Single-SIM `OplusStatusBarMobileViewBinder$Os17Binding` (`mobileTypeText`)
 *
 * Supports two selectable styles (both 100% immune to global custom Latin fonts like `PingFangOne-VF.ttf`):
 * - `STYLE_VECTOR` (0, default): Renders crisp `marble` Evolution X Android 17 vector artwork
 *   (or the user's imported `.apk` / `.zip` Status Bar Icon Pack `5G`/`LTE` glyph!) via Compose
 *   `IconKt.Icon(ImageBitmap, ...)` on Dual-SIM and a dynamic-tint `ReplacementSpan` on Single-SIM.
 * - `STYLE_FONT` (1): Renders isolated `GoogleSansRounded-Bold.ttf` built directly from APK
 *   `DirectByteBuffer` via `Font.Builder` + `Typeface.CustomFallbackBuilder`.
 */
internal object NativeNetworkTypeFontHooker {
    private const val TAG = "ColorOSNative-5GFont"
    private const val FONT_ASSET_PATH = "assets/fonts/GoogleSansRounded-Bold.ttf"
    private const val COMPOSE_PKG = "com.android.systemui.statusbar.pipeline.shared.ui.composable"

    const val STYLE_VECTOR = 0
    const val STYLE_FONT = 1

    @Volatile private var cachedTypeface: Typeface? = null
    @Volatile private var prefListenerRegistered = false
    @Volatile private var lastNrSaCheckUptimeMs: Long = 0L
    @Volatile private var cachedActiveSubIsNrSa: Boolean = false

    private val vectorBitmapCache = LruCache<String, Bitmap>(64)
    private val composeImageBitmapCache = LruCache<String, Any>(64)
    private val modelGetterCache = ConcurrentHashMap<Class<*>, List<Method>>()
    private val trackedOs17Bindings = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<Any, Boolean>()))

    private fun isEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.NATIVE_NETWORK_TYPE_FONT, true)

    private fun currentStyle(): Int = STYLE_VECTOR

    fun hook(loader: ClassLoader) {
        ensurePrefListener()
        hookDualSimComposeNetworkType(loader)
        hookDualSimBigTypeStrategy(loader)
        hookSingleSimOs17NetworkType(loader)
    }

    @Volatile private var prefListener: SharedPreferences.OnSharedPreferenceChangeListener? = null

    private fun ensurePrefListener() {
        if (prefListenerRegistered) return
        val prefs = ModuleRuntime.nativePrefs() ?: return
        prefListenerRegistered = true
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            when (key) {
                null,
                PrefKeys.NATIVE_NETWORK_TYPE_FONT,
                PrefKeys.NETWORK_TYPE_STYLE,
                PrefKeys.STATUS_BAR_ICON_PACK_MODE,
                PrefKeys.STATUS_BAR_ICON_PACK_FILE -> {
                    synchronized(vectorBitmapCache) { vectorBitmapCache.evictAll() }
                    synchronized(composeImageBitmapCache) { composeImageBitmapCache.evictAll() }
                }
            }
        }
        prefListener = listener
        prefs.registerOnSharedPreferenceChangeListener(listener)
    }

    private fun deoptimizeAll(loader: ClassLoader, simpleOrFqcn: String, methodName: String) {
        val fqcn = if (simpleOrFqcn.contains('.')) simpleOrFqcn else "$COMPOSE_PKG.$simpleOrFqcn"
        val cls = Reflect.findClassIfExists(fqcn, loader) ?: return
        cls.declaredMethods.filter { it.name == methodName }.forEach { deoptimizeSafe(it) }
    }

    private fun deoptimizeSafe(executable: Executable) {
        if (Modifier.isAbstract(executable.modifiers) || Modifier.isNative(executable.modifiers)) return
        runCatching { ModuleRuntime.requireModule().deoptimize(executable) }
    }

    @Synchronized
    private fun loadGoogleSansRoundedTypeface(): Typeface? {
        cachedTypeface?.let { return it }
        return runCatching {
            ZipFile(ModuleRuntime.moduleSourceDir()).use { zip ->
                val entry = zip.getEntry(FONT_ASSET_PATH) ?: return null
                val bytes = zip.getInputStream(entry).use { it.readBytes() }
                val direct = ByteBuffer.allocateDirect(bytes.size)
                direct.put(bytes)
                direct.flip()
                val font = Font.Builder(direct).build()
                val family = FontFamily.Builder(font).build()
                Typeface.CustomFallbackBuilder(family)
                    .setStyle(font.style)
                    .setSystemFallback("sans-serif")
                    .build()
                    .also { cachedTypeface = it }
            }
        }.onFailure {
            HookLog.w(TAG, "Failed to build GoogleSansRounded-Bold Typeface from APK", it)
        }.getOrNull()
    }

    private fun resolveHostContext(): Context? {
        AospPanelsBridge.hostApplicationContext()?.let { return it }
        return runCatching<Context?> {
            val app = Class.forName("android.app.ActivityThread")
                .getMethod("currentApplication")
                .invoke(null) as? Application
            app?.applicationContext
        }.getOrNull()
    }

    private fun buildCenteredVectorBitmap(hostContext: Context, label: String): Bitmap? {
        val packMode = ModuleRuntime.getInt(PrefKeys.STATUS_BAR_ICON_PACK_MODE, StatusBarIconPackStore.MODE_BUILTIN_EVOX)
        val packFile = ModuleRuntime.getString(PrefKeys.STATUS_BAR_ICON_PACK_FILE, "") ?: ""
        val dpi = hostContext.resources.displayMetrics.densityDpi
        val nightMask = hostContext.resources.configuration.uiMode and android.content.res.Configuration.UI_MODE_NIGHT_MASK
        val cacheKey = "vec:$dpi:$nightMask:$packMode:$packFile:${label.uppercase()}"
        synchronized(vectorBitmapCache) {
            vectorBitmapCache.get(cacheKey)?.let { if (!it.isRecycled) return it }
        }
        val drawable = NativeStatusBarIconsHooker.loadNetworkTypeDrawableForLabel(hostContext, label) ?: return null
        val w = drawable.intrinsicWidth.coerceAtLeast(1)
        val h = drawable.intrinsicHeight.coerceAtLeast(1)
        var bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        drawable.setBounds(0, 0, w, h)
        drawable.draw(Canvas(bmp))

        // Optically center non-transparent glyph rows vertically inside its bounds
        val rowPixels = IntArray(w)
        var minY = h
        var maxY = -1
        for (y in 0 until h) {
            bmp.getPixels(rowPixels, 0, w, 0, y, w, 1)
            for (x in 0 until w) {
                if ((rowPixels[x] ushr 24) != 0) {
                    if (y < minY) minY = y
                    maxY = y
                    break
                }
            }
        }
        if (maxY >= minY) {
            val dy = ((h - 1) / 2f) - ((minY + maxY) / 2f)
            if (abs(dy) >= 0.25f) {
                val shifted = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                val c = Canvas(shifted)
                c.translate(0f, dy)
                c.drawBitmap(bmp, 0f, 0f, null)
                bmp.recycle()
                bmp = shifted
            }
        }
        bmp.density = dpi
        synchronized(vectorBitmapCache) {
            vectorBitmapCache.put(cacheKey, bmp)
        }
        return bmp
    }

    private fun splitNetworkBadgeParts(rawLabel: String): Pair<String, String?> {
        val trimmed = rawLabel.trim()
        val upper = trimmed.uppercase().replace(" ", "").replace("_", "").replace("-", "")
        return when (upper) {
            "5GSA", "NR5GSA" -> "5G" to "SA"
            "5GA" -> "5G" to "A"
            "5GUW", "5GUWB" -> "5G" to "UW"
            "5GUC" -> "5G" to "UC"
            "5GE" -> "5G" to "E"
            else -> trimmed to null
        }
    }

    private fun buildGoogleSansBadgeBitmap(hostContext: Context, rawLabel: String): Bitmap? {
        if (rawLabel.isBlank()) return null
        val dpi = hostContext.resources.displayMetrics.densityDpi
        val cacheKey = "font:$dpi:${rawLabel.trim().uppercase()}"
        synchronized(vectorBitmapCache) {
            vectorBitmapCache.get(cacheKey)?.let { if (!it.isRecycled) return it }
        }
        val tf = loadGoogleSansRoundedTypeface() ?: return null
        val density = hostContext.resources.displayMetrics.density
        val (mainText, superText) = splitNetworkBadgeParts(rawLabel)
        if (mainText.isBlank()) return null

        val refSize = density * 24f
        val mainPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.SUBPIXEL_TEXT_FLAG).apply {
            typeface = tf
            color = Color.WHITE
            isFakeBoldText = false
            textSize = refSize
        }
        val refCapBounds = Rect()
        mainPaint.getTextBounds("5G", 0, 2, refCapBounds)
        val targetCapPx = (density * 10.8f).coerceAtLeast(10f)
        mainPaint.textSize = refSize * (targetCapPx / refCapBounds.height().coerceAtLeast(1).toFloat())

        val mainBounds = Rect()
        mainPaint.getTextBounds(mainText, 0, mainText.length, mainBounds)
        if (mainBounds.width() <= 0 || mainBounds.height() <= 0) return null

        var superPaint: Paint? = null
        val superBounds = Rect()
        var superGapPx = 0f
        if (!superText.isNullOrBlank()) {
            val sp = Paint(mainPaint).apply { textSize = refSize }
            val refSuperBounds = Rect()
            sp.getTextBounds(superText, 0, superText.length, refSuperBounds)
            val targetSuperCapPx = (density * 3.4f).coerceAtLeast(4f)
            sp.textSize = refSize * (targetSuperCapPx / refSuperBounds.height().coerceAtLeast(1).toFloat())
            sp.getTextBounds(superText, 0, superText.length, superBounds)
            if (superBounds.width() > 0 && superBounds.height() > 0) {
                superPaint = sp
                superGapPx = (density * 0.65f).coerceAtLeast(1f)
            }
        }

        val padX = ceil(density * 0.5f).toInt().coerceAtLeast(1)
        val totalInkW = mainBounds.width() + (if (superPaint != null) ceil(superGapPx).toInt() + superBounds.width() else 0)
        val bmpW = (totalInkW + padX * 2).coerceAtLeast(2)
        val bmpH = ceil(density * 11.4f).toInt().coerceAtLeast(mainBounds.height() + 4)
        val topOffset = (bmpH - mainBounds.height()) / 2f

        val bmp = Bitmap.createBitmap(bmpW, bmpH, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        val drawMainX = padX - mainBounds.left.toFloat()
        val drawMainY = topOffset - mainBounds.top.toFloat()
        canvas.drawText(mainText, drawMainX, drawMainY, mainPaint)

        if (superPaint != null && superText != null) {
            val superLeft = padX + mainBounds.width().toFloat() + superGapPx
            val drawSuperX = superLeft - superBounds.left.toFloat()
            val drawSuperY = (topOffset + density * 0.1f) - superBounds.top.toFloat()
            canvas.drawText(superText, drawSuperX, drawSuperY, superPaint)
        }

        bmp.density = dpi
        synchronized(vectorBitmapCache) {
            vectorBitmapCache.put(cacheKey, bmp)
        }
        return bmp
    }

    private fun buildBadgeBitmapForCurrentStyle(hostContext: Context, label: String): Bitmap? {
        return if (currentStyle() == STYLE_FONT) {
            buildGoogleSansBadgeBitmap(hostContext, label) ?: buildCenteredVectorBitmap(hostContext, label)
        } else {
            buildCenteredVectorBitmap(hostContext, label) ?: buildGoogleSansBadgeBitmap(hostContext, label)
        }
    }

    private fun extractNetworkTypeLabel(model: Any?): String? {
        if (model == null) return null
        if (model is CharSequence) return model.toString().takeIf { it.isNotBlank() }
        val clsName = model.javaClass.name
        if (clsName.endsWith("Empty") || clsName.endsWith("None") || clsName.endsWith("Hidden")) return null

        fun zeroArgGetters(c: Class<*>): List<Method> = modelGetterCache.getOrPut(c) {
            c.methods.filter { m ->
                m.parameterCount == 0 &&
                    m.declaringClass != Any::class.java &&
                    !m.name.startsWith("hashCode") &&
                    !m.name.startsWith("toString") &&
                    !m.name.startsWith("getClass")
            }.sortedWith(compareBy<Method>({ it.name }, { it.returnType.name }))
        }

        // Direct String getters or nested value object (e.g. DefaultNetworkTypeText -> NetworkTypeTextItem -> Strings)
        runCatching {
            val getters = zeroArgGetters(model.javaClass)
            val directStrings = getters.filter { it.returnType == String::class.java || it.returnType == CharSequence::class.java }
                .mapNotNull { (it.invoke(model) as? CharSequence)?.toString() }
                .filter { it.isNotBlank() }
            if (directStrings.isNotEmpty()) {
                return directStrings.first()
            }
            for (g in getters) {
                if (g.returnType.isPrimitive) continue
                val inner = runCatching { g.invoke(model) }.getOrNull() ?: continue
                if (inner === model) continue
                val innerStrings = zeroArgGetters(inner.javaClass)
                    .filter { it.returnType == String::class.java || it.returnType == CharSequence::class.java }
                    .mapNotNull { runCatching { (it.invoke(inner) as? CharSequence)?.toString() }.getOrNull() }
                if (innerStrings.isNotEmpty()) {
                    val first = innerStrings[0]
                    if (first.contains("5GSA", ignoreCase = true) || first.contains("5G_SA", ignoreCase = true)) {
                        return "5GSA"
                    }
                    if (innerStrings.size >= 3 && first != "TIGO_5G_CONNECTED" && first != "TIGO_5G_NOT_RESTRICTED") {
                        val combined = innerStrings[1] + innerStrings[2]
                        if (combined.isNotBlank()) return combined
                    }
                    if (first.isNotBlank()) return first
                }
            }
        }
        return null
    }

    /**
     * Evolution X 12.4 (`marble`, Android 17) displays `5Gˢᵃ` (`ic_5g_sa_mobiledata_updated`)
     * whenever the active data SIM is registered directly on NR Standalone (`NETWORK_TYPE_NR == 20`),
     * whereas ColorOS 17 maps NR Standalone to `FiveG.INSTANCE` (`"5G"`) outside T-Mobile US.
     */
    private fun queryIsActiveDataNrStandalone(hostContext: Context): Boolean {
        return runCatching {
            val tm = hostContext.getSystemService(TelephonyManager::class.java) ?: return false
            val activeSub = SubscriptionManager.getActiveDataSubscriptionId()
                .takeIf { it != SubscriptionManager.INVALID_SUBSCRIPTION_ID }
                ?: SubscriptionManager.getDefaultDataSubscriptionId()
            val subTm = if (activeSub != SubscriptionManager.INVALID_SUBSCRIPTION_ID) {
                tm.createForSubscriptionId(activeSub)
            } else {
                tm
            }
            if (subTm.dataNetworkType == TelephonyManager.NETWORK_TYPE_NR) return true
            if (subTm.voiceNetworkType == TelephonyManager.NETWORK_TYPE_NR) return true
            val ss = subTm.serviceState ?: return false
            ss.networkRegistrationInfoList?.any { reg ->
                reg.isNetworkRegistered && reg.accessNetworkTechnology == TelephonyManager.NETWORK_TYPE_NR
            } == true
        }.getOrDefault(false)
    }

    @Volatile
    private var cachedActiveNrSaSubId: Int = SubscriptionManager.INVALID_SUBSCRIPTION_ID

    private fun upgradeStandalone5gIfNeeded(hostContext: Context, rawLabel: String?): String? {
        if (rawLabel.isNullOrBlank()) return rawLabel
        val norm = rawLabel.trim().uppercase().replace(" ", "").replace("_", "")
        if (norm == "5GSA") return "5GSA"
        if (norm != "5G") return rawLabel
        val activeSub = runCatching {
            SubscriptionManager.getActiveDataSubscriptionId()
                .takeIf { it != SubscriptionManager.INVALID_SUBSCRIPTION_ID }
                ?: SubscriptionManager.getDefaultDataSubscriptionId()
        }.getOrDefault(SubscriptionManager.INVALID_SUBSCRIPTION_ID)
        val now = SystemClock.uptimeMillis()
        if (activeSub != cachedActiveNrSaSubId || now - lastNrSaCheckUptimeMs >= 2000L) {
            cachedActiveNrSaSubId = activeSub
            lastNrSaCheckUptimeMs = now
            cachedActiveSubIsNrSa = queryIsActiveDataNrStandalone(hostContext)
        }
        return if (cachedActiveSubIsNrSa) "5GSA" else rawLabel
    }

    private fun hookDualSimComposeNetworkType(loader: ClassLoader) {
        runCatching {
            val tf = loadGoogleSansRoundedTypeface()
            val composeFontFamilyClass = Reflect.findClassIfExists("androidx.compose.ui.text.font.FontFamily", loader) ?: return
            val androidTypefaceKt = Reflect.findClassIfExists("androidx.compose.ui.text.font.AndroidTypeface_androidKt", loader)
            val composeFontFamily = if (tf != null && androidTypefaceKt != null) {
                runCatching { androidTypefaceKt.getMethod("FontFamily", Typeface::class.java).invoke(null, tf) }.getOrNull()
            } else null

            val fontWeightClass = Reflect.findClassIfExists("androidx.compose.ui.text.font.FontWeight", loader) ?: return
            val weightCompanion = fontWeightClass.getField("Companion").get(null)
            val boldWeight = weightCompanion.javaClass.getMethod("getBold").invoke(weightCompanion)

            val strategyKtClass = Reflect.findClassIfExists("$COMPOSE_PKG.OplusStackedMobileIconLayoutStrategyKt", loader) ?: return
            val targetMethod = strategyKtClass.declaredMethods.firstOrNull { m ->
                m.name.startsWith("NetworkTypeText") &&
                    m.parameterCount == 13 &&
                    m.parameterTypes[4] == composeFontFamilyClass &&
                    m.parameterTypes[5] == fontWeightClass &&
                    m.parameterTypes[6] == composeFontFamilyClass
            } ?: return

            // Compose Icon(ImageBitmap, String?, Modifier, Color, Composer, int, int) handles for vector 5G mode
            val imageBitmapClass = Reflect.findClassIfExists("androidx.compose.ui.graphics.ImageBitmap", loader)
            val androidImageBitmapCtor: Constructor<*>? = runCatching {
                Reflect.findClassIfExists("androidx.compose.ui.graphics.AndroidImageBitmap", loader)
                    ?.getConstructor(Bitmap::class.java)
            }.getOrNull()
            val modifierClass = Reflect.findClassIfExists("androidx.compose.ui.Modifier", loader)
            val modifierCompanion = runCatching { modifierClass?.getField("Companion")?.get(null) }.getOrNull()
            val composerClass = Reflect.findClassIfExists("androidx.compose.runtime.Composer", loader)
            val startRestartGroup = runCatching { composerClass?.getMethod("startRestartGroup", Int::class.javaPrimitiveType) }.getOrNull()
            val endRestartGroup = runCatching { composerClass?.getMethod("endRestartGroup") }.getOrNull()
            val fn2Class = Reflect.findClassIfExists("kotlin.jvm.functions.Function2", loader)
            val updateScope = runCatching {
                if (fn2Class != null) {
                    Reflect.findClassIfExists("androidx.compose.runtime.ScopeUpdateScope", loader)
                        ?.getMethod("updateScope", fn2Class)
                } else null
            }.getOrNull()
            val unitInstance = runCatching {
                Reflect.findClassIfExists("kotlin.Unit", loader)?.getField("INSTANCE")?.get(null)
            }.getOrNull()
            val iconKtBitmapMethod: Method? = runCatching {
                if (imageBitmapClass != null && modifierClass != null && composerClass != null) {
                    Reflect.findClassIfExists("androidx.compose.material3.IconKt", loader)
                        ?.declaredMethods
                        ?.firstOrNull { m ->
                            m.name.startsWith("Icon") &&
                                m.parameterCount == 7 &&
                                m.parameterTypes[0] == imageBitmapClass &&
                                m.parameterTypes[1] == String::class.java &&
                                m.parameterTypes[2] == modifierClass &&
                                m.parameterTypes[3] == Long::class.javaPrimitiveType &&
                                m.parameterTypes[4] == composerClass
                        }?.apply { isAccessible = true }
                } else null
            }.getOrNull()

            deoptimizeAll(loader, "BigTypeStackedMobileIconLayoutStrategy", "StackedMobileIcon")
            deoptimizeAll(loader, "DefaultStackedMobileIconLayoutStrategy", "StackedMobileIcon")
            deoptimizeAll(loader, "OplusStackedMobileIconLayoutStrategyKt\$\$ExternalSyntheticLambda0", "invoke")
            strategyKtClass.declaredClasses.forEach { inner ->
                inner.declaredMethods.filter { it.name == "invoke" }.forEach { deoptimizeSafe(it) }
            }

            val fn2Interfaces = fn2Class?.let { arrayOf(it) }
            ModuleRuntime.hookFast("5g-font:compose-network-type", targetMethod, XposedInterface.Hooker { chain ->
                if (!isEnabled()) return@Hooker chain.proceed()
                val rawArgs = chain.args

                // Both STYLE_VECTOR (marble / custom pack vector) and STYLE_FONT (Google Sans Rounded Bold
                // with superscript SA & 10.8dp optical cap height matching !!!!) render via Compose Icon(ImageBitmap)
                val style = currentStyle()
                if ((style == STYLE_VECTOR || style == STYLE_FONT) &&
                    iconKtBitmapMethod != null &&
                    androidImageBitmapCtor != null &&
                    startRestartGroup != null &&
                    endRestartGroup != null &&
                    modifierCompanion != null
                ) {
                    val ctx = resolveHostContext()
                    val label = if (ctx != null) {
                        upgradeStandalone5gIfNeeded(ctx, extractNetworkTypeLabel(rawArgs.getOrNull(1)))
                    } else {
                        extractNetworkTypeLabel(rawArgs.getOrNull(1))
                    }
                    if (!label.isNullOrBlank() && ctx != null) {
                        val packMode = ModuleRuntime.getInt(PrefKeys.STATUS_BAR_ICON_PACK_MODE, StatusBarIconPackStore.MODE_BUILTIN_EVOX)
                        val packFile = ModuleRuntime.getString(PrefKeys.STATUS_BAR_ICON_PACK_FILE, "") ?: ""
                        val dpi = ctx.resources.displayMetrics.densityDpi
                        val cacheKey = "$style:$dpi:$packMode:$packFile:${label.uppercase()}"
                        var imgBmp = synchronized(composeImageBitmapCache) { composeImageBitmapCache.get(cacheKey) }
                        if (imgBmp == null) {
                            val bmp = buildBadgeBitmapForCurrentStyle(ctx, label)
                            if (bmp != null) {
                                imgBmp = runCatching { androidImageBitmapCtor.newInstance(bmp) }.getOrNull()
                                if (imgBmp != null) {
                                    synchronized(composeImageBitmapCache) { composeImageBitmapCache.put(cacheKey, imgBmp) }
                                }
                            }
                        }
                        if (imgBmp != null) {
                            val defaultMask = (rawArgs.getOrNull(12) as? Int) ?: 0
                            val effectiveMod = if ((defaultMask and 8) != 0 || rawArgs.getOrNull(3) == null) {
                                modifierCompanion
                            } else {
                                rawArgs[3]
                            }
                            val subComposer = startRestartGroup.invoke(rawArgs[10], 1680629599)
                            iconKtBitmapMethod.invoke(null, imgBmp, label, effectiveMod, rawArgs[2], subComposer, 0, 0)
                            val scope = endRestartGroup.invoke(subComposer)
                            if (scope != null && updateScope != null && fn2Class != null && fn2Interfaces != null) {
                                val self = chain.thisObject
                                val savedArgs = rawArgs.toTypedArray()
                                val proxy = Proxy.newProxyInstance(fn2Class.classLoader, fn2Interfaces) { _, m, pArgs ->
                                    if (m.name == "invoke" && pArgs != null && pArgs.size == 2) {
                                        val replay = savedArgs.copyOf()
                                        replay[10] = pArgs[0]
                                        replay[11] = ((savedArgs[11] as? Int) ?: 0) or 1
                                        targetMethod.invoke(self, *replay)
                                    }
                                    unitInstance
                                }
                                updateScope.invoke(scope, proxy)
                            }
                            return@Hooker null
                        }
                    }
                }

                // Style 1 (or fallback for unmapped labels): Isolated GoogleSansRounded-Bold Typeface
                if (composeFontFamily != null && boldWeight != null) {
                    val args = rawArgs.toTypedArray()
                    args[4] = composeFontFamily
                    args[5] = boldWeight
                    args[6] = composeFontFamily
                    (args[11] as? Int)?.let { args[11] = it and -4186113 }
                    (args[12] as? Int)?.let { args[12] = it and -113 }
                    return@Hooker chain.proceed(args)
                }
                chain.proceed()
            })
            HookLog.i(TAG, "Hooked Dual-SIM Compose NetworkTypeText (${targetMethod.name}) [Vector + GoogleSansRounded]")
        }.onFailure {
            HookLog.w(TAG, "Dual-SIM Compose 5G hook skipped", it)
        }
    }

    private fun hookDualSimBigTypeStrategy(loader: ClassLoader) {
        runCatching {
            val factoryClass = Reflect.findClassIfExists("$COMPOSE_PKG.OplusStackedMobileIconLayoutStrategyFactory", loader) ?: return
            val bigStrategyClass = Reflect.findClassIfExists("$COMPOSE_PKG.BigTypeStackedMobileIconLayoutStrategy", loader) ?: return
            val bigInstance = bigStrategyClass.getField("INSTANCE").get(null) ?: return
            val getStrategy = factoryClass.getDeclaredMethod("getStrategy")

            deoptimizeAll(loader, "OplusStackedMobileIconKt", "OplusStackedMobileIcon")

            ModuleRuntime.hookFast("5g-font:big-type-strategy", getStrategy, XposedInterface.Hooker { chain ->
                if (isEnabled() && ModuleRuntime.getBool(PrefKeys.C16_STACKED_SIGNAL, false)) {
                    bigInstance
                } else {
                    chain.proceed()
                }
            })
            HookLog.i(TAG, "Hooked OplusStackedMobileIconLayoutStrategyFactory.getStrategy -> BigType")
        }.onFailure {
            HookLog.w(TAG, "BigType strategy hook skipped", it)
        }
    }

    private fun hookSingleSimOs17NetworkType(loader: ClassLoader) {
        runCatching {
            val tf = loadGoogleSansRoundedTypeface()
            val bindingClass = Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder\$Os17Binding",
                loader
            ) ?: return
            val textField = bindingClass.getDeclaredField("mobileTypeText").apply { isAccessible = true }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder\$Os17Binding\$bindSubclassFlows\$1\$1",
                loader
            )?.declaredMethods?.filter { it.name == "emit" }?.forEach { deoptimizeSafe(it) }

            Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.pipeline.mobile.ui.view.AbstractOplusStatusBarMobileViewBinder",
                loader
            )?.declaredMethods?.filter { it.name == "bindCustEx" }?.forEach { deoptimizeSafe(it) }

            fun applyToBinding(binding: Any?, modelArg: Any? = null) {
                if (binding == null || !isEnabled()) return
                trackedOs17Bindings.add(binding)
                val tv = runCatching { textField.get(binding) as? TextView }.getOrNull() ?: return
                if (tf != null) {
                    tv.typeface = tf
                }
                val pad = (tv.resources.displayMetrics.density * 1.25f).roundToInt().coerceAtLeast(0)
                if (tv.paddingStart != pad || tv.paddingEnd != pad) {
                    tv.setPaddingRelative(pad, tv.paddingTop, pad, tv.paddingBottom)
                }
                val rawText = tv.text?.toString().orEmpty()
                if (rawText.isNotBlank()) {
                    val label = upgradeStandalone5gIfNeeded(tv.context, extractNetworkTypeLabel(modelArg) ?: rawText) ?: rawText
                    val bmp = buildBadgeBitmapForCurrentStyle(tv.context, label)
                    if (bmp != null) {
                        val curSpanned = tv.text as? Spanned
                        val curSpan = curSpanned?.getSpans(0, curSpanned.length, DynamicTintBitmapSpan::class.java)?.firstOrNull()
                        if (curSpan != null && curSpan.bitmap === bmp && rawText == curSpanned.toString()) {
                            return
                        }
                        val span = DynamicTintBitmapSpan(bmp, (tv.resources.displayMetrics.density * 1.0f).roundToInt())
                        val ss = SpannableString(rawText)
                        ss.setSpan(span, 0, ss.length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
                        tv.text = ss
                    }
                }
            }

            bindingClass.declaredMethods.filter {
                it.name == "initViews" ||
                    it.name == "access\$setMobileTypeTextTypeface" ||
                    it.name == "bindNetworkTypeText"
            }.forEach { method ->
                val isStaticAccess = Modifier.isStatic(method.modifiers)
                val isBindText = method.name == "bindNetworkTypeText"
                val hasArgs = method.parameterCount >= 1
                ModuleRuntime.hookFast("5g-font:os17-${method.name}:${method.parameterCount}", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val firstArg = if (hasArgs) chain.getArg(0) else null
                    val target = if (isStaticAccess) firstArg else chain.thisObject
                    val modelArg = if (isBindText) firstArg else null
                    applyToBinding(target, modelArg)
                    res
                })
            }
            HookLog.i(TAG, "Hooked Single-SIM Os17Binding mobileTypeText [Vector + GoogleSansRounded]")
        }.onFailure {
            HookLog.w(TAG, "Single-SIM Os17Binding 5G hook skipped", it)
        }
    }

    private class DynamicTintBitmapSpan(
        internal val bitmap: Bitmap,
        private val horizontalPadPx: Int,
    ) : ReplacementSpan() {
        private val drawPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        private var lastColor: Int = 0
        private var cachedFilter: PorterDuffColorFilter? = null

        override fun getSize(
            paint: Paint,
            text: CharSequence?,
            start: Int,
            end: Int,
            fm: Paint.FontMetricsInt?,
        ): Int = bitmap.width + horizontalPadPx * 2

        override fun draw(
            canvas: Canvas,
            text: CharSequence?,
            start: Int,
            end: Int,
            x: Float,
            top: Int,
            y: Int,
            bottom: Int,
            paint: Paint,
        ) {
            if (bitmap.isRecycled) return
            val color = paint.color
            if (cachedFilter == null || color != lastColor) {
                lastColor = color
                cachedFilter = PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN)
            }
            drawPaint.colorFilter = cachedFilter
            val centerY = (top + bottom) / 2f
            val drawTop = centerY - bitmap.height / 2f
            canvas.drawBitmap(bitmap, x + horizontalPadPx, drawTop, drawPaint)
        }
    }
}
