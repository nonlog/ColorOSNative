package dev.nonlog.colorosnative.nativeui

import android.content.Context
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.content.res.AssetManager
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.drawable.BitmapDrawable
import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.drawable.Drawable
import android.graphics.drawable.Icon
import android.os.Handler
import android.os.Looper
import android.os.ParcelFileDescriptor
import android.util.DisplayMetrics
import android.util.LruCache
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import dev.nonlog.colorosnative.R
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.io.File
import java.io.FileOutputStream
import java.lang.ref.WeakReference
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.util.Collections
import java.util.WeakHashMap
import java.util.concurrent.ConcurrentHashMap
import java.util.zip.ZipFile
import kotlin.math.roundToInt

/**
 * Replaces ColorOS 17 status bar system icons, Wi-Fi icons, and unstacked mobile network-type icons
 * with either the built-in Evolution X 17 (`marble`) vector pack or a user-imported `.apk` / `.zip`
 * icon pack, and supports moving unstacked/single-SIM network type (`5G`/`LTE`) to the left of signal.
 */
internal object NativeStatusBarIconsHooker {
    private const val TAG = "ColorOSNative-SBIcons"

    private const val TAG_LAST_RES_ID = 0x434F5331 // 'COS1'
    private const val TAG_ORIG_LP = 0x434F5332     // 'COS2'
    private const val TAG_ORIG_ORDER = 0x434F5333  // 'COS3'
    private const val TAG_ORIG_WIFI_PAD = 0x434F5334 // 'COS4'

