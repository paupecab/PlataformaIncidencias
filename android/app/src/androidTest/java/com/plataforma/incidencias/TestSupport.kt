package com.plataforma.incidencias

import androidx.annotation.StringRes
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import com.plataforma.incidencias.data.Incident
import com.plataforma.incidencias.data.IncidentCategory
import com.plataforma.incidencias.data.IncidentStatus

fun str(@StringRes id: Int): String =
    InstrumentationRegistry.getInstrumentation().targetContext.getString(id)

fun ComposeTestRule.enterDemo() {
    onNodeWithText(str(R.string.access_enter_demo)).performClick()
    waitForIdle()
}

fun ComposeTestRule.enterDemoAndOpenMyIncidents() {
    enterDemo()
    onNodeWithText(str(R.string.home_open_my_incidents)).performClick()
    waitForIdle()
}

fun ComposeTestRule.tapBackArrow() {
    onNodeWithContentDescription(str(R.string.navigate_back)).performClick()
    waitForIdle()
}

/** A list long enough to scroll, for the scroll-position tests. */
fun longIncidentList(size: Int = 30): List<Incident> = (1..size).map { n ->
    Incident(
        id = "TEST-$n",
        title = "Incidencia de prueba $n",
        category = IncidentCategory.CLEANING,
        status = IncidentStatus.OPEN,
        location = "Calle de prueba, $n",
        reportedOn = "2026-10-01",
        description = "Descripción de prueba $n",
    )
}
