package com.carlos.divinekey.ui.theme

import android.os.Build
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

@Composable
actual fun platformDarkColorScheme(): ColorScheme? {
    // Los colores dinámicos existen desde Android 12 (API 31)
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) return null
    return dynamicDarkColorScheme(LocalContext.current)
}