    private val trackedStatusIcons = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<View, Boolean>()))
    private val trackedWifiContainers = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<ViewGroup, Boolean>()))
    private val trackedWifiSignals = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<ImageView, Boolean>()))
    private val trackedMobileTypes = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<ImageView, Boolean>()))
    private val trackedMobileContainers = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<ViewGroup, Boolean>()))
    private val trackedBtPolicies = Collections.synchronizedSet(Collections.newSetFromMap(WeakHashMap<Any, Boolean>()))

    @Volatile private var prefListenerRegistered = false
    @Volatile private var moduleResCache: Resources? = null
    @Volatile private var customPackCacheKey: String? = null
    @Volatile private var customPackCache: CustomPack? = null
    @Volatile private var oplusWifiLevels: Map<Int, Int>? = null
    private val dynamicWifiLevels = ConcurrentHashMap<Int, Int>()
    private val internalSetImageResource = ThreadLocal<Boolean>()

    // Numeric IDs are local to a loaded resource table. Resources can also swap
    // its AssetManager in place when Android installs a new ResourcesImpl.
    private class ResourceNames(assets: AssetManager) {
        val owner = WeakReference(assets)
        val entries = LruCache<Int, String>(512)
        @Volatile var systemUiIds: SystemUiIds? = null
    }

    private val namesByAssets = WeakHashMap<AssetManager, ResourceNames>()
    @Volatile private var recentNames: ResourceNames? = null

    private fun resourceNames(res: Resources): ResourceNames {
        val assets = res.assets
        recentNames?.let { if (it.owner.get() === assets) return it }
        return synchronized(namesByAssets) {
            namesByAssets.getOrPut(assets) { ResourceNames(assets) }.also { recentNames = it }
        }
    }

    private fun iconsEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.AOSP_STATUS_BAR_ICONS, false)

    private fun signalTypeLeftEnabled(): Boolean =
        ModuleRuntime.getBool(PrefKeys.SIGNAL_TYPE_LEFT, false)

    private val BUILTIN_EVOX_MAP: Map<String, Int> = mapOf(
        "wifi_0" to R.drawable.sb_evox_wifi_0,
        "wifi_1" to R.drawable.sb_evox_wifi_1,
        "wifi_2" to R.drawable.sb_evox_wifi_2,
        "wifi_3" to R.drawable.sb_evox_wifi_3,
        "wifi_4" to R.drawable.sb_evox_wifi_3,
        "wifi_0_error" to R.drawable.sb_evox_wifi_0_error,
        "wifi_1_error" to R.drawable.sb_evox_wifi_1_error,
        "wifi_2_error" to R.drawable.sb_evox_wifi_2_error,
        "wifi_3_error" to R.drawable.sb_evox_wifi_3_error,
        "wifi_4_error" to R.drawable.sb_evox_wifi_3_error,
        "wifi_off" to R.drawable.sb_evox_wifi_off,
        "5g" to R.drawable.sb_evox_5g,
        "5g_sa" to R.drawable.sb_evox_5g_sa,
        "5g_plus" to R.drawable.sb_evox_5g_plus,
        "5g_e" to R.drawable.sb_evox_5g_e,
        "4g" to R.drawable.sb_evox_4g,
        "4g_plus" to R.drawable.sb_evox_4g_plus,
        "lte" to R.drawable.sb_evox_lte,
        "lte_plus" to R.drawable.sb_evox_lte_plus,
        "3g" to R.drawable.sb_evox_3g,
        "h" to R.drawable.sb_evox_h,
        "h_plus" to R.drawable.sb_evox_h_plus,
        "e" to R.drawable.sb_evox_e,
        "g" to R.drawable.sb_evox_g,
        "1x" to R.drawable.sb_evox_1x,
        "airplane" to R.drawable.sb_evox_airplane,
        "alarm" to R.drawable.sb_evox_alarm,
        "bluetooth" to R.drawable.sb_evox_bluetooth,
        "bt_bat_0" to R.drawable.sb_evox_bt_bat_0,
        "bt_bat_1" to R.drawable.sb_evox_bt_bat_1,
        "bt_bat_2" to R.drawable.sb_evox_bt_bat_2,
        "bt_bat_3" to R.drawable.sb_evox_bt_bat_3,
        "bt_bat_4" to R.drawable.sb_evox_bt_bat_4,
        "bt_bat_5" to R.drawable.sb_evox_bt_bat_5,
        "bt_bat_6" to R.drawable.sb_evox_bt_bat_6,
        "bt_bat_7" to R.drawable.sb_evox_bt_bat_7,
        "bt_bat_8" to R.drawable.sb_evox_bt_bat_8,
        "bt_bat_9" to R.drawable.sb_evox_bt_bat_9,
        "vpn" to R.drawable.sb_evox_vpn,
        "hotspot" to R.drawable.sb_evox_hotspot,
        "ringer_vibrate" to R.drawable.sb_evox_ringer_vibrate,
        "ringer_silent" to R.drawable.sb_evox_ringer_silent,
        "dnd" to R.drawable.sb_evox_dnd,
        "data_saver" to R.drawable.sb_evox_data_saver,
        "nfc" to R.drawable.sb_evox_nfc,
        "cast" to R.drawable.sb_evox_cast,
        "headset" to R.drawable.sb_evox_headset,
        "headset_mic" to R.drawable.sb_evox_headset_mic,
        "ethernet" to R.drawable.sb_evox_ethernet,
        "roaming" to R.drawable.sb_evox_roaming,
        "location" to R.drawable.sb_evox_location,
    )

    private val CANDIDATE_ALIASES: Map<String, List<String>> = mapOf(
        "wifi_0" to listOf("wifi_0", "sb_evox_wifi_0", "ic_wifi_signal_0", "stat_sys_wifi_signal_0"),
        "wifi_1" to listOf("wifi_1", "sb_evox_wifi_1", "ic_wifi_signal_1", "stat_sys_wifi_signal_1"),
        "wifi_2" to listOf("wifi_2", "sb_evox_wifi_2", "ic_wifi_signal_2", "stat_sys_wifi_signal_2"),
        "wifi_3" to listOf("wifi_3", "sb_evox_wifi_3", "ic_wifi_signal_3", "stat_sys_wifi_signal_3"),
        "wifi_4" to listOf("wifi_4", "ic_wifi_signal_4", "stat_sys_wifi_signal_4", "wifi_3", "sb_evox_wifi_3", "ic_wifi_signal_3", "stat_sys_wifi_signal_3"),
        "wifi_0_error" to listOf("wifi_0_error", "sb_evox_wifi_0_error", "ic_no_internet_wifi_signal_0", "stat_sys_wifi_signal_0_no_internet", "wifi_0"),
        "wifi_1_error" to listOf("wifi_1_error", "sb_evox_wifi_1_error", "ic_no_internet_wifi_signal_1", "stat_sys_wifi_signal_1_no_internet", "wifi_1"),
        "wifi_2_error" to listOf("wifi_2_error", "sb_evox_wifi_2_error", "ic_no_internet_wifi_signal_2", "stat_sys_wifi_signal_2_no_internet", "wifi_2"),
        "wifi_3_error" to listOf("wifi_3_error", "sb_evox_wifi_3_error", "ic_no_internet_wifi_signal_3", "stat_sys_wifi_signal_3_no_internet", "wifi_3"),
        "wifi_4_error" to listOf("wifi_4_error", "ic_no_internet_wifi_signal_4", "wifi_3_error", "sb_evox_wifi_3_error", "ic_no_internet_wifi_signal_3"),
        "wifi_off" to listOf("wifi_off", "sb_evox_wifi_off", "ic_qs_wifi_disabled", "stat_sys_wifi_signal_null"),
        "5g" to listOf("5g", "sb_evox_5g", "ic_5g_mobiledata", "stat_sys_data_fully_connected_5g"),
        "5g_sa" to listOf("5g_sa", "sb_evox_5g_sa", "ic_5g_sa_mobiledata_updated", "ic_5g_sa_mobiledata", "stat_sys_data_fully_connected_5g_sa", "5g"),
        "5g_plus" to listOf("5g_plus", "sb_evox_5g_plus", "ic_5g_plus_mobiledata", "stat_sys_data_fully_connected_5g_plus"),
        "5g_e" to listOf("5g_e", "sb_evox_5g_e", "ic_5g_e_mobiledata", "stat_sys_data_fully_connected_5ge"),
        "4g" to listOf("4g", "sb_evox_4g", "ic_4g_mobiledata", "stat_sys_data_fully_connected_4g"),
        "4g_plus" to listOf("4g_plus", "sb_evox_4g_plus", "ic_4g_plus_mobiledata", "stat_sys_data_fully_connected_4g_plus"),
        "lte" to listOf("lte", "sb_evox_lte", "ic_lte_mobiledata", "stat_sys_data_fully_connected_lte"),
        "lte_plus" to listOf("lte_plus", "sb_evox_lte_plus", "ic_lte_plus_mobiledata", "stat_sys_data_fully_connected_lte_plus"),
        "3g" to listOf("3g", "sb_evox_3g", "ic_3g_mobiledata", "stat_sys_data_fully_connected_3g"),
        "h" to listOf("h", "sb_evox_h", "ic_h_mobiledata", "stat_sys_data_fully_connected_h"),
        "h_plus" to listOf("h_plus", "sb_evox_h_plus", "ic_h_plus_mobiledata", "stat_sys_data_fully_connected_h_plus"),
        "e" to listOf("e", "sb_evox_e", "ic_e_mobiledata", "stat_sys_data_fully_connected_e"),
        "g" to listOf("g", "sb_evox_g", "ic_g_mobiledata", "stat_sys_data_fully_connected_g"),
        "1x" to listOf("1x", "sb_evox_1x", "ic_1x_mobiledata", "stat_sys_data_fully_connected_1x"),
        "airplane" to listOf("airplane", "sb_evox_airplane", "stat_sys_airplane_mode", "ic_airplane"),
        "alarm" to listOf("alarm", "sb_evox_alarm", "stat_sys_alarm", "stat_sys_alarm_dim"),
        "bluetooth" to listOf("bluetooth", "sb_evox_bluetooth", "stat_sys_data_bluetooth_connected", "stat_sys_data_bluetooth"),
        "vpn" to listOf("vpn", "sb_evox_vpn", "stat_sys_vpn_ic", "ic_vpn"),
        "hotspot" to listOf("hotspot", "sb_evox_hotspot", "stat_sys_hotspot", "ic_hotspot"),
        "ringer_vibrate" to listOf("ringer_vibrate", "sb_evox_ringer_vibrate", "stat_sys_ringer_vibrate"),
        "ringer_silent" to listOf("ringer_silent", "sb_evox_ringer_silent", "stat_sys_ringer_silent", "stat_sys_ringer_mute"),
        "dnd" to listOf("dnd", "sb_evox_dnd", "stat_sys_dnd", "stat_sys_zen_none", "stat_sys_zen_important"),
        "data_saver" to listOf("data_saver", "sb_evox_data_saver", "stat_sys_data_saver"),
        "nfc" to listOf("nfc", "sb_evox_nfc", "stat_sys_nfc"),
        "cast" to listOf("cast", "sb_evox_cast", "stat_sys_cast"),
        "headset" to listOf("headset", "sb_evox_headset", "stat_sys_headset", "stat_sys_headset_without_mic"),
        "headset_mic" to listOf("headset_mic", "sb_evox_headset_mic", "stat_sys_headset_mic"),
        "ethernet" to listOf("ethernet", "sb_evox_ethernet", "stat_sys_ethernet", "stat_sys_ethernet_fully"),
        "roaming" to listOf("roaming", "sb_evox_roaming", "stat_sys_roaming"),
        "location" to listOf("location", "sb_evox_location", "ic_statusbar_location", "ic_location", "stat_sys_location", "oplus_stat_sys_location", "stat_sys_gps_on"),
    )

    fun hook(loader: ClassLoader) {
        ensurePrefListener(loader)
        hookStatusBarIconView(loader)
        hookImageViewResourceDirect(loader)
        hookWifiAndMobileBinders(loader)
        hookModernMobileViewLayout(loader)
        hookBluetoothDisconnectedHidePolicy(loader)
    }

    private fun ensurePrefListener(loader: ClassLoader) {
        if (prefListenerRegistered) return
        val prefs = ModuleRuntime.nativePrefs() ?: return
        prefListenerRegistered = true
        val main = Handler(Looper.getMainLooper())
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            when (key) {
                null,
                PrefKeys.AOSP_STATUS_BAR_ICONS,
                PrefKeys.STATUS_BAR_ICON_PACK_MODE,
                PrefKeys.STATUS_BAR_ICON_PACK_FILE -> {
                    customPackCacheKey = null
                    customPackCache = null
                    main.post { refreshAllTrackedIcons(loader) }
                }
                PrefKeys.SIGNAL_TYPE_LEFT -> {
                    main.post { refreshMobileContainerOrders() }
                }
            }
        }
        prefs.registerOnSharedPreferenceChangeListener(listener)
    }

    private class ScreenRecordDotDrawable(private val density: Float) : Drawable() {
        private val sizePx = (16f * density).toInt().coerceAtLeast(16)
        private val ringPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = (1.6f * density).coerceAtLeast(1.5f)
            color = 0xFFD93025.toInt()
        }
        private val corePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = 0xFFD93025.toInt()
        }
        private var alphaVal = 255
        override fun getIntrinsicWidth(): Int = sizePx
        override fun getIntrinsicHeight(): Int = sizePx
        override fun draw(canvas: Canvas) {
            val b = bounds
            if (b.isEmpty) return
            val cx = b.exactCenterX()
            val cy = b.exactCenterY()
            val rOuter = (minOf(b.width(), b.height()) * 0.38f).coerceAtLeast(3f)
            val rInner = (rOuter * 0.54f).coerceAtLeast(1.8f)
            ringPaint.alpha = alphaVal
            corePaint.alpha = alphaVal
            canvas.drawCircle(cx, cy, rOuter, ringPaint)
            canvas.drawCircle(cx, cy, rInner, corePaint)
        }
        override fun setAlpha(alpha: Int) { alphaVal = alpha.coerceIn(0, 255); invalidateSelf() }
        override fun getAlpha(): Int = alphaVal
        override fun setColorFilter(colorFilter: ColorFilter?) {}
        override fun setTintList(tint: android.content.res.ColorStateList?) {}
        override fun setTint(tintColor: Int) {}
        @Deprecated("Deprecated in Java")
        override fun getOpacity(): Int = PixelFormat.TRANSLUCENT
    }

    @Volatile
    private var cachedSbIconPkgField: Field? = null
    private val wifiContainerClassCache = java.util.concurrent.ConcurrentHashMap<Class<*>, Boolean>()
    private val REGEX_DIGITS = Regex("(\\d+)")

    private fun cachedEntryName(res: Resources, resId: Int): String {
        val names = resourceNames(res)
        names.entries.get(resId)?.let { return it }
        val name = runCatching { res.getResourceEntryName(resId).lowercase() }.getOrNull().orEmpty()
        if (names.owner.get() === res.assets) names.entries.put(resId, name)
        return name
    }

    private fun isWifiContainerClass(cls: Class<*>, modernWifiViewClass: Class<*>?): Boolean {
        wifiContainerClassCache[cls]?.let { return it }
        val matched = (modernWifiViewClass?.isAssignableFrom(cls) == true) || cls.simpleName.contains("WifiView")
        if (wifiContainerClassCache.size < 128) {
            wifiContainerClassCache[cls] = matched
        }
        return matched
    }

    private fun isScreenRecorderStatusIcon(slot: String, entryName: String, sbIcon: Any?, sbnObj: Any?): Boolean {
        if (slot.contains("screen_record") || slot == "screenrecord" || entryName.contains("screen_record") || entryName.contains("screenrecord")) {
            return true
        }
        val pkg = ((sbnObj as? android.service.notification.StatusBarNotification)?.packageName
            ?: runCatching { cachedSbIconPkgField?.get(sbIcon) as? String }.getOrNull())
            ?.lowercase().orEmpty()
        return pkg == "com.oplus.screenrecorder" || pkg == "com.coloros.screenrecorder"
    }

    private fun hookStatusBarIconView(loader: ClassLoader) {
        runCatching {
            val sbivClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.StatusBarIconView",
                loader
            ) ?: return
            val sbIconClass = Reflect.findClassIfExists(
                "com.android.internal.statusbar.StatusBarIcon",
                loader
            ) ?: return

            val notifField: Field = sbivClass.getDeclaredField("mNotification").apply { isAccessible = true }
            val slotField: Field = sbivClass.getDeclaredField("mSlot").apply { isAccessible = true }
            val iconField: Field = sbIconClass.getDeclaredField("icon").apply { isAccessible = true }
            cachedSbIconPkgField = runCatching {
                sbIconClass.getDeclaredField("pkg").apply { isAccessible = true }
            }.getOrNull()
            val getIconMethod: Method = sbivClass.getDeclaredMethod("getIcon", sbIconClass)
            sbivClass.declaredMethods.filter { it.name == "set" || it.name == "updateDrawable" }.forEach { m ->
                runCatching { ModuleRuntime.requireModule().deoptimize(m) }
            }

            ModuleRuntime.hookFast("sb-icons:status-bar-icon-view", getIconMethod, XposedInterface.Hooker { chain ->
                val view = chain.thisObject as? ImageView ?: return@Hooker chain.proceed()
                val sbnObj = notifField.get(view)
                val sbIconArg = chain.getArg(0)
                val enabled = iconsEnabled()
                var slotCached: String? = null
                var entryCached: String? = null
                if (enabled && sbIconArg != null) {
                    slotCached = (slotField.get(view) as? String)?.lowercase().orEmpty()
                    entryCached = resolveIconEntryName(view.context, iconField.get(sbIconArg) as? Icon)
                    if (isScreenRecorderStatusIcon(slotCached, entryCached, sbIconArg, sbnObj)) {
                        trackedStatusIcons.add(view)
                        return@Hooker ScreenRecordDotDrawable(view.resources.displayMetrics.density)
                    }
                }
                if (sbnObj != null) {
                    return@Hooker chain.proceed()
                }
                trackedStatusIcons.add(view)
                if (!enabled || sbIconArg == null) {
                    return@Hooker chain.proceed()
                }
                val slot = slotCached ?: (slotField.get(view) as? String)?.lowercase().orEmpty()
                val entryName = entryCached ?: resolveIconEntryName(view.context, iconField.get(sbIconArg) as? Icon)
                val key = mapSystemStatusSlot(slot, entryName) ?: return@Hooker chain.proceed()
                val replacement = loadPackDrawable(view.context, key) ?: return@Hooker chain.proceed()
                replacement
            })
            HookLog.i(TAG, "Hooked StatusBarIconView.getIcon for AOSP system icons")
        }.onFailure {
            HookLog.w(TAG, "StatusBarIconView hook skipped", it)
        }
    }

    private fun hookWifiAndMobileBinders(loader: ClassLoader) {
        runCatching {
            val wifiExClass = Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.pipeline.OplusWifiSignalExImpl",
                loader
            )
            wifiExClass?.declaredMethods?.firstOrNull {
                it.name == "bindEx" && it.parameterCount == 3
            }?.let { method ->
                ModuleRuntime.hookFast("sb-icons:oplus-wifi-bind-ex", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val container = chain.getArg(0) as? ViewGroup
                    if (container != null) {
                        trackedWifiContainers.add(container)
                        syncWifiExtras(container, iconsEnabled())
                    }
                    res
                })
            }
            val getLevelCache = java.util.concurrent.ConcurrentHashMap<Class<*>, java.lang.reflect.Method>()
            wifiExClass?.declaredMethods?.firstOrNull {
                it.name == "wifiSignalResId" && it.parameterCount == 1
            }?.let { method ->
                runCatching { ModuleRuntime.requireModule().deoptimize(method) }
                ModuleRuntime.hookFast("sb-icons:oplus-wifi-signal-resid", method, XposedInterface.Hooker { chain ->
                    val resId = (chain.proceed() as? Number)?.toInt() ?: 0
                    val activeModel = chain.getArg(0)
                    if (resId != 0 && activeModel != null) {
                        runCatching {
                            val getLevel = getLevelCache[activeModel.javaClass] ?: activeModel.javaClass.methods.firstOrNull {
                                it.name == "getLevel" && it.parameterCount == 0
                            }?.also { getLevelCache[activeModel.javaClass] = it }
                            val level = (getLevel?.invoke(activeModel) as? Number)?.toInt()
                            if (level != null) {
                                dynamicWifiLevels[resId] = level
                            }
                        }
                    }
                    resId
                })
            }
        }.onFailure {
            HookLog.w(TAG, "OplusWifiSignalExImpl.bindEx hook skipped", it)
        }

        runCatching {
            val binderClass = Reflect.findClassIfExists(
                "com.android.systemui.common.ui.binder.IconViewBinder",
                loader
            ) ?: return
            val bindMethod = binderClass.declaredMethods.firstOrNull {
                it.name == "bind" && it.parameterCount == 2 && it.parameterTypes[1] == ImageView::class.java
            } ?: return
            val modernWifiViewClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.pipeline.wifi.ui.view.ModernStatusBarWifiView",
                loader
            )
            val modernSbViewClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView",
                loader
            )

            // Deoptimize WifiViewBinder.bind + all WifiViewBinder$* & MobileIconBinder$* inner collectors
            Reflect.findClassIfExists(
                "com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder",
                loader
            )?.let { wifiBinderCls ->
                wifiBinderCls.declaredMethods.filter { it.name == "bind" }.forEach { m ->
                    runCatching { ModuleRuntime.requireModule().deoptimize(m) }
                }
                // Also hook WifiViewBinder.bind directly so initial synchronous bind (Home, Keyguard & QS header)
                // always applies the pack/EvoX Wi-Fi icon even before the next StateFlow emission
                wifiBinderCls.declaredMethods.firstOrNull {
                    it.name == "bind" && it.parameterCount == 2
                }?.let { wifiBindMethod ->
                    ModuleRuntime.hookFast("sb-icons:wifi-view-binder-bind", wifiBindMethod, XposedInterface.Hooker { chain ->
                        val binding = chain.proceed()
                        val vg = chain.getArg(0) as? ViewGroup ?: return@Hooker binding
                        val vm = chain.getArg(1)
                        trackedWifiContainers.add(vg)
                        syncWifiExtras(vg, iconsEnabled())
                        val wId = systemUiIds(vg.resources).wifiSignal
                        val iv = (if (wId != 0) vg.findViewById<ImageView>(wId) else null) ?: return@Hooker binding
                        trackedWifiSignals.add(iv)
                        val resId = extractWifiModelResId(vm) ?: (iv.getTag(TAG_LAST_RES_ID) as? Int) ?: 0
                        if (resId != 0) {
                            iv.setTag(TAG_LAST_RES_ID, resId)
                            if (iconsEnabled()) {
                                val key = mapWifiResId(loader, iv.resources, resId)
                                val drawable = key?.let { loadPackDrawable(iv.context, it) }
                                if (drawable != null) {
                                    iv.setImageDrawable(drawable)
                                }
                            }
                        }
                        binding
                    })
                }
            }
            listOf(
                "com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder\$bind\$1",
                "com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder\$bind\$1\$1",
                "com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder\$bind\$1\$1\$1\$1",
                "com.android.systemui.statusbar.pipeline.wifi.ui.binder.WifiViewBinder\$bind\$1\$1\$2",
                "com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder",
            ).forEach { fqcn ->
                Reflect.findClassIfExists(fqcn, loader)?.declaredMethods?.filter {
                    it.name == "bind" || it.name == "emit" || it.name == "invokeSuspend"
                }?.forEach { m ->
                    runCatching { ModuleRuntime.requireModule().deoptimize(m) }
                }
            }

            val modelResMethodCache = java.util.concurrent.ConcurrentHashMap<Class<*>, java.lang.reflect.Method>()
            val modelResFieldCache = java.util.concurrent.ConcurrentHashMap<Class<*>, java.lang.reflect.Field>()

            fun extractModelIconResId(modelIcon: Any): Int {
                val cls = modelIcon.javaClass
                runCatching {
                    val m = modelResMethodCache[cls] ?: cls.methods.firstOrNull {
                        (it.name == "getResId" || it.name == "getRes") && it.parameterCount == 0
                    }?.also { modelResMethodCache[cls] = it }
                    val v = (m?.invoke(modelIcon) as? Number)?.toInt() ?: 0
                    if (v != 0) return v
                }
                runCatching {
                    val f = modelResFieldCache[cls] ?: cls.declaredFields.firstOrNull {
                        it.type == Int::class.javaPrimitiveType || it.type == Integer::class.java
                    }?.apply { isAccessible = true }?.also { modelResFieldCache[cls] = it }
                    val v = (f?.get(modelIcon) as? Number)?.toInt() ?: 0
                    if (v != 0) return v
                }
                return 0
            }

            fun hasAncestorOf(view: View, ancestorClass: Class<*>?): Boolean {
                if (ancestorClass == null) return false
                var p = view.parent
                while (p is View) {
                    if (ancestorClass.isInstance(p)) return true
                    p = p.parent
                }
                return false
            }

            ModuleRuntime.hookFast("sb-icons:icon-view-binder", bindMethod, XposedInterface.Hooker { chain ->
                val result = chain.proceed()
                val modelIcon = chain.getArg(0) ?: return@Hooker result
                val imageView = chain.getArg(1) as? ImageView ?: return@Hooker result
                val res = imageView.resources
                val viewId = imageView.id

                val ids = systemUiIds(res)
                val wifiId = ids.wifiSignal
                val mobileTypeId = ids.mobileType
                val isWifiView = wifiId != 0 && viewId == wifiId
                val isMobileTypeView = viewId != View.NO_ID && viewId == mobileTypeId
                val isModernSystemSlot = !isWifiView && !isMobileTypeView && hasAncestorOf(imageView, modernSbViewClass)

                if (!isWifiView && !isMobileTypeView && !isModernSystemSlot) return@Hooker result

                val resId = extractModelIconResId(modelIcon)
                if (resId != 0) {
                    imageView.setTag(TAG_LAST_RES_ID, resId)
                }

                if (isWifiView) {
                    trackedWifiSignals.add(imageView)
                    if (iconsEnabled() && isValidResId(resId)) {
                        val key = mapWifiResId(loader, res, resId)
                        val drawable = key?.let { loadPackDrawable(imageView.context, it) }
                        if (drawable != null) {
                            imageView.setImageDrawable(drawable)
                        }
                    }
                } else if (isMobileTypeView) {
                    trackedMobileTypes.add(imageView)
                    if (iconsEnabled() && isValidResId(resId)) {
                        val entry = cachedEntryName(res, resId)
                        val key = mapNetworkTypeEntry(entry)
                        val drawable = key?.let { loadPackDrawable(imageView.context, it) }
                        if (drawable != null) {
                            imageView.setImageDrawable(drawable)
                        }
                    }
                } else if (isModernSystemSlot && iconsEnabled() && isValidResId(resId)) {
                    val entry = cachedEntryName(res, resId)
                    val key = mapSystemStatusSlot("", entry)
                    val drawable = key?.let { loadPackDrawable(imageView.context, it) }
                    if (drawable != null) {
                        imageView.setImageDrawable(drawable)
                    }
                }
                result
            })
            HookLog.i(TAG, "Hooked WifiViewBinder.bind + IconViewBinder.bind for Wi-Fi & status icons")
        }.onFailure {
            HookLog.w(TAG, "IconViewBinder hook skipped", it)
        }
    }

    /**
     * Direct `ImageView.setImageResource(int)` interceptor for `com.android.systemui`:
     * R8 inlines `IconViewBinder.bind(Icon, ImageView)` directly into `WifiViewBinder`'s coroutine
     * `FlowCollector.emit` as `imageView.setImageResource(resId)`, and `OplusWifiSignalExImpl`
     * continuously pushes Wi-Fi 6/7 generation & activity arrow drawables via `setImageResource`.
     */
    private fun hookImageViewResourceDirect(loader: ClassLoader) {
        runCatching {
            val setImgResMethod = ImageView::class.java.getDeclaredMethod("setImageResource", Int::class.javaPrimitiveType)
            val modernWifiViewClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.pipeline.wifi.ui.view.ModernStatusBarWifiView",
                loader
            )
            ModuleRuntime.hookFast("sb-icons:imageview-set-resid", setImgResMethod, XposedInterface.Hooker { chain ->
                if (internalSetImageResource.get() == true) {
                    return@Hooker chain.proceed()
                }
                val view = chain.thisObject as? ImageView ?: return@Hooker chain.proceed()
                val viewId = view.id
                if (viewId == View.NO_ID) {
                    return@Hooker chain.proceed()
                }
                val ctx = view.context ?: return@Hooker chain.proceed()
                if (ctx.packageName != "com.android.systemui") {
                    return@Hooker chain.proceed()
                }
                val res = view.resources ?: return@Hooker chain.proceed()
                val ids = systemUiIds(res)
                val wId = ids.wifiSignal
                val mTypeId = ids.mobileType
                val extras = ids.wifiExtras

                if (wId != 0 && viewId == wId) {
                    val resId = (chain.getArg(0) as? Number)?.toInt() ?: 0
                    trackedWifiSignals.add(view)
                    if (isValidResId(resId)) {
                        view.setTag(TAG_LAST_RES_ID, resId)
                    }
                    var p = view.parent
                    while (p is ViewGroup) {
                        if (isWifiContainerClass(p.javaClass, modernWifiViewClass)) {
                            trackedWifiContainers.add(p)
                            syncWifiExtras(p, iconsEnabled())
                            break
                        }
                        p = p.parent
                    }
                    if (iconsEnabled() && isValidResId(resId)) {
                        val key = mapWifiResId(loader, res, resId)
                        val drawable = key?.let { loadPackDrawable(ctx, it) }
                        if (drawable != null) {
                            view.setImageDrawable(drawable)
                            return@Hooker null
                        }
                    }
                    return@Hooker chain.proceed()
                }

                if (mTypeId != 0 && viewId == mTypeId) {
                    val resId = (chain.getArg(0) as? Number)?.toInt() ?: 0
                    trackedMobileTypes.add(view)
                    if (isValidResId(resId)) {
                        view.setTag(TAG_LAST_RES_ID, resId)
                    }
                    if (iconsEnabled() && isValidResId(resId)) {
                        val entry = cachedEntryName(res, resId)
                        val key = mapNetworkTypeEntry(entry)
                        val drawable = key?.let { loadPackDrawable(ctx, it) }
                        if (drawable != null) {
                            view.setImageDrawable(drawable)
                            return@Hooker null
                        }
                    }
                    return@Hooker chain.proceed()
                }

                for (extraId in extras) {
                    if (extraId != 0 && viewId == extraId) {
                        if (iconsEnabled()) {
                            view.layoutParams?.let { lp ->
                                if (view.getTag(TAG_ORIG_LP) == null) {
                                    view.setTag(TAG_ORIG_LP, intArrayOf(lp.width, lp.height, view.visibility))
                                }
                                if (lp.width != 0 || lp.height != 0) {
                                    lp.width = 0
                                    lp.height = 0
                                    view.layoutParams = lp
                                }
                            }
                            if (view.alpha != 0f) view.alpha = 0f
                            if (view.visibility != View.GONE) view.visibility = View.GONE
                            return@Hooker null
                        }
                        break
                    }
                }

                chain.proceed()
            })
            HookLog.i(TAG, "Hooked ImageView.setImageResource for R8-inlined Wi-Fi & mobile type binders")
        }.onFailure {
            HookLog.w(TAG, "ImageView.setImageResource direct hook skipped", it)
        }
    }

    private fun hookModernMobileViewLayout(loader: ClassLoader) {
        runCatching {
            val baseMobileClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView",
                loader
            ) ?: return
            val mobileViewClass = Reflect.findClassIfExists(
                "com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernStatusBarMobileView",
                loader
            ) ?: return

            baseMobileClass.declaredMethods.filter { it.name == "initView" }.forEachIndexed { idx, method ->
                ModuleRuntime.hookFast("sb-icons:mobile-init-$idx", method, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    val view = chain.thisObject
                    if (view is ViewGroup && mobileViewClass.isInstance(view)) {
                        trackedMobileContainers.add(view)
                        syncMobileTypePosition(view, signalTypeLeftEnabled())
                    }
                    res
                })
            }
        }.onFailure {
            HookLog.w(TAG, "ModernStatusBarMobileView layout hook skipped", it)
        }
    }

    private fun syncWifiExtras(container: ViewGroup, hideOplusBadges: Boolean) {
        val res = container.resources
        if (container.getTag(TAG_ORIG_WIFI_PAD) == null) {
            container.setTag(TAG_ORIG_WIFI_PAD, intArrayOf(container.paddingLeft, container.paddingRight))
        }
        val origPad = container.getTag(TAG_ORIG_WIFI_PAD) as? IntArray
        if (origPad != null) {
            val extraPx = if (hideOplusBadges) (res.displayMetrics.density * 2.25f).roundToInt() else 0
            val targetLeft = origPad[0] + extraPx
            val targetRight = origPad[1] + extraPx
            if (container.paddingLeft != targetLeft || container.paddingRight != targetRight) {
                container.setPadding(targetLeft, container.paddingTop, targetRight, container.paddingBottom)
            }
        }
        val ids = systemUiIds(res).wifiExtras
        for (id in ids) {
            if (id == 0) continue
            val v = container.findViewById<View>(id) ?: continue
            val lp = v.layoutParams ?: continue
            if (hideOplusBadges) {
                if (v.getTag(TAG_ORIG_LP) == null) {
                    v.setTag(TAG_ORIG_LP, intArrayOf(lp.width, lp.height, v.visibility))
                }
                if (lp.width != 0 || lp.height != 0 || v.alpha != 0f) {
                    lp.width = 0
                    lp.height = 0
                    v.layoutParams = lp
                    v.alpha = 0f
                }
            } else {
                val saved = v.getTag(TAG_ORIG_LP) as? IntArray
                if (saved != null) {
                    if (lp.width != saved[0] || lp.height != saved[1]) {
                        lp.width = saved[0]
                        lp.height = saved[1]
                        v.layoutParams = lp
                    }
                    if (saved.size >= 3 && v.visibility != saved[2]) {
                        v.visibility = saved[2]
                    }
                    v.setTag(TAG_ORIG_LP, null)
                }
                if (v.alpha != 1f) v.alpha = 1f
            }
        }
    }

    private fun syncMobileTypePosition(mobileView: ViewGroup, typeOnLeft: Boolean) {
        runCatching {
            val res = mobileView.resources
            val ids = systemUiIds(res)
            val sigId = ids.mobileSignal
            if (sigId == 0) return
            val sigView = mobileView.findViewById<View>(sigId) ?: return

            val typeContainerId = ids.mobileTypeContainer
            val typeId = ids.mobileType
            val rawTypeView = (if (typeContainerId != 0) mobileView.findViewById<View>(typeContainerId) else null)
                ?: (if (typeId != 0) mobileView.findViewById<View>(typeId) else null)
                ?: findOplusMobileTypeView(mobileView, sigView)
                ?: return

            var sigBranch: View = sigView
            val sigAncestors = LinkedHashMap<ViewGroup, View>()
            var p = sigView.parent
            while (p is ViewGroup) {
                sigAncestors[p] = sigBranch
                if (p === mobileView) break
                sigBranch = p
                p = p.parent
            }

            var typeBranch: View = rawTypeView
            var commonParent: LinearLayout? = null
            var tp = rawTypeView.parent
            while (tp is ViewGroup) {
                if (sigAncestors.containsKey(tp)) {
                    if (tp is LinearLayout && tp.orientation == LinearLayout.HORIZONTAL) {
                        commonParent = tp
                        sigBranch = sigAncestors[tp]!!
                    }
                    break
                }
                typeBranch = tp
                tp = tp.parent
            }

            val row = commonParent ?: return
            if (sigBranch === typeBranch) return

            val sigIdx = row.indexOfChild(sigBranch)
            val typeIdx = row.indexOfChild(typeBranch)
            if (sigIdx < 0 || typeIdx < 0) return

            if (row.getTag(TAG_ORIG_ORDER) == null) {
                // Record whether stock had type before signal (-1) or after signal (+1)
                row.setTag(TAG_ORIG_ORDER, if (typeIdx < sigIdx) -1 else 1)
            }
            val stockOrder = (row.getTag(TAG_ORIG_ORDER) as? Int) ?: 1

            if (typeOnLeft) {
                if (typeIdx > sigIdx) {
                    row.removeViewAt(typeIdx)
                    row.addView(typeBranch, sigIdx)
                }
            } else {
                if (stockOrder > 0 && typeIdx < sigIdx) {
                    row.removeViewAt(typeIdx)
                    val newSigIdx = row.indexOfChild(sigBranch)
                    row.addView(typeBranch, (newSigIdx + 1).coerceAtMost(row.childCount))
                }
            }
        }
    }

    private fun findOplusMobileTypeView(root: ViewGroup, signalView: View): View? {
        fun scan(group: ViewGroup): View? {
            for (i in 0 until group.childCount) {
                val child = group.getChildAt(i) ?: continue
                if (child === signalView) continue
                if (isValidResId(child.id)) {
                    val name = cachedEntryName(child.resources, child.id)
                    if (name.contains("mobile_type") || name.contains("network_type")) {
                        return child
                    }
                }
                if (child is ViewGroup) {
                    scan(child)?.let { return it }
                }
            }
            return null
        }
        return scan(root)
    }

    private fun refreshMobileContainerOrders() {
        val left = signalTypeLeftEnabled()
        synchronized(trackedMobileContainers) {
            trackedMobileContainers.forEach { container ->
                syncMobileTypePosition(container, left)
            }
        }
    }

    private fun refreshAllTrackedIcons(loader: ClassLoader) {
        val enabled = iconsEnabled()
        synchronized(trackedWifiContainers) {
            trackedWifiContainers.forEach { syncWifiExtras(it, enabled) }
        }
        synchronized(trackedWifiSignals) {
            trackedWifiSignals.forEach { iv ->
                val resId = (iv.getTag(TAG_LAST_RES_ID) as? Int) ?: 0
                if (isValidResId(resId)) {
                    if (enabled) {
                        val key = mapWifiResId(loader, iv.resources, resId)
                        val d = key?.let { loadPackDrawable(iv.context, it) }
                        if (d != null) iv.setImageDrawable(d)
                    } else {
                        runCatching {
                            internalSetImageResource.set(true)
                            try {
                                iv.setImageResource(resId)
                            } finally {
                                internalSetImageResource.remove()
                            }
                        }
                    }
                }
            }
        }
        synchronized(trackedMobileTypes) {
            trackedMobileTypes.forEach { iv ->
                val resId = (iv.getTag(TAG_LAST_RES_ID) as? Int) ?: 0
                if (isValidResId(resId)) {
                    if (enabled) {
                        val entry = cachedEntryName(iv.resources, resId)
                        val key = mapNetworkTypeEntry(entry)
                        val d = key?.let { loadPackDrawable(iv.context, it) }
                        if (d != null) iv.setImageDrawable(d)
                    } else {
                        runCatching {
                            internalSetImageResource.set(true)
                            try {
                                iv.setImageResource(resId)
                            } finally {
                                internalSetImageResource.remove()
                            }
                        }
                    }
                }
            }
        }
        synchronized(trackedStatusIcons) {
            var cachedGetSbIcon: Method? = null
            var cachedClone: Method? = null
            var cachedMIconField: Field? = null
            var cachedSetSbIcon: Method? = null
            trackedStatusIcons.forEach { view ->
                runCatching {
                    val getStatusBarIcon = cachedGetSbIcon ?: view.javaClass.getMethod("getStatusBarIcon").also { cachedGetSbIcon = it }
                    val current = getStatusBarIcon.invoke(view)
                    if (current != null) {
                        val cloneMethod = cachedClone ?: current.javaClass.getMethod("clone").also { cachedClone = it }
                        val cloned = cloneMethod.invoke(current)
                        // Force StatusBarIconView.set(StatusBarIcon) to reload getIcon() by clearing mIcon equality
                        val mIconField = cachedMIconField ?: view.javaClass.getDeclaredField("mIcon").apply { isAccessible = true }.also { cachedMIconField = it }
                        mIconField.set(view, null)
                        val setMethod = cachedSetSbIcon ?: view.javaClass.getMethod("set", current.javaClass).also { cachedSetSbIcon = it }
                        setMethod.invoke(view, cloned)
                    }
                }
            }
        }
        synchronized(trackedBtPolicies) {
            trackedBtPolicies.forEach { policy ->
                runCatching {
                    val m = policy.javaClass.declaredMethods.firstOrNull {
                        (it.name == "updateBluetooth\$1" || it.name == "updateBluetooth") && it.parameterCount == 0
                    }?.apply { isAccessible = true }
                    m?.invoke(policy)
                }
            }
        }
    }

    private val btSetIconVisCache = ConcurrentHashMap<Class<*>, Method>()
    private val wifiGetIconCache = ConcurrentHashMap<Class<*>, Method>()
    private val flowGetValueCache = ConcurrentHashMap<Class<*>, Method>()
    private val iconGetInnerCache = ConcurrentHashMap<Class<*>, Method>()
    private val iconGetResCache = ConcurrentHashMap<Class<*>, Method>()
    private val iconIntFieldCache = ConcurrentHashMap<Class<*>, java.lang.reflect.Field>()

    private class BtPolicyHandles(
        val connectedField: java.lang.reflect.Field?,
        val btCtrlField: java.lang.reflect.Field?,
        val iconCtrlField: java.lang.reflect.Field?,
        val slotBtField: java.lang.reflect.Field?,
    )

    private val btPolicyHandlesCache = ConcurrentHashMap<Class<*>, BtPolicyHandles>()
    private val btCtrlIsConnectedCache = ConcurrentHashMap<Class<*>, Method>()
    private val btCtrlConnStateCache = ConcurrentHashMap<Class<*>, java.lang.reflect.Field>()

    private fun enforceBluetoothConnectedOnlyVisibility(policy: Any) {
        if (!iconsEnabled()) return
        runCatching {
            val cls = policy.javaClass
            val h = btPolicyHandlesCache.getOrPut(cls) {
                BtPolicyHandles(
                    connectedField = runCatching { cls.getDeclaredField("bluetoothConnected").apply { isAccessible = true } }.getOrNull()
                        ?: runCatching { cls.getDeclaredField("mBluetoothConnected").apply { isAccessible = true } }.getOrNull(),
                    btCtrlField = runCatching { cls.getDeclaredField("bluetoothController").apply { isAccessible = true } }.getOrNull()
                        ?: runCatching { cls.getDeclaredField("mBluetooth").apply { isAccessible = true } }.getOrNull(),
                    iconCtrlField = runCatching { cls.getDeclaredField("statusBarIconController").apply { isAccessible = true } }.getOrNull()
                        ?: runCatching { cls.getDeclaredField("mIconController").apply { isAccessible = true } }.getOrNull(),
                    slotBtField = runCatching { cls.getDeclaredField("slotBluetooth").apply { isAccessible = true } }.getOrNull()
                        ?: runCatching { cls.getDeclaredField("mSlotBluetooth").apply { isAccessible = true } }.getOrNull(),
                )
            }
            val connected = if (h.connectedField != null) {
                runCatching { h.connectedField.getBoolean(policy) }.getOrDefault(false)
            } else {
                val btCtrl = h.btCtrlField?.let { runCatching { it.get(policy) }.getOrNull() }
                if (btCtrl != null) {
                    val bCls = btCtrl.javaClass
                    val isConnM = btCtrlIsConnectedCache[bCls] ?: runCatching {
                        bCls.getMethod("isBluetoothConnected")
                    }.getOrNull()?.also { btCtrlIsConnectedCache[bCls] = it }
                    if (isConnM != null) {
                        (runCatching { isConnM.invoke(btCtrl) as? Boolean }.getOrNull()) ?: false
                    } else {
                        val stateF = btCtrlConnStateCache[bCls] ?: runCatching {
                            bCls.getDeclaredField("mConnectionState").apply { isAccessible = true }
                        }.getOrNull()?.also { btCtrlConnStateCache[bCls] = it }
                        stateF?.let { runCatching { it.getInt(btCtrl) == 2 }.getOrDefault(false) } ?: false
                    }
                } else {
                    false
                }
            }
            if (!connected) {
                val iconCtrl = h.iconCtrlField?.let { runCatching { it.get(policy) }.getOrNull() } ?: return@runCatching
                val slotBt = (h.slotBtField?.let { runCatching { it.get(policy) as? String }.getOrNull() }) ?: "bluetooth"
                val setVis = btSetIconVisCache[iconCtrl.javaClass]
                    ?: iconCtrl.javaClass.methods.firstOrNull {
                        it.name == "setIconVisibility" && it.parameterCount == 2
                    }?.also { btSetIconVisCache[iconCtrl.javaClass] = it }
                setVis?.invoke(iconCtrl, slotBt, false)
            }
        }
    }

    private fun hookBluetoothDisconnectedHidePolicy(loader: ClassLoader) {
        listOf(
            "com.oplus.systemui.statusbar.phone.OplusPhoneStatusBarPolicyExImpl",
            "com.android.systemui.statusbar.phone.PhoneStatusBarPolicy",
        ).forEach { fqcn ->
            val cls = Reflect.findClassIfExists(fqcn, loader) ?: return@forEach
            cls.declaredConstructors.forEach { ctor ->
                ModuleRuntime.hookFast("sysui:sb-bt-policy-ctor:${cls.simpleName}:${ctor.parameterCount}", ctor, XposedInterface.Hooker { chain ->
                    val res = chain.proceed()
                    chain.thisObject?.let { trackedBtPolicies.add(it) }
                    res
                })
            }
            cls.declaredMethods.filter {
                (it.name == "updateBluetooth\$1" || it.name == "updateBluetooth") && it.parameterCount == 0
            }.forEach { method ->
                ModuleRuntime.hookFast("sysui:sb-bt-connected-only:${cls.simpleName}:${method.name}", method, XposedInterface.Hooker { chain ->
                    val self = chain.thisObject
                    if (self != null) trackedBtPolicies.add(self)
                    val res = chain.proceed()
                    if (self != null) enforceBluetoothConnectedOnlyVisibility(self)
                    res
                })
            }
        }
    }

    private fun isValidResId(id: Int): Boolean =
        id > 0 && (id ushr 24) != 0 && (id ushr 24) != 0xff

    private class AppResources(manager: PackageManager, val resources: Resources) {
        val owner = WeakReference(manager)
    }
    private val cachedAppResources = LruCache<String, AppResources>(128)

    private fun resolveIconEntryName(context: Context, icon: Icon?): String {
        if (icon == null || icon.type != Icon.TYPE_RESOURCE) return ""
        val resId = icon.resId
        if (!isValidResId(resId)) return ""
        val pkg = icon.resPackage
        if (pkg.isNullOrBlank() || pkg == context.packageName) return cachedEntryName(context.resources, resId)
        // A package lookup belongs to the caller's user/context. Don't reuse an
        // application's table across PackageManagers or cache a failed lookup.
        val manager = context.packageManager
        val cached = cachedAppResources.get(pkg)
        val res = if (cached != null && cached.owner.get() === manager) {
            cached.resources
        } else {
            val loaded = runCatching { manager.getResourcesForApplication(pkg) }.getOrNull() ?: return ""
            cachedAppResources.put(pkg, AppResources(manager, loaded))
            loaded
        }
        return cachedEntryName(res, resId)
    }

    private fun mapSystemStatusSlot(slot: String, entry: String): String? {
        return when {
            slot == "airplane" || entry.contains("airplane") -> "airplane"
            slot == "alarm_clock" || slot == "alarm" || entry.contains("alarm") -> "alarm"
            slot == "vpn" || entry.contains("vpn") -> "vpn"
            slot == "hotspot" || entry.contains("hotspot") || entry.contains("tether") -> "hotspot"
            slot == "zen" || slot == "dnd" || entry.contains("zen") || entry.contains("dnd") -> "dnd"
            slot == "data_saver" || entry.contains("data_saver") -> "data_saver"
            slot == "nfc" || entry.contains("nfc") -> "nfc"
            slot == "cast" || entry.contains("cast") -> "cast"
            slot == "ethernet" || entry.contains("ethernet") -> "ethernet"
            slot == "roaming" || entry.contains("roaming") -> "roaming"
            slot == "location" || entry.contains("location") || entry.contains("gps") -> "location"
            slot == "volume" || slot == "mute" || slot == "ringer" ||
                entry.contains("ringer") || entry.contains("vibrate") || entry.contains("silent") || entry.contains("mute") -> {
                if (entry.contains("vibrate")) "ringer_vibrate" else "ringer_silent"
            }
            slot == "headset" || entry.contains("headset") || entry.contains("earphone") || entry.contains("headphone") -> {
                if (entry.contains("mic") && !entry.contains("without_mic") && !entry.contains("no_mic")) {
                    "headset_mic"
                } else {
                    "headset"
                }
            }
            slot == "bluetooth" || entry.contains("bluetooth") -> {
                if (entry.contains("battery") || entry.contains("bat") || entry.contains("level")) {
                    val digits = REGEX_DIGITS.findAll(entry).lastOrNull()?.groupValues?.getOrNull(1)?.toIntOrNull()
                    if (digits != null) {
                        val level = if (digits <= 9) digits else (digits / 11).coerceIn(0, 9)
                        return "bt_bat_$level"
                    }
                }
                "bluetooth"
            }
            else -> null
        }
    }

    private fun mapWifiResId(loader: ClassLoader, res: Resources, resId: Int): String? {
        if (!isValidResId(resId)) return null
        val levels = oplusWifiLevels ?: buildOplusWifiLevelMap(loader).also { oplusWifiLevels = it }
        val knownLevel = dynamicWifiLevels[resId] ?: levels[resId]
        val entry = cachedEntryName(res, resId)
        val isError = entry.contains("error") || entry.contains("no_internet") || entry.contains("bad") || entry.contains("alert")
        if (entry.contains("off") || entry.contains("disabled") || entry.contains("null")) {
            return "wifi_off"
        }
        val level = knownLevel ?: when {
            entry.contains("_4") || entry.endsWith("4") -> 4
            entry.contains("_3") || entry.endsWith("3") -> 3
            entry.contains("_2") || entry.endsWith("2") -> 2
            entry.contains("_1") || entry.endsWith("1") -> 1
            entry.contains("_0") || entry.endsWith("0") -> 0
            else -> null
        } ?: return null
        val clamped = level.coerceIn(0, 4)
        return if (isError) "wifi_${clamped}_error" else "wifi_$clamped"
    }

    private fun buildOplusWifiLevelMap(loader: ClassLoader): Map<Int, Int> {
        val out = HashMap<Int, Int>()
        runCatching {
            val setsClass = Reflect.findClassIfExists(
                "com.oplus.systemui.statusbar.pipeline.wifi.data.OplusWifiIconSets",
                loader
            ) ?: return out
            val instance = setsClass.getField("INSTANCE").get(null)
            val o16 = setsClass.getMethod("getWIFI_SIGNAL_O16").invoke(instance) as? IntArray
            val o17 = setsClass.getMethod("getWIFI_SIGNAL_O17").invoke(instance) as? IntArray
            o16?.forEachIndexed { index, id -> out[id] = index }
            o17?.forEachIndexed { index, id -> out[id] = index }
        }
        return out
    }

    private fun mapNetworkTypeEntry(entry: String): String? {
        if (entry.isEmpty()) return null
        return when {
            entry.contains("5g_sa") || entry.contains("5gsa") -> "5g_sa"
            entry.contains("5g_plus") || entry.contains("5gplus") || entry.contains("5ga") || entry.contains("5g_a") || entry.contains("5guw") || entry.contains("5guc") -> "5g_plus"
            entry.contains("5g_e") || entry.contains("5ge") -> "5g_e"
            entry.contains("4_5g") -> "4g_plus"
            entry.contains("5g") -> "5g"
            entry.contains("lte_plus") || entry.contains("lteplus") || entry.contains("lte_ca") -> "lte_plus"
            entry.contains("lte") -> "lte"
            entry.contains("4g_plus") || entry.contains("4gplus") -> "4g_plus"
            entry.contains("4g") -> "4g"
            entry.contains("h_plus") || entry.contains("hplus") -> "h_plus"
            entry.contains("3g") -> "3g"
            entry.contains("1x") -> "1x"
            entry.endsWith("_h") || entry.contains("_h_") -> "h"
            entry.endsWith("_e") || entry.contains("_e_") || entry.contains("edge") -> "e"
            entry.endsWith("_g") || entry.contains("_g_") || entry.contains("gprs") -> "g"
            else -> null
        }
    }

    internal fun loadNetworkTypeDrawableForLabel(hostContext: Context, rawLabel: String): Drawable? {
        val norm = rawLabel.trim().uppercase().replace(" ", "").replace("-", "").replace("_", "")
        val key = when (norm) {
            "5GSA", "NR5GSA" -> "5g_sa"
            "5G+", "5GA", "5G++", "5.5G", "5GUW", "5GUWB", "5GUC" -> "5g_plus"
            "5GE" -> "5g_e"
            "5G" -> "5g"
            "LTE+", "LTECA" -> "lte_plus"
            "LTE" -> "lte"
            "4G+", "4.5G", "4.5G+" -> "4g_plus"
            "4G" -> "4g"
            "3G", "3G+" -> "3g"
            "H+" -> "h_plus"
            "H" -> "h"
            "E" -> "e"
            "G", "2G", "2G+" -> "g"
            "1X" -> "1x"
            else -> null
        } ?: return null
        return loadPackDrawable(hostContext, key)
    }

    private fun extractWifiModelResId(locationWifiVm: Any?): Int? {
        if (locationWifiVm == null) return null
        return runCatching {
            val vmCls = locationWifiVm.javaClass
            val getWifiIcon = wifiGetIconCache[vmCls] ?: vmCls.methods.firstOrNull {
                it.name == "getWifiIcon" && it.parameterCount == 0
            }?.also { wifiGetIconCache[vmCls] = it } ?: return null
            val flow = getWifiIcon.invoke(locationWifiVm) ?: return null
            val flowCls = flow.javaClass
            val getVal = flowGetValueCache[flowCls] ?: flowCls.methods.firstOrNull {
                it.name == "getValue" && it.parameterCount == 0
            }?.also { flowGetValueCache[flowCls] = it } ?: return null
            val wifiIcon = getVal.invoke(flow) ?: return null
            val wifiIconCls = wifiIcon.javaClass
            if (!wifiIconCls.simpleName.contains("Visible")) return null
            val getInner = iconGetInnerCache[wifiIconCls] ?: wifiIconCls.methods.firstOrNull {
                it.name == "getIcon" && it.parameterCount == 0
            }?.also { iconGetInnerCache[wifiIconCls] = it } ?: return null
            val innerIcon = getInner.invoke(wifiIcon) ?: return null
            val innerCls = innerIcon.javaClass
            val m = iconGetResCache[innerCls] ?: innerCls.methods.firstOrNull {
                (it.name == "getResId" || it.name == "getRes") && it.parameterCount == 0
            }?.also { iconGetResCache[innerCls] = it }
            (m?.invoke(innerIcon) as? Number)?.toInt()
                ?: (iconIntFieldCache[innerCls] ?: innerCls.declaredFields.firstOrNull {
                    it.type == Int::class.javaPrimitiveType || it.type == Integer::class.java
                }?.apply { isAccessible = true }?.also { iconIntFieldCache[innerCls] = it })?.let {
                    (it.get(innerIcon) as? Number)?.toInt()
                }
        }.getOrNull()
    }

    private fun loadPackDrawable(hostContext: Context, key: String): Drawable? {
        val mode = ModuleRuntime.getInt(PrefKeys.STATUS_BAR_ICON_PACK_MODE, StatusBarIconPackStore.MODE_BUILTIN_EVOX)
        if (mode == StatusBarIconPackStore.MODE_CUSTOM_IMPORT) {
            val remoteName = ModuleRuntime.getString(PrefKeys.STATUS_BAR_ICON_PACK_FILE, null)
            if (!remoteName.isNullOrBlank()) {
                resolveCustomPack(hostContext, remoteName)?.load(hostContext, key)?.let { return it }
            }
        }
        return loadBuiltinDrawable(hostContext, key)
    }

    private fun loadBuiltinDrawable(hostContext: Context, key: String): Drawable? {
        val resId = BUILTIN_EVOX_MAP[key] ?: return null
        val modRes = moduleResources(hostContext) ?: return null
        return runCatching { modRes.getDrawable(resId, null)?.mutate() }.getOrNull()
    }

    private fun moduleResources(hostContext: Context): Resources? {
        moduleResCache?.let { return it }
        return runCatching {
            loadApkResources(hostContext, ModuleRuntime.moduleSourceDir())?.first?.also {
                moduleResCache = it
            }
        }.getOrNull()
    }

    private fun loadApkResources(hostContext: Context, apkPath: String): Pair<Resources, String>? {
        val pm = hostContext.packageManager
        val pkgInfo = pm.getPackageArchiveInfo(apkPath, 0) ?: return null
        val appInfo = pkgInfo.applicationInfo ?: return null
        appInfo.sourceDir = apkPath
        appInfo.publicSourceDir = apkPath
        val res = pm.getResourcesForApplication(appInfo)
        return res to pkgInfo.packageName
    }

    @Synchronized
    private fun resolveCustomPack(hostContext: Context, remoteName: String): CustomPack? {
        if (customPackCacheKey == remoteName && customPackCache != null) {
            return customPackCache
        }
        return runCatching {
            val de = hostContext.createDeviceProtectedStorageContext()
            val dir = File(de.cacheDir, "cos_native_sb").apply { mkdirs() }
            val localFile = File(dir, remoteName)
            if (!localFile.exists() || localFile.length() == 0L) {
                ParcelFileDescriptor.AutoCloseInputStream(ModuleRuntime.openRemoteFile(remoteName)).use { input ->
                    FileOutputStream(localFile).use { out ->
                        input.copyTo(out, 65536)
                        out.fd.sync()
                    }
                }
            }
            val pack: CustomPack = if (remoteName.endsWith(".apk", ignoreCase = true)) {
                val (res, pkg) = loadApkResources(hostContext, localFile.absolutePath)
                    ?: error("Failed to parse overlay APK resources: $remoteName")
                ApkCustomPack(res, pkg)
            } else {
                ZipCustomPack(localFile)
            }
            customPackCacheKey = remoteName
            customPackCache = pack
            HookLog.i(TAG, "Loaded custom status bar icon pack: $remoteName")
            pack
        }.onFailure {
            HookLog.w(TAG, "Failed to load custom status bar icon pack $remoteName; falling back to EvoX", it)
        }.getOrNull()
    }

    private fun candidateNamesFor(key: String): List<String> {
        CANDIDATE_ALIASES[key]?.let { return it }
        if (key.startsWith("bt_bat_")) {
            val level = key.removePrefix("bt_bat_").toIntOrNull() ?: 5
            val pct = (level * 10 + 10).coerceAtMost(100)
            return listOf(
                key,
                "sb_evox_$key",
                "ic_bluetooth_battery_$level",
                "stat_sys_data_bluetooth_connected_battery_$level",
                "stat_sys_data_bluetooth_connected_battery_$pct",
                "bluetooth",
            )
        }
        return listOf(key, "sb_evox_$key")
    }

    private interface CustomPack {
        fun load(hostContext: Context, key: String): Drawable?
    }

    private class ApkCustomPack(
        private val res: Resources,
        private val pkg: String,
    ) : CustomPack {
        private val idCache = ConcurrentHashMap<String, Int>()

        override fun load(hostContext: Context, key: String): Drawable? {
            val id = idCache.getOrPut(key) {
                var found = 0
                for (candidate in candidateNamesFor(key)) {
                    val resId = res.getIdentifier(candidate, "drawable", pkg)
                    if (resId != 0) {
                        found = resId
                        break
                    }
                }
                found
            }
            if (id == 0) return null
            return runCatching { res.getDrawable(id, null)?.mutate() }.getOrNull()
        }
    }

    private class ZipCustomPack(zipFile: File) : CustomPack {
        private val rawImages = HashMap<String, ByteArray>()

        init {
            ZipFile(zipFile).use { zip ->
                val entries = zip.entries()
                while (entries.hasMoreElements()) {
                    val e = entries.nextElement()
                    if (e.isDirectory) continue
                    val fileName = e.name.substringAfterLast('/')
                    val lower = fileName.lowercase()
                    if (lower.endsWith(".png") || lower.endsWith(".webp")) {
                        val stem = lower.substringBeforeLast('.')
                        rawImages[stem] = zip.getInputStream(e).use { it.readBytes() }
                    }
                }
            }
        }

        override fun load(hostContext: Context, key: String): Drawable? {
            var bytes: ByteArray? = null
            for (candidate in candidateNamesFor(key)) {
                bytes = rawImages[candidate.lowercase()]
                if (bytes != null) break
            }
            val data = bytes ?: return null
            val bmp = BitmapFactory.decodeByteArray(data, 0, data.size) ?: return null
            val targetPx = TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                16.5f,
                hostContext.resources.displayMetrics
            ).roundToInt().coerceAtLeast(16)
            val scaled = if (bmp.height > 0 && bmp.height != targetPx) {
                val targetW = ((bmp.width.toFloat() * targetPx.toFloat()) / bmp.height.toFloat())
                    .roundToInt().coerceAtLeast(1)
                Bitmap.createScaledBitmap(bmp, targetW, targetPx, true).also {
                    if (it !== bmp) bmp.recycle()
                }
            } else {
                bmp
            }
            scaled.density = hostContext.resources.displayMetrics.densityDpi.coerceAtLeast(DisplayMetrics.DENSITY_DEFAULT)
            return BitmapDrawable(hostContext.resources, scaled)
        }
    }

    private val wifiExtraNames = arrayOf(
        "wifi_activity", "wifi_left", "wifi_left_tv", "wifi_inout", "inout_container",
        "mobile_in", "mobile_out", "mobile_inout", "mobile_activity",
    )

    private class SystemUiIds(res: Resources) {
        val wifiSignal = res.getIdentifier("wifi_signal", "id", "com.android.systemui")
        val mobileType = res.getIdentifier("mobile_type", "id", "com.android.systemui")
        val mobileSignal = res.getIdentifier("mobile_signal", "id", "com.android.systemui")
        val mobileTypeContainer = res.getIdentifier("mobile_type_container", "id", "com.android.systemui")
        val wifiExtras = IntArray(wifiExtraNames.size) { index ->
            res.getIdentifier(wifiExtraNames[index], "id", "com.android.systemui")
        }
    }

    private fun systemUiIds(res: Resources): SystemUiIds {
        val names = resourceNames(res)
        return names.systemUiIds ?: SystemUiIds(res).also {
            if (names.owner.get() === res.assets) names.systemUiIds = it
        }
    }
}
