package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = AntiqueGoldLight,
    onPrimary = Color(0xFF2C1E00),
    primaryContainer = LapisCardDark,
    onPrimaryContainer = Color(0xFFFFDEA8),
    secondary = AfghanEmeraldLight,
    onSecondary = Color(0xFF00382B),
    secondaryContainer = Color(0xFF0D4335),
    onSecondaryContainer = Color(0xFFA7F2DA),
    tertiary = AntiqueGold,
    background = LapisNavyDark,
    onBackground = TextPrimaryDark,
    surface = LapisSurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = LapisCardDark,
    onSurfaceVariant = TextSecondaryDark,
    outline = LapisCardBorderDark
)

private val LightColorScheme = lightColorScheme(
    primary = LapisPrimary,
    onPrimary = Color.White,
    primaryContainer = LapisPrimaryContainer,
    onPrimaryContainer = LapisOnPrimaryContainer,
    secondary = AfghanEmerald,
    onSecondary = Color.White,
    secondaryContainer = AfghanEmeraldContainer,
    onSecondaryContainer = Color(0xFF002118),
    tertiary = AntiqueGold,
    background = LightBackground,
    onBackground = TextPrimaryLight,
    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = TextSecondaryLight,
    outline = LightCardBorder
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
