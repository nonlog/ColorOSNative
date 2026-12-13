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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.AutoAwesomeMosaic
import androidx.compose.material.icons.outlined.BatteryChargingFull
import androidx.compose.material.icons.outlined.BatteryStd
import androidx.compose.material.icons.outlined.ChatBubbleOutline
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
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

    // Status Bar & Notifications
    var stackedSignal by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.C16_STACKED_SIGNAL)) }
    var signalTypeLeft by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.SIGNAL_TYPE_LEFT)) }
    var networkTypeFont by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_NETWORK_TYPE_FONT, true)) }
    var networkTypeStyle by remember { mutableIntStateOf(AppPrefStore.getInt(context, PrefKeys.NETWORK_TYPE_STYLE, 0)) }
    var aospSbIcons by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_STATUS_BAR_ICONS)) }
    var sbPackMode by remember { mutableIntStateOf(StatusBarIconPackStore.currentMode(context)) }
    var sbPackLabel by remember { mutableStateOf(StatusBarIconPackStore.currentCustomLabel(context)) }
    var aospBattery by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_STATUS_BATTERY)) }
    var liveUpdate by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_LIVE_UPDATE)) }
    var liveUpdateCosFallback by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_LIVE_UPDATE_COS_FALLBACK, true)) }
    var notifyIcon by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_NOTIFY_ICON)) }

    // System Panels
    var aospQs by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_QS_PANEL)) }
    var aospQsDetails by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_QS_DETAIL_PANELS, true)) }
    var aospQsFullTiles by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_QS_FULL_ACTIVE_TILES, false)) }
    var aospQsHideBuild by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_QS_HIDE_BUILD_TEXT, true)) }
    var aospNotifCards by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_NOTIFICATION_CARDS)) }
    var aospLockNotifCards by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_LOCKSCREEN_NOTIFICATION_CARDS, true)) }
    var aospExpandPill by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_NOTIFICATION_EXPAND_PILL, true)) }
    var aospNotifChannels by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_NOTIFICATION_CHANNELS)) }
    var volume by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_VOLUME)) }
    var volumeScale by remember { mutableIntStateOf(AppPrefStore.getInt(context, PrefKeys.AOSP_VOLUME_SCALE, 100).coerceIn(60, 100)) }
    var volumeHideQs by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_VOLUME_HIDE_IN_QS)) }
    var powerMenu by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_POWER_MENU)) }
    var clipboard by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.FORCE_NATIVE_CLIPBOARD)) }
    var bubbles by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_NOTIFICATION_BUBBLES)) }
    var floatingToolbar by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_FLOATING_TOOLBAR, true)) }
    var imeSwitcher by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_IME_SWITCHER, false)) }
    var settingsTheme by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.NATIVE_SETTINGS_THEME, true)) }

    // Charging Feedback
    var chargingEffect by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_CHARGING_EFFECT)) }
    var chargingSound by remember { mutableStateOf(AppPrefStore.getBool(context, PrefKeys.AOSP_CHARGING_SOUND)) }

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

    val statusBarCount = listOf(stackedSignal, signalTypeLeft, networkTypeFont, aospSbIcons, aospBattery, liveUpdate, notifyIcon).count { it }
    val panelsCount = listOf(aospQs, aospNotifCards, volume, powerMenu, clipboard, bubbles, floatingToolbar, imeSwitcher, settingsTheme).count { it }
    val chargingCount = listOf(chargingEffect, chargingSound).count { it }

    val listContentPadding = PaddingValues(
        start = padding.calculateLeftPadding(layoutDir) + UiTokens.ScreenHorizontalPadding,
        top = padding.calculateTopPadding() + 8.dp,
        end = padding.calculateRightPadding(layoutDir) + UiTokens.ScreenHorizontalPadding,
        bottom = padding.calculateBottomPadding() + 16.dp,
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = listContentPadding,
        verticalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        if (serviceState == AppPrefStore.ServiceState.INACTIVE) {
            item(key = "disconnected_warning", contentType = "banner") {
                Box(modifier = Modifier.padding(bottom = 14.dp)) {
                    DisconnectedWarningBanner()
                }
            }
        } else {
            item(key = "quick_restart", contentType = "banner") {
                Box(modifier = Modifier.padding(bottom = 14.dp)) {
                    QuickRestartBar(
                        onRestartSystemUi = onRestartSystemUi,
                        onSoftReboot = onSoftReboot,
                    )
                }
            }
        }

        // Section 1: Status Bar & Notifications
        item(key = "hdr_status_bar", contentType = "header") {
            SectionHeader(
                title = stringResource(R.string.section_status_bar),
                activeCount = statusBarCount,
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
        item(key = "sb_network_font", contentType = "expandable_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.SignalCellularAlt,
                    title = stringResource(R.string.pref_network_font_title),
                    summary = stringResource(R.string.pref_network_font_summary),
                    checked = networkTypeFont,
                    onCheckedChange = {
                        networkTypeFont = it
                        AppPrefStore.setBool(context, PrefKeys.NATIVE_NETWORK_TYPE_FONT, it)
                    },
                )
                InlineExpandedPanel(visible = networkTypeFont) {
                    InsetDivider()
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        val isVector = networkTypeStyle == 0
                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            SegmentedButton(
                                selected = isVector,
                                onClick = {
                                    networkTypeStyle = 0
                                    AppPrefStore.setInt(context, PrefKeys.NETWORK_TYPE_STYLE, 0)
                                },
                                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                            ) {
                                Text(
                                    text = stringResource(R.string.pref_network_style_vector),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            SegmentedButton(
                                selected = !isVector,
                                onClick = {
                                    networkTypeStyle = 1
                                    AppPrefStore.setInt(context, PrefKeys.NETWORK_TYPE_STYLE, 1)
                                },
                                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                            ) {
                                Text(
                                    text = stringResource(R.string.pref_network_style_font),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                        Text(
                            text = stringResource(
                                if (isVector) R.string.pref_network_style_vector_hint
                                else R.string.pref_network_style_font_hint
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 2.dp),
                        )
                    }
                }
            }
        }
        item(key = "sb_aosp_icons", contentType = "expandable_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.AutoAwesomeMosaic,
                    title = stringResource(R.string.pref_aosp_sb_icons_title),
                    summary = stringResource(R.string.pref_aosp_sb_icons_summary),
                    checked = aospSbIcons,
                    onCheckedChange = {
                        aospSbIcons = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_STATUS_BAR_ICONS, it)
                    },
                )
                InlineExpandedPanel(visible = aospSbIcons) {
                    InsetDivider()
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        val isBuiltin = sbPackMode == StatusBarIconPackStore.MODE_BUILTIN_EVOX
                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            SegmentedButton(
                                selected = isBuiltin,
                                onClick = {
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
                            modifier = Modifier.padding(horizontal = 2.dp),
                        )
                        FilledTonalButton(
                            onClick = {
                                sbPackPicker.launch(arrayOf("application/vnd.android.package-archive", "application/zip", "*/*"))
                            },
                            shape = CircleShape,
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 42.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.UploadFile,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.pref_sb_pack_import_btn),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }
        }
        item(key = "sb_aosp_battery", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.BatteryStd,
                    title = stringResource(R.string.pref_aosp_battery_title),
                    summary = stringResource(R.string.pref_aosp_battery_summary),
                    checked = aospBattery,
                    onCheckedChange = {
                        aospBattery = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_STATUS_BATTERY, it)
                    },
                )
            }
        }
        item(key = "sb_live_update", contentType = "expandable_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.NotificationsActive,
                    title = stringResource(R.string.pref_live_update_title),
                    summary = stringResource(R.string.pref_live_update_summary),
                    checked = liveUpdate,
                    onCheckedChange = {
                        liveUpdate = it
                        AppPrefStore.setBool(context, PrefKeys.NATIVE_LIVE_UPDATE, it)
                    },
                )
                InlineExpandedPanel(visible = liveUpdate) {
                    InsetDivider()
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                            SegmentedButton(
                                selected = liveUpdateCosFallback,
                                onClick = {
                                    liveUpdateCosFallback = true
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
                                    liveUpdateCosFallback = false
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
                        Text(
                            text = stringResource(
                                if (liveUpdateCosFallback) R.string.pref_live_update_mode_hybrid_hint
                                else R.string.pref_live_update_mode_pure_hint
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 2.dp),
                        )
                    }
                }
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

        // Section 2: System Panels
        item(key = "hdr_panels", contentType = "header") {
            Box(modifier = Modifier.padding(top = 15.dp)) {
                SectionHeader(
                    title = stringResource(R.string.section_system_panels),
                    activeCount = panelsCount,
                )
            }
        }
        item(key = "pnl_aosp_qs", contentType = "expandable_row") {
            SegmentedItem(SegmentPosition.Top) {
                SettingSwitchRow(
                    icon = Icons.Outlined.DashboardCustomize,
                    title = stringResource(R.string.pref_aosp_qs_title),
                    summary = stringResource(R.string.pref_aosp_qs_summary),
                    checked = aospQs,
                    onCheckedChange = {
                        aospQs = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_QS_PANEL, it)
                        if (it && !AppPrefStore.getBool(context, PrefKeys.AOSP_QS_DETAIL_PANELS, true)) {
                            // Preserve explicit user choice if already configured
                        } else if (it) {
                            aospQsDetails = true
                            AppPrefStore.setBool(context, PrefKeys.AOSP_QS_DETAIL_PANELS, true)
                        }
                    },
                )
                InlineExpandedPanel(visible = aospQs) {
                    InsetDivider()
                    SettingSubSwitchRow(
                        title = stringResource(R.string.pref_aosp_qs_details_title),
                        summary = stringResource(R.string.pref_aosp_qs_details_summary),
                        checked = aospQsDetails,
                        onCheckedChange = {
                            aospQsDetails = it
                            AppPrefStore.setBool(context, PrefKeys.AOSP_QS_DETAIL_PANELS, it)
                        },
                    )
                    InsetDivider()
                    SettingSubSwitchRow(
                        title = stringResource(R.string.pref_aosp_qs_full_tiles_title),
                        summary = stringResource(R.string.pref_aosp_qs_full_tiles_summary),
                        checked = aospQsFullTiles,
                        onCheckedChange = {
                            aospQsFullTiles = it
                            AppPrefStore.setBool(context, PrefKeys.AOSP_QS_FULL_ACTIVE_TILES, it)
                        },
                    )
                    InsetDivider()
                    SettingSubSwitchRow(
                        title = stringResource(R.string.pref_aosp_qs_hide_build_title),
                        summary = stringResource(R.string.pref_aosp_qs_hide_build_summary),
                        checked = aospQsHideBuild,
                        onCheckedChange = {
                            aospQsHideBuild = it
                            AppPrefStore.setBool(context, PrefKeys.AOSP_QS_HIDE_BUILD_TEXT, it)
                        },
                    )
                }
            }
        }
        item(key = "pnl_aosp_notif_cards", contentType = "expandable_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.Outlined.ViewAgenda,
                    title = stringResource(R.string.pref_aosp_notif_cards_title),
                    summary = stringResource(R.string.pref_aosp_notif_cards_summary),
                    checked = aospNotifCards,
                    onCheckedChange = {
                        aospNotifCards = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_NOTIFICATION_CARDS, it)
                    },
                )
                InlineExpandedPanel(visible = aospNotifCards) {
                    InsetDivider()
                    SettingSubSwitchRow(
                        title = stringResource(R.string.pref_aosp_lock_notif_title),
                        summary = stringResource(R.string.pref_aosp_lock_notif_summary),
                        checked = aospLockNotifCards,
                        onCheckedChange = {
                            aospLockNotifCards = it
                            AppPrefStore.setBool(context, PrefKeys.AOSP_LOCKSCREEN_NOTIFICATION_CARDS, it)
                        },
                    )
                    InsetDivider()
                    SettingSubSwitchRow(
                        title = stringResource(R.string.pref_aosp_expand_pill_title),
                        summary = stringResource(R.string.pref_aosp_expand_pill_summary),
                        checked = aospExpandPill,
                        onCheckedChange = {
                            aospExpandPill = it
                            AppPrefStore.setBool(context, PrefKeys.AOSP_NOTIFICATION_EXPAND_PILL, it)
                        },
                    )
                    InsetDivider()
                    SettingSubSwitchRow(
                        title = stringResource(R.string.pref_aosp_notif_channels_title),
                        summary = stringResource(R.string.pref_aosp_notif_channels_summary),
                        checked = aospNotifChannels,
                        onCheckedChange = {
                            aospNotifChannels = it
                            AppPrefStore.setBool(context, PrefKeys.AOSP_NOTIFICATION_CHANNELS, it)
                        },
                    )
                }
            }
        }
        item(key = "pnl_volume", contentType = "expandable_row") {
            SegmentedItem(SegmentPosition.Middle) {
                SettingSwitchRow(
                    icon = Icons.AutoMirrored.Outlined.VolumeUp,
                    title = stringResource(R.string.pref_volume_panel_title),
                    summary = stringResource(R.string.pref_volume_panel_summary),
                    checked = volume,
                    onCheckedChange = {
                        volume = it
                        AppPrefStore.setBool(context, PrefKeys.AOSP_VOLUME, it)
                    },
                )
                InlineExpandedPanel(visible = volume) {
                    InsetDivider()
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 20.dp, end = 16.dp, top = 12.dp, bottom = 2.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = stringResource(R.string.pref_volume_scale_title),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = "$volumeScale%",
                                style = MaterialTheme.typography.labelLarge.copy(fontFeatureSettings = "tnum"),
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold,
                            )
                        }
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
                    SettingSubSwitchRow(
                        title = stringResource(R.string.pref_volume_hide_qs_title),
                        summary = stringResource(R.string.pref_volume_hide_qs_summary),
                        checked = volumeHideQs,
                        onCheckedChange = {
                            volumeHideQs = it
                            AppPrefStore.setBool(context, PrefKeys.AOSP_VOLUME_HIDE_IN_QS, it)
                        },
                    )
                }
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
        item(key = "pnl_bubbles", contentType = "switch_row") {
            SegmentedItem(SegmentPosition.Middle) {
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
                    icon = Icons.Outlined.DashboardCustomize,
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

        // Section 3: Charging Feedback
        item(key = "hdr_charging", contentType = "header") {
            Box(modifier = Modifier.padding(top = 15.dp)) {
                SectionHeader(
                    title = stringResource(R.string.section_charging_feedback),
                    activeCount = chargingCount,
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
                        IconButton(
                            onClick = { playChargingPreview(context) },
                            modifier = Modifier.size(UiTokens.TouchTargetMin),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.PlayCircleOutline,
                                contentDescription = stringResource(R.string.action_preview_charging_sound),
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp),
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
}
