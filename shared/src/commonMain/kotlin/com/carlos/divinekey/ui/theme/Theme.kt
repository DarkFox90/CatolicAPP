package com.carlos.divinekey.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Paleta provisional (dorado y rosado suave) para iOS y Android < 12
private val FallbackDarkColorScheme = darkColorScheme(
    primary = Color(0xFFE6C36A),
    onPrimary = Color(0xFF3B2F00),
    secondary = Color(0xFFD9A7A7),
    background = Color(0xFF121212),
    surface = Color(0xFF1C1B1F),
)

@Composable
fun CatolicAppTheme(content: @Composable () -> Unit) {
    // La app es siempre oscura: nunca consultamos el modo del sistema
    val colorScheme = platformDarkColorScheme() ?: FallbackDarkColorScheme
    MaterialTheme(colorScheme = colorScheme, content = content)
}