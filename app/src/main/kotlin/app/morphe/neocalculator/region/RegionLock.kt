package app.morphe.neocalculator.region

import app.morphe.neocalculator.PatchTarget

class RegionLock {
    @PatchTarget
    fun isLocked(result: String): Boolean = result == "7"
}
