package app.morphe.neocalculator.ownership

import app.morphe.neocalculator.PatchTarget

class Ownership {
    private var uses = 0

    @PatchTarget
    fun isExpired(): Boolean {
        uses++
        return uses % 4 == 0
    }
}
