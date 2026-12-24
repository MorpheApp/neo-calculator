package app.morphe.neocalculator.cancel

import kotlin.test.Test
import kotlin.test.assertEquals

class CancellationFeeTest {
    @Test
    fun takesHalfOfTheMonthsLeft() {
        assertEquals(3495, CancellationFee().fee(699, 10))
        assertEquals(0, CancellationFee().fee(699, 0))
    }
}
