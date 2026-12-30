package app.morphe.neocalculator.flags

import android.content.Context
import androidx.core.content.edit
import app.morphe.neocalculator.PatchTarget
import kotlin.random.Random

/** Features that every install already has, but that are only turned on for some of them. */
class FeatureFlags(context: Context) {
    private val preferences = context.getSharedPreferences("feature_flags", Context.MODE_PRIVATE)

    /** The same install always gets the same answer for a flag. */
    @PatchTarget
    fun isEnabled(flag: Long, percentOfUsers: Int): Boolean =
        Random(flag xor installId()).nextInt(100) < percentOfUsers

    private fun installId(): Long {
        if (!preferences.contains(INSTALL_ID)) preferences.edit { putLong(INSTALL_ID, Random.nextLong()) }
        return preferences.getLong(INSTALL_ID, 0)
    }

    companion object {
        /** We are rolling this out carefully. It has been at 0% since the first release. */
        const val CLEAR_HISTORY = 45_410_207L
        const val AI_BUTTON = 45_398_116L

        private const val INSTALL_ID = "install_id"
    }
}
