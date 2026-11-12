package com.plataforma.incidencias

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToIndexAction
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.plataforma.incidencias.navigation.AppNavigation
import com.plataforma.incidencias.ui.theme.PlataformaIncidenciasTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Automated approximation of process death (FR-016, D02): StateRestorationTester saves the
 * composition's saveable state into a Bundle, disposes it and restores it, as the system does
 * after killing the process. It does not kill a real process; that is checked manually (M5).
 */
@RunWith(AndroidJUnit4::class)
class ProcessDeathRestorationTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun backStackSelectionAndScrollAreRestoredFromSavedState() {
        val tester = StateRestorationTester(composeRule)
        tester.setContent {
            PlataformaIncidenciasTheme { AppNavigation(incidents = longIncidentList()) }
        }
        composeRule.enterDemoAndOpenMyIncidents()
        composeRule.onNode(hasScrollToIndexAction()).performScrollToIndex(22)
        composeRule.onNodeWithText("Incidencia de prueba 22").performClick()
        composeRule.waitForIdle()

        tester.emulateSavedInstanceStateRestore()
        composeRule.waitForIdle()

        composeRule.onNodeWithText("Descripción de prueba 22").assertIsDisplayed()
        composeRule.tapBackArrow()
        composeRule.onNodeWithText("Incidencia de prueba 22").assertIsDisplayed()
        composeRule.onNodeWithText("Incidencia de prueba 1").assertDoesNotExist()
        composeRule.tapBackArrow()
        composeRule.onNodeWithText(str(R.string.home_title)).assertIsDisplayed()
        composeRule.onNodeWithText(str(R.string.access_enter_demo)).assertDoesNotExist()
    }
}
