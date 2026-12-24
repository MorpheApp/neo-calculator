package app.morphe.neocalculator.calculator

import app.morphe.neocalculator.PatchTarget
import java.math.BigDecimal
import java.math.MathContext

class Evaluator {
    /** Takes an expression as typed or as displayed, such as "1,280 × 3" or "200 + 10%". */
    @PatchTarget
    fun evaluate(expression: String): String {
        val text = expression.replace(",", "").replace(" ", "").replace('−', '-')
        return try {
            NumberFormatter.format(Parser(text).parse())
        } catch (_: ArithmeticException) {
            ERROR
        } catch (_: NumberFormatException) {
            ERROR
        }
    }

    private class Parser(private val text: String) {
        private var position = 0

        fun parse(): BigDecimal {
            var total = term(BigDecimal.ONE)
            while (position < text.length) {
                total = when (text[position++]) {
                    '+' -> total.add(term(total), PRECISION)
                    '-' -> total.subtract(term(total), PRECISION)
                    else -> throw NumberFormatException()
                }
            }
            return total
        }

        /** A percent that stands alone is a share of [percentBase], as in 200 + 10%. */
        private fun term(percentBase: BigDecimal): BigDecimal {
            var value = number()
            if (takePercent()) {
                value = value.movePointLeft(2)
                if (!atFactor()) return value.multiply(percentBase, PRECISION)
            }
            while (atFactor()) {
                val divide = text[position++] == '÷'
                var factor = number()
                if (takePercent()) factor = factor.movePointLeft(2)
                value = if (divide) value.divide(factor, PRECISION) else value.multiply(factor, PRECISION)
            }
            return value
        }

        private fun atFactor() = position < text.length && text[position] in "×÷"

        private fun takePercent(): Boolean {
            if (position >= text.length || text[position] != '%') return false
            position++
            return true
        }

        private fun number(): BigDecimal {
            val match = NUMBER.matchAt(text, position) ?: throw NumberFormatException()
            position = match.range.last + 1
            return BigDecimal(match.value)
        }
    }

    companion object {
        const val ERROR = "Error"
        private val PRECISION = MathContext.DECIMAL128
        private val NUMBER = Regex("""-?\d+(\.\d*)?(e-?\d+)?""")
    }
}
