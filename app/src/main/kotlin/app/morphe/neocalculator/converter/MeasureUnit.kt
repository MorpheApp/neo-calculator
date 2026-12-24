package app.morphe.neocalculator.converter

import android.content.Context
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R

/** [size] is measured in dollars, meters or kilograms. */
class MeasureUnit(val name: String, val symbol: String, val size: Double) {
    fun convert(amount: Double, to: MeasureUnit): Double = amount * size / to.size

    override fun toString(): String = name
}

enum class UnitCategory {
    CURRENCY, LENGTH, WEIGHT;

    @PatchTarget
    fun units(context: Context, rates: Rates): List<MeasureUnit> = when (this) {
        CURRENCY -> rates.perDollar.map { (name, rate) -> MeasureUnit(name, name, 1 / rate) }
        LENGTH -> listOf(
            MeasureUnit(context.getString(R.string.unit_meters), "m", 1.0),
            MeasureUnit(context.getString(R.string.unit_kilometers), "km", 1000.0),
            MeasureUnit(context.getString(R.string.unit_feet), "ft", 0.3048),
            MeasureUnit(context.getString(R.string.unit_miles), "mi", 1609.344),
            MeasureUnit(context.getString(R.string.unit_inches), "in", 0.0254),
        )
        WEIGHT -> listOf(
            MeasureUnit(context.getString(R.string.unit_kilograms), "kg", 1.0),
            MeasureUnit(context.getString(R.string.unit_grams), "g", 0.001),
            MeasureUnit(context.getString(R.string.unit_pounds), "lb", 0.45359237),
            MeasureUnit(context.getString(R.string.unit_ounces), "oz", 0.028349523125),
        )
    }
}
