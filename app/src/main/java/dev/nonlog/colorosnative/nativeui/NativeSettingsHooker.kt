package dev.nonlog.colorosnative.nativeui

import android.animation.ValueAnimator
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.res.AssetManager
import android.content.res.ColorStateList
import android.content.res.Configuration
import android.content.res.Resources
import android.content.res.TypedArray
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.drawable.ColorDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.InsetDrawable
import android.graphics.drawable.LayerDrawable
import android.graphics.drawable.RippleDrawable
import android.os.Bundle
import android.text.TextUtils
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.animation.PathInterpolator
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.TextView
import dev.nonlog.colorosnative.xposed.HookLog
import dev.nonlog.colorosnative.xposed.MethodHook
import dev.nonlog.colorosnative.xposed.ModuleRuntime
import dev.nonlog.colorosnative.xposed.PrefKeys
import dev.nonlog.colorosnative.xposed.Reflect
import io.github.libxposed.api.XposedInterface
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.util.Collections
import java.util.WeakHashMap
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.roundToInt

internal object NativeSettingsHooker {
    private const val TAG = "ColorOSNative-Settings"

    private const val POS_TOP = 1
    private const val POS_MIDDLE = 2
    private const val POS_BOTTOM = 3
    private const val POS_SINGLE = 4

    // Dual Light / Dark resource spec: either system android.R.color IDs or literal ARGB ints.
    private class ColorSpec(
        val isLiteral: Boolean,
        val lightVal: Int,
        val darkVal: Int,
    )

    private val NONE_SPEC = ColorSpec(true, 0, 0)
    private val colorIdCache = ConcurrentHashMap<Long, ColorSpec>()
    private val boolIdCache = ConcurrentHashMap<Long, Int>() // 0 = ignore, 1 = force true
    private val dimenIdCache = ConcurrentHashMap<Long, Float>() // -1f = ignore, >0 = dp

    private fun resCacheKey(
        res: Resources,
        resId: Int,
    ): Long = (System.identityHashCode(res).toLong() shl 32) or (resId.toLong() and 0xFFFFFFFFL)

    private fun sysSpec(
        lightSysRes: Int,
        darkSysRes: Int,
    ) = ColorSpec(false, lightSysRes, darkSysRes)

    private fun argbSpec(
        lightArgb: Int,
        darkArgb: Int,
    ) = ColorSpec(true, lightArgb, darkArgb)

    private val COLOR_NAME_SPECS: Map<String, ColorSpec> =
        mapOf(
            // Core COUI page & card surfaces (matching marble Android 17 Settings)
            "coui_color_background_with_card" to
                sysSpec(
                    android.R.color.system_surface_container_light,
                    android.R.color.system_surface_container_lowest_dark,
                ),
            "coui_color_background_top" to
                sysSpec(
                    android.R.color.system_surface_container_light,
                    android.R.color.system_surface_container_lowest_dark,
                ),
            "coui_color_background" to
                sysSpec(
                    android.R.color.system_surface_container_light,
                    android.R.color.system_surface_container_lowest_dark,
                ),
            "coui_color_bottom_bar" to
                sysSpec(
                    android.R.color.system_surface_container_light,
                    android.R.color.system_surface_container_lowest_dark,
                ),
            "coui_color_card_background" to
                sysSpec(
                    android.R.color.system_surface_container_lowest_light,
                    android.R.color.system_surface_container_dark,
                ),
            "coui_color_card" to
                sysSpec(
                    android.R.color.system_surface_container_lowest_light,
                    android.R.color.system_surface_container_dark,
                ),
            "coui_color_background_elevated" to
                sysSpec(
                    android.R.color.system_surface_container_lowest_light,
                    android.R.color.system_surface_container_dark,
                ),
            "coui_color_background_elevatedWithCard" to
                sysSpec(
                    android.R.color.system_surface_container_low_light,
                    android.R.color.system_surface_container_low_dark,
                ),
            "coui_color_surface_top" to
                sysSpec(
                    android.R.color.system_surface_container_low_light,
                    android.R.color.system_surface_container_low_dark,
                ),
            "coui_color_surface_with_card" to
                sysSpec(
                    android.R.color.system_surface_container_low_light,
                    android.R.color.system_surface_container_low_dark,
                ),
            "coui_color_container4" to
                sysSpec(
                    android.R.color.system_surface_container_high_light,
                    android.R.color.system_surface_container_high_dark,
                ),
            "coui_alert_dialog_background" to
                sysSpec(
                    android.R.color.system_surface_container_high_light,
                    android.R.color.system_surface_container_high_dark,
                ),
            "coui_search_view_selector_color_normal" to
                sysSpec(
                    android.R.color.system_surface_container_lowest_light,
                    android.R.color.system_surface_container_high_dark,
                ),
            // COUI primary / accent / text tokens
            "coui_color_primary_blue" to sysSpec(android.R.color.system_primary_light, android.R.color.system_primary_dark),
            "coui_color_blue" to sysSpec(android.R.color.system_primary_light, android.R.color.system_primary_dark),
            "coui_color_additional_blue" to sysSpec(android.R.color.system_primary_light, android.R.color.system_primary_dark),
            "coui_color_container_theme_blue" to
                sysSpec(
                    android.R.color.system_primary_container_light,
                    android.R.color.system_primary_container_dark,
                ),
            "coui_color_label_theme_blue" to sysSpec(android.R.color.system_primary_light, android.R.color.system_primary_dark),
            "coui_color_primary_text_blue" to sysSpec(android.R.color.system_primary_light, android.R.color.system_primary_dark),
            "coui_color_primary_on_popup_blue" to sysSpec(android.R.color.system_primary_light, android.R.color.system_primary_dark),
            "coui_color_tips" to sysSpec(android.R.color.system_primary_light, android.R.color.system_primary_dark),
            "coui_color_label_primary" to sysSpec(android.R.color.system_on_surface_light, android.R.color.system_on_surface_dark),
            "coui_color_primary_neutral" to sysSpec(android.R.color.system_on_surface_light, android.R.color.system_on_surface_dark),
            "coui_color_secondary_neutral" to
                sysSpec(
                    android.R.color.system_on_surface_variant_light,
                    android.R.color.system_on_surface_variant_dark,
                ),
            // Dividers -> transparent for segmented M3 cards
            "coui_color_divider" to argbSpec(Color.TRANSPARENT, Color.TRANSPARENT),
            "coui_popup_list_group_divider_color" to argbSpec(Color.TRANSPARENT, Color.TRANSPARENT),
            "coui_list_color_pressed" to argbSpec(0x1F000000, 0x26FFFFFF),
            "coui_color_press" to argbSpec(0x1A000000, 0x22FFFFFF),
            "coui_color_card_pressed" to argbSpec(0x1A000000, 0x22FFFFFF),
            "coui_search_view_selector_color_pressed" to argbSpec(0x1A000000, 0x22FFFFFF),
            // Material 3 named tokens inside Settings
            "colorPrimary" to sysSpec(android.R.color.system_primary_light, android.R.color.system_primary_dark),
            "colorOnPrimary" to sysSpec(android.R.color.system_on_primary_light, android.R.color.system_on_primary_dark),
            "colorPrimaryContainer" to
                sysSpec(
                    android.R.color.system_primary_container_light,
                    android.R.color.system_primary_container_dark,
                ),
            "colorOnPrimaryContainer" to
                sysSpec(
                    android.R.color.system_on_primary_container_light,
                    android.R.color.system_on_primary_container_dark,
                ),
            "colorSecondary" to sysSpec(android.R.color.system_secondary_light, android.R.color.system_secondary_dark),
            "colorSecondaryContainer" to
                sysSpec(
                    android.R.color.system_secondary_container_light,
                    android.R.color.system_secondary_container_dark,
                ),
            "colorOnSecondaryContainer" to
                sysSpec(
                    android.R.color.system_on_secondary_container_light,
                    android.R.color.system_on_secondary_container_dark,
                ),
            "colorTertiary" to sysSpec(android.R.color.system_tertiary_light, android.R.color.system_tertiary_dark),
            "colorTertiaryContainer" to
                sysSpec(
                    android.R.color.system_tertiary_container_light,
                    android.R.color.system_tertiary_container_dark,
                ),
            "colorOnTertiaryContainer" to
                sysSpec(
                    android.R.color.system_on_tertiary_container_light,
                    android.R.color.system_on_tertiary_container_dark,
                ),
            "colorSurface" to sysSpec(android.R.color.system_surface_light, android.R.color.system_surface_dark),
            "colorSurfaceDim" to sysSpec(android.R.color.system_surface_dim_light, android.R.color.system_surface_dim_dark),
            "colorSurfaceVariant" to
                sysSpec(
                    android.R.color.system_surface_variant_light,
                    android.R.color.system_surface_variant_dark,
                ),
            "colorSurfaceContainer" to
                sysSpec(
                    android.R.color.system_surface_container_light,
                    android.R.color.system_surface_container_dark,
                ),
            "colorSurfaceContainerHigh" to
                sysSpec(
                    android.R.color.system_surface_container_high_light,
                    android.R.color.system_surface_container_high_dark,
                ),
            "colorSurfaceContainerHighest" to
                sysSpec(
                    android.R.color.system_surface_container_highest_light,
                    android.R.color.system_surface_container_highest_dark,
                ),
            "colorOnSurface" to sysSpec(android.R.color.system_on_surface_light, android.R.color.system_on_surface_dark),
            "colorOnSurfaceVariant" to
                sysSpec(
                    android.R.color.system_on_surface_variant_light,
                    android.R.color.system_on_surface_variant_dark,
                ),
            "colorOnBackground" to sysSpec(android.R.color.system_on_background_light, android.R.color.system_on_background_dark),
            "colorOutline" to sysSpec(android.R.color.system_outline_light, android.R.color.system_outline_dark),
            "colorError" to sysSpec(android.R.color.system_error_light, android.R.color.system_error_dark),
            "colorErrorContainer" to
                sysSpec(
                    android.R.color.system_error_container_light,
                    android.R.color.system_error_container_dark,
                ),
            "colorOnErrorContainer" to
                sysSpec(
                    android.R.color.system_on_error_container_light,
                    android.R.color.system_on_error_container_dark,
                ),
            "settings_storage_category_app" to sysSpec(android.R.color.system_primary_light, android.R.color.system_primary_dark),
            "settings_storage_category_default" to
                sysSpec(
                    android.R.color.system_secondary_container_light,
                    android.R.color.system_secondary_container_dark,
                ),
            "numberic_keyboard_setting_background_color" to
                sysSpec(
                    android.R.color.system_primary_container_light,
                    android.R.color.system_primary_container_dark,
                ),
            "status_bar_qs_brightness_slider_bg_color" to
                sysSpec(
                    android.R.color.system_secondary_container_light,
                    android.R.color.system_secondary_container_dark,
                ),
            // Android 17 Pixel / Evolution X pastel circular homepage category backgrounds
            "homepage_dynamic_bg" to sysSpec(android.R.color.system_accent1_100, android.R.color.system_accent1_200),
            "homepage_yellow_bg" to argbSpec(0xFFFFE07C.toInt(), 0xFFFCBD00.toInt()),
            "homepage_blue_variant_bg" to argbSpec(0xFFBDE9FF.toInt(), 0xFF67D4FF.toInt()),
            "homepage_blue_bg" to argbSpec(0xFFD0E4FF.toInt(), 0xFFA1C9FF.toInt()),
            "homepage_green_bg" to argbSpec(0xFFBEEFBB.toInt(), 0xFF80DA88.toInt()),
            "homepage_orange_bg" to argbSpec(0xFFFFDCC3.toInt(), 0xFFFFB683.toInt()),
            "homepage_pink_bg" to argbSpec(0xFFFFD8EF.toInt(), 0xFFFFAEE4.toInt()),
            "homepage_red_bg" to argbSpec(0xFFFFDADC.toInt(), 0xFFFF8983.toInt()),
            "homepage_purple_bg" to argbSpec(0xFFEEDCFE.toInt(), 0xFFD9BAFD.toInt()),
            "homepage_grey_bg" to argbSpec(0xFFE3E3E3.toInt(), 0xFFC7C7C7.toInt()),
            "homepage_cyan_bg" to argbSpec(0xFFACEDFF.toInt(), 0xFF60D5F3.toInt()),
        )

