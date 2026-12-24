package app.morphe.neocalculator.calculator

import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals

class CalculatorTest {
    private val calculator = Calculator(Evaluator())

    private fun type(keys: String) = keys.forEach { calculator.press(it) }

    private fun check(expression: String, display: String) {
        assertEquals(expression, calculator.expression)
        assertEquals(display, calculator.display)
    }

    @Test
    fun startsAtZero() = check("", "0")

    @Test
    fun typing() {
        type("1280×3")
        check("1,280 × 3", "3")
        type("=")
        check("1,280 × 3", "3840")
    }

    @Test
    fun chainsFromResult() {
        type("1280×3=+12.5=")
        check("3,840 + 12.5", "3852.5")
    }

    @Test
    fun digitAfterResultStartsOver() {
        type("2+3=7")
        check("7", "7")
    }

    @Test
    fun negativeResult() {
        type("64−100=+6=")
        check("−36 + 6", "-30")
    }

    @Test
    fun divisionByZeroRecovers() {
        type("1÷0=")
        check("1 ÷ 0", "Error")
        type("+%=")
        check("1 ÷ 0", "Error")
        type("5+1=")
        check("5 + 1", "6")
    }

    @Test
    fun deleteClearsError() {
        type("1÷0=⌫")
        check("", "0")
    }

    @Test
    fun operatorReplacesOperator() {
        type("5+×2=")
        check("5 × 2", "10")
    }

    @Test
    fun operatorFirstStartsFromZero() {
        type("−5=")
        check("0 − 5", "-5")
    }

    @Test
    fun equalsNeedsCompleteExpression() {
        type("5+=")
        check("5 +", "5")
        type("⌫=")
        check("5", "5")
    }

    @Test
    fun percentKey() {
        type("200+10%")
        check("200 + 10%", "10")
        type("%5=")
        check("200 + 10%", "220")
        type("%=")
        check("220%", "2.2")
    }

    @Test
    fun decimalPoint() {
        type("..5.1")
        check("0.51", "0.51")
        type("C007")
        check("7", "7")
    }

    @Test
    fun digitLimit() {
        type("12345678901")
        check("123,456,789", "123456789")
    }

    @Test
    fun deleting() {
        type("12+3⌫")
        check("12 +", "12")
        type("⌫⌫⌫⌫")
        check("", "0")
    }

    @Test
    fun exponentIsDeletedWhole() {
        type("999999999×999999999=+⌫5")
        check("1e18", "1e18")
        type("⌫")
        check("", "0")
    }

    @Test
    fun reportsOnlyFinishedCalculations() {
        assertEquals(listOf(false, false, false, true, false), "2+3==".map(calculator::press))
        assertEquals(listOf(false, false), "+=".map(calculator::press))
    }

    @Test
    fun savesAndRestores() {
        type("2+3=")
        val copy = Calculator(Evaluator()).apply { restore(calculator.save()) }
        assertEquals("2 + 3", copy.expression)
        assertEquals("5", copy.display)
        assertContentEquals(calculator.save(), copy.save())
    }

    @Test
    fun summaryOfFinishedCalculation() {
        type("1280×3=")
        assertEquals("1,280 × 3 = 3,840", calculator.summary)
    }

    @Test
    fun summaryIgnoresWaitingOperator() {
        assertEquals("0", calculator.summary)
        type("1280×3+")
        assertEquals("1,280 × 3 = 3,840", calculator.summary)
    }

    @Test
    fun summaryOfSingleNumber() {
        type("1280")
        assertEquals("1,280", calculator.summary)
    }

    @Test
    fun loadedResultContinues() {
        calculator.load("1,280 × 3", "3840")
        check("1,280 × 3", "3840")
        type("+1=")
        check("3,840 + 1", "3841")
    }

    @Test
    fun digitAfterLoadedResultStartsOver() {
        calculator.load("1,280 × 3", "3840")
        type("5")
        check("5", "5")
    }
}
