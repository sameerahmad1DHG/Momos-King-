package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = BrandRed,
    onPrimary = Color.White,
    primaryContainer = BrandRedDark,
    onPrimaryContainer = BrandGoldLight,
    secondary = BrandGold,
    onSecondary = BrandBlack,
    secondaryContainer = BrandGoldDark,
    onSecondaryContainer = Color.White,
    tertiary = BrandGoldLight,
    background = BrandBlack,
    onBackground = TextPrimary,
    surface = BrandDarkSurface,
    onSurface = TextPrimary,
    surfaceVariant = BrandDarkCard,
    onSurfaceVariant = TextSecondary,
    outline = BrandDarkBorder
)

private val LightColorScheme = lightColorScheme(
    primary = BrandRed,
    onPrimary = Color.White,
    primaryContainer = BrandRedLight,
    onPrimaryContainer = Color.White,
    secondary = BrandGoldDark,
    onSecondary = Color.White,
    secondaryContainer = BrandGoldLight,
    onSecondaryContainer = BrandBlack,
    tertiary = BrandGold,
    background = BrandCream,
    onBackground = BrandBlack,
    surface = Color.White,
    onSurface = BrandBlack,
    surfaceVariant = BrandCreamDark,
    onSurfaceVariant = BrandDarkCard,
    outline = Color(0xFFE0D5C7)
)

@Composable
fun MomosKingTheme(
    darkTheme: Boolean = true, // Default to deep stylish dark mode matching the logo badge
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
