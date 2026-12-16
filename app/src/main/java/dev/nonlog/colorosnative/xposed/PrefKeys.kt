package dev.nonlog.colorosnative.xposed

object PrefKeys {
    const val GROUP_NATIVE = "coloros_native"
    const val GROUP_FONTS = "system_fonts"
    const val MODULE_PACKAGE = "dev.nonlog.colorosnative"

    // Status Bar, Notifications & System Panels
    const val NATIVE_NOTIFY_ICON = "native_notify_icon_enabled"
    const val NATIVE_NOTIFICATION_BUBBLES = "native_notification_bubbles"
    const val NATIVE_POWER_MENU = "systemui_native_power_menu"
    const val AOSP_VOLUME = "systemui_aosp_volume"
    const val AOSP_VOLUME_SCALE = "systemui_aosp_volume_scale"
    const val AOSP_VOLUME_HIDE_IN_QS = "systemui_aosp_volume_hide_in_qs"
    const val NATIVE_LIVE_UPDATE = "systemui_native_live_update"
    const val NATIVE_LIVE_UPDATE_COS_FALLBACK = "systemui_native_live_update_cos_fallback"
    const val C16_STACKED_SIGNAL = "systemui_c16_stacked_signal"
    const val SIGNAL_TYPE_LEFT = "systemui_signal_type_left"
    const val NATIVE_NETWORK_TYPE_FONT = "systemui_native_network_type_font"
    const val NETWORK_TYPE_STYLE = "systemui_network_type_style" // 0 = Vector (marble / Icon Pack), 1 = Google Sans Rounded
    const val AOSP_STATUS_BAR_ICONS = "systemui_aosp_status_bar_icons"
    const val STATUS_BAR_ICON_PACK_MODE = "systemui_status_bar_icon_pack_mode"
    const val STATUS_BAR_ICON_PACK_FILE = "systemui_status_bar_icon_pack_file"
    const val STATUS_BAR_ICON_PACK_LABEL = "systemui_status_bar_icon_pack_label"
    const val STATUS_BAR_CLOCK_FONT = "systemui_sb_clock_font"
    const val STATUS_BAR_CLOCK_FONT_STYLE = "systemui_sb_clock_font_style"
    const val AOSP_STATUS_BATTERY = "systemui_aosp_status_battery"
    const val AOSP_QS_PANEL = "systemui_aosp_qs_panel"
    const val AOSP_QS_DETAIL_PANELS = "systemui_aosp_qs_detail_panels"
    const val AOSP_MEDIA_WAVEFORM = "systemui_aosp_media_waveform"
    const val AOSP_NOTIFICATION_CARDS = "systemui_aosp_notification_cards"
    const val AOSP_NOTIF_TRANSPARENCY_SHADE = "systemui_aosp_notif_frosted_shade"
    const val AOSP_NOTIF_TRANSPARENCY_LOCKSCREEN = "systemui_aosp_notif_frosted_lockscreen"
    const val AOSP_NOTIFICATION_CHANNELS = "systemui_aosp_notification_channels"
    const val AOSP_BACK_GESTURE = "systemui_aosp_back_gesture"
    const val FORCE_NATIVE_CLIPBOARD = "systemui_force_native_clipboard_overlay"
    const val NATIVE_FLOATING_TOOLBAR = "framework_native_floating_toolbar"
    const val NATIVE_IME_SWITCHER = "system_native_ime_switcher"
    const val NATIVE_SETTINGS_THEME = "settings_native_material_theme"
    const val AOSP_CHARGING_EFFECT = "systemui_aosp_charging_effect"
    const val AOSP_CHARGING_SOUND = "systemui_aosp_charging_sound"

    // System Font Replacement
    const val SYSTEM_FONT_ZH = "system_font_zh"
    const val SYSTEM_FONT_LATIN = "system_font_latin"
    const val SYSTEM_FONT_MONO = "system_font_mono"
    const val SYSTEM_FONT_EMOJI = "system_font_emoji"
    const val SYSTEM_FONT_DISABLE_REPLACEMENT = "system_font_disable_replacement"
}
