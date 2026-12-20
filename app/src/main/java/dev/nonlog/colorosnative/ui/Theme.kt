package dev.nonlog.colorosnative.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.theme.ColorSchemeMode
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.ThemeColorSpec
import top.yukonga.miuix.kmp.theme.ThemeController
import top.yukonga.miuix.kmp.theme.ThemePaletteStyle

internal object UiTokens {
    val ScreenHorizontalPadding = 12.dp
    val CardRadius = 16.dp
    val HeroCardRadius = 20.dp
    val BentoCardRadius = 18.dp
    val IconBoxRadius = 11.dp
    val IconBoxSize = 36.dp
    val IconSize = 19.dp
    val RowHorizontalPadding = 16.dp
    val RowVerticalPadding = 14.dp
}

@Composable
internal fun pageBackgroundColor(): Color = MiuixTheme.colorScheme.surface

@Composable
internal fun cardSurfaceColor(): Color = MiuixTheme.colorScheme.surfaceContainer

@Composable
internal fun navBarSurfaceColor(): Color = MiuixTheme.colorScheme.surface

@Composable
internal fun ColorOSNativeTheme(content: @Composable () -> Unit) {
    val controller = remember {
        ThemeController(
            colorSchemeMode = ColorSchemeMode.MonetSystem,
            colorSpec = ThemeColorSpec.Spec2025,
            paletteStyle = ThemePaletteStyle.TonalSpot,
        )
    }
    MiuixTheme(
        controller = controller,
        content = content,
    )
}
