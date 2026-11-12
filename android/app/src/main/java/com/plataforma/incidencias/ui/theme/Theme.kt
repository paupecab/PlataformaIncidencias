package com.plataforma.incidencias.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Every role is assigned so that no component falls back to the default Material palette.
// Camel is only used for surfaces; text and outlines use Ink, Slate, Blue or White.
internal val LightColorScheme = lightColorScheme(
    primary = Blue,
    onPrimary = White,
    primaryContainer = Camel,
    onPrimaryContainer = Ink,
    inversePrimary = Ivory,
    secondary = Blue,
    onSecondary = White,
    secondaryContainer = Camel,
    onSecondaryContainer = Ink,
    tertiary = Blue,
    onTertiary = White,
    tertiaryContainer = Camel,
    onTertiaryContainer = Ink,
    background = Ivory,
    onBackground = Ink,
    surface = Ivory,
    onSurface = Ink,
    surfaceVariant = Camel,
    onSurfaceVariant = Slate,
    surfaceTint = Ivory,
    inverseSurface = Ink,
    inverseOnSurface = Ivory,
    outline = Slate,
    outlineVariant = Slate,
    surfaceBright = Ivory,
    surfaceDim = Camel,
    surfaceContainerLowest = Ivory,
    surfaceContainerLow = Ivory,
    surfaceContainer = Ivory,
    surfaceContainerHigh = Camel,
    surfaceContainerHighest = Camel,
)

/**
 * App theme. Light only during this iteration (D03): it ignores the system dark mode and the
 * dynamic colors derived from the wallpaper, so the identity colors are always used.
 */
@Composable
fun PlataformaIncidenciasTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
