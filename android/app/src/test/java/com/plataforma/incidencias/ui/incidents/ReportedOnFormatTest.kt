package com.plataforma.incidencias.ui.incidents

import org.junit.Assert.assertEquals
import org.junit.Test

class ReportedOnFormatTest {

    @Test
    fun formatsIsoDateAsLongSpanishDate() {
        assertEquals("20 de octubre de 2026", formatReportedOn("2026-10-20"))
    }

    @Test
    fun returnsTheInputWhenItIsNotAnIsoDate() {
        assertEquals("sin fecha", formatReportedOn("sin fecha"))
    }
}
