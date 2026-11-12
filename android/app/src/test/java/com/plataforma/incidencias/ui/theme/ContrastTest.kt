package com.plataforma.incidencias.ui.theme

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.pow

/**
 * Checks the WCAG 2.x contrast of the color-scheme role pairs used by the screens (FR-019).
 */
class ContrastTest {

    private val scheme = LightColorScheme

    @Test
    fun textRolesMeetNormalTextContrast() {
        val pairs = listOf(
            "onBackground/background" to (scheme.onBackground to scheme.background),
            "onSurface/surface" to (scheme.onSurface to scheme.surface),
            "onSurfaceVariant/surface" to (scheme.onSurfaceVariant to scheme.surface),
            "onSurfaceVariant/surfaceVariant" to (scheme.onSurfaceVariant to scheme.surfaceVariant),
            "onPrimary/primary" to (scheme.onPrimary to scheme.primary),
            "onSecondaryContainer/secondaryContainer" to
                (scheme.onSecondaryContainer to scheme.secondaryContainer),
            "primary/surface" to (scheme.primary to scheme.surface),
        )
        pairs.forEach { (name, colors) -> assertContrastAtLeast(name, colors.first, colors.second, 4.5) }
    }

    @Test
    fun outlineMeetsNonTextContrast() {
        assertContrastAtLeast("outline/surface", scheme.outline, scheme.surface, 3.0)
    }

    @Test
    fun secondaryContainerIsNeverUsedForTextOrOutlines() {
        listOf(
            scheme.onPrimary, scheme.onBackground, scheme.onSurface, scheme.onSurfaceVariant,
            scheme.onPrimaryContainer, scheme.onSecondaryContainer, scheme.onTertiaryContainer,
            scheme.primary, scheme.inversePrimary, scheme.outline, scheme.outlineVariant,
        ).forEach { assertNotEquals(scheme.secondaryContainer, it) }
    }

    private fun assertContrastAtLeast(name: String, foreground: Color, background: Color, minimum: Double) {
        val ratio = contrastRatio(foreground, background)
        assertTrue("$name contrast is $ratio, expected at least $minimum", ratio >= minimum)
    }

    private fun contrastRatio(a: Color, b: Color): Double {
        val lighter = maxOf(luminance(a), luminance(b))
        val darker = minOf(luminance(a), luminance(b))
        return (lighter + 0.05) / (darker + 0.05)
    }

    private fun luminance(color: Color): Double =
        0.2126 * channel(color.red) + 0.7152 * channel(color.green) + 0.0722 * channel(color.blue)

    private fun channel(value: Float): Double =
        if (value <= 0.04045) value / 12.92 else ((value + 0.055) / 1.055).pow(2.4)
}