    private val resolvingColor = ThreadLocal<Boolean>()
    private val resolvingDrawable = ThreadLocal<Boolean>()

    private val SETTINGS_TARGET_PACKAGES: Set<String> =
        setOf(
            "com.android.settings",
            "com.oplus.wirelesssettings",
            "com.oplus.notificationmanager",
            "com.oplus.securitypermission",
            "com.oplus.battery",
            "com.oplus.eyeprotect",
            "com.oplus.linker",
            "com.coloros.phonemanager",
            "com.oplus.phonemanager",
            "com.oplus.pscanvas",
            "com.android.phone",
        )

    // Android 17 M3 Expressive homepage category palette (light=90, dark=80, fg=30)
    private data class BadgePalette(
        val lightBg: Int,
        val darkBg: Int,
        val fg: Int,
    )

    private val PAL_BLUE_VAR = BadgePalette(0xFFBDE9FF.toInt(), 0xFF67D4FF.toInt(), 0xFF004D68.toInt())
    private val PAL_BLUE = BadgePalette(0xFFD0E4FF.toInt(), 0xFFA1C9FF.toInt(), 0xFF04409F.toInt())
    private val PAL_CYAN = BadgePalette(0xFFACEDFF.toInt(), 0xFF60D5F3.toInt(), 0xFF004E5D.toInt())
    private val PAL_GREEN = BadgePalette(0xFFBEEFBB.toInt(), 0xFF80DA88.toInt(), 0xFF00522C.toInt())
    private val PAL_ORANGE = BadgePalette(0xFFFFDCC3.toInt(), 0xFFFFB683.toInt(), 0xFF753403.toInt())
    private val PAL_PINK = BadgePalette(0xFFFFD8EF.toInt(), 0xFFFFAEE4.toInt(), 0xFF8D0053.toInt())
    private val PAL_PURPLE = BadgePalette(0xFFEEDCFE.toInt(), 0xFFD9BAFD.toInt(), 0xFF5629A4.toInt())
    private val PAL_RED = BadgePalette(0xFFFFDADC.toInt(), 0xFFFFB3AE.toInt(), 0xFF8A1A16.toInt())
    private val PAL_YELLOW = BadgePalette(0xFFFFE07C.toInt(), 0xFFFCBD00.toInt(), 0xFF6D3A01.toInt())
    private val PAL_GREY = BadgePalette(0xFFE3E3E3.toInt(), 0xFFC7C7C7.toInt(), 0xFF474747.toInt())

    private sealed class NativeIconSpec {
        class CategoryBadge(
            val drawableName: String,
            val palette: BadgePalette,
        ) : NativeIconSpec()

        class MonochromeIcon(
            val drawableName: String,
            val tintMode: Int,
        ) : NativeIconSpec()
    }

    private const val TINT_ON_SURFACE = 0
    private const val TINT_ON_SURFACE_VARIANT = 1
    private const val TINT_DISABLED = 2
    private const val TINT_PRIMARY = 3

    private val NONE_ICON_SPEC = NativeIconSpec.MonochromeIcon("", -1)

