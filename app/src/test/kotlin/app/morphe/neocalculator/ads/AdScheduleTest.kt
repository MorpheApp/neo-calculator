package app.morphe.neocalculator.ads

import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AdScheduleTest {
    private val random = Random(1)
    private val waits = List(100_000) { AdSchedule.calculationsUntilNextAd(random) }

    @Test
    fun waitsOneToSevenCalculations() = assertEquals((1..7).toSet(), waits.toSet())

    @Test
    fun mostAdsComeWithinThreeCalculations() {
        val early = waits.count { it <= 3 } / waits.size.toDouble()
        assertTrue(early in 0.68..0.72, "was $early")
    }
}
