package app.morphe.neocalculator.converter

import kotlin.test.Test
import kotlin.test.assertEquals

class ConversionFeesTest {
    private val fees = ConversionFees()

    @Test
    fun takesBothFees() {
        val receipt = fees.receipt(23105)
        assertEquals(693, receipt.fee)
        assertEquals(58, receipt.feeForFee)
        assertEquals(22354, receipt.total)
    }

    @Test
    fun nothingCostsNothing() = assertEquals(0, fees.receipt(0).total)

    @Test
    fun feesAreNeverLargerThanTheAmount() {
        for (cents in 0L..10_000L) assert(fees.receipt(cents).total in 0..cents)
    }
}