    private val NATIVE_SETTINGS_ICON_MAP: Map<String, NativeIconSpec> =
        mapOf(
            // Homepage category icons -> Android 17 M3 Expressive pastel circular badges + filled AOSP vectors
            "settings_wifi_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_wifi", PAL_BLUE_VAR),
            "settings_mobile_network_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_cellular", PAL_BLUE_VAR),
            "settings_bluetooh_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_bluetooth", PAL_BLUE),
            "settings_airplane_mode_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_airplane", PAL_BLUE_VAR),
            "settings_more_settings_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_connected", PAL_BLUE_VAR),
            "settings_satellite_network_ic_bd" to NativeIconSpec.CategoryBadge("ic_aosp_cat_satellite", PAL_BLUE_VAR),
            "settings_personalise_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_wallpaper", PAL_ORANGE),
            "settings_lock_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_lock", PAL_ORANGE),
            "settings_brightness_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_display", PAL_ORANGE),
            "settings_sound_settings_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_sound", PAL_PINK),
            "settings_notify_center_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_notification", PAL_PINK),
            "settings_application_manage_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_apps", PAL_BLUE),
            "settings_power_manage_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_battery", PAL_GREEN),
            "settings_special_function_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_accessibility", PAL_PURPLE),
            "settings_screen_lock_password_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_security", PAL_CYAN),
            "settings_privacy_exp_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_privacy", PAL_CYAN),
            "settings_privacy_password_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_passwords", PAL_CYAN),
            "settings_fingerprint_password_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_fingerprint", PAL_CYAN),
            "settings_face_password_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_security", PAL_CYAN),
            "settings_position_exp_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_location", PAL_CYAN),
            "settings_sos_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_emergency", PAL_RED),
            "settings_digital_health_and_family_defend_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_wellbeing", PAL_GREEN),
            "settings_accounts_sync_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_accounts", PAL_CYAN),
            "settings_cloud_service_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_accounts", PAL_BLUE),
            "settings_google_settings_exp_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_google", PAL_BLUE),
            "settings_general_system_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_system", PAL_GREY),
            "settings_about_device_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_about", PAL_GREY),
            "settings_use_tips_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_help", PAL_PURPLE),
            "settings_home_game_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_games", PAL_PURPLE),
            "settings_laboratory_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_special", PAL_YELLOW),
            "settings_large_screen_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_display", PAL_ORANGE),
            "settings_wallet_payment_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_accounts", PAL_GREEN),
            "settings_accessibility_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_accessibility", PAL_PURPLE),
            "settings_storage_ic" to NativeIconSpec.CategoryBadge("ic_aosp_cat_storage", PAL_YELLOW),
            // Standard navigation / toolbar / list chrome icons
            "coui_back_arrow_normal" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_back", TINT_ON_SURFACE),
            "coui_back_arrow_pressed" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_back", TINT_ON_SURFACE),
            "coui_back_arrow_disabled" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_back", TINT_DISABLED),
            "coui_btn_next_normal" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_chevron", TINT_ON_SURFACE_VARIANT),
            "coui_btn_next_pressed" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_chevron", TINT_ON_SURFACE_VARIANT),
            "coui_btn_next_disabled" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_chevron", TINT_DISABLED),
            "coui_search_view_icon" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_search", TINT_ON_SURFACE_VARIANT),
            "coui_search_view_voice_icon" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_mic", TINT_ON_SURFACE_VARIANT),
            "coui_toolbar_menu_icon_more_normal" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_more", TINT_ON_SURFACE),
            "coui_toolbar_menu_icon_more_pressed" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_more", TINT_ON_SURFACE),
            "coui_toolbar_menu_icon_more_disabled" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_more", TINT_DISABLED),
            "ic_chip_close" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_close", TINT_ON_SURFACE_VARIANT),
            "ic_edit_text_delete_search_view" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_close", TINT_ON_SURFACE_VARIANT),
            "ai_search_recommend_delete_icon" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_close", TINT_ON_SURFACE_VARIANT),
            // Note: never override coui_btn_radio_* or coui_menu_ic_checkbox_selected with static vectors;
            // ColorOS AnimatedStateListDrawable wraps them in AnimatedVectorDrawable targeting "dot_group".
            "ic_settings_app_info_open" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_open", TINT_PRIMARY),
            "ic_settings_app_info_stop" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_force_stop", TINT_PRIMARY),
            "ic_settings_app_info_stop_disable" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_force_stop", TINT_DISABLED),
            "ic_settings_app_info_uninstall" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_delete", TINT_PRIMARY),
            "ic_settings_app_info_mba_disable" to NativeIconSpec.MonochromeIcon("ic_aosp_settings_disable", TINT_PRIMARY),
        )

    @Volatile private var currentHostPackage: String = ""

    @Volatile private var moduleResInitAttempted = false

    @Volatile private var moduleResources: Resources? = null
    private val moduleDrawableIdCache = ConcurrentHashMap<String, Int>()
    private val hostDrawableSpecCache = ConcurrentHashMap<Long, NativeIconSpec>()

    private val overlayServedStates = Collections.synchronizedMap(WeakHashMap<Drawable.ConstantState, Boolean>())
    private val overlayServedDrawables = Collections.synchronizedMap(WeakHashMap<Drawable, Boolean>())

    private fun isOverlayServedDrawable(d: Drawable?): Boolean {
        if (d == null) return false
        if (overlayServedDrawables[d] == true) return true
        val cs = d.constantState
        return cs != null && overlayServedStates[cs] == true
    }

    @Suppress("DEPRECATION")
    private fun ensureModuleResources(hostRes: Resources): Resources? {
        moduleResources?.let { return it }
        if (moduleResInitAttempted) return null
        synchronized(this) {
            moduleResources?.let { return it }
            if (moduleResInitAttempted) return null
            moduleResInitAttempted = true
            moduleResources =
                runCatching {
                    val srcApk = ModuleRuntime.moduleSourceDir()
                    val assetMgr =
                        AssetManager::class.java
                            .getDeclaredConstructor()
                            .apply { isAccessible = true }
                            .newInstance()
                    val addPath =
                        AssetManager::class.java
                            .getDeclaredMethod(
                                "addAssetPath",
                                String::class.java,
                            ).apply { isAccessible = true }
                    val cookie = (addPath.invoke(assetMgr, srcApk) as? Int) ?: 0
                    if (cookie == 0) {
                        null
                    } else {
                        Resources(assetMgr, hostRes.displayMetrics, Configuration(hostRes.configuration))
                    }
                }.onFailure {
                    HookLog.w(TAG, "Failed to load module AOSP Settings vector resources for $currentHostPackage", it)
                }.getOrNull()
        }
        return moduleResources
    }

    private fun resolveModuleVector(
        hostRes: Resources,
        drawableName: String,
    ): Drawable? {
        val modRes = ensureModuleResources(hostRes) ?: return null
        val modId =
            moduleDrawableIdCache.getOrPut(drawableName) {
                modRes.getIdentifier(drawableName, "drawable", "dev.nonlog.colorosnative")
            }
        if (modId == 0) return null
        return runCatching { modRes.getDrawable(modId, null)?.mutate() }.getOrNull()
    }

    private fun resolveSysColor(
        hostRes: Resources,
        lightRes: Int,
        darkRes: Int,
        fallbackLight: Int,
        fallbackDark: Int,
    ): Int {
        val night = isNight(hostRes)
        val sysId = if (night) darkRes else lightRes
        return runCatching { Resources.getSystem().getColor(sysId, null) }.getOrNull()
            ?: runCatching { hostRes.getColor(sysId, null) }.getOrNull()
            ?: if (night) fallbackDark else fallbackLight
    }

    private fun resolveNativeSettingsDrawable(
        hostRes: Resources,
        resId: Int,
    ): Drawable? {
        if ((resId ushr 24) == 0x01 || resId == 0) return null
        val spec =
            hostDrawableSpecCache.getOrPut(resCacheKey(hostRes, resId)) {
                val type = runCatching { hostRes.getResourceTypeName(resId) }.getOrNull()
                if (type != "drawable") {
                    NONE_ICON_SPEC
                } else {
                    val entry = runCatching { hostRes.getResourceEntryName(resId) }.getOrNull().orEmpty()
                    NATIVE_SETTINGS_ICON_MAP[entry] ?: NONE_ICON_SPEC
                }
            }
        if (spec === NONE_ICON_SPEC) return null
        val density = hostRes.displayMetrics.density
        val built: Drawable =
            when (spec) {
                is NativeIconSpec.CategoryBadge -> {
                    buildCategoryBadgeDrawable(hostRes, spec.drawableName, spec.palette, density) ?: return null
                }

                is NativeIconSpec.MonochromeIcon -> {
                    val glyph = resolveModuleVector(hostRes, spec.drawableName) ?: return null
                    val tint =
                        when (spec.tintMode) {
                            TINT_ON_SURFACE -> {
                                resolveSysColor(
                                    hostRes,
                                    android.R.color.system_on_surface_light,
                                    android.R.color.system_on_surface_dark,
                                    0xFF191C1C.toInt(),
                                    0xFFE1E3E3.toInt(),
                                )
                            }

                            TINT_ON_SURFACE_VARIANT -> {
                                resolveSysColor(
                                    hostRes,
                                    android.R.color.system_on_surface_variant_light,
                                    android.R.color.system_on_surface_variant_dark,
                                    0xFF40484B.toInt(),
                                    0xFFC0C8CC.toInt(),
                                )
                            }

                            TINT_PRIMARY -> {
                                resolveSysColor(
                                    hostRes,
                                    android.R.color.system_primary_light,
                                    android.R.color.system_primary_dark,
                                    0xFF006780.toInt(),
                                    0xFF66D3FF.toInt(),
                                )
                            }

                            else -> {
                                val base =
                                    resolveSysColor(
                                        hostRes,
                                        android.R.color.system_on_surface_light,
                                        android.R.color.system_on_surface_dark,
                                        0xFF191C1C.toInt(),
                                        0xFFE1E3E3.toInt(),
                                    )
                                (base and 0x00FFFFFF) or 0x61000000
                            }
                        }
                    glyph.setTint(tint)
                    glyph
                }
            }
        overlayServedDrawables[built] = true
        built.constantState?.let { overlayServedStates[it] = true }
        return built
    }

    private class CategoryBadgeDrawable(
        private val bgColor: Int,
        private val fgColor: Int,
        private val glyph: Drawable,
        private val intrinsicSizePx: Int,
    ) : Drawable() {
        private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = bgColor
        }
        private val fgFilter = android.graphics.PorterDuffColorFilter(fgColor, android.graphics.PorterDuff.Mode.SRC_IN)
        private var curAlpha = 255

        override fun draw(canvas: Canvas) {
            val b = bounds
            val w = b.width()
            val h = b.height()
            if (w <= 0 || h <= 0) return
            val side = minOf(w, h)
            val cx = b.exactCenterX()
            val cy = b.exactCenterY()
            bgPaint.alpha = ((bgColor ushr 24) * curAlpha) / 255
            canvas.drawCircle(cx, cy, side * 0.5f, bgPaint)
            val gSide = (side * 0.54f).roundToInt().coerceAtLeast(1)
            val left = (cx - gSide * 0.5f).roundToInt()
            val top = (cy - gSide * 0.5f).roundToInt()
            glyph.setBounds(left, top, left + gSide, top + gSide)
            glyph.alpha = curAlpha
            glyph.colorFilter = fgFilter
            glyph.draw(canvas)
        }

        override fun setAlpha(alpha: Int) {
            curAlpha = alpha.coerceIn(0, 255)
            invalidateSelf()
        }

        override fun getAlpha(): Int = curAlpha

        override fun setColorFilter(colorFilter: android.graphics.ColorFilter?) {
            // Preserve M3 Expressive fg/bg contrast against COUI preference tint resets
        }

        override fun setTint(tintColor: Int) {
            // Ignore external tint overrides
        }

        override fun setTintList(tint: ColorStateList?) {
            // Ignore external tint overrides (COUI calls setTintList(null) on preference icons)
        }

        @Suppress("OVERRIDE_DEPRECATION")
        override fun getOpacity(): Int = android.graphics.PixelFormat.TRANSLUCENT

        override fun getIntrinsicWidth(): Int = intrinsicSizePx

        override fun getIntrinsicHeight(): Int = intrinsicSizePx
    }

    private fun buildCategoryBadgeDrawable(
        hostRes: Resources,
        drawableName: String,
        palette: BadgePalette,
        density: Float,
    ): Drawable? {
        val glyph = resolveModuleVector(hostRes, drawableName) ?: return null
        val bgColor = if (isNight(hostRes)) palette.darkBg else palette.lightBg
        val sizePx = (36f * density).roundToInt().coerceAtLeast(1)
        return CategoryBadgeDrawable(bgColor, palette.fg, glyph, sizePx)
    }

    private fun isOpaqueFilledIcon(drawable: Drawable?): Boolean {
        if (drawable == null) return false
        return runCatching {
            val bmp = android.graphics.Bitmap.createBitmap(16, 16, android.graphics.Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bmp)
            val copy = drawable.constantState?.newDrawable()?.mutate() ?: drawable
            copy.setBounds(0, 0, 16, 16)
            copy.draw(canvas)
            var opaque = 0
            val pixels = IntArray(256)
            bmp.getPixels(pixels, 0, 16, 0, 0, 16, 16)
            bmp.recycle()
            for (c in pixels) {
                if ((c ushr 24) >= 180) opaque++
            }
            opaque >= 120
        }.getOrDefault(false)
    }

    private fun resolveInjectedHomepageBadge(hostRes: Resources, titleKey: String): Drawable? {
        val low = titleKey.lowercase()
        val spec = when {
            low.contains("digital wellbeing") || low.contains("wellbeing") || low.contains("数字健康") || low.contains("健康使用") ->
                NativeIconSpec.CategoryBadge("ic_aosp_cat_wellbeing", PAL_GREEN)
            low.contains("oneplus ai") || low.contains("oplus ai") || low.contains("小布") || low == "ai" ->
                NativeIconSpec.CategoryBadge("ic_aosp_cat_ai", PAL_PURPLE)
            low.contains("help") || low.contains("feedback") || low.contains("帮助") || low.contains("反馈") || low.contains("玩机技巧") ->
                NativeIconSpec.CategoryBadge("ic_aosp_cat_help", PAL_PURPLE)
            low.contains("google") ->
                NativeIconSpec.CategoryBadge("ic_aosp_cat_google", PAL_BLUE)
            else -> null
        } ?: return null
        val badge = buildCategoryBadgeDrawable(hostRes, spec.drawableName, spec.palette, hostRes.displayMetrics.density) ?: return null
        overlayServedDrawables[badge] = true
        return badge
    }

    fun hook(
        packageName: String,
        loader: ClassLoader,
    ) {
        currentHostPackage = packageName
        if (packageName == "com.android.settings") {
            hookNotificationBubbleRedirect(loader)
        }
        if (SETTINGS_TARGET_PACKAGES.contains(packageName)) {
            hookRejectCouiTheme(loader)
            hookDynamicMonetResources(loader)
            hookNativeSettingsDrawables()
            hookActivitySurfacesAndSearchBar(loader)
            hookSegmentedExpressiveCards(loader)
            hookPreferenceListAndCategoryTitles(loader)
            hookExpressiveCouiSwitch(loader)
        }
        if (SETTINGS_TARGET_PACKAGES.contains(packageName) ||
            packageName == "com.google.android.permissioncontroller" ||
            packageName == "com.android.launcher"
        ) {
            AospPanelsHooker.installOptionalHost(packageName, loader)
        }
    }

    private fun isThemeEnabled(): Boolean = ModuleRuntime.getBool(PrefKeys.NATIVE_SETTINGS_THEME, true)

    private fun isNight(res: Resources): Boolean =
        (res.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES

    private fun dp(
        context: Context,
        value: Float,
    ): Int = (value * context.resources.displayMetrics.density).roundToInt()

    private fun findFieldInHierarchy(
        cls: Class<*>?,
        name: String,
    ): Field? {
        var cur = cls
        while (cur != null && cur != Any::class.java) {
            runCatching { return cur.getDeclaredField(name).apply { isAccessible = true } }
            cur = cur.superclass
        }
        return null
    }

    private fun findMethodInHierarchy(
        cls: Class<*>?,
        name: String,
        paramCount: Int,
    ): Method? {
        cls?.methods?.firstOrNull { it.name == name && it.parameterCount == paramCount }?.let { return it }
        var cur = cls
        while (cur != null && cur != Any::class.java) {
            cur.declaredMethods.firstOrNull { it.name == name && it.parameterCount == paramCount }?.let {
                it.isAccessible = true
                return it
            }
            cur = cur.superclass
        }
        return null
    }

    private fun resolvePageBackgroundColor(context: Context): Int {
        val night = isNight(context.resources)
        return runCatching {
            context.getColor(
                if (night) {
                    android.R.color.system_surface_dark
                } else {
                    android.R.color.system_surface_container_light
                },
            )
        }.getOrDefault(if (night) 0xFF111315.toInt() else 0xFFF0F4F4.toInt())
    }

    private fun resolveCardSurfaceColor(context: Context): Int {
        val night = isNight(context.resources)
        return runCatching {
            context.getColor(
                if (night) {
                    android.R.color.system_surface_container_dark
                } else {
                    android.R.color.system_surface_container_lowest_light
                },
            )
        }.getOrDefault(if (night) 0xFF1D2122.toInt() else Color.WHITE)
    }

    private fun resolveSearchPillColor(context: Context): Int {
        val night = isNight(context.resources)
        return runCatching {
            context.getColor(
                if (night) {
                    android.R.color.system_surface_container_lowest_dark
                } else {
                    android.R.color.system_surface_container_lowest_light
                },
            )
        }.getOrDefault(if (night) 0xFF0A0E0F.toInt() else Color.WHITE)
    }

    private fun resolveSearchPillStrokeColor(context: Context): Int {
        val night = isNight(context.resources)
        val resName = if (night) "system_outline_variant_dark" else "system_outline_variant_light"
        return runCatching {
            val id = Resources.getSystem().getIdentifier(resName, "color", "android")
            if (id != 0) {
                context.getColor(id)
            } else {
                val base =
                    context.getColor(
                        if (night) android.R.color.system_outline_dark else android.R.color.system_outline_light,
                    )
                (0x55 shl 24) or (base and 0x00FFFFFF)
            }
        }.getOrDefault(if (night) 0xFF3F484A.toInt() else 0xFFBFC8CA.toInt())
    }

    private val homepageIconAccentCache = Collections.synchronizedMap(WeakHashMap<android.graphics.drawable.Drawable.ConstantState, Int>())
    private val homepageTitleAccentCache = ConcurrentHashMap<String, Int>()

    private fun extractDominantIconAccent(
        drawable: android.graphics.drawable.Drawable?,
        fallback: Int,
    ): Int {
        if (drawable == null) return fallback
        val cs = drawable.constantState
        if (cs != null) {
            homepageIconAccentCache[cs]?.let { return it }
        }
        val sampled =
            runCatching {
                val sz = 24
                val bmp = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888)
                val canvas = Canvas(bmp)
                val oldBounds = android.graphics.Rect(drawable.bounds)
                drawable.setBounds(0, 0, sz, sz)
                drawable.draw(canvas)
                drawable.bounds = oldBounds
                var rSum = 0L
                var gSum = 0L
                var bSum = 0L
                var wSum = 0L
                val px = IntArray(sz * sz)
                bmp.getPixels(px, 0, sz, 0, 0, sz, sz)
                bmp.recycle()
                for (c in px) {
                    val a = (c ushr 24) and 0xFF
                    if (a < 48) continue
                    val r = (c ushr 16) and 0xFF
                    val g = (c ushr 8) and 0xFF
                    val b = c and 0xFF
                    val sat = maxOf(r, g, b) - minOf(r, g, b)
                    val weight = (a * (16 + sat)).toLong()
                    rSum += r * weight
                    gSum += g * weight
                    bSum += b * weight
                    wSum += weight
                }
                if (wSum > 0L) {
                    Color.rgb((rSum / wSum).toInt(), (gSum / wSum).toInt(), (bSum / wSum).toInt())
                } else {
                    fallback
                }
            }.getOrDefault(fallback)
        if (cs != null) {
            homepageIconAccentCache[cs] = sampled
        }
        return sampled
    }

    private fun styleSearchViewPill(
        v: View,
        searchPillBg: Int,
    ) {
        val ctx = v.context
        val strokeColor = resolveSearchPillStrokeColor(ctx)
        val strokeW = dp(ctx, 1f).coerceAtLeast(1)
        val minH = dp(ctx, 56f)
        val rad = dp(ctx, 28f).toFloat()

        fun makePillDrawable(): GradientDrawable =
            GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = rad
                setColor(searchPillBg)
                setStroke(strokeW, strokeColor)
            }
        runCatching {
            findMethodInHierarchy(v.javaClass, "setSearchBackgroundColor", 1)
                ?.invoke(v, ColorStateList.valueOf(searchPillBg))
        }
        var appliedToInner = false
        for (fieldName in arrayOf("mSearchBarBackgroundView", "mBackgroundView", "mSearchView", "mInputContainer")) {
            val sub = runCatching { findFieldInHierarchy(v.javaClass, fieldName)?.get(v) as? View }.getOrNull()
            if (sub != null) {
                sub.minimumHeight = minH
                sub.layoutParams?.let { slp ->
                    if (slp.height in 1 until minH) {
                        slp.height = minH
                        sub.layoutParams = slp
                    }
                }
                sub.background = makePillDrawable()
                appliedToInner = true
            }
        }
        v.layoutParams?.let { vlp ->
            if (vlp.height in 1 until minH) {
                vlp.height = minH
                v.layoutParams = vlp
            }
        }
        if (!appliedToInner && v is ViewGroup) {
            for (i in 0 until v.childCount) {
                val c = v.getChildAt(i) ?: continue
                if (c is TextView || c is ImageView) continue
                val idName =
                    if (c.id != View.NO_ID) {
                        runCatching { v.resources.getResourceEntryName(c.id) }.getOrNull() ?: ""
                    } else {
                        ""
                    }
                val fullWidthChild = v.width <= 0 || c.width <= 0 || c.width >= (v.width * 3) / 4
                if (fullWidthChild && (
                        idName.contains("background", ignoreCase = true) ||
                            idName.contains("bar", ignoreCase = true) ||
                            c.background != null
                    )
                ) {
                    c.minimumHeight = minH
                    c.background = makePillDrawable()
                    appliedToInner = true
                    break
                }
            }
        }
        if (!appliedToInner) {
            v.minimumHeight = minH
            v.background = makePillDrawable()
        }
    }

    private fun resolvePrimaryColor(context: Context): Int {
        val night = isNight(context.resources)
        return runCatching {
            context.getColor(if (night) android.R.color.system_primary_dark else android.R.color.system_primary_light)
        }.getOrDefault(if (night) 0xFF88D1EC.toInt() else 0xFF00677E.toInt())
    }

    private fun findActivity(context: Context?): Activity? {
        var cur = context
        var depth = 0
        while (cur is ContextWrapper && depth < 12) {
            if (cur is Activity) return cur
            cur = cur.baseContext
            depth++
        }
        return cur as? Activity
    }

    private fun hookNotificationBubbleRedirect(loader: ClassLoader) {
        val clazz =
            Reflect.findClassIfExists(
                "com.oplus.settings.SettingsActivityPlugin\$ConfigureNotificationSettings",
                loader,
            ) ?: return
        runCatching {
            ModuleRuntime.hookAllMethods(
                clazz,
                "onCreate",
                object : MethodHook() {
                    override fun before(param: Param) {
                        if (ModuleRuntime.getBool(PrefKeys.NATIVE_NOTIFICATION_BUBBLES, false)) {
                            param.result = null
                        }
                    }
                },
            )
            HookLog.i(TAG, "Native notification bubbles settings hook installed")
        }.onFailure { HookLog.w(TAG, "Settings bubble redirect hook failed", it) }
    }

    private fun hookRejectCouiTheme(loader: ClassLoader) {
        runCatching {
            var count = 0
            listOf(
                "com.coui.appcompat.theme.COUIThemeOverlay" to "isRejectTheme",
                "com.oplus.settings.utils.ThemeUtils" to "isRejectTheme",
            ).forEach { (clsName, methodName) ->
                val cls = Reflect.findClassIfExists(clsName, loader) ?: return@forEach
                cls.declaredMethods
                    .filter {
                        it.name == methodName && it.returnType == Boolean::class.javaPrimitiveType
                    }.forEach { method ->
                        if (ModuleRuntime.hookFast(
                                "settings:reject-coui:${cls.simpleName}:${method.parameterCount}",
                                method,
                                XposedInterface.Hooker { chain ->
                                    if (isThemeEnabled()) true else chain.proceed()
                                },
                            )
                        ) {
                            count++
                        }
                    }
            }
            if (count > 0) {
                HookLog.i(TAG, "Installed Settings Material You theme preservation hooks ($count)")
            }
        }.onFailure {
            HookLog.w(TAG, "Settings theme preservation hook skipped", it)
        }
    }

    private fun resolveMonetOverrideColor(
        res: Resources,
        id: Int,
    ): Int? {
        // Framework 0x01xxxxxx resources are never overridden
        if ((id ushr 24) == 0x01 || id == 0) return null
        val spec =
            colorIdCache.getOrPut(resCacheKey(res, id)) {
                val type = runCatching { res.getResourceTypeName(id) }.getOrNull()
                if (type != "color") {
                    NONE_SPEC
                } else {
                    val entry = runCatching { res.getResourceEntryName(id) }.getOrNull()
                    if (entry != null) COLOR_NAME_SPECS[entry] ?: NONE_SPEC else NONE_SPEC
                }
            }
        if (spec === NONE_SPEC) return null
        val night = isNight(res)
        return if (spec.isLiteral) {
            if (night) spec.darkVal else spec.lightVal
        } else {
            val sysId = if (night) spec.darkVal else spec.lightVal
            runCatching { Resources.getSystem().getColor(sysId, null) }.getOrNull()
                ?: runCatching { res.getColor(sysId, null) }.getOrNull()
        }
    }

    private fun hookNativeSettingsDrawables() {
        runCatching {
            Resources::class.java.declaredMethods
                .filter {
                    (
                        it.name == "getDrawable" && (it.parameterCount == 1 || it.parameterCount == 2) &&
                            it.parameterTypes[0] == Int::class.javaPrimitiveType
                    ) ||
                        (
                            it.name == "getDrawableForDensity" && (it.parameterCount == 2 || it.parameterCount == 3) &&
                                it.parameterTypes[0] == Int::class.javaPrimitiveType &&
                                it.parameterTypes[1] == Int::class.javaPrimitiveType
                        )
                }.forEach { method ->
                    ModuleRuntime.hookFast(
                        "settings:aosp-res-${method.name}:${method.parameterCount}",
                        method,
                        XposedInterface.Hooker { chain ->
                            if (!isThemeEnabled() || resolvingDrawable.get() == true) return@Hooker chain.proceed()
                            val res = chain.thisObject as? Resources ?: return@Hooker chain.proceed()
                            val resId = (chain.args.getOrNull(0) as? Int) ?: return@Hooker chain.proceed()
                            resolvingDrawable.set(true)
                            val nativeDrawable =
                                try {
                                    resolveNativeSettingsDrawable(res, resId)
                                } finally {
                                    resolvingDrawable.remove()
                                }
                            nativeDrawable ?: chain.proceed()
                        },
                    )
                }

            TypedArray::class.java.declaredMethods
                .filter {
                    (it.name == "getDrawable" && it.parameterCount == 1 && it.parameterTypes[0] == Int::class.javaPrimitiveType) ||
                        (
                            it.name == "getDrawableForDensity" && it.parameterCount == 2 &&
                                it.parameterTypes[0] == Int::class.javaPrimitiveType &&
                                it.parameterTypes[1] == Int::class.javaPrimitiveType
                        )
                }.forEach { method ->
                    ModuleRuntime.hookFast(
                        "settings:aosp-ta-${method.name}:${method.parameterCount}",
                        method,
                        XposedInterface.Hooker { chain ->
                            if (!isThemeEnabled() || resolvingDrawable.get() == true) return@Hooker chain.proceed()
                            val ta = chain.thisObject as? TypedArray ?: return@Hooker chain.proceed()
                            val idx = (chain.args.getOrNull(0) as? Int) ?: return@Hooker chain.proceed()
                            val resId = runCatching { ta.getResourceId(idx, 0) }.getOrDefault(0)
                            if (resId == 0 || (resId ushr 24) == 0x01) return@Hooker chain.proceed()
                            resolvingDrawable.set(true)
                            val nativeDrawable =
                                try {
                                    resolveNativeSettingsDrawable(ta.resources, resId)
                                } finally {
                                    resolvingDrawable.remove()
                                }
                            nativeDrawable ?: chain.proceed()
                        },
                    )
                }
            HookLog.i(TAG, "Installed native Android 17 M3 Settings vector drawable bridge")
        }.onFailure {
            HookLog.w(TAG, "Native Settings drawable bridge hook failed", it)
        }
    }

    private fun hookDynamicMonetResources(loader: ClassLoader) {
        runCatching {
            Resources::class.java.declaredMethods
                .filter {
                    (it.name == "getColor" && (it.parameterCount == 1 || it.parameterCount == 2)) ||
                        (it.name == "getColorStateList" && (it.parameterCount == 1 || it.parameterCount == 2))
                }.forEach { method ->
                    val isCsl = method.name == "getColorStateList"
                    ModuleRuntime.hookFast(
                        "settings:res-${method.name}:${method.parameterCount}",
                        method,
                        XposedInterface.Hooker { chain ->
                            if (!isThemeEnabled() || resolvingColor.get() == true) return@Hooker chain.proceed()
                            val res = chain.thisObject as? Resources ?: return@Hooker chain.proceed()
                            val resId = (chain.args.getOrNull(0) as? Int) ?: return@Hooker chain.proceed()
                            resolvingColor.set(true)
                            val mapped =
                                try {
                                    resolveMonetOverrideColor(res, resId)
                                } finally {
                                    resolvingColor.remove()
                                }
                            if (mapped != null) {
                                if (isCsl) ColorStateList.valueOf(mapped) else mapped
                            } else {
                                chain.proceed()
                            }
                        },
                    )
                }

            Resources::class.java.declaredMethods
                .firstOrNull {
                    it.name == "getBoolean" && it.parameterCount == 1
                }?.let { boolMethod ->
                    ModuleRuntime.hookFast(
                        "settings:res-bool",
                        boolMethod,
                        XposedInterface.Hooker { chain ->
                            if (!isThemeEnabled()) return@Hooker chain.proceed()
                            val res = chain.thisObject as? Resources ?: return@Hooker chain.proceed()
                            val resId = (chain.args.getOrNull(0) as? Int) ?: return@Hooker chain.proceed()
                            if ((resId ushr 24) == 0x01 || resId == 0) return@Hooker chain.proceed()
                            val flag =
                                boolIdCache.getOrPut(resCacheKey(res, resId)) {
                                    val name = runCatching { res.getResourceEntryName(resId) }.getOrNull()
                                    if (name == "coui_switch_theme_enable") 1 else 0
                                }
                            if (flag == 1) true else chain.proceed()
                        },
                    )
                }

            Resources::class.java.declaredMethods
                .filter {
                    (it.name == "getDimensionPixelSize" || it.name == "getDimensionPixelOffset" || it.name == "getDimension") &&
                        it.parameterCount == 1
                }.forEach { dimMethod ->
                    val isFloat = dimMethod.name == "getDimension"
                    ModuleRuntime.hookFast(
                        "settings:res-${dimMethod.name}",
                        dimMethod,
                        XposedInterface.Hooker { chain ->
                            if (!isThemeEnabled()) return@Hooker chain.proceed()
                            val res = chain.thisObject as? Resources ?: return@Hooker chain.proceed()
                            val resId = (chain.args.getOrNull(0) as? Int) ?: return@Hooker chain.proceed()
                            if ((resId ushr 24) == 0x01 || resId == 0) return@Hooker chain.proceed()
                            val dpVal =
                                dimenIdCache.getOrPut(resCacheKey(res, resId)) {
                                    val name = runCatching { res.getResourceEntryName(resId) }.getOrNull()
                                    if (name == "coui_round_corner_m") 20f else -1f
                                }
                            if (dpVal > 0f) {
                                val px = dpVal * res.displayMetrics.density
                                if (isFloat) px else px.roundToInt()
                            } else {
                                chain.proceed()
                            }
                        },
                    )
                }

            // Also intercept COUIContextUtil.getAttrColor(Context, int[, int]) so ?attr/couiColor* resolves to Monet
            Reflect.findClassIfExists("com.coui.appcompat.contextutil.COUIContextUtil", loader)?.let { utilCls ->
                val attrSpecCache = ConcurrentHashMap<Int, ColorSpec>()
                utilCls.declaredMethods
                    .filter {
                        it.name == "getAttrColor" && it.parameterCount >= 2 &&
                            Context::class.java.isAssignableFrom(it.parameterTypes[0]) &&
                            it.parameterTypes[1] == Int::class.javaPrimitiveType
                    }.forEach { m ->
                        ModuleRuntime.hookFast(
                            "settings:coui-attr-color:${m.parameterCount}",
                            m,
                            XposedInterface.Hooker { chain ->
                                if (!isThemeEnabled()) return@Hooker chain.proceed()
                                val ctx = chain.args.getOrNull(0) as? Context ?: return@Hooker chain.proceed()
                                val attrId = (chain.args.getOrNull(1) as? Int) ?: return@Hooker chain.proceed()
                                if (attrId == 0) return@Hooker chain.proceed()
                                val res = ctx.resources
                                val spec =
                                    attrSpecCache.getOrPut(attrId) {
                                        val attrName = runCatching { res.getResourceEntryName(attrId) }.getOrNull() ?: ""
                                        when {
                                            attrName.contains("Divider", ignoreCase = true) -> {
                                                argbSpec(Color.TRANSPARENT, Color.TRANSPARENT)
                                            }

                                            attrName.contains("CardBackground", ignoreCase = true) ||
                                                attrName == "couiColorCard" ||
                                                attrName == "couiColorBackgroundElevated" -> {
                                                sysSpec(
                                                    android.R.color.system_surface_container_lowest_light,
                                                    android.R.color.system_surface_container_dark,
                                                )
                                            }

                                            attrName.contains("BackgroundWithCard", ignoreCase = true) ||
                                                attrName == "couiColorBackground" ||
                                                attrName == "couiColorBackgroundTop" ||
                                                attrName == "couiColorBottomBar" -> {
                                                sysSpec(
                                                    android.R.color.system_surface_container_light,
                                                    android.R.color.system_surface_container_lowest_dark,
                                                )
                                            }

                                            attrName.contains("PrimaryContainer", ignoreCase = true) ||
                                                attrName.contains("ContainerTheme", ignoreCase = true) -> {
                                                sysSpec(
                                                    android.R.color.system_primary_container_light,
                                                    android.R.color.system_primary_container_dark,
                                                )
                                            }

                                            attrName.contains("PrimaryNeutral", ignoreCase = true) ||
                                                attrName.contains("LabelPrimary", ignoreCase = true) -> {
                                                sysSpec(android.R.color.system_on_surface_light, android.R.color.system_on_surface_dark)
                                            }

                                            attrName.contains("SecondaryNeutral", ignoreCase = true) -> {
                                                sysSpec(
                                                    android.R.color.system_on_surface_variant_light,
                                                    android.R.color.system_on_surface_variant_dark,
                                                )
                                            }

                                            attrName.contains("Primary", ignoreCase = true) -> {
                                                sysSpec(android.R.color.system_primary_light, android.R.color.system_primary_dark)
                                            }

                                            else -> {
                                                NONE_SPEC
                                            }
                                        }
                                    }
                                if (spec !== NONE_SPEC) {
                                    val night = isNight(res)
                                    if (spec.isLiteral) {
                                        if (night) spec.darkVal else spec.lightVal
                                    } else {
                                        runCatching { ctx.getColor(if (night) spec.darkVal else spec.lightVal) }.getOrNull()
                                            ?: chain.proceed()
                                    }
                                } else {
                                    chain.proceed()
                                }
                            },
                        )
                    }
            }
            HookLog.i(TAG, "Installed Settings dynamic Monet Resources & COUIContextUtil hooks")
        }.onFailure {
            HookLog.w(TAG, "Settings dynamic Monet Resources hook failed", it)
        }
    }

    private fun styleDecorHierarchy(
        root: View,
        pageBg: Int,
        searchPillBg: Int,
    ) {
        val queue = ArrayDeque<View>()
        queue.add(root)
        var visited = 0
        while (queue.isNotEmpty() && visited < 400) {
            val v = queue.removeFirst()
            visited++
            val clsName = v.javaClass.name
            when {
                clsName.contains("CoordinatorLayout") ||
                    clsName.contains("AppBarLayout") ||
                    clsName.contains("CollapsingToolbarLayout") ||
                    clsName.contains("COUIToolbar") -> {
                    if (v.background is ColorDrawable) {
                        v.setBackgroundColor(pageBg)
                    }
                }

                clsName.contains("SearchViewAnimate") || clsName.contains("COUISearchBar") -> {
                    styleSearchViewPill(v, searchPillBg)
                }
            }
            if (v is ViewGroup) {
                for (i in 0 until v.childCount) {
                    v.getChildAt(i)?.let { queue.add(it) }
                }
            }
        }
    }

    private fun hookActivitySurfacesAndSearchBar(loader: ClassLoader) {
        runCatching {
            fun redirectStubBluetoothDetailIfNeeded(activity: Activity): Boolean {
                if (activity.packageName != "com.android.settings") return false
                val clsName = activity.javaClass.name
                val rawIntent = activity.intent ?: return false
                if (!clsName.endsWith("BluetoothDeviceDetailActivity") &&
                    rawIntent.action != "com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS"
                ) {
                    return false
                }
                return runCatching {
                    val fragArgs = rawIntent.getBundleExtra(":settings:show_fragment_args")
                    val addr =
                        (fragArgs?.getString("device_address") ?: rawIntent.getStringExtra("device_address"))
                            ?.trim()
                            .orEmpty()
                    if (!android.bluetooth.BluetoothAdapter.checkBluetoothAddress(addr)) return@runCatching false
                    val bm = activity.getSystemService(android.bluetooth.BluetoothManager::class.java)
                    val adapter = bm?.adapter ?: return@runCatching false
                    val targetArgs =
                        Bundle().apply {
                            putParcelable("device", adapter.getRemoteDevice(addr))
                        }
                    val target =
                        android.content
                            .Intent("wireless.settings.DEVICE_PROFILES_SETTINGS")
                            .setPackage("com.oplus.wirelesssettings")
                            .addFlags(
                                rawIntent.flags and
                                    android.content.Intent.FLAG_ACTIVITY_NEW_TASK
                                        .inv(),
                            ).putExtra(":settings:show_fragment_args", targetArgs)
                    if (target.resolveActivity(activity.packageManager) == null) return@runCatching false
                    activity.startActivity(target)
                    activity.finish()
                    @Suppress("DEPRECATION")
                    activity.overridePendingTransition(0, 0)
                    true
                }.getOrDefault(false)
            }

            fun applyActivitySurface(activity: Activity) {
                if (!isThemeEnabled()) return
                val pkg = activity.packageName
                if (!SETTINGS_TARGET_PACKAGES.contains(pkg)) return
                val isTranslucentOrFloating =
                    runCatching {
                        val ta =
                            activity.obtainStyledAttributes(
                                intArrayOf(android.R.attr.windowIsTranslucent, android.R.attr.windowIsFloating),
                            )
                        try {
                            ta.getBoolean(0, false) || ta.getBoolean(1, false)
                        } finally {
                            ta.recycle()
                        }
                    }.getOrDefault(false)
                if (isTranslucentOrFloating) return
                val pageBg = resolvePageBackgroundColor(activity)
                val searchBg = resolveSearchPillColor(activity)
                runCatching {
                    activity.window?.let { win ->
                        win.setBackgroundDrawable(ColorDrawable(pageBg))
                        win.statusBarColor = Color.TRANSPARENT
                        win.navigationBarColor = Color.TRANSPARENT
                        val decor = win.decorView
                        decor.findViewById<View>(android.R.id.content)?.setBackgroundColor(pageBg)
                        decor.post {
                            if (!activity.isDestroyed) {
                                styleDecorHierarchy(decor, pageBg, searchBg)
                            }
                        }
                    }
                }
            }

            Activity::class.java.declaredMethods
                .firstOrNull {
                    it.name == "onCreate" && it.parameterCount == 1 && it.parameterTypes[0] == Bundle::class.java
                }?.let { m ->
                    ModuleRuntime.hookFast(
                        "settings:activity-onCreate",
                        m,
                        XposedInterface.Hooker { chain ->
                            val act = chain.thisObject as? Activity
                            val res = chain.proceed()
                            if (act != null) {
                                if (redirectStubBluetoothDetailIfNeeded(act)) {
                                    return@Hooker res
                                }
                                applyActivitySurface(act)
                            }
                            res
                        },
                    )
                }

            Activity::class.java.declaredMethods
                .firstOrNull {
                    it.name == "onResume" && it.parameterCount == 0
                }?.let { m ->
                    ModuleRuntime.hookFast(
                        "settings:activity-onResume",
                        m,
                        XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            (chain.thisObject as? Activity)?.let { applyActivitySurface(it) }
                            res
                        },
                    )
                }
            listOf(
                "com.coui.appcompat.searchview.COUISearchViewAnimate",
                "com.coui.appcompat.searchview.COUISearchBar",
            ).forEach { fqcn ->
                Reflect
                    .findClassIfExists(fqcn, loader)
                    ?.declaredMethods
                    ?.filter {
                        it.name == "onFinishInflate" || it.name == "onAttachedToWindow" || it.name == "onLayout"
                    }?.forEach { sm ->
                        ModuleRuntime.hookFast(
                            "settings:searchbar-${sm.declaringClass.simpleName}:${sm.name}",
                            sm,
                            XposedInterface.Hooker { chain ->
                                val res = chain.proceed()
                                if (isThemeEnabled()) {
                                    (chain.thisObject as? View)?.let { sv ->
                                        styleSearchViewPill(sv, resolveSearchPillColor(sv.context))
                                    }
                                }
                                res
                            },
                        )
                    }
            }
        }.onFailure {
            HookLog.w(TAG, "Settings Activity surface hook skipped", it)
        }
    }

    /**
     * Converts COUI continuous rounded preference blocks into Android 17 Material 3 Expressive
     * segmented cards (`24dp` outer corners, `4dp` inner corners, `2dp` vertical gap, zero dividers,
     * Monet `surface_container` fill, and rounded RippleDrawable mask).
     */
    private fun hookSegmentedExpressiveCards(loader: ClassLoader) {
        val cardCls =
            Reflect.findClassIfExists(
                "com.coui.appcompat.cardlist.COUICardListSelectedItemLayout",
                loader,
            ) ?: return
        runCatching {
            val cardPositions = Collections.synchronizedMap(WeakHashMap<View, Int>())
            val cardMasks = Collections.synchronizedMap(WeakHashMap<View, GradientDrawable>())
            val cardBasePad = Collections.synchronizedMap(WeakHashMap<View, IntArray>())

            val cardBgColorField = findFieldInHierarchy(cardCls, "mCardBackgroundColor")
            val topRoundedField = findFieldInHierarchy(cardCls, "mTopRounded")
            val bottomRoundedField = findFieldInHierarchy(cardCls, "mBottomRounded")
            val pathField = findFieldInHierarchy(cardCls, "mPath")
            val cardRectField = findFieldInHierarchy(cardCls, "mCardRect")
            val horizMarginField = findFieldInHierarchy(cardCls, "mHorizontalMargin")
            val radiiField = findFieldInHierarchy(cardCls, "mRadii")
            val updatePathMethod = findMethodInHierarchy(cardCls, "updatePath", 0)

            fun rebuildSegmentedPath(view: View) {
                val path = pathField?.get(view) as? Path ?: return
                val rectF = cardRectField?.get(view) as? RectF ?: return
                val horiz = (runCatching { horizMarginField?.getInt(view) }.getOrNull() ?: 0).toFloat()
                val w = view.width
                val h = view.height
                if (w <= 0 || h <= 0) return
                val pos = cardPositions[view]
                val topRound =
                    if (pos != null) {
                        pos == POS_TOP || pos == POS_SINGLE
                    } else {
                        runCatching { topRoundedField?.getBoolean(view) }.getOrNull() ?: true
                    }
                val botRound =
                    if (pos != null) {
                        pos == POS_BOTTOM || pos == POS_SINGLE
                    } else {
                        runCatching { bottomRoundedField?.getBoolean(view) }.getOrNull() ?: true
                    }
                val rOuter = dp(view.context, 24f).toFloat()
                val rInner = dp(view.context, 4f).toFloat()
                val rTop = if (topRound) rOuter else rInner
                val rBot = if (botRound) rOuter else rInner
                var radii = radiiField?.get(view) as? FloatArray
                if (radii == null || radii.size != 8) {
                    radii = FloatArray(8)
                    runCatching { radiiField?.set(view, radii) }
                }
                radii[0] = rTop
                radii[1] = rTop
                radii[2] = rTop
                radii[3] = rTop
                radii[4] = rBot
                radii[5] = rBot
                radii[6] = rBot
                radii[7] = rBot
                rectF.set(horiz, 0f, (w - horiz).coerceAtLeast(horiz), h.toFloat())
                path.reset()
                path.addRoundRect(rectF, radii, Path.Direction.CCW)
                cardMasks[view]?.cornerRadii = radii.clone()
            }

            cardCls.declaredMethods
                .firstOrNull {
                    it.name == "setPositionInGroup" && it.parameterCount == 1 && it.parameterTypes[0] == Int::class.javaPrimitiveType
                }?.let { posMethod ->
                    ModuleRuntime.hookFast(
                        "settings:card-setPositionInGroup",
                        posMethod,
                        XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            if (!isThemeEnabled()) return@Hooker res
                            val view = chain.thisObject as? View ?: return@Hooker res
                            val rawPos = (chain.args.getOrNull(0) as? Int) ?: return@Hooker res
                            runCatching {
                                val ctx = view.context
                                val actName = findActivity(ctx)?.javaClass?.name ?: ""
                                val isHomepage =
                                    actName == "com.android.settings.Settings" ||
                                        actName.contains("SettingsHomepage", ignoreCase = true) ||
                                        actName.endsWith("OplusSettingsHomepageActivity")
                                val summaryTv = view.findViewById<View>(android.R.id.summary) as? TextView
                                val isHomepageAccountCard = isHomepage && summaryTv != null && !summaryTv.text.isNullOrBlank()
                                val effPos = if (isHomepageAccountCard) POS_SINGLE else rawPos
                                cardPositions[view] = effPos

                                val cardColor = resolveCardSurfaceColor(ctx)
                                cardBgColorField?.setInt(view, cardColor)

                                // Expressive circular category icon badges: preserve native AOSP M3 pastel circular
                                // badges untouched, and synthesize pastel badges for injected third-party homepage tiles.
                                if (isHomepage) {
                                    val iconIv = view.findViewById<View>(android.R.id.icon) as? ImageView
                                    if (isHomepageAccountCard) {
                                        iconIv?.colorFilter = null
                                        iconIv?.background = null
                                    } else if (iconIv != null && iconIv.drawable != null) {
                                        if (isOverlayServedDrawable(iconIv.drawable)) {
                                            val badgeSz = dp(ctx, 36f)
                                            iconIv.layoutParams?.let { ilp ->
                                                if (ilp.width != badgeSz || ilp.height != badgeSz) {
                                                    ilp.width = badgeSz
                                                    ilp.height = badgeSz
                                                    iconIv.layoutParams = ilp
                                                }
                                            }
                                            iconIv.setPadding(0, 0, 0, 0)
                                            iconIv.scaleType = ImageView.ScaleType.FIT_CENTER
                                            iconIv.imageTintList = null
                                            iconIv.colorFilter = null
                                            iconIv.background = null
                                        } else {
                                            val badgeSz = dp(ctx, 36f)
                                            val iconPad = dp(ctx, 8f)
                                            val night = isNight(ctx.resources)
                                            val titleKey =
                                                (
                                                    view.findViewById<View>(
                                                        android.R.id.title,
                                                    ) as? TextView
                                                )?.text?.toString()?.trim().orEmpty()
                                            val injectedBadge = resolveInjectedHomepageBadge(ctx.resources, titleKey)
                                            if (injectedBadge != null) {
                                                iconIv.layoutParams?.let { ilp ->
                                                    if (ilp.width != badgeSz || ilp.height != badgeSz) {
                                                        ilp.width = badgeSz
                                                        ilp.height = badgeSz
                                                        iconIv.layoutParams = ilp
                                                    }
                                                }
                                                iconIv.setPadding(0, 0, 0, 0)
                                                iconIv.scaleType = ImageView.ScaleType.FIT_CENTER
                                                iconIv.imageTintList = null
                                                iconIv.colorFilter = null
                                                iconIv.background = null
                                                iconIv.setImageDrawable(injectedBadge)
                                            } else if (isOpaqueFilledIcon(iconIv.drawable)) {
                                                // Already an opaque circular/filled badge: never apply SRC_IN (which turns it into a solid dot!)
                                                iconIv.layoutParams?.let { ilp ->
                                                    if (ilp.width != badgeSz || ilp.height != badgeSz) {
                                                        ilp.width = badgeSz
                                                        ilp.height = badgeSz
                                                        iconIv.layoutParams = ilp
                                                    }
                                                }
                                                iconIv.setPadding(0, 0, 0, 0)
                                                iconIv.scaleType = ImageView.ScaleType.FIT_CENTER
                                                iconIv.imageTintList = null
                                                iconIv.colorFilter = null
                                                iconIv.background = null
                                            } else {
                                                val accent =
                                                    if (titleKey.isNotEmpty()) {
                                                        homepageTitleAccentCache.getOrPut(titleKey) {
                                                            iconIv.colorFilter = null
                                                            iconIv.imageTintList = null
                                                            extractDominantIconAccent(iconIv.drawable, resolvePrimaryColor(ctx))
                                                        }
                                                    } else {
                                                        iconIv.colorFilter = null
                                                        iconIv.imageTintList = null
                                                        extractDominantIconAccent(iconIv.drawable, resolvePrimaryColor(ctx))
                                                    }
                                                val hsv = FloatArray(3)
                                                Color.colorToHSV(accent, hsv)
                                                val hue = hsv[0]
                                                val rawSat = hsv[1]
                                                val badgeFill: Int
                                                val glyphTint: Int
                                                if (rawSat < 0.08f) {
                                                    badgeFill = if (night) 0xFFC7C7C7.toInt() else 0xFFE3E3E3.toInt()
                                                    glyphTint = 0xFF1F1F1F.toInt()
                                                } else {
                                                    badgeFill =
                                                        Color.HSVToColor(
                                                            floatArrayOf(
                                                                hue,
                                                                if (night) rawSat.coerceIn(0.42f, 0.60f) else rawSat.coerceIn(0.24f, 0.42f),
                                                                if (night) 0.96f else 0.99f,
                                                            ),
                                                        )
                                                    glyphTint =
                                                        Color.HSVToColor(
                                                            floatArrayOf(
                                                                hue,
                                                                0.88f,
                                                                if (night) 0.24f else 0.28f,
                                                            ),
                                                        )
                                                }
                                                iconIv.layoutParams?.let { ilp ->
                                                    if (ilp.width != badgeSz || ilp.height != badgeSz) {
                                                        ilp.width = badgeSz
                                                        ilp.height = badgeSz
                                                        iconIv.layoutParams = ilp
                                                    }
                                                }
                                                iconIv.setPadding(iconPad, iconPad, iconPad, iconPad)
                                                iconIv.scaleType = ImageView.ScaleType.FIT_CENTER
                                                iconIv.imageTintList = null
                                                iconIv.colorFilter =
                                                    android.graphics.PorterDuffColorFilter(glyphTint, android.graphics.PorterDuff.Mode.SRC_IN)
                                                iconIv.background =
                                                    GradientDrawable().apply {
                                                        shape = GradientDrawable.OVAL
                                                        setColor(badgeFill)
                                                    }
                                            }
                                        }
                                    }
                                }

                                // Remove internal COUI preference dividers
                                if (view is ViewGroup) {
                                    for (i in 0 until view.childCount) {
                                        val c = view.getChildAt(i) ?: continue
                                        val cIdName =
                                            if (c.id != View.NO_ID) {
                                                runCatching { view.resources.getResourceEntryName(c.id) }.getOrNull() ?: ""
                                            } else {
                                                ""
                                            }
                                        if (cIdName.contains("divider", ignoreCase = true)) {
                                            c.visibility = View.GONE
                                        }
                                    }
                                }

                                // Apply 2dp vertical gap between joined items (TOP / MIDDLE) and extra M3 breathing height
                                val txtContentId = ctx.resources.getIdentifier("txt_content", "id", ctx.packageName)
                                val isTextBlock = txtContentId != 0 && view.findViewById<View>(txtContentId) != null
                                if (!isTextBlock) {
                                    view.minimumHeight = dp(ctx, 62f)
                                    val base =
                                        cardBasePad.getOrPut(view) {
                                            intArrayOf(view.paddingLeft, view.paddingTop, view.paddingRight, view.paddingBottom)
                                        }
                                    val extraV = dp(ctx, 3f)
                                    val extraH = if (isHomepageAccountCard) dp(ctx, 4f) else 0
                                    view.setPadding(base[0] + extraH, base[1] + extraV, base[2] + extraH, base[3] + extraV)
                                }
                                val lp = view.layoutParams
                                if (lp is ViewGroup.MarginLayoutParams) {
                                    val gapPx =
                                        if (!isTextBlock && (effPos == POS_TOP || effPos == POS_MIDDLE || isHomepageAccountCard)) {
                                            dp(ctx, if (isHomepageAccountCard) 8f else 2f)
                                        } else {
                                            0
                                        }
                                    if (lp.bottomMargin != gapPx) {
                                        lp.bottomMargin = gapPx
                                        view.layoutParams = lp
                                    }
                                }

                                // Wrap COUIStateEffectDrawable in a bounded M3 RippleDrawable matching the card shape
                                val bg = view.background
                                if (bg is LayerDrawable && bg.javaClass.name.contains("COUIStateEffectDrawable") && bg.numberOfLayers > 0) {
                                    val d0 = bg.getDrawable(0)
                                    if (d0 !is RippleDrawable) {
                                        val mask =
                                            GradientDrawable().apply {
                                                shape = GradientDrawable.RECTANGLE
                                                setColor(Color.WHITE)
                                            }
                                        val horiz = runCatching { horizMarginField?.getInt(view) }.getOrNull() ?: 0
                                        val insetMask = InsetDrawable(mask, horiz, 0, horiz, 0)
                                        val rippleColor =
                                            ColorStateList.valueOf(
                                                if (isNight(ctx.resources)) 0x33FFFFFF else 0x22000000,
                                            )
                                        findMethodInHierarchy(bg.javaClass, "setViewBackground", 1)
                                            ?.invoke(bg, RippleDrawable(rippleColor, d0, insetMask))
                                        for (layerIdx in 1 until bg.numberOfLayers) {
                                            bg.setDrawable(layerIdx, ColorDrawable(Color.TRANSPARENT))
                                        }
                                        cardMasks[view] = mask
                                    }
                                }
                                if (view.foreground != null) {
                                    view.foreground = null
                                }
                                updatePathMethod?.invoke(view)
                                rebuildSegmentedPath(view)
                                view.invalidate()
                            }
                            res
                        },
                    )
                }

            updatePathMethod?.let { upMethod ->
                ModuleRuntime.hookFast(
                    "settings:card-updatePath",
                    upMethod,
                    XposedInterface.Hooker { chain ->
                        val res = chain.proceed()
                        if (isThemeEnabled()) {
                            (chain.thisObject as? View)?.let { rebuildSegmentedPath(it) }
                        }
                        res
                    },
                )
            }

            HookLog.i(TAG, "Installed Settings M3 segmented 24dp/4dp card hooks")
        }.onFailure {
            HookLog.w(TAG, "Settings segmented card hook skipped", it)
        }
    }

    private fun hookPreferenceListAndCategoryTitles(loader: ClassLoader) {
        val prefLayoutCls =
            Reflect.findClassIfExists(
                "com.coui.appcompat.preference.COUICustomLinearLayoutForPreference",
                loader,
            ) ?: return
        runCatching {
            var cachedAssignId = -1
            var cachedMsgLayoutId = -1
            prefLayoutCls.declaredMethods
                .firstOrNull {
                    it.name == "onMeasure" && it.parameterCount == 2
                }?.let { m ->
                    ModuleRuntime.hookFast(
                        "settings:pref-linear-onMeasure",
                        m,
                        XposedInterface.Hooker { chain ->
                            if (isThemeEnabled()) {
                                val vg = chain.thisObject as? ViewGroup
                                if (vg != null) {
                                    runCatching {
                                        val ctx = vg.context
                                        if (cachedAssignId == -1) {
                                            cachedAssignId = ctx.resources.getIdentifier("assignment", "id", ctx.packageName)
                                            cachedMsgLayoutId = ctx.resources.getIdentifier("messageLayout", "id", ctx.packageName)
                                        }
                                        var inCard = false
                                        var p = vg.parent
                                        while (p != null) {
                                            if (p.javaClass.name.contains("ListSelected")) {
                                                inCard = true
                                                break
                                            }
                                            p = p.parent
                                        }
                                        val titleTv = vg.findViewById<View>(android.R.id.title) as? TextView
                                        if (!inCard && titleTv != null) {
                                            titleTv.setTextColor(resolvePrimaryColor(ctx))
                                        }
                                        val actName = findActivity(ctx)?.javaClass?.name ?: ""
                                        if (!actName.contains("StorageDashboardActivity") && cachedAssignId > 0) {
                                            val assignTv = vg.findViewById<View>(cachedAssignId) as? TextView
                                            val summaryTv = vg.findViewById<View>(android.R.id.summary) as? TextView
                                            if (assignTv != null && summaryTv != null &&
                                                assignTv.visibility == View.VISIBLE && !TextUtils.isEmpty(assignTv.text) &&
                                                (summaryTv.visibility != View.VISIBLE || TextUtils.isEmpty(summaryTv.text))
                                            ) {
                                                summaryTv.text = assignTv.text
                                                summaryTv.visibility = View.VISIBLE
                                                if (cachedMsgLayoutId > 0) {
                                                    vg.findViewById<View>(cachedMsgLayoutId)?.visibility = View.VISIBLE
                                                }
                                                assignTv.text = ""
                                                assignTv.visibility = View.GONE
                                            }
                                        }
                                    }
                                }
                            }
                            chain.proceed()
                        },
                    )
                }
        }.onFailure {
            HookLog.w(TAG, "Settings preference title/assignment hook skipped", it)
        }
    }

    /**
     * Renders `COUISwitch` as an authentic Android 17 Material 3 `52dp x 32dp` switch
     * (`system_primary` track + `24dp` `system_on_primary` thumb + checkmark when checked;
     * `system_surface_container_highest` track + `2dp` `system_outline` border + `16dp` thumb when unchecked).
     */
    private fun hookExpressiveCouiSwitch(loader: ClassLoader) {
        val switchCls =
            Reflect.findClassIfExists(
                "com.coui.appcompat.couiswitch.COUISwitch",
                loader,
            ) ?: return
        runCatching {
            class SwitchState {
                var progress = 0f
                var lastChecked: Boolean? = null
                var animator: ValueAnimator? = null
                val paint = Paint(Paint.ANTI_ALIAS_FLAG)
                val checkPaint =
                    Paint(Paint.ANTI_ALIAS_FLAG).apply {
                        style = Paint.Style.STROKE
                        strokeCap = Paint.Cap.ROUND
                        strokeJoin = Paint.Join.ROUND
                    }
                val trackRect = RectF()
                val checkPath = Path()
            }

            val states = Collections.synchronizedMap(WeakHashMap<View, SwitchState>())
            val interp = PathInterpolator(0.2f, 0f, 0f, 1f)
            val setMeasuredDimMethod =
                View::class.java
                    .getDeclaredMethod(
                        "setMeasuredDimension",
                        Int::class.javaPrimitiveType,
                        Int::class.javaPrimitiveType,
                    ).apply { isAccessible = true }

            fun blendArgb(
                c1: Int,
                c2: Int,
                t: Float,
            ): Int {
                val f = t.coerceIn(0f, 1f)
                val a = (Color.alpha(c1) + (Color.alpha(c2) - Color.alpha(c1)) * f).roundToInt()
                val r = (Color.red(c1) + (Color.red(c2) - Color.red(c1)) * f).roundToInt()
                val g = (Color.green(c1) + (Color.green(c2) - Color.green(c1)) * f).roundToInt()
                val b = (Color.blue(c1) + (Color.blue(c2) - Color.blue(c1)) * f).roundToInt()
                return Color.argb(a, r, g, b)
            }

            fun mulAlpha(
                color: Int,
                factor: Float,
            ): Int =
                Color.argb(
                    (Color.alpha(color) * factor).roundToInt().coerceIn(0, 255),
                    Color.red(color),
                    Color.green(color),
                    Color.blue(color),
                )

            switchCls.declaredMethods
                .firstOrNull {
                    it.name == "onMeasure" && it.parameterCount == 2
                }?.let { m ->
                    ModuleRuntime.hookFast(
                        "settings:switch-onMeasure",
                        m,
                        XposedInterface.Hooker { chain ->
                            val res = chain.proceed()
                            if (!isThemeEnabled()) return@Hooker res
                            val v = chain.thisObject as? View ?: return@Hooker res
                            val wSpec = (chain.args.getOrNull(0) as? Int) ?: return@Hooker res
                            val hSpec = (chain.args.getOrNull(1) as? Int) ?: return@Hooker res
                            val targetW = View.resolveSize(dp(v.context, 52f) + v.paddingLeft + v.paddingRight, wSpec)
                            val targetH = View.resolveSize(dp(v.context, 32f) + v.paddingTop + v.paddingBottom, hSpec)
                            if (v.measuredWidth != targetW || v.measuredHeight != targetH) {
                                runCatching { setMeasuredDimMethod.invoke(v, targetW, targetH) }
                            }
                            res
                        },
                    )
                }

            switchCls.declaredMethods
                .firstOrNull {
                    it.name == "onDraw" && it.parameterCount == 1 && it.parameterTypes[0] == Canvas::class.java
                }?.let { m ->
                    ModuleRuntime.hookFast(
                        "settings:switch-onDraw",
                        m,
                        XposedInterface.Hooker { chain ->
                            if (!isThemeEnabled()) return@Hooker chain.proceed()
                            val v = chain.thisObject as? CompoundButton ?: return@Hooker chain.proceed()
                            val canvas = chain.args.getOrNull(0) as? Canvas ?: return@Hooker chain.proceed()
                            runCatching {
                                if (v.buttonDrawable != null) v.buttonDrawable = null
                                if (v.background != null) v.background = null
                            }
                            val st = states.getOrPut(v) { SwitchState() }
                            val checked = v.isChecked
                            val target = if (checked) 1f else 0f
                            if (st.lastChecked == null) {
                                st.lastChecked = checked
                                st.progress = target
                            } else if (st.lastChecked != checked) {
                                st.lastChecked = checked
                                st.animator?.cancel()
                                if (v.isShown && ValueAnimator.areAnimatorsEnabled()) {
                                    st.animator =
                                        ValueAnimator.ofFloat(st.progress, target).apply {
                                            duration = 220L
                                            interpolator = interp
                                            addUpdateListener { anim ->
                                                st.progress = (anim.animatedValue as Float).coerceIn(0f, 1f)
                                                v.invalidate()
                                            }
                                            start()
                                        }
                                } else {
                                    st.progress = target
                                }
                            }

                            val ctx = v.context
                            val night = isNight(ctx.resources)
                            val primary = resolvePrimaryColor(ctx)
                            val onPrimary =
                                runCatching {
                                    ctx.getColor(
                                        if (night) android.R.color.system_on_primary_dark else android.R.color.system_on_primary_light,
                                    )
                                }.getOrDefault(if (night) 0xFF003543.toInt() else Color.WHITE)
                            val onPrimaryContainer =
                                runCatching {
                                    ctx.getColor(
                                        if (night) {
                                            android.R.color.system_on_primary_container_dark
                                        } else {
                                            android.R.color.system_on_primary_container_light
                                        },
                                    )
                                }.getOrDefault(primary)
                            val outline =
                                runCatching {
                                    ctx.getColor(if (night) android.R.color.system_outline_dark else android.R.color.system_outline_light)
                                }.getOrDefault(if (night) 0xFF8A9295.toInt() else 0xFF70787B.toInt())
                            val trackOff =
                                runCatching {
                                    ctx.getColor(
                                        if (night) {
                                            android.R.color.system_surface_container_highest_dark
                                        } else {
                                            android.R.color.system_surface_container_highest_light
                                        },
                                    )
                                }.getOrDefault(if (night) 0xFF323637.toInt() else 0xFFE0E3E4.toInt())

                            val alphaMul = if (v.isEnabled) 1f else 0.45f
                            val density = ctx.resources.displayMetrics.density
                            val trackW = 52f * density
                            val trackH = 32f * density
                            val strokeW = 2f * density
                            val cxCenter = v.width * 0.5f
                            val cyCenter = v.height * 0.5f
                            val left = cxCenter - trackW * 0.5f
                            val top = cyCenter - trackH * 0.5f
                            st.trackRect.set(left, top, left + trackW, top + trackH)

                            val isRtl = v.layoutDirection == View.LAYOUT_DIRECTION_RTL
                            val p = if (isRtl) (1f - st.progress) else st.progress
                            val animP = st.progress
                            val trackFill = mulAlpha(blendArgb(trackOff, primary, animP), alphaMul)
                            st.paint.style = Paint.Style.FILL
                            st.paint.color = trackFill
                            canvas.drawRoundRect(st.trackRect, trackH * 0.5f, trackH * 0.5f, st.paint)

                            if (animP < 0.99f) {
                                st.paint.style = Paint.Style.STROKE
                                st.paint.strokeWidth = strokeW
                                st.paint.color = mulAlpha(outline, alphaMul * (1f - animP))
                                st.trackRect.inset(strokeW * 0.5f, strokeW * 0.5f)
                                canvas.drawRoundRect(st.trackRect, (trackH - strokeW) * 0.5f, (trackH - strokeW) * 0.5f, st.paint)
                            }

                            val thumbSize = (16f + 8f * animP) * density
                            val minThumbX = left + 16f * density
                            val maxThumbX = left + trackW - 16f * density
                            val thumbCx = minThumbX + (maxThumbX - minThumbX) * p
                            st.paint.style = Paint.Style.FILL
                            st.paint.color = mulAlpha(blendArgb(outline, onPrimary, animP), alphaMul)
                            canvas.drawCircle(thumbCx, cyCenter, thumbSize * 0.5f, st.paint)

                            if (animP > 0.35f) {
                                val checkAlpha = ((animP - 0.35f) / 0.65f).coerceIn(0f, 1f) * alphaMul
                                val r = 5.2f * density
                                st.checkPath.reset()
                                st.checkPath.moveTo(thumbCx - r * 0.85f, cyCenter + r * 0.05f)
                                st.checkPath.lineTo(thumbCx - r * 0.2f, cyCenter + r * 0.7f)
                                st.checkPath.lineTo(thumbCx + r * 0.95f, cyCenter - r * 0.55f)
                                st.checkPaint.strokeWidth = 2.0f * density
                                st.checkPaint.color = mulAlpha(onPrimaryContainer, checkAlpha)
                                canvas.drawPath(st.checkPath, st.checkPaint)
                            }
                            null
                        },
                    )
                }

            HookLog.i(TAG, "Installed Settings M3 Expressive COUISwitch hooks")
        }.onFailure {
            HookLog.w(TAG, "Settings COUISwitch hook skipped", it)
        }
    }
}
