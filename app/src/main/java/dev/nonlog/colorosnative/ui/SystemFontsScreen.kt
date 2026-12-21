package dev.nonlog.colorosnative.ui

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Block
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.UploadFile
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.nonlog.colorosnative.R
import dev.nonlog.colorosnative.font.SystemFontHooks
import dev.nonlog.colorosnative.font.SystemFontKsuModule
import dev.nonlog.colorosnative.font.SystemFontMounts
import dev.nonlog.colorosnative.font.SystemFontStore
import dev.nonlog.colorosnative.font.setBool
import dev.nonlog.colorosnative.font.settingsPrefs
import dev.nonlog.colorosnative.xposed.AppPrefStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.CardDefaults
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.LinearProgressIndicator
import top.yukonga.miuix.kmp.basic.ScrollBehavior
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.TextField
import top.yukonga.miuix.kmp.overlay.OverlayBottomSheet
import top.yukonga.miuix.kmp.overlay.OverlayDialog
import top.yukonga.miuix.kmp.squircle.squircleSurface
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.utils.overScrollVertical
import java.util.Locale

private const val SLOT_ZH_LATIN = "zh_latin_combined"

@Composable
internal fun SystemFontsScreen(
    padding: PaddingValues,
    scrollBehavior: ScrollBehavior,
    serviceState: AppPrefStore.ServiceState,
    onFontApplied: (String) -> Unit,
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val prefs = remember { context.settingsPrefs() }

    var disableReplacement by remember { mutableStateOf(prefs.getBoolean(SystemFontHooks.DISABLE_REPLACEMENT, false)) }
    var webViewMountEnabled by remember { mutableStateOf(prefs.getBoolean(SystemFontMounts.ENABLED, false)) }
    var webViewMountPackages by remember { mutableStateOf<List<String>>(emptyList()) }
    var showWebViewPackagesDialog by remember { mutableStateOf(false) }
    var ksuDirMountEnabled by remember { mutableStateOf(SystemFontKsuModule.isEnabled(context)) }

    LaunchedEffect(Unit) {
        webViewMountPackages = withContext(Dispatchers.IO) {
            SystemFontMounts.applications(context).sorted()
        }
    }
    var zhChoice by remember { mutableIntStateOf(prefs.getInt(SystemFontHooks.ZH, 0)) }
    var latinChoice by remember { mutableIntStateOf(prefs.getInt(SystemFontHooks.LATIN, 0)) }
    var monoChoice by remember { mutableIntStateOf(prefs.getInt(SystemFontHooks.MONO, -1)) }
    var emojiChoice by remember { mutableIntStateOf(prefs.getInt(SystemFontHooks.EMOJI, SystemFontHooks.DEFAULT_EMOJI)) }

    var zhCustomLabel by remember { mutableStateOf(SystemFontStore.customLabel(context, SystemFontHooks.ZH)) }
    var latinCustomLabel by remember { mutableStateOf(SystemFontStore.customLabel(context, SystemFontHooks.LATIN)) }
    var monoCustomLabel by remember { mutableStateOf(SystemFontStore.customLabel(context, SystemFontHooks.MONO)) }
    var emojiCustomLabel by remember { mutableStateOf(SystemFontStore.customLabel(context, SystemFontHooks.EMOJI)) }

    var activeSlotDialog by remember { mutableStateOf<String?>(null) }
    var pendingImportSlot by remember { mutableStateOf<String?>(null) }
    var progress by remember { mutableStateOf<SystemFontStore.Progress?>(null) }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        val slot = pendingImportSlot ?: return@rememberLauncherForActivityResult
        pendingImportSlot = null
        if (uri == null) return@rememberLauncherForActivityResult
        scope.launch {
            val res = runCatching {
                withContext(Dispatchers.IO) {
                    SystemFontStore.enqueue {
                        if (slot == SLOT_ZH_LATIN) {
                            SystemFontStore.importZhLatin(context, uri) { p -> progress = p }
                        } else {
                            SystemFontStore.import(context, slot, uri) { p -> progress = p }
                        }
                    }.await()
                }
            }
            progress = null
            res.onSuccess {
                if (slot == SLOT_ZH_LATIN) {
                    zhChoice = SystemFontStore.customIndex(SystemFontHooks.ZH)
                    latinChoice = SystemFontStore.customIndex(SystemFontHooks.LATIN)
                    zhCustomLabel = SystemFontStore.customLabel(context, SystemFontHooks.ZH)
                    latinCustomLabel = SystemFontStore.customLabel(context, SystemFontHooks.LATIN)
                    onFontApplied(context.getString(R.string.snackbar_font_unified_applied))
                } else {
                    val customIdx = SystemFontStore.customIndex(slot)
                    when (slot) {
                        SystemFontHooks.ZH -> {
                            zhChoice = customIdx
                            zhCustomLabel = SystemFontStore.customLabel(context, slot)
                        }
                        SystemFontHooks.LATIN -> {
                            latinChoice = customIdx
                            latinCustomLabel = SystemFontStore.customLabel(context, slot)
                        }
                        SystemFontHooks.MONO -> {
                            monoChoice = customIdx
                            monoCustomLabel = SystemFontStore.customLabel(context, slot)
                        }
                        SystemFontHooks.EMOJI -> {
                            emojiChoice = customIdx
                            emojiCustomLabel = SystemFontStore.customLabel(context, slot)
                        }
                    }
                    onFontApplied(context.getString(R.string.snackbar_font_imported))
                }
            }.onFailure {
                Toast.makeText(
                    context,
                    context.getString(R.string.toast_font_import_failed, it.message ?: ""),
                    Toast.LENGTH_LONG,
                ).show()
            }
        }
    }

    fun launchPicker(slot: String) {
        pendingImportSlot = slot
        picker.launch(arrayOf("font/*", "application/octet-stream", "*/*"))
    }

    fun applySelection(slot: String, value: Int) {
        if (value == SystemFontStore.customIndex(slot)) {
            launchPicker(slot)
            return
        }
        scope.launch {
            val res = runCatching {
                withContext(Dispatchers.IO) {
                    SystemFontStore.enqueue {
                        SystemFontStore.select(context, slot, value) { p -> progress = p }
                    }.await()
                }
            }
            progress = null
            res.onSuccess {
                when (slot) {
                    SystemFontHooks.ZH -> zhChoice = value
                    SystemFontHooks.LATIN -> latinChoice = value
                    SystemFontHooks.MONO -> monoChoice = value
                    SystemFontHooks.EMOJI -> emojiChoice = value
                }
                onFontApplied(context.getString(R.string.snackbar_font_updated))
            }.onFailure {
                Toast.makeText(
                    context,
                    context.getString(R.string.toast_font_apply_failed, it.message ?: ""),
                    Toast.LENGTH_LONG,
                ).show()
            }
        }
    }

    val optOppoDefault = stringResource(R.string.font_opt_oppo_default)
    val optNotoCjk = stringResource(R.string.font_opt_noto_cjk)
    val optSystemDefault = stringResource(R.string.font_opt_system_default)
    val optCustomImport = stringResource(R.string.font_opt_custom_import)
    val optCustomImportTtf = stringResource(R.string.font_opt_custom_import_ttf)
    val labelCustomFallback = stringResource(R.string.font_label_custom)

    val zhOptions = listOf(0 to optOppoDefault, 1 to optNotoCjk, 2 to optCustomImport)
    val latinOptions = listOf(0 to optOppoDefault, 5 to "Google Sans Flex", 1 to "Inter", 2 to "Manrope", 4 to "Figtree", 3 to optCustomImport)
    val monoOptions = listOf(-1 to optSystemDefault, 0 to "Maple Mono", 1 to "JetBrains Mono", 2 to "Fira Code", 3 to "Cascadia Code", 4 to optCustomImport)
    val emojiOptions = listOf(0 to optSystemDefault, 1 to "Apple Emoji", 2 to "Twemoji", 3 to "Noto Color Emoji", 4 to "Fluent Emoji 3D", SystemFontHooks.CUSTOM_EMOJI to optCustomImportTtf)

    fun formatCurrent(slot: String, choice: Int, options: List<Pair<Int, String>>, customLabel: String?): String {
        if (choice == SystemFontStore.customIndex(slot)) {
            return if (!customLabel.isNullOrBlank()) {
                context.getString(R.string.font_label_custom_named, customLabel)
            } else {
                labelCustomFallback
            }
        }
        return options.firstOrNull { it.first == choice }?.second ?: labelCustomFallback
    }

    val isUnifiedCustomActive =
        zhChoice == SystemFontStore.customIndex(SystemFontHooks.ZH) &&
            latinChoice == SystemFontStore.customIndex(SystemFontHooks.LATIN) &&
            !zhCustomLabel.isNullOrBlank() &&
            zhCustomLabel == latinCustomLabel

    val webViewLiveSummary = if (webViewMountEnabled) {
        stringResource(R.string.pref_webview_mount_live, webViewMountPackages.size)
    } else {
        stringResource(R.string.pref_webview_mount_summary)
    }

    val layoutDir = LocalLayoutDirection.current
    val listContentPadding = PaddingValues(
        start = padding.calculateLeftPadding(layoutDir) + UiTokens.ScreenHorizontalPadding,
        top = padding.calculateTopPadding() + 8.dp,
        end = padding.calculateRightPadding(layoutDir) + UiTokens.ScreenHorizontalPadding,
        bottom = padding.calculateBottomPadding() + 24.dp,
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection)
            .overScrollVertical(),
        contentPadding = listContentPadding,
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        if (serviceState == AppPrefStore.ServiceState.INACTIVE) {
            item(key = "disconnected_warning") {
                DisconnectedWarningBanner()
            }
        }

        // Live Typography Specimen Hero Card
        item(key = "typography_specimen") {
            Card(
                modifier = Modifier.fillMaxWidth(),
                cornerRadius = UiTokens.HeroCardRadius,
                insideMargin = PaddingValues(16.dp),
                colors = CardDefaults.defaultColors(
                    color = cardSurfaceColor(),
                    contentColor = MiuixTheme.colorScheme.onSurfaceContainer,
                ),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(
                        modifier = Modifier
                            .squircleSurface(
                                color = MiuixTheme.colorScheme.secondaryContainer,
                                cornerRadius = 9.dp,
                            )
                            .padding(horizontal = 10.dp, vertical = 3.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.font_specimen_badge),
                            style = MiuixTheme.textStyles.footnote2,
                            fontWeight = FontWeight.Bold,
                            color = MiuixTheme.colorScheme.primary,
                        )
                    }
                    Text(
                        text = stringResource(R.string.font_specimen_headline),
                        style = MiuixTheme.textStyles.title3,
                        fontWeight = FontWeight.Bold,
                        color = MiuixTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = stringResource(R.string.font_specimen_body),
                        style = MiuixTheme.textStyles.body1.copy(fontFeatureSettings = "tnum"),
                        color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .squircleSurface(
                                color = MiuixTheme.colorScheme.secondaryContainer,
                                cornerRadius = 12.dp,
                            )
                            .padding(horizontal = 12.dp, vertical = 9.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.font_specimen_mono),
                            style = MiuixTheme.textStyles.footnote1.copy(
                                fontFamily = FontFamily.Monospace,
                                fontFeatureSettings = "tnum",
                            ),
                            color = MiuixTheme.colorScheme.primary,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }

        // 2x2 Bento Font Slots
        item(key = "font_slots_bento") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val customSlotCount = listOf(
                    zhChoice != 0,
                    latinChoice != 0,
                    monoChoice != -1,
                    emojiChoice != 0,
                ).count { it }
                SectionHeader(
                    title = stringResource(R.string.section_font_slots),
                    activeCount = customSlotCount,
                    totalCount = 4,
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    FontSlotTile(
                        glyph = "汉",
                        title = stringResource(R.string.font_slot_zh),
                        currentValue = formatCurrent(SystemFontHooks.ZH, zhChoice, zhOptions, zhCustomLabel),
                        isCustom = zhChoice != 0,
                        onClick = { activeSlotDialog = SystemFontHooks.ZH },
                        modifier = Modifier.weight(1f),
                    )
                    FontSlotTile(
                        glyph = "Aa",
                        title = stringResource(R.string.font_slot_latin),
                        currentValue = formatCurrent(SystemFontHooks.LATIN, latinChoice, latinOptions, latinCustomLabel),
                        isCustom = latinChoice != 0,
                        onClick = { activeSlotDialog = SystemFontHooks.LATIN },
                        modifier = Modifier.weight(1f),
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    FontSlotTile(
                        glyph = "{ }",
                        title = stringResource(R.string.font_slot_mono),
                        currentValue = formatCurrent(SystemFontHooks.MONO, monoChoice, monoOptions, monoCustomLabel),
                        isCustom = monoChoice != -1,
                        onClick = { activeSlotDialog = SystemFontHooks.MONO },
                        modifier = Modifier.weight(1f),
                    )
                    FontSlotTile(
                        glyph = "☺",
                        title = stringResource(R.string.font_slot_emoji),
                        currentValue = formatCurrent(SystemFontHooks.EMOJI, emojiChoice, emojiOptions, emojiCustomLabel),
                        isCustom = emojiChoice != 0,
                        onClick = { activeSlotDialog = SystemFontHooks.EMOJI },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        // Unified CJK + Latin Import Card
        item(key = "unified_import") {
            Column {
                SectionHeader(title = stringResource(R.string.section_unified_font))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    cornerRadius = UiTokens.HeroCardRadius,
                    insideMargin = PaddingValues(16.dp),
                    colors = CardDefaults.defaultColors(
                        color = MiuixTheme.colorScheme.secondaryContainer,
                        contentColor = MiuixTheme.colorScheme.onSecondaryContainer,
                    ),
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .squircleSurface(
                                        color = MiuixTheme.colorScheme.primary,
                                        cornerRadius = 12.dp,
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.AutoAwesome,
                                    contentDescription = null,
                                    tint = MiuixTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                            Spacer(Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stringResource(R.string.unified_font_title),
                                    style = MiuixTheme.textStyles.headline1,
                                    fontWeight = FontWeight.Bold,
                                    color = MiuixTheme.colorScheme.onSecondaryContainer,
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    text = stringResource(R.string.unified_font_summary),
                                    style = MiuixTheme.textStyles.body2,
                                    color = MiuixTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.78f),
                                )
                            }
                        }
                        if (isUnifiedCustomActive) {
                            Spacer(Modifier.height(10.dp))
                            Box(
                                modifier = Modifier
                                    .squircleSurface(
                                        color = MiuixTheme.colorScheme.surfaceContainer.copy(alpha = 0.88f),
                                        cornerRadius = 10.dp,
                                    )
                                    .padding(horizontal = 10.dp, vertical = 5.dp),
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Outlined.Check,
                                        contentDescription = null,
                                        tint = MiuixTheme.colorScheme.primary,
                                        modifier = Modifier.size(15.dp),
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        text = stringResource(R.string.unified_font_active, zhCustomLabel ?: ""),
                                        style = MiuixTheme.textStyles.footnote1,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MiuixTheme.colorScheme.primary,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                            }
                        }
                        Spacer(Modifier.height(14.dp))
                        Button(
                            onClick = { launchPicker(SLOT_ZH_LATIN) },
                            cornerRadius = 14.dp,
                            minHeight = 46.dp,
                            colors = ButtonDefaults.buttonColorsPrimary(),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.UploadFile,
                                contentDescription = null,
                                tint = MiuixTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.unified_font_button),
                                style = MiuixTheme.textStyles.button,
                                fontWeight = FontWeight.SemiBold,
                                color = MiuixTheme.colorScheme.onPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            }
        }

        // Compatibility & Mounts
        item(key = "oem_override") {
            val mountActiveCount = listOf(disableReplacement, webViewMountEnabled, ksuDirMountEnabled).count { it }
            Column {
                SectionHeader(
                    title = stringResource(R.string.section_font_override),
                    activeCount = mountActiveCount,
                    totalCount = 3,
                )
                MiuixCardGroup {
                    SettingSwitchRow(
                        icon = Icons.Outlined.Block,
                        title = stringResource(R.string.pref_disable_oem_font_title),
                        summary = stringResource(R.string.pref_disable_oem_font_summary),
                        checked = disableReplacement,
                        onCheckedChange = {
                            disableReplacement = it
                            setBool(context, SystemFontHooks.DISABLE_REPLACEMENT, it)
                            scope.launch(Dispatchers.IO) {
                                runCatching { SystemFontStore.syncReplacementSettings(context) }
                            }
                        },
                    )
                    InsetDivider()
                    SettingTwoTargetRow(
                        icon = Icons.Outlined.Language,
                        title = stringResource(R.string.pref_webview_mount_title),
                        summary = webViewLiveSummary,
                        checked = webViewMountEnabled,
                        onOpenDetails = { showWebViewPackagesDialog = true },
                        onCheckedChange = { enabled ->
                            webViewMountEnabled = enabled
                            scope.launch {
                                val res = runCatching {
                                    withContext(Dispatchers.IO) {
                                        SystemFontMounts.setEnabled(context, enabled)
                                    }
                                }
                                res.onSuccess {
                                    onFontApplied(
                                        context.getString(
                                            if (enabled) R.string.snackbar_webview_mount_enabled
                                            else R.string.snackbar_webview_mount_disabled,
                                        ),
                                    )
                                }.onFailure {
                                    webViewMountEnabled = !enabled
                                    Toast.makeText(
                                        context,
                                        it.message ?: context.getString(R.string.toast_root_failed),
                                        Toast.LENGTH_LONG,
                                    ).show()
                                }
                            }
                        },
                    )
                    InsetDivider()
                    SettingSwitchRow(
                        icon = Icons.Outlined.FolderOpen,
                        title = stringResource(R.string.pref_ksu_dir_mount_title),
                        summary = stringResource(R.string.pref_ksu_dir_mount_summary),
                        checked = ksuDirMountEnabled,
                        onCheckedChange = { enabled ->
                            ksuDirMountEnabled = enabled
                            scope.launch {
                                val res = runCatching {
                                    withContext(Dispatchers.IO) {
                                        SystemFontKsuModule.setEnabled(context, enabled)
                                    }
                                }
                                res.onSuccess { count ->
                                    val msg = when {
                                        !enabled -> context.getString(R.string.snackbar_ksu_mount_removed)
                                        count > 0 -> context.getString(R.string.snackbar_ksu_mount_synced, count)
                                        else -> context.getString(R.string.snackbar_ksu_mount_empty)
                                    }
                                    onFontApplied(msg)
                                }.onFailure {
                                    ksuDirMountEnabled = !enabled
                                    Toast.makeText(
                                        context,
                                        it.message ?: context.getString(R.string.toast_root_failed),
                                        Toast.LENGTH_LONG,
                                    ).show()
                                }
                            }
                        },
                    )
                }
            }
        }
    }

    // Font Slot Picker BottomSheet (Miuix)
    OverlayBottomSheet(
        show = activeSlotDialog != null,
        title = activeSlotDialog?.let { slot ->
            stringResource(
                when (slot) {
                    SystemFontHooks.ZH -> R.string.font_picker_zh
                    SystemFontHooks.LATIN -> R.string.font_picker_latin
                    SystemFontHooks.MONO -> R.string.font_picker_mono
                    else -> R.string.font_picker_emoji
                }
            )
        },
        onDismissRequest = { activeSlotDialog = null },
    ) {
        val slot = activeSlotDialog ?: return@OverlayBottomSheet
        val (options, current) = when (slot) {
            SystemFontHooks.ZH -> zhOptions to zhChoice
            SystemFontHooks.LATIN -> latinOptions to latinChoice
            SystemFontHooks.MONO -> monoOptions to monoChoice
            else -> emojiOptions to emojiChoice
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            options.forEach { (id, label) ->
                val selected = current == id
                val rowBg = if (selected) {
                    MiuixTheme.colorScheme.secondaryContainer
                } else {
                    MiuixTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f)
                }
                val rowFg = if (selected) {
                    MiuixTheme.colorScheme.primary
                } else {
                    MiuixTheme.colorScheme.onSurface
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 52.dp)
                        .squircleSurface(color = rowBg, cornerRadius = 14.dp)
                        .clickable(role = Role.RadioButton) {
                            activeSlotDialog = null
                            applySelection(slot, id)
                        }
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = label,
                        style = MiuixTheme.textStyles.headline1,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                        color = rowFg,
                        modifier = Modifier.weight(1f),
                    )
                    if (selected) {
                        Icon(
                            imageVector = Icons.Outlined.Check,
                            contentDescription = null,
                            tint = rowFg,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }
        }
    }

    // WebView Packages Dialog (Miuix OverlayDialog)
    OverlayDialog(
        show = showWebViewPackagesDialog,
        title = stringResource(R.string.dialog_webview_packages_title),
        summary = stringResource(R.string.dialog_webview_packages_hint),
        onDismissRequest = { showWebViewPackagesDialog = false },
    ) {
        var draftText by remember(webViewMountPackages, showWebViewPackagesDialog) {
            mutableStateOf(webViewMountPackages.joinToString("\n"))
        }
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            TextField(
                value = draftText,
                onValueChange = { draftText = it },
                minLines = 3,
                maxLines = 7,
                modifier = Modifier.fillMaxWidth(),
            )
            TextButton(
                text = stringResource(R.string.action_reset_defaults),
                onClick = {
                    draftText = SystemFontMounts.defaultApplications(context).sorted().joinToString("\n")
                },
                minHeight = 40.dp,
                modifier = Modifier.fillMaxWidth(),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                TextButton(
                    text = stringResource(R.string.action_cancel),
                    onClick = { showWebViewPackagesDialog = false },
                    minHeight = 46.dp,
                    modifier = Modifier.weight(1f),
                )
                TextButton(
                    text = stringResource(R.string.action_save),
                    onClick = {
                        val parsed = draftText.split('\n', ',', ';', ' ')
                            .map { it.trim() }
                            .filter { it.matches(Regex("[A-Za-z0-9_]+(\\.[A-Za-z0-9_]+)+")) }
                            .toSet()
                        SystemFontMounts.setApplications(context, parsed)
                        webViewMountPackages = SystemFontMounts.applications(context).sorted()
                        showWebViewPackagesDialog = false
                        onFontApplied(context.getString(R.string.snackbar_webview_targets_saved, webViewMountPackages.size))
                    },
                    colors = ButtonDefaults.textButtonColorsPrimary(),
                    minHeight = 46.dp,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }

    // Font Apply Progress Dialog (Miuix OverlayDialog)
    OverlayDialog(
        show = progress != null,
        title = progress?.let { stringResource(it.stage) },
        onDismissRequest = {},
    ) {
        val p = progress ?: return@OverlayDialog
        Column {
            if (p.total > 0) {
                val fraction = (p.completed.toFloat() / p.total.toFloat()).coerceIn(0f, 1f)
                LinearProgressIndicator(
                    progress = fraction,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = String.format(
                        Locale.US,
                        "%.1f MB / %.1f MB (%.0f%%)",
                        p.completed / 1048576.0,
                        p.total / 1048576.0,
                        fraction * 100f,
                    ),
                    style = MiuixTheme.textStyles.footnote1.copy(fontFeatureSettings = "tnum"),
                    color = MiuixTheme.colorScheme.primary,
                )
            } else {
                LinearProgressIndicator(
                    progress = null,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            p.detail?.let {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = it,
                    style = MiuixTheme.textStyles.body2,
                    color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
