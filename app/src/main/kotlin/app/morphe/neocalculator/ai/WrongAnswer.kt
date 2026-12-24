package app.morphe.neocalculator.ai

import app.morphe.neocalculator.calculator.Evaluator
import app.morphe.neocalculator.calculator.NumberFormatter
import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

object WrongAnswer {
    /** Returns a round number that is never the right answer, or null when [result] is not a number. */
    fun near(result: String): String? {
        if (result == Evaluator.ERROR) return null
        val value = BigDecimal(result)
        if (value.signum() == 0) return "1"
        val guess = value.round(MathContext(1, RoundingMode.HALF_UP))
        val wrong = if (guess.compareTo(value) == 0) guess + guess.ulp() else guess
        return NumberFormatter.group(NumberFormatter.format(wrong))
    }
}
