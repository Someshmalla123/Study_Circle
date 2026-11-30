package com.example.circle.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color



private val CircleColorScheme = lightColorScheme(
    primary = Violet600,
    onPrimary = Color.White,
    primaryContainer = Lavender100,
    onPrimaryContainer = Indigo900,
    secondary = Blue500,
    onSecondary = Color.White,
    background = Color.White,
    onBackground = Indigo900,
    surface = Color.White,
    onSurface = Indigo900,
    surfaceVariant = Lavender50,
    onSurfaceVariant = SlateMuted,
    outline = Periwinkle300,
    outlineVariant = Lavender100,
    error = ErrorRed,
    onError = Color.White
)

@Composable
fun CircleTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CircleColorScheme,
        typography = Typography,
        content = content
    )
}