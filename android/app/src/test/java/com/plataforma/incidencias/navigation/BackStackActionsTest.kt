package com.plataforma.incidencias.navigation

import androidx.navigation3.runtime.NavKey
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Transitions and guards from contracts/navigation.md, on a plain list. */
class BackStackActionsTest {

    private fun stackOf(vararg keys: NavKey): MutableList<NavKey> = mutableListOf(*keys)

    @Test
    fun enterDemoReplacesAccessWithHome() {
        val stack = stackOf(Access)
        assertTrue(stack.enterDemo())
        assertEquals(listOf(Home), stack)
    }

    @Test
    fun enterDemoTwiceDoesNothingTheSecondTime() {
        val stack = stackOf(Access)
        stack.enterDemo()
        assertFalse(stack.enterDemo())
        assertEquals(listOf(Home), stack)
    }

    @Test
    fun fullForwardPath() {
        val stack = stackOf(Access)
        stack.enterDemo()
        assertTrue(stack.openMyIncidents())
        assertTrue(stack.openIncidentDetail("INC-002"))
        assertEquals(listOf(Home, MyIncidents, IncidentDetail("INC-002")), stack)
    }

    @Test
    fun repeatedTapsDoNotDuplicateEntries() {
        val stack = stackOf(Home)
        stack.openMyIncidents()
        assertFalse(stack.openMyIncidents())
        stack.openIncidentDetail("INC-001")
        assertFalse(stack.openIncidentDetail("INC-001"))
        assertFalse(stack.openIncidentDetail("INC-002"))
        assertEquals(listOf(Home, MyIncidents, IncidentDetail("INC-001")), stack)
    }

    @Test
    fun openDetailOnlyFromMyIncidents() {
        val stack = stackOf(Home)
        assertFalse(stack.openIncidentDetail("INC-001"))
        assertEquals(listOf(Home), stack)
    }

    @Test
    fun backFromDetailThenFromListReachesHome() {
        val stack = stackOf(Home, MyIncidents, IncidentDetail("INC-001"))
        assertTrue(stack.navigateBack())
        assertEquals(listOf(Home, MyIncidents), stack)
        assertTrue(stack.navigateBack())
        assertEquals(listOf(Home), stack)
    }

    @Test
    fun backAtRootIsLeftToTheSystem() {
        listOf(Access, Home).forEach { root ->
            val stack = stackOf(root)
            assertFalse(stack.navigateBack())
            assertEquals(listOf(root), stack)
        }
    }

    @Test
    fun upArrowOnlyActsWhenItsScreenIsOnTop() {
        val detail = IncidentDetail("INC-003")
        val stack = stackOf(Home, MyIncidents, detail)
        assertTrue(stack.navigateUpFrom(detail))
        assertFalse(stack.navigateUpFrom(detail))
        assertEquals(listOf(Home, MyIncidents), stack)
        assertTrue(stack.navigateUpFrom(MyIncidents))
        assertEquals(listOf(Home), stack)
        assertFalse(stack.navigateUpFrom(Home))
        assertEquals(listOf(Home), stack)
    }
}
