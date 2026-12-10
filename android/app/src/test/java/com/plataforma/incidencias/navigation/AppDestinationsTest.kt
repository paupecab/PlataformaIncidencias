package com.plataforma.incidencias.navigation

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * The back stack is saved through kotlinx.serialization, so every key needs a generated
 * serializer (FR-016). This also proves the serialization compiler plugin works with the
 * project's Kotlin version.
 */
class AppDestinationsTest {

    @Test
    fun screenKeysHaveSerializersWithoutFields() {
        listOf(Access.serializer(), Home.serializer(), MyIncidents.serializer()).forEach {
            assertEquals(0, it.descriptor.elementsCount)
        }
    }

    @Test
    fun detailKeySerializerKeepsOnlyTheIncidentId() {
        val descriptor = IncidentDetail.serializer().descriptor
        assertEquals(1, descriptor.elementsCount)
        assertEquals("incidentId", descriptor.getElementName(0))
    }
}
