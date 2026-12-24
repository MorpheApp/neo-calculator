package app.morphe.neocalculator.plus

import android.content.Context
import app.morphe.neocalculator.PatchTarget

class NeoPlus(context: Context) {
    private val preferences = context.getSharedPreferences("neo_plus", Context.MODE_PRIVATE)

    @PatchTarget
    fun isActive(): Boolean = preferences.getBoolean("neo_plus_active", false)
}
