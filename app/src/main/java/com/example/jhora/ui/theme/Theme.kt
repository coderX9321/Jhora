package com.example.jhora.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = NeonAmber,
    onPrimary = Color.Black,
    secondary = NeonAmber,
    background = DeepCharcoal,
    surface = Color(0xFF2C2C2C),
    onBackground = CleanWhite,
    onSurface = CleanWhite
)

private val LightColorScheme = lightColorScheme(
    primary = NeonAmber,
    onPrimary = Color.Black,
    secondary = NeonAmber,
    background = SoftGrey,
    surface = CleanWhite,
    onBackground = DeepCharcoal,
    onSurface = DeepCharcoal
)

@Composable
fun JhoraTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}