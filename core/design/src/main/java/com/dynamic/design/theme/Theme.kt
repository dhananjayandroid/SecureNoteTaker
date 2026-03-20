package com.dynamic.design.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFB6C4FF),
    onPrimary = Color(0xFF002F66),
    primaryContainer = Color(0xFF004ADF),
    onPrimaryContainer = Color(0xFFDCE1FF),
    secondary = Color(0xFFBEC4F2),
    onSecondary = Color(0xFF283041),
    secondaryContainer = Color(0xFF3E446B),
    onSecondaryContainer = Color(0xFFDEE0FF),
    surface = Color(0xFF1C1B1B),
    surfaceVariant = Color(0xFF44474E),
    onSurface = Color(0xFFE2E2E6),
    onSurfaceVariant = Color(0xFFC4C6D0),
    outline = Color(0xFF8E9099),
    outlineVariant = Color(0xFF44474E),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    tertiary = Color(0xFFFFB784),
    tertiaryContainer = Color(0xFF713700),
    onTertiary = Color(0xFF3D1E00)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF0037AA),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCE1FF),
    onPrimaryContainer = Color(0xFF001550),
    secondary = Color(0xFF565C84),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFC9CFFD),
    onSecondaryContainer = Color(0xFF12183D),
    surface = Color(0xFFFCF9F8),
    surfaceVariant = Color(0xFFE5E2E1),
    onSurface = Color(0xFF1C1B1B),
    onSurfaceVariant = Color(0xFF454652),
    outline = Color(0xFF757684),
    outlineVariant = Color(0xFFC5C5D4),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    tertiary = Color(0xFF6C3400),
    tertiaryContainer = Color(0xFF8F4700),
    onTertiary = Color(0xFFFFFFFF)
)

@Composable
fun DynamicAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
