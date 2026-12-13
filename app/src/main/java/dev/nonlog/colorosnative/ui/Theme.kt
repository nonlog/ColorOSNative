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
    val CardRadius = 18.dp
    val SheetRadius = 24.dp
    val ButtonRadius = 14.dp
    val IconBoxRadius = 12.dp
    val IconBoxSize = 40.dp
    val IconSize = 20.dp
    val TouchTargetMin = 48.dp
    val RowHorizontalPadding = 16.dp
    val RowVerticalPadding = 14.dp

    val CardShape = RoundedCornerShape(CardRadius)
    val ButtonShape = RoundedCornerShape(ButtonRadius)
    val IconBoxShape = RoundedCornerShape(IconBoxRadius)
    val BadgeShape = RoundedCornerShape(6.dp)
}

private val FallbackLightColors = lightColorScheme(
    primary = Color(0xFF1A56DB),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCE6FF),
    onPrimaryContainer = Color(0xFF001B4D),
    secondary = Color(0xFF475569),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE2E8F0),
    onSecondaryContainer = Color(0xFF0F172A),
    surface = Color(0xFFF8FAFC),
    onSurface = Color(0xFF0F172A),
    onSurfaceVariant = Color(0xFF475569),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFF1F5F9),
    surfaceContainerHigh = Color(0xFFE2E8F0),
    outlineVariant = Color(0xFFCBD5E1),
)

private val FallbackDarkColors = darkColorScheme(
    primary = Color(0xFF93B4FF),
    onPrimary = Color(0xFF002B75),
    primaryContainer = Color(0xFF0F3E9E),
    onPrimaryContainer = Color(0xFFDCE6FF),
    secondary = Color(0xFFCBD5E1),
    onSecondary = Color(0xFF1E293B),
    secondaryContainer = Color(0xFF334155),
    onSecondaryContainer = Color(0xFFF1F5F9),
    surface = Color(0xFF0B0F17),
    onSurface = Color(0xFFF1F5F9),
    onSurfaceVariant = Color(0xFF94A3B8),
    surfaceContainerLow = Color(0xFF131924),
    surfaceContainer = Color(0xFF1B2332),
    surfaceContainerHigh = Color(0xFF253042),
    outlineVariant = Color(0xFF2E3B50),
)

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
