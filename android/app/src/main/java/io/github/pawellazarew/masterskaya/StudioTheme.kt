package io.github.pawellazarew.masterskaya

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF9F412B),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFAD9CA),
    onPrimaryContainer = Color(0xFF542415),
    background = Color(0xFFF7F1E8),
    surface = Color(0xFFF7F1E8),
    onBackground = Color(0xFF30241E),
    onSurface = Color(0xFF30241E),
    onSurfaceVariant = Color(0xFF66544B),
    outline = Color(0xFF8A7566),
    outlineVariant = Color(0xFFCAB9AC)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFFA789),
    onPrimary = Color(0xFF30241E),
    primaryContainer = Color(0xFF612F20),
    onPrimaryContainer = Color(0xFFFFDBCC),
    background = Color(0xFF211B18),
    surface = Color(0xFF211B18),
    onBackground = Color(0xFFF4E9DD),
    onSurface = Color(0xFFF4E9DD),
    onSurfaceVariant = Color(0xFFCCB7A9),
    outline = Color(0xFFAA9384),
    outlineVariant = Color(0xFF67554B)
)

@Composable
fun StudioTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors, content = content)
}
