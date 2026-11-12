package com.plataforma.incidencias.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

internal val LightColorScheme = lightColorScheme(
    primary = BrandGreen,
    onPrimary = White,
    primaryContainer = SoftGreen,
    onPrimaryContainer = Ink,
    inversePrimary = LightGreen,
    secondary = BrandGreen,
    onSecondary = White,
    secondaryContainer = MutedSurface,
    onSecondaryContainer = Ink,
    tertiary = BrandGreen,
    onTertiary = White,
    tertiaryContainer = SoftGreen,
    onTertiaryContainer = Ink,
    background = ScreenBackground,
    onBackground = Ink,
    surface = White,
    onSurface = Ink,
    surfaceVariant = SoftGreen,
    onSurfaceVariant = Slate,
    surfaceTint = BrandGreen,
    inverseSurface = Ink,
    inverseOnSurface = ScreenBackground,
    error = ErrorRed,
    onError = White,
    errorContainer = ErrorBackground,
    onErrorContainer = ErrorRed,
    outline = Slate,
    outlineVariant = SubtleBorder,
    surfaceBright = White,
    surfaceDim = MutedSurface,
    surfaceContainerLowest = White,
    surfaceContainerLow = ScreenBackground,
    surfaceContainer = MutedSurface,
    surfaceContainerHigh = SoftGreen,
    surfaceContainerHighest = SoftGreen,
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
