package app.morphe.neocalculator.bet

import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.calculator.NumberFormatter
import java.math.BigDecimal

class Bet {
    private var calculations = 0

    @PatchTarget
    fun isDue(): Boolean {
        calculations++
        return calculations % 6 == 0
    }

    companion object {
        /** The number just below [result], or null when [result] is not a plain whole number. */
        fun limit(result: String): String? {
            val number = result.toLongOrNull() ?: return null
            return NumberFormatter.group(NumberFormatter.format(BigDecimal(number - 1)))
        }
    }
}
