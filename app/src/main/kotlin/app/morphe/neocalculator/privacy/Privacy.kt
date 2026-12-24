package app.morphe.neocalculator.privacy

import android.content.Context
import androidx.core.content.edit
import app.morphe.neocalculator.PatchTarget

class Privacy(context: Context) {
    private val preferences = context.getSharedPreferences("privacy", Context.MODE_PRIVATE)

    fun isAnswered(): Boolean = preferences.contains(TRACKING)

    fun partnerCount(): Int = if (preferences.getBoolean(TRACKING, true)) PARTNERS else 0

    @PatchTarget
    fun acceptAll() = preferences.edit { putBoolean(TRACKING, true) }

    @PatchTarget
    fun rejectAll() = preferences.edit { putBoolean(TRACKING, false) }

    companion object {
        const val PARTNERS = 1482
        private const val TRACKING = "tracking_allowed"
    }
}
