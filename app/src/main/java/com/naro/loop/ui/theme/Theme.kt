package com.naro.loop.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LoopLightColors = lightColorScheme(
    primary = Color(0xFF514A70),
    secondary = Color(0xFF665B83),
    background = Color(0xFFF8F7FB),
    surface = Color(0xFFFFFFFF),
    onBackground = Color(0xFF1C1B20),
    onSurface = Color(0xFF1C1B20)
)

private val LoopDarkColors = darkColorScheme(
    primary = Color(0xFFC7B8F3),
    secondary = Color(0xFFB7A8DF),
    background = Color(0xFF111116),
    surface = Color(0xFF19191F),
    onBackground = Color(0xFFE7E1EC),
    onSurface = Color(0xFFE7E1EC)
)

@Composable
fun LoopTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) LoopDarkColors else LoopLightColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
