package com.plataforma.incidencias

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.lifecycle.Lifecycle
import androidx.test.espresso.Espresso
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.plataforma.incidencias.data.SampleIncidents
import org.junit.Assert.assertNotEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** End-to-end path on MainActivity with the real demo catalog. */
@RunWith(AndroidJUnit4::class)
class NavigationFlowTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    private val enterButton = str(R.string.access_enter_demo)
    private val myIncidentsTitle = str(R.string.my_incidents_title)

    // US1: FR-001 to FR-004, FR-014. Access has no text fields: nothing to type, nothing checked.
    @Test
    fun startsOnAccessAndEntersHomeWithoutCredentials() {
        composeRule.onNodeWithText(enterButton).assertIsDisplayed()
        composeRule.onNodeWithText(str(R.string.access_demo_notice)).assertIsDisplayed()
        composeRule.onAllNodes(hasSetTextAction()).assertCountEquals(0)
        composeRule.enterDemo()
        composeRule.onNodeWithText(str(R.string.home_title)).assertIsDisplayed()
        composeRule.onNodeWithText(enterButton).assertDoesNotExist()
    }

    // D01: at the root the app does not consume Back; the system takes the app out of the foreground.
    @Test
    fun backOnAccessLeavesTheApp() {
        Espresso.pressBackUnconditionally()
        assertActivityLeftForeground()
    }

    @Test
    fun backOnHomeLeavesTheAppWithoutShowingAccess() {
        composeRule.enterDemo()
        Espresso.pressBackUnconditionally()
        assertActivityLeftForeground()
    }

    // US2: SC-001, SC-002, FR-009, FR-010. Each incident opens its own detail.
    @Test
    fun eachIncidentOpensItsOwnDetail() {
        composeRule.enterDemoAndOpenMyIncidents()
        composeRule.onNodeWithText(str(R.string.demo_data_notice)).assertIsDisplayed()
        SampleIncidents.all.forEach { incident ->
            composeRule.onNodeWithText(incident.title).performClick()
            composeRule.waitForIdle()
            composeRule.onNodeWithText(str(R.string.incident_detail_title)).assertIsDisplayed()
            composeRule.onNodeWithText(incident.title).assertIsDisplayed()
            composeRule.onNodeWithText(incident.location).assertIsDisplayed()
            composeRule.onNodeWithText(incident.description).assertIsDisplayed()
            composeRule.onNodeWithText(str(R.string.demo_data_notice)).assertIsDisplayed()
            SampleIncidents.all.filter { it != incident }.forEach { other ->
                composeRule.onNodeWithText(other.title).assertDoesNotExist()
            }
            composeRule.tapBackArrow()
            composeRule.onNodeWithText(myIncidentsTitle).assertIsDisplayed()
        }
    }

    // FR-012, FR-013, SC-003: the arrow and system Back lead to the same places.
    @Test
    fun arrowGoesBackFromDetailToListToHome() {
        composeRule.enterDemoAndOpenMyIncidents()
        composeRule.onNodeWithText(SampleIncidents.all[1].title).performClick()
        composeRule.waitForIdle()
        composeRule.tapBackArrow()
        composeRule.onNodeWithText(myIncidentsTitle).assertIsDisplayed()
        composeRule.tapBackArrow()
        composeRule.onNodeWithText(str(R.string.home_title)).assertIsDisplayed()
        composeRule.onNodeWithText(enterButton).assertDoesNotExist()
    }

    @Test
    fun systemBackGoesBackFromDetailToListToHome() {
        composeRule.enterDemoAndOpenMyIncidents()
        composeRule.onNodeWithText(SampleIncidents.all[1].title).performClick()
        composeRule.waitForIdle()
        Espresso.pressBack()
        composeRule.onNodeWithText(myIncidentsTitle).assertIsDisplayed()
        Espresso.pressBack()
        composeRule.onNodeWithText(str(R.string.home_title)).assertIsDisplayed()
        composeRule.onNodeWithText(enterButton).assertDoesNotExist()
    }

    // FR-015: two taps before the screen changes open a single detail.
    @Test
    fun doubleTapOnIncidentOpensSingleDetail() {
        composeRule.enterDemoAndOpenMyIncidents()
        val incident = SampleIncidents.all[0]
        composeRule.mainClock.autoAdvance = false
        composeRule.onNodeWithText(incident.title).performClick()
        composeRule.onNodeWithText(incident.title).performClick()
        composeRule.mainClock.autoAdvance = true
        composeRule.waitForIdle()
        Espresso.pressBack()
        composeRule.onNodeWithText(myIncidentsTitle).assertIsDisplayed()
        composeRule.onNodeWithText(str(R.string.incident_detail_title)).assertDoesNotExist()
    }

    // Known issue fixed in Navigation 3 1.1.6: rapid pops with several transitions in flight could
    // throw IllegalArgumentException from SaveableStateHolder. Two Backs from Detail, with the
    // second one sent while the first transition is still running.
    @Test
    fun twoRapidBacksFromDetailReachHome() {
        listOf(0L, 16L, 50L, 100L, 200L).forEach { delayMillis ->
            composeRule.enterDemoAndOpenMyIncidentsIfNeeded()
            composeRule.onNodeWithText(SampleIncidents.all[2].title).performClick()
            composeRule.waitForIdle()

            composeRule.mainClock.autoAdvance = false
            composeRule.runOnUiThread { composeRule.activity.onBackPressedDispatcher.onBackPressed() }
            composeRule.mainClock.advanceTimeBy(delayMillis)
            composeRule.runOnUiThread { composeRule.activity.onBackPressedDispatcher.onBackPressed() }
            composeRule.mainClock.autoAdvance = true
            composeRule.waitForIdle()

            composeRule.onNodeWithText(str(R.string.home_title)).assertIsDisplayed()
            // Back to the list for the next iteration.
            composeRule.onNodeWithText(str(R.string.home_open_my_incidents)).performClick()
            composeRule.waitForIdle()
        }
    }

    private fun androidx.compose.ui.test.junit4.ComposeTestRule.enterDemoAndOpenMyIncidentsIfNeeded() {
        val onAccess = onAllNodesWithTextCount(enterButton) > 0
        if (onAccess) enterDemoAndOpenMyIncidents()
    }

    private fun androidx.compose.ui.test.junit4.ComposeTestRule.onAllNodesWithTextCount(text: String): Int =
        onAllNodes(androidx.compose.ui.test.hasText(text)).fetchSemanticsNodes().size

    private fun assertActivityLeftForeground() {
        InstrumentationRegistry.getInstrumentation().waitForIdleSync()
        assertNotEquals(Lifecycle.State.RESUMED, composeRule.activityRule.scenario.state)
    }
}
