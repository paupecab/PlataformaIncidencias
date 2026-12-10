package com.plataforma.incidencias.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.plataforma.incidencias.R

// Inter 4.1, bundled in res/font so it works offline (SIL OFL 1.1, see assets/licenses).
val Inter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
)

private val Default = Typography()

// Material 3 type scale with Inter as the only family.
val Typography = Typography(
    displayLarge = Default.displayLarge.copy(fontFamily = Inter),
    displayMedium = Default.displayMedium.copy(fontFamily = Inter),
    displaySmall = Default.displaySmall.copy(fontFamily = Inter),
    headlineLarge = Default.headlineLarge.copy(fontFamily = Inter),
    headlineMedium = Default.headlineMedium.copy(fontFamily = Inter),
    headlineSmall = Default.headlineSmall.copy(fontFamily = Inter),
    titleLarge = Default.titleLarge.copy(fontFamily = Inter),
    titleMedium = Default.titleMedium.copy(fontFamily = Inter),
    titleSmall = Default.titleSmall.copy(fontFamily = Inter),
    bodyLarge = Default.bodyLarge.copy(fontFamily = Inter),
    bodyMedium = Default.bodyMedium.copy(fontFamily = Inter),
    bodySmall = Default.bodySmall.copy(fontFamily = Inter),
    labelLarge = Default.labelLarge.copy(fontFamily = Inter),
    labelMedium = Default.labelMedium.copy(fontFamily = Inter),
    labelSmall = Default.labelSmall.copy(fontFamily = Inter),
)
