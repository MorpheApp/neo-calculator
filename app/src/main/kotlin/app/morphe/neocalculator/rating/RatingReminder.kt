package app.morphe.neocalculator.rating

import android.content.Context
import androidx.core.content.edit
import app.morphe.neocalculator.PatchTarget

class RatingReminder(context: Context) {
    private val preferences = context.getSharedPreferences("rating", Context.MODE_PRIVATE)

    @PatchTarget
    fun isDue(launches: Int): Boolean =
        !preferences.getBoolean(RATED, false) && launches >= preferences.getInt(NEXT_REMINDER, LAUNCHES_PER_REMINDER)

    fun onShown(launches: Int) = preferences.edit { putInt(NEXT_REMINDER, launches + LAUNCHES_PER_REMINDER) }

    fun onRated() = preferences.edit { putBoolean(RATED, true) }

    private companion object {
        const val LAUNCHES_PER_REMINDER = 10
        const val RATED = "rated"
        const val NEXT_REMINDER = "next_rating_reminder"
    }
}
