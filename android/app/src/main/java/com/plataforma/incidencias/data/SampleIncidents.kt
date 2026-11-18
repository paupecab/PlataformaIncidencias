package com.plataforma.incidencias.data

import androidx.annotation.StringRes
import com.plataforma.incidencias.R

enum class IncidentCategory(@get:StringRes val label: Int) {
    LIGHTING(R.string.category_lighting),
    PAVEMENT(R.string.category_pavement),
    CLEANING(R.string.category_cleaning),
    STREET_FURNITURE(R.string.category_street_furniture),
}

enum class IncidentStatus(@get:StringRes val label: Int) {
    OPEN(R.string.status_open),
    IN_PROGRESS(R.string.status_in_progress),
    PENDING_REPAIR(R.string.status_pending_repair),
    RESOLVED(R.string.status_resolved),
}

/**
 * A fictitious incident used by the demo. [id] is the only value that travels through navigation;
 * screens look the incident up again with [findById].
 *
 * @property reportedOn ISO date (yyyy-MM-dd), formatted for display by the UI.
 */
data class Incident(
    val id: String,
    val title: String,
    val category: IncidentCategory,
    val status: IncidentStatus,
    val location: String,
    val reportedOn: String,
    val description: String,
)

fun List<Incident>.findById(id: String): Incident? = firstOrNull { it.id == id }

/** Fixed demo catalog. Same content and order on every cold start (FR-011); nothing is persisted. */
object SampleIncidents {
    val all: List<Incident> = listOf(
        Incident(
            id = "INC-001",
            title = "Tramo de farolas apagado en la acera impar",
            category = IncidentCategory.LIGHTING,
            status = IncidentStatus.OPEN,
            location = "Calle de Toledo, 45",
            reportedOn = "2026-10-20",
            description = "Varias farolas seguidas no se encienden por la noche y la acera queda " +
                "a oscuras entre los números 41 y 49.",
        ),
        Incident(
            id = "INC-002",
            title = "Baldosas levantadas junto al paso de peatones",
            category = IncidentCategory.PAVEMENT,
            status = IncidentStatus.IN_PROGRESS,
            location = "Calle de Alcalá, 120",
            reportedOn = "2026-10-12",
            description = "Hay baldosas sueltas y levantadas justo antes del paso de peatones, " +
                "con riesgo de tropiezo.",
        ),
        Incident(
            id = "INC-003",
            title = "Banco roto en la zona infantil",
            category = IncidentCategory.STREET_FURNITURE,
            status = IncidentStatus.RESOLVED,
            location = "Parque de la Arganzuela",
            reportedOn = "2026-09-30",
            description = "El respaldo de uno de los bancos junto a los columpios está partido " +
                "y tiene astillas.",
        ),
    )
}
