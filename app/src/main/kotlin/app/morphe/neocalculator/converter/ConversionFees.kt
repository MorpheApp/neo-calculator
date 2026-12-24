package app.morphe.neocalculator.converter

import app.morphe.neocalculator.PatchTarget
import kotlin.math.roundToLong

/** All amounts are in cents, so the lines of the receipt always add up. */
class Receipt(val converted: Long, val fee: Long, val feeForFee: Long) {
    val total: Long
        get() = converted - fee - feeForFee
}

class ConversionFees {
    @PatchTarget
    fun receipt(converted: Long): Receipt {
        val fee = (converted * 0.03).roundToLong()
        val feeForFee = (converted * 0.0025).roundToLong()
        return Receipt(converted, fee, feeForFee)
    }
}
