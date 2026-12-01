package com.carlos.divinekey.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable

// Cada plataforma decide si ofrece colores dinámicos; null = usar la paleta fija
@Composable
expect fun platformDarkColorScheme(): ColorScheme?