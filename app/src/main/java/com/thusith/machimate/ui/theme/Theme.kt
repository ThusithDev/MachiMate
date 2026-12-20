package com.thusith.machimate.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = SafetyAmber,
    onPrimary = CharcoalBase,
    primaryContainer = SafetyAmberContainerLight,
    onPrimaryContainer = CharcoalDeep,
    secondary = CharcoalBase,
    onSecondary = Color.White,
    secondaryContainer = SlateLightSurfaceVariant,
    onSecondaryContainer = SlateTextDark,
    background = SlateLightBg,
    onBackground = SlateTextDark,
    surface = SlateLightSurface,
    onSurface = SlateTextDark,
    surfaceVariant = SlateLightSurfaceVariant,
    onSurfaceVariant = SlateTextSecondaryDark,
    outline = SlateLightOutline,
    error = RoseErrorLight,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = SafetyAmber,
    onPrimary = CharcoalDeep,
    primaryContainer = SafetyAmberContainerDark,
    onPrimaryContainer = SafetyAmberLight,
    secondary = SafetyAmberLight,
    onSecondary = CharcoalDeep,
    secondaryContainer = CharcoalElevated,
    onSecondaryContainer = SlateTextLight,
    background = CharcoalDeep,
    onBackground = SlateTextLight,
    surface = CharcoalBase,
    onSurface = SlateTextLight,
    surfaceVariant = CharcoalElevated,
    onSurfaceVariant = SlateTextSecondaryLight,
    outline = CharcoalOutline,
    error = RoseErrorDark,
    onError = CharcoalDeep
)

@Immutable
data class ExtendedColors(
    val successText: Color,
    val successContainer: Color,
    val cardBorder: Color
)

val LocalExtendedColors = staticCompositionLocalOf {
    ExtendedColors(
        successText = EmeraldAvailable,
        successContainer = EmeraldContainerLight,
        cardBorder = SlateLightOutline
    )
}

@Composable
fun MachiMateTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val extendedColors = if (darkTheme) {
        ExtendedColors(
            successText = EmeraldAvailable,
            successContainer = EmeraldContainerDark,
            cardBorder = CharcoalOutline
        )
    } else {
        ExtendedColors(
            successText = Color(0xFF059669),
            successContainer = EmeraldContainerLight,
            cardBorder = SlateLightOutline
        )
    }

    CompositionLocalProvider(LocalExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}

object MachiMateThemeTokens {
    val extendedColors: ExtendedColors
        @Composable
        get() = LocalExtendedColors.current
}