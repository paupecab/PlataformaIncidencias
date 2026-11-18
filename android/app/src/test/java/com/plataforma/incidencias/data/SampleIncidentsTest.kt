package com.plataforma.incidencias.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SampleIncidentsTest {

    private val incidents = SampleIncidents.all

    @Test
    fun catalogHasAtLeastTwoIncidents() {
        assertTrue(incidents.size >= 2)
    }

    @Test
    fun idsAndTitlesAreUnique() {
        assertEquals(incidents.size, incidents.map { it.id }.toSet().size)
        assertEquals(incidents.size, incidents.map { it.title }.toSet().size)
    }

    @Test
    fun incidentsAreDistinguishableByCategoryAndStatus() {
        assertTrue(incidents.map { it.category }.toSet().size >= 2)
        assertTrue(incidents.map { it.status }.toSet().size >= 2)
    }

    @Test
    fun findByIdReturnsTheIncidentWithThatId() {
        incidents.forEach { assertEquals(it, incidents.findById(it.id)) }
    }

    @Test
    fun findByIdReturnsNullForUnknownId() {
        assertNull(incidents.findById("INC-999"))
    }

    @Test
    fun reportedOnUsesIsoDates() {
        incidents.forEach { assertTrue(it.reportedOn.matches(Regex("""\d{4}-\d{2}-\d{2}"""))) }
    }
}
