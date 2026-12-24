package app.morphe.neocalculator.slow

import app.morphe.neocalculator.PatchTarget

class SlowKey {
    @PatchTarget
    fun delayFor(key: Char): Long = if (key == '8') 700 else 0
}
