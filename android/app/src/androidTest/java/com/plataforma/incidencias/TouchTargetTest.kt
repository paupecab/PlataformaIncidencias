package com.plataforma.incidencias

import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertWidthIsAtLeast
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.plataforma.incidencias.data.SampleIncidents
import com.plataforma.incidencias.navigation.AppNavigation
import com.plataforma.incidencias.ui.theme.PlataformaIncidenciasTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** Minimum 48 × 48 dp size of every clickable node (FR-020, SC-005). */
@RunWith(AndroidJUnit4::class)
class TouchTargetTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun interactiveElementsHaveMinimumTouchTargets() {
        composeRule.setContent { PlataformaIncidenciasTheme { AppNavigation() } }

        composeRule.onNodeWithText(str(R.string.access_enter_demo)).assertMinimumTouchTarget()
        composeRule.enterDemo()
        composeRule.onNodeWithText(str(R.string.home_open_my_incidents)).assertMinimumTouchTarget()
        composeRule.enterDemoAndOpenMyIncidentsFromHome()
        composeRule.onNodeWithText(SampleIncidents.all[0].title).assertMinimumTouchTarget()
        composeRule.onNodeWithContentDescription(str(R.string.navigate_back)).assertMinimumTouchTarget()
    }

    private fun SemanticsNodeInteraction.assertMinimumTouchTarget() {
        assertWidthIsAtLeast(48.dp)
        assertHeightIsAtLeast(48.dp)
    }

    private fun androidx.compose.ui.test.junit4.ComposeTestRule.enterDemoAndOpenMyIncidentsFromHome() {
        onNodeWithText(str(R.string.home_open_my_incidents)).performClick()
        waitForIdle()
    }
}
