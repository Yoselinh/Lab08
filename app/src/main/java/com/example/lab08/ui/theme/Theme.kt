package com.example.lab08.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

//  Esquema de colores para modo claro (rosado)
private val LightPinkColorScheme = lightColorScheme(
    primary = Color(0xFFE91E63),      // Rosa fuerte
    onPrimary = Color.White,
    secondary = Color(0xFFF48FB1),    // Rosa claro
    onSecondary = Color.Black,
    tertiary = Color(0xFFFFC1E3),
    background = Color.Black,   // Fondo claro rosado
    onBackground = Color(0xFF1C1B1F),
    surface = Color.Black,
    onSurface = Color(0xFF1C1B1F),
    error = Color(0xFFD32F2F),
    errorContainer = Color(0xFFFFCDD2),
    onError = Color.White,
    onErrorContainer = Color(0xFF1C1B1F)
)

// 🌺 Esquema de colores para modo oscuro (rosado oscuro)
private val DarkPinkColorScheme = darkColorScheme(
    primary = Color(0xFFF48FB1),      // Rosa suave
    onPrimary = Color.Black,
    secondary = Color(0xFFE91E63),    // Rosa fuerte
    onSecondary = Color.White,
    tertiary = Color(0xFFFFC1E3),
    background = Color(0xFF2C1E25),
    onBackground = Color(0xFFFFE4E1),
    surface = Color(0xFF3A2A33),
    onSurface = Color(0xFFFFE4E1),
    error = Color(0xFFEF5350),
    errorContainer = Color(0xFFB71C1C),
    onError = Color.White,
    onErrorContainer = Color(0xFFFFCDD2)
)

// Tema general de la app
@Composable
fun Lab08Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkPinkColorScheme
        else -> LightPinkColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
