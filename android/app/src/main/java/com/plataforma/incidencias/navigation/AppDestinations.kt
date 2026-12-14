package com.plataforma.incidencias.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

// Navigation keys. They are @Serializable so the back stack survives configuration changes and
// process death; the detail key only carries the incident id, never a copy of its data.

@Serializable
data object Access : NavKey

@Serializable
data object Home : NavKey

@Serializable
data object MyIncidents : NavKey
@Serializable
data object CreateIncident : NavKey

@Serializable
data class IncidentDetail(val incidentId: String) : NavKey
