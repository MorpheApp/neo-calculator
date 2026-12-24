package app.morphe.neocalculator.calculator

import kotlin.test.Test
import kotlin.test.assertEquals

class EvaluatorTest {
    private fun check(expression: String, expected: String) =
        assertEquals(expected, Evaluator().evaluate(expression), expression)

    @Test
    fun arithmetic() {
        check("1,280 × 3", "3840")
        check("3852.5 ÷ 4", "963.125")
        check("64 − 100", "-36")
        check("−36 + 6", "-30")
        check("42", "42")
        check("5. + 1", "6")
    }

    @Test
    fun precedence() {
        check("2 + 3 × 4", "14")
        check("20 − 6 ÷ 2 − 1", "16")
        check("100 ÷ 10 ÷ 5", "2")
    }

    @Test
    fun decimalsAreExact() {
        check("0.1 + 0.2", "0.3")
        check("1.1 × 1.1", "1.21")
        check("1 ÷ 3 × 3", "1")
        check("0.3 − 0.1 − 0.2", "0")
    }

    @Test
    fun percent() {
        check("200 + 10%", "220")
        check("200 − 10%", "180")
        check("100 − 10% − 10%", "81")
        check("15% × 240", "36")
        check("240 × 15%", "36")
        check("50 ÷ 10%", "500")
        check("200 + 50 × 10%", "205")
        check("100 + 10% × 2", "100.2")
        check("50%", "0.5")
    }

    @Test
    fun longResults() {
        check("999999999 × 9", "8999999991")
        check("999999999 × 999999999", "1e18")
        check("123456789 × 1000", "1.23457e11")
        check("1 ÷ 3", "0.3333333333")
        check("2 ÷ 3", "0.6666666667")
        check("1 ÷ 81000", "0.0000123457")
        check("1 ÷ 3000000", "3.33333e-7")
        check("1.5e10 ÷ 10", "1500000000")
        check("3.33333e−7 × 3", "9.99999e-7")
    }

    @Test
    fun errors() {
        check("1 ÷ 0", "Error")
        check("0 ÷ 0", "Error")
        check("5 ÷ 0%", "Error")
        check("", "Error")
        check("5 +", "Error")
        check("5 5", "55")
        check("Error", "Error")
    }
}
