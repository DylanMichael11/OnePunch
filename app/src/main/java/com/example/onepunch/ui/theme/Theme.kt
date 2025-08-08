package com.example.onepunch.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// One Punch Man inspired colors
val SaitamaYellow = Color(0xFFFFD700)  // Bright gold yellow
val SaitamaYellowDark = Color(0xFFFFB000)  // Darker yellow
val SaitamaRed = Color(0xFFE53E3E)  // Bold red
val SaitamaRedDark = Color(0xFFD53F3F)  // Darker red
val SaitamaBlack = Color(0xFF1A1A1A)  // Deep black
val SaitamaGray = Color(0xFF2D3748)  // Dark gray
val SaitamaLightGray = Color(0xFFE2E8F0)  // Light gray
val SaitamaWhite = Color(0xFFFFFFF8)  // Off white
val SaitamaBlue = Color(0xFF4299E1)  // Hero blue
val SaitamaGreen = Color(0xFF48BB78)  // Success green
val SaitamaOrange = Color(0xFFED8936)  // Warning orange

private val DarkColorScheme = darkColorScheme(
    primary = SaitamaYellow,
    onPrimary = SaitamaBlack,
    primaryContainer = SaitamaYellowDark,
    onPrimaryContainer = SaitamaBlack,

    secondary = SaitamaRed,
    onSecondary = SaitamaWhite,
    secondaryContainer = SaitamaRedDark,
    onSecondaryContainer = SaitamaWhite,

    tertiary = SaitamaBlue,
    onTertiary = SaitamaWhite,
    tertiaryContainer = Color(0xFF2B6CB0),
    onTertiaryContainer = SaitamaWhite,

    error = SaitamaRed,
    onError = SaitamaWhite,
    errorContainer = SaitamaRedDark,
    onErrorContainer = SaitamaWhite,

    background = SaitamaBlack,
    onBackground = SaitamaWhite,
    surface = SaitamaGray,
    onSurface = SaitamaWhite,
    surfaceVariant = Color(0xFF4A5568),
    onSurfaceVariant = SaitamaLightGray,

    outline = Color(0xFF718096),
    outlineVariant = Color(0xFF4A5568)
)

private val LightColorScheme = lightColorScheme(
    primary = SaitamaYellow,
    onPrimary = SaitamaBlack,
    primaryContainer = Color(0xFFFFF8DC),
    onPrimaryContainer = SaitamaBlack,

    secondary = SaitamaRed,
    onSecondary = SaitamaWhite,
    secondaryContainer = Color(0xFFFFE5E5),
    onSecondaryContainer = SaitamaBlack,

    tertiary = SaitamaBlue,
    onTertiary = SaitamaWhite,
    tertiaryContainer = Color(0xFFE6F3FF),
    onTertiaryContainer = SaitamaBlack,

    error = SaitamaRed,
    onError = SaitamaWhite,
    errorContainer = Color(0xFFFFE5E5),
    onErrorContainer = SaitamaBlack,

    background = SaitamaWhite,
    onBackground = SaitamaBlack,
    surface = Color(0xFFFAFAFA),
    onSurface = SaitamaBlack,
    surfaceVariant = SaitamaLightGray,
    onSurfaceVariant = SaitamaGray,

    outline = Color(0xFFCBD5E0),
    outlineVariant = Color(0xFFE2E8F0)
)

@Composable
fun OnePunchTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}