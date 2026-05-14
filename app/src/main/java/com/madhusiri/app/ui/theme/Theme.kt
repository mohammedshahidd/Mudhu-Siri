package com.madhusiri.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val MadhuSiriColorScheme = lightColorScheme(
    primary = HoneyGold,
    onPrimary = BeeBlack,
    primaryContainer = LightHoney,
    onPrimaryContainer = HoneyDark,
    secondary = NatureGreen,
    onSecondary = SurfaceWhite,
    tertiary = WaxBrown,
    onTertiary = SurfaceWhite,
    background = CreamBackground,
    onBackground = DarkText,
    surface = SurfaceWhite,
    onSurface = DarkText,
    error = AlertRed,
    onError = SurfaceWhite
)

@Composable
fun MadhuSiriTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MadhuSiriColorScheme,
        typography = Typography,
        content = content
    )
}
