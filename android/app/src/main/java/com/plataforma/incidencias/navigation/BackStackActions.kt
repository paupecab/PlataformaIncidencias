package com.plataforma.incidencias.navigation

import androidx.navigation3.runtime.NavKey

// Navigation actions on the back stack (base first, top last). Each one only acts when its source
// screen is still on top, so repeated taps during a transition are ignored (FR-015).
// They return whether the back stack changed.

/** Access → Home. Access is replaced, so it is no longer in the history (D01). */
fun MutableList<NavKey>.enterDemo(): Boolean {
    if (lastOrNull() != Access) return false
    this[lastIndex] = Home
    return true
}

fun MutableList<NavKey>.openMyIncidents(): Boolean = pushFrom(Home, MyIncidents)
fun MutableList<NavKey>.openCreateIncident(): Boolean =
    pushFrom(Home, CreateIncident)

fun MutableList<NavKey>.openIncidentDetail(incidentId: String): Boolean =
    pushFrom(MyIncidents, IncidentDetail(incidentId))

/**
 * System Back. With a single entry (Access or Home) nothing is popped, so the system handles
 * Back (D01).
 */
fun MutableList<NavKey>.navigateBack(): Boolean {
    if (size <= 1) return false
    removeAt(lastIndex)
    return true
}

/** Top bar arrow of [from]. Ignored if [from] is no longer on top (for example, a second tap). */
fun MutableList<NavKey>.navigateUpFrom(from: NavKey): Boolean {
    if (lastOrNull() != from) return false
    return navigateBack()
}

private fun MutableList<NavKey>.pushFrom(from: NavKey, to: NavKey): Boolean {
    if (lastOrNull() != from) return false
    add(to)
    return true
}
