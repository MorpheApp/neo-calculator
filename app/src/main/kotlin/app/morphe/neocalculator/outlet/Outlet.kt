package app.morphe.neocalculator.outlet

import app.morphe.neocalculator.PatchTarget

class Outlet {
    private var visits = 0

    @PatchTarget
    fun isOpen(): Boolean {
        visits++
        return visits % 3 == 0
    }
}
