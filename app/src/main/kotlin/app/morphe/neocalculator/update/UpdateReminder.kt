package app.morphe.neocalculator.update

import app.morphe.neocalculator.PatchTarget

class UpdateReminder {
    /** A real update blocks every launch. Without one, the popup still blocks some launches. */
    @PatchTarget
    fun isDue(launches: Int, newerVersion: String?): Boolean =
        newerVersion != null || launches % LAUNCHES_PER_REMINDER == 0

    private companion object {
        const val LAUNCHES_PER_REMINDER = 4
    }
}
