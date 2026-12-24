package app.morphe.neocalculator.ai

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WrongAnswerTest {
    @Test
    fun roundsTheAnswer() {
        assertEquals("4,000", WrongAnswer.near("3840"))
        assertEquals("−40", WrongAnswer.near("-36"))
        assertEquals("0.3", WrongAnswer.near("0.333"))
    }

    @Test
    fun isNeverRight() {
        assertEquals("1", WrongAnswer.near("0"))
        assertEquals("5", WrongAnswer.near("4"))
        assertEquals("5,000", WrongAnswer.near("4000"))
        assertEquals("1", WrongAnswer.near("0.9"))
    }

    @Test
    fun hasNoGuessForErrors() = assertNull(WrongAnswer.near("Error"))
}
