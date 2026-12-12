package com.example.verseplay.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = PrimaryBlueContainer,
    onPrimaryContainer = OnPrimaryBlueContainer,
    secondary = SecondarySlate,
    onSecondary = Color.White,
    secondaryContainer = SecondarySlateContainer,
    onSecondaryContainer = OnSecondarySlateContainer,
    tertiary = TagOrange,
    onTertiary = Color.White,
    tertiaryContainer = TagOrangeContainer,
    onTertiaryContainer = TagOrange,
    background = LightBackground,
    onBackground = TextPrimary,
    surface = LightSurface,
    surfaceContainer = LightSurfaceElevated,
    surfaceContainerHigh = LightSurfaceHigh,
    surfaceContainerHighest = LightSurfaceHighest,
    onSurface = TextPrimary,
    surfaceVariant = SearchBarBackground,
    onSurfaceVariant = TextSecondary,
    outline = DividerColor,
    outlineVariant = LightOutlineVariant,
    error = ErrorRed,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimaryBlue,
    onPrimary = Color(0xFF061E3D),
    primaryContainer = DarkPrimaryBlueContainer,
    onPrimaryContainer = DarkOnPrimaryBlueContainer,
    secondary = DarkSecondarySlate,
    onSecondary = Color(0xFF0F1822),
    secondaryContainer = DarkSecondarySlateContainer,
    onSecondaryContainer = DarkOnSecondarySlateContainer,
    tertiary = DarkTagOrange,
    onTertiary = Color(0xFF2E1A04),
    tertiaryContainer = DarkTagOrangeContainer,
    onTertiaryContainer = DarkTagOrange,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    surfaceContainer = DarkSurfaceElevated,
    surfaceContainerHigh = DarkSurfaceHigh,
    surfaceContainerHighest = DarkSurfaceHighest,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSearchBarBackground,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkDividerColor,
    outlineVariant = DarkOutlineVariant,
    error = DarkErrorRed,
    onError = Color(0xFF3E0A0A)
)

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun VersePlayTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            @Suppress("DEPRECATION")
            window.statusBarColor = android.graphics.Color.TRANSPARENT
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !darkTheme
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
