package dev.nonlog.colorosnative.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.nonlog.colorosnative.R
import dev.nonlog.colorosnative.xposed.AppPrefStore
import top.yukonga.miuix.kmp.basic.Button
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.CardDefaults
import top.yukonga.miuix.kmp.basic.HorizontalDivider
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Switch
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.VerticalDivider
import top.yukonga.miuix.kmp.squircle.squircleSurface
import top.yukonga.miuix.kmp.theme.MiuixTheme

@Composable
internal fun VersionPill(versionName: String) {
    Box(
        modifier = Modifier
            .squircleSurface(
                color = MiuixTheme.colorScheme.secondaryContainer,
                cornerRadius = 10.dp,
            )
            .padding(horizontal = 8.dp, vertical = 3.dp),
    ) {
        Text(
            text = "v$versionName",
            style = MiuixTheme.textStyles.footnote2.copy(fontFeatureSettings = "tnum"),
            fontWeight = FontWeight.SemiBold,
            color = MiuixTheme.colorScheme.onSecondaryContainer,
            maxLines = 1,
            softWrap = false,
        )
    }
}

@Composable
internal fun DisconnectedWarningBanner() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = UiTokens.HeroCardRadius,
        insideMargin = PaddingValues(16.dp),
        colors = CardDefaults.defaultColors(
            color = MiuixTheme.colorScheme.errorContainer,
            contentColor = MiuixTheme.colorScheme.onErrorContainer,
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .squircleSurface(
                        color = MiuixTheme.colorScheme.error,
                        cornerRadius = 13.dp,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Outlined.ErrorOutline,
                    contentDescription = null,
                    tint = MiuixTheme.colorScheme.onError,
                    modifier = Modifier.size(22.dp),
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.status_inactive_title),
                    style = MiuixTheme.textStyles.headline1,
                    fontWeight = FontWeight.SemiBold,
                    color = MiuixTheme.colorScheme.onErrorContainer,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = stringResource(R.string.status_inactive_subtitle),
                    style = MiuixTheme.textStyles.body2,
                    color = MiuixTheme.colorScheme.onErrorContainer.copy(alpha = 0.85f),
                )
            }
        }
    }
}

@Composable
internal fun RuntimeStatusHeroCard(
    serviceState: AppPrefStore.ServiceState,
    enabledCount: Int,
    totalCount: Int,
    onRestartSystemUi: () -> Unit,
    onSoftReboot: () -> Unit,
) {
    if (serviceState == AppPrefStore.ServiceState.INACTIVE) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            DisconnectedWarningBanner()
            QuickActionRow(
                onRestartSystemUi = onRestartSystemUi,
                onSoftReboot = onSoftReboot,
                inPrimaryHero = false,
            )
        }
        return
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        cornerRadius = UiTokens.HeroCardRadius,
        insideMargin = PaddingValues(16.dp),
        colors = CardDefaults.defaultColors(
            color = MiuixTheme.colorScheme.secondaryContainer,
            contentColor = MiuixTheme.colorScheme.onSecondaryContainer,
        ),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .squircleSurface(
                            color = MiuixTheme.colorScheme.primary,
                            cornerRadius = 14.dp,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = MiuixTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(24.dp),
                    )
                }
                Spacer(Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.status_active_title),
                        style = MiuixTheme.textStyles.title4,
                        fontWeight = FontWeight.Bold,
                        color = MiuixTheme.colorScheme.onSecondaryContainer,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = stringResource(R.string.status_active_subtitle, enabledCount, totalCount),
                        style = MiuixTheme.textStyles.body2.copy(fontFeatureSettings = "tnum"),
                        color = MiuixTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.78f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            QuickActionRow(
                onRestartSystemUi = onRestartSystemUi,
                onSoftReboot = onSoftReboot,
                inPrimaryHero = true,
            )
        }
    }
}

