package app.morphe.neocalculator.settings

import android.content.Context
import androidx.core.content.edit
import app.morphe.neocalculator.plus.NeoPlus

class Settings(context: Context) {
    private val preferences = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
    private val neoPlus = NeoPlus(context)

    var theme: NeoTheme
        get() = preferences.getString("theme", null).let { id -> NeoTheme.entries.find { it.id == id } } ?: NeoTheme.SLATE
        set(value) = preferences.edit { putString("theme", value.id) }

    var vibration: VibrationStrength
        get() = preferences.getString("vibration", null).let { id -> VibrationStrength.entries.find { it.id == id } }
            ?.takeIf { !it.needsPlus || neoPlus.isActive() }
            ?: VibrationStrength.MEDIUM
        set(value) = preferences.edit { putString("vibration", value.id) }

    var sharesData: Boolean
        get() = preferences.getBoolean("share_data", true)
        set(value) = preferences.edit { putBoolean("share_data", value) }
}
