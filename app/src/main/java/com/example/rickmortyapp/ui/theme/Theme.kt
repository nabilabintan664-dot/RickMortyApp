package com.example.rickmortyapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PinkColorScheme = lightColorScheme(
    primary = Color(0xFFD81B60),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFD9E2),
    onPrimaryContainer = Color(0xFF3E001D),
    secondary = Color(0xFFAD4A6B),
    background = Color(0xFFFFF0F5),
    surface = Color(0xFFFFF0F5),
    onBackground = Color(0xFF3B1A27),
    onSurface = Color(0xFF3B1A27)
)

@Composable
fun RickMortyAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = PinkColorScheme,
        typography = Typography,
        content = content
    )
}