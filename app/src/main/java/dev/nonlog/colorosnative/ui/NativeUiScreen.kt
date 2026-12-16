package dev.nonlog.colorosnative.ui

import android.content.Context
import android.media.MediaPlayer
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.AutoAwesomeMosaic
import androidx.compose.material.icons.outlined.BatteryChargingFull
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.ColorLens
import androidx.compose.material.icons.outlined.ContentPaste
import androidx.compose.material.icons.outlined.DashboardCustomize
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Keyboard
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.PlayCircleOutline
import androidx.compose.material.icons.outlined.PowerSettingsNew
import androidx.compose.material.icons.outlined.SignalCellularAlt
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material.icons.outlined.TextFormat
import androidx.compose.material.icons.outlined.UploadFile
import androidx.compose.material.icons.outlined.ViewAgenda
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.nonlog.colorosnative.R
import dev.nonlog.colorosnative.nativeui.StatusBarIconPackStore
import dev.nonlog.colorosnative.xposed.AppPrefStore
import dev.nonlog.colorosnative.xposed.PrefKeys
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.math.roundToInt

private enum class NativeUiSubSheet {
    StatusBarIcons,
    ClockFont,
    LiveUpdate,
    QuickSettings,
    NotificationCards,
    VolumeDialog,
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun NativeUiScreen(
    padding: PaddingValues,
    serviceState: AppPrefStore.ServiceState,
    onRestartSystemUi: () -> Unit,
    onSoftReboot: () -> Unit,
    onNotify: (String) -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val layoutDir = LocalLayoutDirection.current

    // Section 1: Status Bar
    var stackedSignal by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.C16_STACKED_SIGNAL)) }
    var signalTypeLeft by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.SIGNAL_TYPE_LEFT)) }
    var networkTypeFont by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_NETWORK_TYPE_FONT, true)) }
    var aospSbIcons by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_STATUS_BAR_ICONS)) }
    var sbPackMode by remember { mutableIntStateOf(StatusBarIconPackStore.currentMode(context)) }
    var sbPackLabel by remember { mutableStateOf(StatusBarIconPackStore.currentCustomLabel(context)) }
    var sbClockFont by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.STATUS_BAR_CLOCK_FONT, true)) }
    var sbClockFontStyle by remember { mutableIntStateOf(AppPrefStore.getInt(context, PrefKeys.STATUS_BAR_CLOCK_FONT_STYLE, 1).coerceIn(1, 4)) }
    var liveUpdate by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_LIVE_UPDATE)) }
    var liveUpdateCosFallback by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_LIVE_UPDATE_COS_FALLBACK, true)) }
    var notifyIcon by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_NOTIFY_ICON)) }

    // Section 2: Quick Settings & Notifications
    var aospQs by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_QS_PANEL)) }
    var aospQsDetails by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_QS_DETAIL_PANELS, true)) }
    var aospMediaWaveform by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_MEDIA_WAVEFORM, true)) }
    var aospNotifCards by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_NOTIFICATION_CARDS)) }
    var aospNotifTransShade by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_NOTIF_TRANSPARENCY_SHADE, true)) }
    var aospNotifTransLs by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_NOTIF_TRANSPARENCY_LOCKSCREEN, true)) }
    var aospNotifChannels by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_NOTIFICATION_CHANNELS)) }
    var bubbles by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_NOTIFICATION_BUBBLES)) }

    // Section 3: System Interaction
    var backGesture by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_BACK_GESTURE, true)) }
    var volume by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_VOLUME)) }
    var volumeScale by remember { mutableIntStateOf(AppPrefStore.getInt(context, PrefKeys.AOSP_VOLUME_SCALE, 100).coerceIn(60, 100)) }
    var volumeHideQs by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_VOLUME_HIDE_IN_QS)) }
    var powerMenu by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_POWER_MENU)) }
    var clipboard by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.FORCE_NATIVE_CLIPBOARD)) }
    var floatingToolbar by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_FLOATING_TOOLBAR, true)) }
    var imeSwitcher by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_IME_SWITCHER, false)) }
    var settingsTheme by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_SETTINGS_THEME, true)) }

    // Section 4: Charging Feedback
    var chargingEffect by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_CHARGING_EFFECT)) }
    var chargingSound by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_CHARGING_SOUND)) }

    var activeSheet by remember { mutableStateOf<NativeUiSubSheet?>(null) }

    val sbPackPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val res = runCatching {
                withContext(Dispatchers.IO) {
                    StatusBarIconPackStore.importPack(context, uri)
                }
            }
            res.onSuccess { imported ->
                aospSbIcons = true
                sbPackMode = StatusBarIconPackStore.MODE_CUSTOM_IMPORT
                sbPackLabel = imported.displayName
                onNotify(
                    context.getString(
                        R.string.snackbar_sb_pack_imported,
                        imported.displayName,
                        imported.entryCount,
                    )
                )
            }.onFailure { err ->
                Toast.makeText(
                    context,
                    context.getString(R.string.toast_sb_pack_import_failed, err.message ?: ""),
                    Toast.LENGTH_LONG,
                ).show()
            }
        }
    }

    var previewPlayer by remember { mutableStateOf<MediaPlayer?>(null) }
    DisposableEffect(Unit) {
        onDispose {
            runCatching { previewPlayer?.release() }
            previewPlayer = null
        }
    }

    fun playChargingPreview(ctx: Context) {
        runCatching {
            previewPlayer?.release()
            val player = MediaPlayer.create(ctx, R.raw.aosp_charging_started) ?: return
            previewPlayer = player
            player.setOnCompletionListener { mp ->
                runCatching { mp.release() }
                if (previewPlayer === mp) previewPlayer = null
            }
            player.start()
        }
    }

    fun applyImeSwitcherViaRoot(enabled: Boolean) {
        scope.launch {
            val ok = withContext(Dispatchers.IO) {
                runCatching {
                    val cmd = if (enabled) {
                        "settings put global ime_switcher_menu_style 1"
                    } else {
                        "settings delete global ime_switcher_menu_style"
                    }
                    Runtime.getRuntime().exec(arrayOf("su", "-c", cmd)).waitFor() == 0
                }.getOrDefault(false)
            }
            if (!ok) {
                Toast.makeText(
                    context,
                    context.getString(R.string.toast_root_failed),
                    Toast.LENGTH_SHORT,
                ).show()
            }
        }
    }

    val statusBarItems = listOf(stackedSignal, signalTypeLeft, networkTypeFont, aospSbIcons, sbClockFont, liveUpdate, notifyIcon)
    val qsNotifItems = listOf(aospQs, aospNotifCards, bubbles)
    val interactionItems = listOf(backGesture, volume, powerMenu, clipboard, floatingToolbar, imeSwitcher, settingsTheme)
    val chargingItems = listOf(chargingEffect, chargingSound)

    val totalEnabled = statusBarItems.count { it } + qsNotifItems.count { it } + interactionItems.count { it } + chargingItems.count { it }
    val totalFeatures = statusBarItems.size + qsNotifItems.size + interactionItems.size + chargingItems.size

    val sbIconsLiveSummary = if (!aospSbIcons) {
        stringResource(R.string.pref_aosp_sb_icons_summary)
    } else if (sbPackMode == StatusBarIconPackStore.MODE_CUSTOM_IMPORT && !sbPackLabel.isNullOrBlank()) {
        stringResource(R.string.pref_aosp_sb_icons_live_custom, sbPackLabel!!)
    } else {
        stringResource(R.string.pref_aosp_sb_icons_live_builtin)
    }

    val clockFontStyleLabel = when (sbClockFontStyle) {
        2 -> "Inter"
        3 -> "Manrope"
        4 -> "Figtree"
        else -> "Google Sans Flex"
    }
    val clockFontLiveSummary = if (!sbClockFont) {
        stringResource(R.string.pref_sb_clock_font_summary)
    } else {
        stringResource(R.string.pref_sb_clock_font_live, clockFontStyleLabel)
    }

    val liveUpdateSummary = if (!liveUpdate) {
        stringResource(R.string.pref_live_update_summary)
    } else if (liveUpdateCosFallback) {
        stringResource(R.string.pref_live_update_live_hybrid)
    } else {
        stringResource(R.string.pref_live_update_live_pure)
    }

    val qsLiveSummary = if (!aospQs) {
        stringResource(R.string.pref_aosp_qs_summary)
    } else if (aospQsDetails) {
        stringResource(R.string.pref_aosp_qs_live_details_on)
    } else {
        stringResource(R.string.pref_aosp_qs_live_details_off)
    }

    val notifLiveSummary = if (!aospNotifCards) {
        stringResource(R.string.pref_aosp_notif_cards_summary)
    } else if (aospNotifTransShade && aospNotifTransLs) {
        stringResource(R.string.pref_aosp_notif_live_both_blur)
    } else if (aospNotifTransShade) {
        stringResource(R.string.pref_aosp_notif_live_shade_blur)
    } else if (aospNotifTransLs) {
        stringResource(R.string.pref_aosp_notif_live_ls_blur)
    } else {
        stringResource(R.string.pref_aosp_notif_live_opaque)
    }

    val volumeLiveSummary = if (!volume) {
        stringResource(R.string.pref_volume_panel_summary)
    } else {
        stringResource(R.string.pref_volume_live_summary, volumeScale)
    }

    val listContentPadding = PaddingValues(
        start = padding.calculateLeftPadding(layoutDir) + UiTokens.ScreenHorizontalPadding,
        top = padding.calculateTopPadding() + 6.dp,
        end = padding.calculateRightPadding(layoutDir) + UiTokens.ScreenHorizontalPadding,
        bottom = padding.calculateBottomPadding() + 20.dp,
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = listContentPadding,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        item(key = "runtime_hero", contentType = "hero") {
            Box(modifier = Modifier.padding(bottom = 18.dp)) {
                RuntimeStatusHeroCard(
                    serviceState = serviceState,
                    enabledCount = totalEnabled,
                    totalCount = totalFeatures,
                    onRestartSystemUi = onRestartSystemUi,
                    onSoftReboot = onSoftReboot,
                )
            }
        }

        // Section 1: Status Bar
        item(key = "hdr_status_bar", contentType = "header") {
            SectionHeader(
                title = stringResource(R.string.section_status_bar),
                activeCount = statusBarItems.count { it },
                totalCount = statusBarItems.size,
            )
        }
        item(key = "sb_stacked_signal", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Top) {
                SettingSwitchRow(
                    icon = Icons.Outlined.SignalCellularAlt,
                    title = stringResource(R.string.pref_stacked_signal_title),
                    summary = stringResource(R.string.pref_stacked_signal_summary),
                    checked = stackedSignal,
                    onCheckedChange = {
                        stackedSignal = it
                        AppPrefStore.setBool(context, PrefKeys.C16_STACKED_SIGNAL, it)
                    },
                )
            }
        }
        item(key = "sb_signal_type_left", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.SwapHoriz,
                    title = stringResource(R.string.pref_signal_type_left_title),
                    summary = stringResource(R.string.pref_signal_type_left_summary),
                    checked = signalTypeLeft,
                    onCheckedChange = {
                        signalTypeLeft = it
                        AppPrefStore.setBool(context, PrefKeys.SIGNAL_TYPE_LEFT, it)
                    },
                )
            }
        }
        item(key = "sb_network_font", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.SignalCellularAlt,
                    title = stringResource(R.string.pref_network_font_title),
                    summary = stringResource(R.string.pref_network_font_summary),
                    checked = networkTypeFont,
                    onCheckedChange = {
                        networkTypeFont = it
                        AppPrefStore.setBool(context, PrefKeys.NATIVE_NETWORK_TYPE_FONT, it)
                        AppPrefStore.setInt(context, PrefKeys.NETWORK_TYPE_STYLE, 0)
                    },
                )
            }
        }
        item(key = "sb_aosp_icons", contentType = "two_target_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingTwoTargetRow(
                    icon = Icons.Outlined.AutoAwesomeMosaic,
                    title = stringResource(R.string.pref_aosp_sb_icons_title),
                    summary = sbIconsLiveSummary,
                    checked = aospSbIcons,
                    onOpenDetails = { activeSheet = NativeUiSubSheet.StatusBarIcons },
                    onCheckedChange = {
                        aospSbIcons = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_STATUS_BAR_ICONS, it)
                    },
                )
            }
        }
        item(key = "sb_clock_font", contentType = "two_target_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingTwoTargetRow(
                    icon = Icons.Outlined.TextFormat,
                    title = stringResource(R.string.pref_sb_clock_font_title),
                    summary = clockFontLiveSummary,
                    checked = sbClockFont,
                    onOpenDetails = { activeSheet = NativeUiSubSheet.ClockFont },
                    onCheckedChange = {
                        sbClockFont = it
                        AppPrefStore.setBool(context, PrefKeys.STATUS_BAR_CLOCK_FONT, it)
                    },
                )
            }
        }
        item(key = "sb_live_update", contentType = "two_target_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingTwoTargetRow(
                    icon = Icons.Outlined.NotificationsActive,
                    title = stringResource(R.string.pref_live_update_title),
                    summary = liveUpdateSummary,
                    checked = liveUpdate,
                    onOpenDetails = { activeSheet = NativeUiSubSheet.LiveUpdate },
                    onCheckedChange = {
                        liveUpdate = it
                        AppPrefStore.setBool(context, PrefKeys.NATIVE_LIVE_UPDATE, it)
                    },
                )
            }
        }
        item(key = "sb_notify_icon", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Bottom) {
                SettingSwitchRow(
                    icon = Icons.Outlined.NotificationsNone,
                    title = stringResource(R.string.pref_notify_icon_title),
                    summary = stringResource(R.string.pref_notify_icon_summary),
                    checked = notifyIcon,
                    onCheckedChange = {
                        notifyIcon = it
                        AppPrefStore.setBool(context, PrefKeys.NATIVE_NOTIFY_ICON, it)
                    },
                )
            }
        }

        // Section 2: Quick Settings & Notifications
        item(key = "hdr_qs_notif", contentType = "header") {
            Box(modifier = Modifier.padding(top = 18.dp)) {
                SectionHeader(
                    title = stringResource(R.string.section_qs_notifications),
                    activeCount = qsNotifItems.count { it },
                    totalCount = qsNotifItems.size,
                )
            }
        }
        item(key = "pnl_aosp_qs", contentType = "two_target_row") {
            SegmentedItem(SegmentPosition.Top) {
                SettingTwoTargetRow(
                    icon = Icons.Outlined.DashboardCustomize,
                    title = stringResource(R.string.pref_aosp_qs_title),
                    summary = qsLiveSummary,
                    checked = aospQs,
                    onOpenDetails = { activeSheet = NativeUiSubSheet.QuickSettings },
                    onCheckedChange = {
                        aospQs = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_QS_PANEL, it)
                        if (it && !AppPrefStore.getBool(context, PrefKeys.AOSP_QS_DETAIL_PANELS, true)) {
                            // Preserve explicit user choice
                        } else if (it) {
                            aospQsDetails = true
                            AppPrefStore.setBool(context, PrefKeys.AOSP_QS_DETAIL_PANELS, true)
                        }
                    },
                )
            }
        }
        item(key = "pnl_aosp_notif_cards", contentType = "two_target_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingTwoTargetRow(
                    icon = Icons.Outlined.ViewAgenda,
                    title = stringResource(R.string.pref_aosp_notif_cards_title),
                    summary = notifLiveSummary,
                    checked = aospNotifCards,
                    onOpenDetails = { activeSheet = NativeUiSubSheet.NotificationCards },
                    onCheckedChange = {
                        aospNotifCards = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_NOTIFICATION_CARDS, it)
                    },
                )
            }
        }
        item(key = "pnl_bubbles", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Bottom) {
                SettingSwitchRow(
                    icon = Icons.Outlined.ChatBubbleOutline,
                    title = stringResource(R.string.pref_bubbles_title),
                    summary = stringResource(R.string.pref_bubbles_summary),
                    checked = bubbles,
                    onCheckedChange = {
                        bubbles = it
                        AppPrefStore.setBool(context, PrefKeys.NATIVE_NOTIFICATION_BUBBLES, it)
                    },
                )
            }
        }

        // Section 3: System Interaction
        item(key = "hdr_interaction", contentType = "header") {
            Box(modifier = Modifier.padding(top = 18.dp)) {
                SectionHeader(
                    title = stringResource(R.string.section_system_panels),
                    activeCount = interactionItems.count { it },
                    totalCount = interactionItems.size,
                )
            }
        }
        item(key = "pnl_back_gesture", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Top) {
                SettingSwitchRow(
                    icon = Icons.AutoMirrored.Outlined.ArrowBack,
                    title = stringResource(R.string.pref_back_gesture_title),
                    summary = stringResource(R.string.pref_back_gesture_summary),
                    checked = backGesture,
                    onCheckedChange = {
                        backGesture = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_BACK_GESTURE, it)
                    },
                )
            }
        }
        item(key = "pnl_volume", contentType = "two_target_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingTwoTargetRow(
                    icon = Icons.AutoMirrored.Outlined.VolumeUp,
                    title = stringResource(R.string.pref_volume_panel_title),
                    summary = volumeLiveSummary,
                    checked = volume,
                    onOpenDetails = { activeSheet = NativeUiSubSheet.VolumeDialog },
                    onCheckedChange = {
                        volume = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_VOLUME, it)
                    },
                )
            }
        }
        item(key = "pnl_power_menu", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.PowerSettingsNew,
                    title = stringResource(R.string.pref_power_menu_title),
                    summary = stringResource(R.string.pref_power_menu_summary),
                    checked = powerMenu,
                    onCheckedChange = {
                        powerMenu = it
                        AppPrefStore.setBool(context, PrefKeys.NATIVE_POWER_MENU, it)
                    },
                )
            }
        }
        item(key = "pnl_clipboard", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.ContentPaste,
                    title = stringResource(R.string.pref_clipboard_title),
                    summary = stringResource(R.string.pref_clipboard_summary),
                    checked = clipboard,
                    onCheckedChange = {
                        clipboard = it
                        AppPrefStore.setBool(context, PrefKeys.FORCE_NATIVE_CLIPBOARD, it)
                    },
                )
            }
        }
        item(key = "pnl_floating_toolbar", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.TextFormat,
                    title = stringResource(R.string.pref_floating_toolbar_title),
                    summary = stringResource(R.string.pref_floating_toolbar_summary),
                    checked = floatingToolbar,
                    onCheckedChange = {
                        floatingToolbar = it
                        AppPrefStore.setBool(context, PrefKeys.NATIVE_FLOATING_TOOLBAR, it)
                    },
                )
            }
        }
        item(key = "pnl_ime_switcher", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.Keyboard,
                    title = stringResource(R.string.pref_ime_switcher_title),
                    summary = stringResource(R.string.pref_ime_switcher_summary),
                    checked = imeSwitcher,
                    onCheckedChange = {
                        imeSwitcher = it
                        AppPrefStore.setBool(context, PrefKeys.NATIVE_IME_SWITCHER, it)
                        applyImeSwitcherViaRoot(it)
                    },
                )
            }
        }
        item(key = "pnl_settings_theme", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Bottom) {
                SettingSwitchRow(
                    icon = Icons.Outlined.ColorLens,
                    title = stringResource(R.string.pref_settings_theme_title),
                    summary = stringResource(R.string.pref_settings_theme_summary),
                    checked = settingsTheme,
                    onCheckedChange = {
                        settingsTheme = it
                        AppPrefStore.setBool(context, PrefKeys.NATIVE_SETTINGS_THEME, it)
                    },
                )
            }
        }

        // Section 4: Charging Feedback
        item(key = "hdr_charging", contentType = "header") {
            Box(modifier = Modifier.padding(top = 18.dp)) {
                SectionHeader(
                    title = stringResource(R.string.section_charging_feedback),
                    activeCount = chargingItems.count { it },
                    totalCount = chargingItems.size,
                )
            }
        }
        item(key = "chg_effect", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Top) {
                SettingSwitchRow(
                    icon = Icons.Outlined.BatteryChargingFull,
                    title = stringResource(R.string.pref_charging_effect_title),
                    summary = stringResource(R.string.pref_charging_effect_summary),
                    checked = chargingEffect,
                    onCheckedChange = {
                        chargingEffect = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_CHARGING_EFFECT, it)
                    },
                )
            }
        }
        item(key = "chg_sound", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Bottom) {
                SettingSwitchRow(
                    icon = Icons.Outlined.GraphicEq,
                    title = stringResource(R.string.pref_charging_sound_title),
                    summary = stringResource(R.string.pref_charging_sound_summary),
                    checked = chargingSound,
                    trailingAction = {
                        FilledTonalIconButton(
                            onClick = { playChargingPreview(context) },
                            modifier = Modifier.size(36.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.PlayCircleOutline,
                                contentDescription = stringResource(R.string.action_preview_charging_sound),
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    },
                    onCheckedChange = {
                        chargingSound = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_CHARGING_SOUND, it)
                    },
                )
            }
        }
    }

    // Dedicated Android 17 M3 ModalBottomSheets for sub-settings
    activeSheet?.let { sheet ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { activeSheet = null },
            sheetState = sheetState,
            shape = RoundedCornerShape(topStart = UiTokens.SheetRadius, topEnd = UiTokens.SheetRadius),
            containerColor = cardSurfaceColor(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                when (sheet) {
                    NativeUiSubSheet.StatusBarIcons -> {
                        SheetHeaderBlock(
                            icon = Icons.Outlined.AutoAwesomeMosaic,
                            title = stringResource(R.string.pref_aosp_sb_icons_title),
                            subtitle = stringResource(R.string.pref_aosp_sb_icons_summary),
                        )
                        val isBuiltin = sbPackMode == StatusBarIconPackStore.MODE_BUILTIN_EVOX
                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            SegmentedButton(
                                selected = isBuiltin,
                                onClick = {
                                    aospSbIcons = true
                                    AppPrefStore.setBool(context, PrefKeys.AOSP_STATUS_BAR_ICONS, true)
                                    sbPackMode = StatusBarIconPackStore.MODE_BUILTIN_EVOX
                                    StatusBarIconPackStore.useBuiltinEvox(context)
                                },
                                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                            ) {
                                Text(
                                    text = stringResource(R.string.pref_sb_pack_builtin),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            SegmentedButton(
                                selected = !isBuiltin,
                                onClick = {
                                    if (sbPackLabel.isNullOrBlank()) {
                                        sbPackPicker.launch(arrayOf("application/vnd.android.package-archive", "application/zip", "*/*"))
                                    } else {
                                        aospSbIcons = true
                                        AppPrefStore.setBool(context, PrefKeys.AOSP_STATUS_BAR_ICONS, true)
                                        sbPackMode = StatusBarIconPackStore.MODE_CUSTOM_IMPORT
                                        AppPrefStore.setInt(context, PrefKeys.STATUS_BAR_ICON_PACK_MODE, StatusBarIconPackStore.MODE_CUSTOM_IMPORT)
                                    }
                                },
                                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                            ) {
                                Text(
                                    text = stringResource(R.string.pref_sb_pack_custom),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = if (isBuiltin) {
                                    stringResource(R.string.pref_sb_pack_builtin_hint)
                                } else if (!sbPackLabel.isNullOrBlank()) {
                                    stringResource(R.string.pref_sb_pack_custom_active, sbPackLabel!!)
                                } else {
                                    stringResource(R.string.pref_sb_pack_custom_none)
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(14.dp),
                            )
                        }
                        FilledTonalButton(
                            onClick = {
                                sbPackPicker.launch(arrayOf("application/vnd.android.package-archive", "application/zip", "*/*"))
                            },
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 46.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.UploadFile,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.pref_sb_pack_import_btn),
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }

                    NativeUiSubSheet.ClockFont -> {
                        SheetHeaderBlock(
                            icon = Icons.Outlined.TextFormat,
                            title = stringResource(R.string.pref_sb_clock_font_title),
                            subtitle = stringResource(R.string.pref_sb_clock_font_summary),
                        )
                        val fontOptions = listOf(
                            1 to "Google Sans Flex",
                            2 to "Inter",
                            3 to "Manrope",
                            4 to "Figtree",
                        )
                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            fontOptions.forEachIndexed { idx, (styleId, label) ->
                                SegmentedButton(
                                    selected = sbClockFont && sbClockFontStyle == styleId,
                                    onClick = {
                                        sbClockFont = true
                                        sbClockFontStyle = styleId
                                        AppPrefStore.setBool(context, PrefKeys.STATUS_BAR_CLOCK_FONT, true)
                                        AppPrefStore.setInt(context, PrefKeys.STATUS_BAR_CLOCK_FONT_STYLE, styleId)
                                    },
                                    shape = SegmentedButtonDefaults.itemShape(index = idx, count = fontOptions.size),
                                ) {
                                    Text(
                                        text = if (styleId == 1) "Sans Flex" else label,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = stringResource(R.string.pref_sb_clock_font_hint, clockFontStyleLabel),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(14.dp),
                            )
                        }
                    }

                    NativeUiSubSheet.LiveUpdate -> {
                        SheetHeaderBlock(
                            icon = Icons.Outlined.NotificationsActive,
                            title = stringResource(R.string.pref_live_update_title),
                            subtitle = stringResource(R.string.pref_live_update_summary),
                        )
                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            SegmentedButton(
                                selected = liveUpdateCosFallback,
                                onClick = {
                                    liveUpdate = true
                                    liveUpdateCosFallback = true
                                    AppPrefStore.setBool(context, PrefKeys.NATIVE_LIVE_UPDATE, true)
                                    AppPrefStore.setBool(context, PrefKeys.NATIVE_LIVE_UPDATE_COS_FALLBACK, true)
                                },
                                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                            ) {
                                Text(
                                    text = stringResource(R.string.pref_live_update_mode_hybrid),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            SegmentedButton(
                                selected = !liveUpdateCosFallback,
                                onClick = {
                                    liveUpdate = true
                                    liveUpdateCosFallback = false
                                    AppPrefStore.setBool(context, PrefKeys.NATIVE_LIVE_UPDATE, true)
                                    AppPrefStore.setBool(context, PrefKeys.NATIVE_LIVE_UPDATE_COS_FALLBACK, false)
                                },
                                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                            ) {
                                Text(
                                    text = stringResource(R.string.pref_live_update_mode_pure),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = stringResource(
                                    if (liveUpdateCosFallback) R.string.pref_live_update_mode_hybrid_hint
                                    else R.string.pref_live_update_mode_pure_hint
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(14.dp),
                            )
                        }
                    }

                    NativeUiSubSheet.QuickSettings -> {
                        SheetHeaderBlock(
                            icon = Icons.Outlined.DashboardCustomize,
                            title = stringResource(R.string.pref_aosp_qs_title),
                            subtitle = stringResource(R.string.pref_aosp_qs_summary),
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            SheetSwitchCard(
                                title = stringResource(R.string.pref_aosp_qs_details_title),
                                summary = stringResource(R.string.pref_aosp_qs_details_summary),
                                checked = aospQsDetails,
                                position = SegmentPosition.Top,
                                onCheckedChange = {
                                    aospQsDetails = it
                                    AppPrefStore.setBool(context, PrefKeys.AOSP_QS_DETAIL_PANELS, it)
                                },
                            )
                            SheetSwitchCard(
                                title = stringResource(R.string.pref_aosp_media_waveform_title),
                                summary = stringResource(R.string.pref_aosp_media_waveform_summary),
                                checked = aospMediaWaveform,
                                position = SegmentPosition.Bottom,
                                onCheckedChange = {
                                    aospMediaWaveform = it
                                    AppPrefStore.setBool(context, PrefKeys.AOSP_MEDIA_WAVEFORM, it)
                                },
                            )
                        }
                    }

                    NativeUiSubSheet.NotificationCards -> {
                        SheetHeaderBlock(
                            icon = Icons.Outlined.ViewAgenda,
                            title = stringResource(R.string.pref_aosp_notif_cards_title),
                            subtitle = stringResource(R.string.pref_aosp_notif_cards_summary),
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            SheetSwitchCard(
                                title = stringResource(R.string.pref_aosp_notif_trans_shade_title),
                                summary = stringResource(R.string.pref_aosp_notif_trans_shade_summary),
                                checked = aospNotifTransShade,
                                position = SegmentPosition.Top,
                                onCheckedChange = {
                                    aospNotifTransShade = it
                                    AppPrefStore.setBool(context, PrefKeys.AOSP_NOTIF_TRANSPARENCY_SHADE, it)
                                },
                            )
                            SheetSwitchCard(
                                title = stringResource(R.string.pref_aosp_notif_trans_ls_title),
                                summary = stringResource(R.string.pref_aosp_notif_trans_ls_summary),
                                checked = aospNotifTransLs,
                                position = SegmentPosition.Middle,
                                onCheckedChange = {
                                    aospNotifTransLs = it
                                    AppPrefStore.setBool(context, PrefKeys.AOSP_NOTIF_TRANSPARENCY_LOCKSCREEN, it)
                                },
                            )
                            SheetSwitchCard(
                                title = stringResource(R.string.pref_aosp_notif_channels_title),
                                summary = stringResource(R.string.pref_aosp_notif_channels_summary),
                                checked = aospNotifChannels,
                                position = SegmentPosition.Bottom,
                                onCheckedChange = {
                                    aospNotifChannels = it
                                    AppPrefStore.setBool(context, PrefKeys.AOSP_NOTIFICATION_CHANNELS, it)
                                },
                            )
                        }
                    }

                    NativeUiSubSheet.VolumeDialog -> {
                        SheetHeaderBlock(
                            icon = Icons.AutoMirrored.Outlined.VolumeUp,
                            title = stringResource(R.string.pref_volume_panel_title),
                            subtitle = stringResource(R.string.pref_volume_panel_summary),
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Surface(
                                shape = segmentShape(SegmentPosition.Top),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 14.dp),
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = stringResource(R.string.pref_volume_scale_title),
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                        Surface(
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.primaryContainer,
                                        ) {
                                            Text(
                                                text = "$volumeScale%",
                                                style = MaterialTheme.typography.labelMedium.copy(fontFeatureSettings = "tnum"),
                                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                            )
                                        }
                                    }
                                    Spacer(Modifier.height(6.dp))
                                    Slider(
                                        value = volumeScale.toFloat(),
                                        onValueChange = { volumeScale = it.roundToInt() },
                                        onValueChangeFinished = {
                                            AppPrefStore.setInt(context, PrefKeys.AOSP_VOLUME_SCALE, volumeScale)
                                        },
                                        valueRange = 60f..100f,
                                        steps = 7,
                                    )
                                }
                            }
                            SheetSwitchCard(
                                title = stringResource(R.string.pref_volume_hide_qs_title),
                                summary = stringResource(R.string.pref_volume_hide_qs_summary),
                                checked = volumeHideQs,
                                position = SegmentPosition.Bottom,
                                onCheckedChange = {
                                    volumeHideQs = it
                                    AppPrefStore.setBool(context, PrefKeys.AOSP_VOLUME_HIDE_IN_QS, it)
                                },
                            )
                        }
                    }
                }
                Spacer(Modifier.height(4.dp))
                Button(
                    onClick = { activeSheet = null },
                    shape = CircleShape,
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 46.dp),
                ) {
                    Text(
                        text = stringResource(R.string.action_done),
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }
    }
}
