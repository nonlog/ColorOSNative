package dev.nonlog.colorosnative.ui

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

internal object UiTokens {
    val ScreenHorizontalPadding = 16.dp
    val ScreenVerticalPadding = 12.dp
    val SectionSpacing = 20.dp
    val OuterCardRadius = 26.dp
    val InnerCardRadius = 6.dp
    val HeroCardRadius = 28.dp
    val BentoCardRadius = 24.dp
    val CardRadius = 24.dp
    val SheetRadius = 28.dp
    val ButtonRadius = 16.dp
    val IconBoxRadius = 12.dp
    val IconBoxSize = 38.dp
    val IconSize = 20.dp
    val TouchTargetMin = 48.dp
    val RowHorizontalPadding = 16.dp
    val RowVerticalPadding = 14.dp

    val CardShape = RoundedCornerShape(CardRadius)
    val ButtonShape = RoundedCornerShape(ButtonRadius)
    val IconBoxShape = RoundedCornerShape(IconBoxRadius)
    val BadgeShape = RoundedCornerShape(8.dp)
}

private val FallbackLightColors = lightColorScheme(
    primary = Color(0xFF235FA6),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD6E3FF),
    onPrimaryContainer = Color(0xFF001B3E),
    secondary = Color(0xFF555F71),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFD9E3F8),
    onSecondaryContainer = Color(0xFF121C2B),
    surface = Color(0xFFF8F9FF),
    onSurface = Color(0xFF191C20),
    onSurfaceVariant = Color(0xFF43474E),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF2F3FA),
    surfaceContainer = Color(0xFFECEDF4),
    surfaceContainerHigh = Color(0xFFE6E8EE),
    surfaceContainerHighest = Color(0xFFE1E2E9),
    outlineVariant = Color(0xFFC4C6D0),
)

private val FallbackDarkColors = darkColorScheme(
    primary = Color(0xFFA8C8FF),
    onPrimary = Color(0xFF003062),
    primaryContainer = Color(0xFF00468A),
    onPrimaryContainer = Color(0xFFD6E3FF),
    secondary = Color(0xFFBDC7DC),
    onSecondary = Color(0xFF273141),
    secondaryContainer = Color(0xFF3E4758),
    onSecondaryContainer = Color(0xFFD9E3F8),
    surface = Color(0xFF101318),
    onSurface = Color(0xFFE1E2E9),
    onSurfaceVariant = Color(0xFFC4C6D0),
    surfaceContainerLowest = Color(0xFF0B0E13),
    surfaceContainerLow = Color(0xFF181C21),
    surfaceContainer = Color(0xFF1C2026),
    surfaceContainerHigh = Color(0xFF272A30),
    surfaceContainerHighest = Color(0xFF31353B),
    outlineVariant = Color(0xFF43474E),
)

@Composable
internal fun pageBackgroundColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return if (isSystemInDarkTheme()) scheme.surface else scheme.surfaceContainer
}

@Composable
internal fun cardSurfaceColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return if (isSystemInDarkTheme()) scheme.surfaceContainer else scheme.surfaceContainerLowest
}

@Composable
internal fun navBarSurfaceColor(): Color {
    val scheme = MaterialTheme.colorScheme
    return if (isSystemInDarkTheme()) scheme.surfaceContainerLow else scheme.surfaceContainerLowest
}

@Composable
internal fun ColorOSNativeTheme(content: @Composable () -> Unit) {
    val dark = isSystemInDarkTheme()
    val context = LocalContext.current
    val scheme = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        if (dark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    } else {
        if (dark) FallbackDarkColors else FallbackLightColors
    }
    MaterialTheme(
        colorScheme = scheme,
        content = content,
    )
}
