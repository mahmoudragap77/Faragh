package com.nawa.faragh.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = FaraghTerracottaDark,
    onPrimary = FaraghIvory,
    secondary = FaraghBeige,
    onSecondary = FaraghBlack,
    background = FaraghIvory,
    onBackground = FaraghBlack,
    surface = FaraghWhite,
    onSurface = FaraghBlack,
    surfaceVariant = FaraghBeige,
    onSurfaceVariant = FaraghBlack,
    outline = FaraghBeige,
    error = FaraghError,
    onError = FaraghWhite
)

private val DarkColors = darkColorScheme(
    primary = FaraghTerracottaLightDark,
    onPrimary = FaraghBlack,
    secondary = FaraghBeige,
    onSecondary = FaraghBlack,
    background = FaraghBackgroundDark,
    onBackground = FaraghIvory,
    surface = FaraghSurfaceDark,
    onSurface = FaraghIvory,
    surfaceVariant = FaraghSurfaceVariantDark,
    onSurfaceVariant = FaraghBeige,
    outline = FaraghOutlineDark,
    error = FaraghErrorDark,
    onError = FaraghBlack
)

@Composable
fun FaraghTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = FaraghTypography,
        shapes = FaraghShapes,
        content = content
    )
}