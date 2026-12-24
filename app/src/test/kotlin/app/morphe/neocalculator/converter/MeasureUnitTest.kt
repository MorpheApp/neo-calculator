package app.morphe.neocalculator.converter

import kotlin.test.Test
import kotlin.test.assertEquals

class MeasureUnitTest {
    @Test
    fun convertsBothWays() {
        val miles = MeasureUnit("Miles", "mi", 1609.344)
        val feet = MeasureUnit("Feet", "ft", 0.3048)
        assertEquals(5280.0, miles.convert(1.0, feet), 1e-9)
        assertEquals(1.0, feet.convert(5280.0, miles), 1e-9)
    }
}
