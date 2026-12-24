package app.morphe.neocalculator.ads

import kotlin.random.Random

object AdSchedule {
    /** The chance in percent of an ad after 1 to 7 calculations. */
    private val CHANCES = listOf(25, 25, 20, 12, 8, 6, 4)

    fun calculationsUntilNextAd(random: Random = Random): Int {
        var roll = random.nextInt(CHANCES.sum())
        return 1 + CHANCES.indexOfFirst { chance ->
            roll -= chance
            roll < 0
        }
    }
}
