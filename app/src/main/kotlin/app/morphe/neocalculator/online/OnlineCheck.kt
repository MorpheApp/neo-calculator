package app.morphe.neocalculator.online

import app.morphe.neocalculator.PatchTarget

class OnlineCheck(private val hasConnection: () -> Boolean) {
    private var checks = 0

    /** The connection is real. The server is made up, and it is always down for every 9th calculation. */
    @PatchTarget
    fun isOnline(): Boolean {
        if (!hasConnection()) return false
        checks++
        return checks % 9 != 0
    }
}
