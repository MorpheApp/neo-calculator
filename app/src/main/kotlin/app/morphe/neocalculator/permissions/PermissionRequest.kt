package app.morphe.neocalculator.permissions

import android.Manifest
import android.app.Activity
import android.content.Context
import androidx.core.content.edit
import app.morphe.neocalculator.PatchTarget

class PermissionRequest(private val activity: Activity) {
    private val preferences = activity.getSharedPreferences("permissions", Context.MODE_PRIVATE)

    @PatchTarget
    fun isDue(launches: Int): Boolean = launches >= 3 && !preferences.getBoolean(ASKED, false)

    fun onShown() = preferences.edit { putBoolean(ASKED, true) }

    @PatchTarget
    fun ask() = activity.requestPermissions(
        arrayOf(
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.READ_CONTACTS,
            Manifest.permission.RECORD_AUDIO,
        ),
        0,
    )

    private companion object {
        const val ASKED = "asked"
    }
}