@Composable
private fun QuickActionRow(
    onRestartSystemUi: () -> Unit,
    onSoftReboot: () -> Unit,
    inPrimaryHero: Boolean,
) {
    val btnBg = if (inPrimaryHero) {
        MiuixTheme.colorScheme.surfaceContainer.copy(alpha = 0.88f)
    } else {
        MiuixTheme.colorScheme.surfaceContainer
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Button(
            onClick = onRestartSystemUi,
            cornerRadius = 13.dp,
            minHeight = 42.dp,
            insideMargin = PaddingValues(horizontal = 8.dp, vertical = 9.dp),
            colors = ButtonDefaults.buttonColors(
                color = btnBg,
                contentColor = MiuixTheme.colorScheme.primary,
            ),
            modifier = Modifier.weight(1.15f),
        ) {
            Icon(
                imageVector = Icons.Outlined.Refresh,
                contentDescription = null,
                tint = MiuixTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp),
            )
            Spacer(Modifier.width(5.dp))
            Text(
                text = stringResource(R.string.action_restart_systemui_short),
                style = MiuixTheme.textStyles.body2.copy(fontSize = 13.sp),
                fontWeight = FontWeight.SemiBold,
                color = MiuixTheme.colorScheme.primary,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Button(
            onClick = onSoftReboot,
            cornerRadius = 13.dp,
            minHeight = 42.dp,
            insideMargin = PaddingValues(horizontal = 8.dp, vertical = 9.dp),
            colors = ButtonDefaults.buttonColors(
                color = btnBg,
                contentColor = MiuixTheme.colorScheme.onSurface,
            ),
            modifier = Modifier.weight(0.85f),
        ) {
            Icon(
                imageVector = Icons.Outlined.RestartAlt,
                contentDescription = null,
                tint = MiuixTheme.colorScheme.onSurface,
                modifier = Modifier.size(16.dp),
            )
            Spacer(Modifier.width(5.dp))
            Text(
                text = stringResource(R.string.action_soft_reboot_short),
                style = MiuixTheme.textStyles.body2.copy(fontSize = 13.sp),
                fontWeight = FontWeight.SemiBold,
                color = MiuixTheme.colorScheme.onSurface,
                maxLines = 1,
                softWrap = false,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
internal fun SectionHeader(
    title: String,
    activeCount: Int? = null,
    totalCount: Int? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 4.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SmallTitle(
            text = title,
            textColor = MiuixTheme.colorScheme.onSurfaceVariantSummary,
            insideMargin = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
        )
        if (activeCount != null && totalCount != null) {
            Box(
                modifier = Modifier
                    .padding(end = 8.dp)
                    .squircleSurface(
                        color = MiuixTheme.colorScheme.secondaryContainer,
                        cornerRadius = 8.dp,
                    )
                    .padding(horizontal = 8.dp, vertical = 2.dp),
            ) {
                Text(
                    text = stringResource(R.string.status_enabled_count, activeCount, totalCount),
                    style = MiuixTheme.textStyles.footnote2.copy(fontFeatureSettings = "tnum"),
                    fontWeight = FontWeight.SemiBold,
                    color = MiuixTheme.colorScheme.onSecondaryContainer,
                )
            }
        }
    }
}

@Composable
internal fun MiuixCardGroup(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = UiTokens.CardRadius,
        insideMargin = PaddingValues(0.dp),
        colors = CardDefaults.defaultColors(
            color = cardSurfaceColor(),
            contentColor = MiuixTheme.colorScheme.onSurfaceContainer,
        ),
        content = content,
    )
}

@Composable
internal fun InsetDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = 66.dp, end = 16.dp),
        color = MiuixTheme.colorScheme.dividerLine,
    )
}

@Composable
private fun LeadingIconBadge(
    icon: ImageVector,
    active: Boolean,
) {
    val badgeBg by animateColorAsState(
        targetValue = if (active) {
            MiuixTheme.colorScheme.secondaryContainer
        } else {
            MiuixTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
        },
        animationSpec = tween(180),
        label = "miuixIconBg",
    )
    val iconTint by animateColorAsState(
        targetValue = if (active) {
            MiuixTheme.colorScheme.primary
        } else {
            MiuixTheme.colorScheme.onSurfaceVariantSummary
        },
        animationSpec = tween(180),
        label = "miuixIconTint",
    )

    Box(
        modifier = Modifier
            .size(UiTokens.IconBoxSize)
            .squircleSurface(color = badgeBg, cornerRadius = UiTokens.IconBoxRadius),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(UiTokens.IconSize),
        )
    }
}

@Composable
internal fun SettingSwitchRow(
    icon: ImageVector,
    title: String,
    summary: String,
    checked: Boolean,
    trailingAction: (@Composable () -> Unit)? = null,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 64.dp)
            .clickable(role = Role.Switch) { onCheckedChange(!checked) }
            .semantics(mergeDescendants = true) {}
            .padding(horizontal = UiTokens.RowHorizontalPadding, vertical = UiTokens.RowVerticalPadding),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LeadingIconBadge(icon = icon, active = checked)
        Spacer(Modifier.width(14.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp),
        ) {
            Text(
                text = title,
                style = MiuixTheme.textStyles.headline1,
                fontWeight = FontWeight.Medium,
                color = MiuixTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = summary,
                style = MiuixTheme.textStyles.body2,
                color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
            )
        }
        if (trailingAction != null) {
            trailingAction()
            Spacer(Modifier.width(8.dp))
        }
        Switch(
            checked = checked,
            onCheckedChange = null,
        )
    }
}

