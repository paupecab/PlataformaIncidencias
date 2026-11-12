package com.plataforma.incidencias

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.plataforma.incidencias.data.SampleIncidents
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Activity recreation, as on a configuration change such as rotation (FR-016, SC-007).
 * The process survives, so this does NOT prove restoration after process death.
 */
@RunWith(AndroidJUnit4::class)
class ActivityRecreationTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun detailKeepsTheSelectedIncident() {
        val incident = SampleIncidents.all[1]
        composeRule.enterDemoAndOpenMyIncidents()
        composeRule.onNodeWithText(incident.title).performClick()
        composeRule.waitForIdle()

        composeRule.activityRule.scenario.recreate()
        composeRule.waitForIdle()

        composeRule.onNodeWithText(incident.title).assertIsDisplayed()
        composeRule.onNodeWithText(incident.location).assertIsDisplayed()
        composeRule.tapBackArrow()
        composeRule.onNodeWithText(str(R.string.my_incidents_title)).assertIsDisplayed()
        composeRule.tapBackArrow()
        composeRule.onNodeWithText(str(R.string.home_title)).assertIsDisplayed()
    }

    @Test
    fun eachScreenSurvivesRecreation() {
        composeRule.activityRule.scenario.recreate()
        composeRule.onNodeWithText(str(R.string.access_enter_demo)).assertIsDisplayed()

        composeRule.enterDemo()
        composeRule.activityRule.scenario.recreate()
        composeRule.onNodeWithText(str(R.string.home_title)).assertIsDisplayed()
        composeRule.onNodeWithText(str(R.string.access_enter_demo)).assertDoesNotExist()

        composeRule.onNodeWithText(str(R.string.home_open_my_incidents)).performClick()
        composeRule.waitForIdle()
        composeRule.activityRule.scenario.recreate()
        composeRule.onNodeWithText(str(R.string.my_incidents_title)).assertIsDisplayed()
        composeRule.onNodeWithText(SampleIncidents.all[0].title).assertIsDisplayed()
    }
}
