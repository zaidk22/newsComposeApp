package com.example.newscompose.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Light theme color scheme
 */
private val LightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = LightBlue,
    onPrimaryContainer = PrimaryDarkBlue,
    secondary = SecondaryOrange,
    onSecondary = Color.White,
    secondaryContainer = LightOrange,
    onSecondaryContainer = SecondaryOrange,
    tertiary = MediumGray,
    onTertiary = Color.White,
    error = ErrorRed,
    onError = Color.White,
    background = SurfaceLight,
    onBackground = TextColorLight,
    surface = SurfaceLight,
    onSurface = TextColorLight,
)

/**
 * Dark theme color scheme
 */
private val DarkColorScheme = darkColorScheme(
    primary = LightBlue,
    onPrimary = PrimaryDarkBlue,
    primaryContainer = PrimaryDarkBlue,
    onPrimaryContainer = LightBlue,
    secondary = LightOrange,
    onSecondary = SecondaryOrange,
    secondaryContainer = SecondaryOrange,
    onSecondaryContainer = LightOrange,
    tertiary = LightGray,
    onTertiary = DarkGray,
    error = ErrorRed,
    onError = Color.White,
    background = SurfaceDark,
    onBackground = TextColorDark,
    surface = SurfaceDark,
    onSurface = TextColorDark,
)

/**
 * News Compose Theme
 */
@Composable
fun NewsComposeTheme(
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