@Composable
internal fun SettingTwoTargetRow(
    icon: ImageVector,
    title: String,
    summary: String,
    checked: Boolean,
    onOpenDetails: () -> Unit,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 64.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .clickable(role = Role.Button, onClick = onOpenDetails)
                .padding(start = UiTokens.RowHorizontalPadding, top = UiTokens.RowVerticalPadding, bottom = UiTokens.RowVerticalPadding, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LeadingIconBadge(icon = icon, active = checked)
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MiuixTheme.textStyles.headline1,
                    fontWeight = FontWeight.Medium,
                    color = MiuixTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = summary,
                    style = MiuixTheme.textStyles.body2,
                    color = if (checked) {
                        MiuixTheme.colorScheme.primary
                    } else {
                        MiuixTheme.colorScheme.onSurfaceVariantSummary
                    },
                )
            }
            Spacer(Modifier.width(4.dp))
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = MiuixTheme.colorScheme.onSurfaceVariantActions,
                modifier = Modifier.size(18.dp),
            )
        }
        VerticalDivider(
            modifier = Modifier.height(26.dp),
            color = MiuixTheme.colorScheme.dividerLine,
        )
        Box(
            modifier = Modifier
                .clickable(role = Role.Switch) { onCheckedChange(!checked) }
                .padding(horizontal = 14.dp, vertical = 14.dp),
            contentAlignment = Alignment.Center,
        ) {
            Switch(
                checked = checked,
                onCheckedChange = null,
            )
        }
    }
}

@Composable
internal fun SheetHeaderBlock(
    icon: ImageVector,
    title: String,
    subtitle: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .squircleSurface(
                    color = MiuixTheme.colorScheme.secondaryContainer,
                    cornerRadius = 13.dp,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MiuixTheme.colorScheme.primary,
                modifier = Modifier.size(21.dp),
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MiuixTheme.textStyles.title4,
                fontWeight = FontWeight.Bold,
                color = MiuixTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MiuixTheme.textStyles.body2,
                color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
            )
        }
    }
}

@Composable
internal fun SheetSwitchRow(
    title: String,
    summary: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 60.dp)
            .clickable(role = Role.Switch) { onCheckedChange(!checked) }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 12.dp),
        ) {
            Text(
                text = title,
                style = MiuixTheme.textStyles.headline1,
                fontWeight = FontWeight.Medium,
                color = MiuixTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = summary,
                style = MiuixTheme.textStyles.body2,
                color = MiuixTheme.colorScheme.onSurfaceVariantSummary,
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = null,
        )
    }
}

@Composable
internal fun FontSlotTile(
    glyph: String,
    title: String,
    currentValue: String,
    isCustom: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val badgeBg = if (isCustom) {
        MiuixTheme.colorScheme.secondaryContainer
    } else {
        MiuixTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
    }
    val glyphColor = if (isCustom) {
        MiuixTheme.colorScheme.primary
    } else {
        MiuixTheme.colorScheme.onSurfaceVariantSummary
    }

    Card(
        modifier = modifier
            .defaultMinSize(minHeight = 128.dp),
        cornerRadius = UiTokens.BentoCardRadius,
        insideMargin = PaddingValues(15.dp),
        colors = CardDefaults.defaultColors(
            color = cardSurfaceColor(),
            contentColor = MiuixTheme.colorScheme.onSurfaceContainer,
        ),
        onClick = onClick,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .squircleSurface(color = badgeBg, cornerRadius = 11.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = glyph,
                        style = MiuixTheme.textStyles.headline1,
                        fontWeight = FontWeight.Bold,
                        color = glyphColor,
                    )
                }
                if (isCustom) {
                    Box(
                        modifier = Modifier
                            .squircleSurface(
                                color = MiuixTheme.colorScheme.secondaryContainer,
                                cornerRadius = 8.dp,
                            )
                            .padding(horizontal = 8.dp, vertical = 3.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.font_slot_customized),
                            style = MiuixTheme.textStyles.footnote2,
                            fontWeight = FontWeight.SemiBold,
                            color = MiuixTheme.colorScheme.primary,
                        )
                    }
                } else {
                    Icon(
                        imageVector = Icons.Outlined.ChevronRight,
                        contentDescription = null,
                        tint = MiuixTheme.colorScheme.onSurfaceVariantActions,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
            Spacer(Modifier.height(14.dp))
            Column {
                Text(
                    text = title,
                    style = MiuixTheme.textStyles.headline1,
                    fontWeight = FontWeight.Medium,
                    color = MiuixTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = currentValue,
                    style = MiuixTheme.textStyles.body2,
                    fontWeight = if (isCustom) FontWeight.Medium else FontWeight.Normal,
                    color = if (isCustom) MiuixTheme.colorScheme.primary else MiuixTheme.colorScheme.onSurfaceVariantSummary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}
