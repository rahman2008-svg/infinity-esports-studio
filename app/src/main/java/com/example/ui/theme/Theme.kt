package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EsportsDarkColors = darkColorScheme(
    primary = Color(0xFF00F5FF),       // Cyber Cyan
    secondary = Color(0xFF7000FF),     // Sophisticated Violet/Purple
    tertiary = Color(0xFFFFD700),      // Golden Accent
    background = Color(0xFF0A0A0C),    // Sophisticated Dark Background
    surface = Color(0xFF16161D),       // Sophisticated Dark Card Background
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color(0xFFF1F5F9),  // slate-100
    onSurface = Color(0xFFF1F5F9)      // slate-100
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = EsportsDarkColors,
        typography = Typography,
        content = content
    )
}
