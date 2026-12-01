package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = Emerald500,
    onPrimary = RoyalEmeraldDeep,
    primaryContainer = Emerald900,
    onPrimaryContainer = Emerald100,
    secondary = ChampagneGold,
    onSecondary = RoyalEmeraldDeep,
    secondaryContainer = Gold700,
    onSecondaryContainer = ChampagneGoldLight,
    tertiary = Gold400,
    background = ObsidianJadeBg,
    surface = ObsidianJadeSurface,
    onBackground = ChampagneGoldSoft,
    onSurface = Color(0xFFF5F2EB),
    surfaceVariant = ObsidianJadeVariant,
    onSurfaceVariant = Color(0xFFB7C9C2),
    outlineVariant = GoldBorderSubtle
)

private val LightColorScheme = lightColorScheme(
    primary = Emerald900,
    onPrimary = Color.White,
    primaryContainer = Emerald100,
    onPrimaryContainer = RoyalEmeraldDeep,
    secondary = Gold700,
    onSecondary = Color.White,
    secondaryContainer = ChampagneGoldSoft,
    onSecondaryContainer = Gold700,
    tertiary = ChampagneGold,
    background = Sand50,
    surface = Color(0xFFFFFEFA),
    onBackground = Slate900,
    onSurface = Slate900,
    surfaceVariant = Sand100,
    onSurfaceVariant = Slate500,
    outlineVariant = GoldBorderSubtle
)

val LuxuryShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = LuxuryShapes,
        content = content
    )
}
