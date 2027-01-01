package com.example.hotsdraftadviser_kmp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryCyan,
    onPrimary = Color.Black,
    secondary = SecondaryPurple,
    onSecondary = Color.White,
    tertiary = TertiaryGold,
    onTertiary = Color.Black,
    background = NeutralDark,
    onBackground = NeutralLight,
    surface = NeutralSurface,
    onSurface = NeutralLight
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryCyan,
    onPrimary = Color.White,
    secondary = SecondaryPurple,
    onSecondary = Color.White,
    tertiary = TertiaryGold,
    onTertiary = Color.Black,
    background = Color(0xFFF8FAFC),
    onBackground = NeutralDark,
    surface = Color.White,
    onSurface = NeutralDark
)

@Composable
fun HotsDraftAdviserTheme(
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
