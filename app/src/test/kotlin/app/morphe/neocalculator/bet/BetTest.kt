package app.morphe.neocalculator.bet

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class BetTest {
    @Test
    fun limitIsJustBelowTheResult() {
        assertEquals("3,839", Bet.limit("3840"))
        assertEquals("0", Bet.limit("1"))
        assertEquals("−37", Bet.limit("-36"))
    }

    @Test
    fun onlyWholeNumbersGetABet() {
        assertNull(Bet.limit("963.125"))
        assertNull(Bet.limit("1.5e12"))
        assertNull(Bet.limit("Error"))
    }
}
