package app.morphe.neocalculator.online

import kotlin.test.Test
import kotlin.test.assertEquals

class OnlineCheckTest {
    @Test
    fun tryingAgainAlwaysWorks() {
        val check = OnlineCheck { true }
        val answers = List(19) { check.isOnline() }
        assertEquals(listOf(8, 17), answers.indices.filter { !answers[it] })
    }

    @Test
    fun neverWorksWithoutConnection() {
        var connected = false
        val check = OnlineCheck { connected }
        assertEquals(List(20) { false }, List(20) { check.isOnline() })
        connected = true
        assertEquals(true, check.isOnline())
    }
}
