package com.plataforma.incidencias

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasScrollToIndexAction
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
 * Entry state while the entry stays in the back stack, without any recreation (FR-016):
 * returning from Detail keeps the list scroll position.
 */
@RunWith(AndroidJUnit4::class)
class EntryStateTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun listKeepsScrollPositionWhenReturningFromDetail() {
        composeRule.setContent {
            PlataformaIncidenciasTheme { AppNavigation(incidents = longIncidentList()) }
        }
        composeRule.enterDemoAndOpenMyIncidents()
        composeRule.onNode(hasScrollToIndexAction()).performScrollToIndex(22)
        composeRule.onNodeWithText("Incidencia de prueba 22").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Descripción de prueba 22").assertIsDisplayed()

        composeRule.tapBackArrow()

        composeRule.onNodeWithText("Incidencia de prueba 22").assertIsDisplayed()
        composeRule.onNodeWithText("Incidencia de prueba 1").assertDoesNotExist()
    }
}
