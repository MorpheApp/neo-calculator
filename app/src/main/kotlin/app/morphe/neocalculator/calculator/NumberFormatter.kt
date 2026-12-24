package app.morphe.neocalculator.calculator

import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

internal object NumberFormatter {
    private const val RESULT_DIGITS = 10
    private const val EXPONENT_DIGITS = 6
    private val UPPER = BigDecimal("1e10")
    private val LOWER = BigDecimal("1e-6")

    fun format(value: BigDecimal): String {
        if (value.signum() == 0) return "0"
        val rounded = value.round(MathContext(RESULT_DIGITS, RoundingMode.HALF_UP))
        if (rounded.abs() >= UPPER || rounded.abs() < LOWER) return formatExponent(value)
        val fixed = if (rounded.scale() > RESULT_DIGITS) value.setScale(RESULT_DIGITS, RoundingMode.HALF_UP) else rounded
        return fixed.stripTrailingZeros().toPlainString()
    }

    private fun formatExponent(value: BigDecimal): String {
        val rounded = value.round(MathContext(EXPONENT_DIGITS, RoundingMode.HALF_UP)).stripTrailingZeros()
        val exponent = rounded.precision() - rounded.scale() - 1
        return rounded.movePointLeft(exponent).stripTrailingZeros().toPlainString() + "e" + exponent
    }

    fun group(number: String): String {
        val digits = number.removePrefix("-")
        if (digits.firstOrNull()?.isDigit() != true) return number
        val whole = digits.takeWhile { it.isDigit() }
        val grouped = whole.reversed().chunked(3).joinToString(",").reversed()
        val sign = if (number.startsWith("-")) "−" else ""
        return sign + grouped + digits.drop(whole.length).replace('-', '−')
    }
}
