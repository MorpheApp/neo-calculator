package app.morphe.neocalculator.cancel

import app.morphe.neocalculator.PatchTarget
import kotlin.math.roundToLong

class CancellationFee {
    /** Amounts are in cents. */
    @PatchTarget
    fun fee(monthlyPrice: Long, monthsLeft: Int): Long = (monthlyPrice * monthsLeft * 0.5).roundToLong()
}
