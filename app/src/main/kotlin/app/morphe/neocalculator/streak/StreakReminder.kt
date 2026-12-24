package app.morphe.neocalculator.streak

import android.content.Context
import androidx.core.content.edit
import app.morphe.neocalculator.PatchTarget
import java.time.LocalDate

class StreakReminder(context: Context) {
    private val preferences = context.getSharedPreferences("streak", Context.MODE_PRIVATE)

    @PatchTarget
    fun isDue(): Boolean = preferences.getString(LAST_REMINDER, null) != LocalDate.now().toString()

    fun onShown() = preferences.edit { putString(LAST_REMINDER, LocalDate.now().toString()) }

    private companion object {
        const val LAST_REMINDER = "last_streak_reminder"
    }
}
