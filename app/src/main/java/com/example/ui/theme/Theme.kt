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

private val LightColorScheme = lightColorScheme(
    primary = RoyalBlue,
    onPrimary = Color.White,
    primaryContainer = SoftBlueContainer,
    onPrimaryContainer = NavyPrimary,
    secondary = NavyPrimary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE2E8F0),
    onSecondaryContainer = NavyPrimary,
    tertiary = SaffronGold,
    onTertiary = Color.White,
    tertiaryContainer = SoftGoldContainer,
    onTertiaryContainer = Color(0xFF78350F),
    background = SoftSlateBackground,
    onBackground = TextPrimaryLight,
    surface = CleanWhite,
    onSurface = TextPrimaryLight,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = TextSecondaryLight,
    outline = MutedBorderLight,
    error = ErrorCrimson,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = BlueHighlightDark,
    onPrimary = DeepNavyBackground,
    primaryContainer = DarkNavyVariant,
    onPrimaryContainer = TextPrimaryDark,
    secondary = SkyBlueAccent,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF1E3A5F),
    onSecondaryContainer = TextPrimaryDark,
    tertiary = GoldHighlightDark,
    onTertiary = DeepNavyBackground,
    tertiaryContainer = Color(0xFF452A06),
    onTertiaryContainer = SoftGoldContainer,
    background = DeepNavyBackground,
    onBackground = TextPrimaryDark,
    surface = DarkNavySurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = DarkNavyVariant,
    onSurfaceVariant = TextSecondaryDark,
    outline = Color(0xFF284166),
    error = Color(0xFFF87171),
    onError = DeepNavyBackground
)

val GyanShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun GyanSankalpTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = GyanShapes,
        content = content
    )
}
