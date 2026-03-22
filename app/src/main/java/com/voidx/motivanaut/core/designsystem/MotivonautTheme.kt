package com.voidx.motivanaut.core.designsystem

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = MotivonautColors.BrandCyan,
    secondary = MotivonautColors.BrandPink,
    tertiary = MotivonautColors.BrandPurple,
    background = MotivonautColors.Background,
    surface = MotivonautColors.Background,
    onPrimary = MotivonautColors.Background,
    onSecondary = MotivonautColors.White,
    onTertiary = MotivonautColors.White,
    onBackground = MotivonautColors.White,
    onSurface = MotivonautColors.White
)

private val LightColorScheme = lightColorScheme(
    primary = MotivonautColors.BrandPurple,
    secondary = MotivonautColors.BrandPink,
    tertiary = MotivonautColors.BrandCyan,
    background = MotivonautColors.White,
    surface = MotivonautColors.White,
    onPrimary = MotivonautColors.White,
    onSecondary = MotivonautColors.White,
    onTertiary = MotivonautColors.Background,
    onBackground = MotivonautColors.Background,
    onSurface = MotivonautColors.Background
)

@Composable
fun MotivonautTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MotivonautTypography,
        content = content
    )
}
