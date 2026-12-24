package app.morphe.neocalculator.annoyances

import android.app.Activity
import android.content.Context
import androidx.core.content.edit
import app.morphe.neocalculator.integrity.ModifiedAppDialog
import app.morphe.neocalculator.integrity.SignatureCheck
import app.morphe.neocalculator.permissions.PermissionDialog
import app.morphe.neocalculator.permissions.PermissionRequest
import app.morphe.neocalculator.privacy.Privacy
import app.morphe.neocalculator.privacy.PrivacyDialog
import app.morphe.neocalculator.rating.RatingDialog
import app.morphe.neocalculator.rating.RatingReminder
import app.morphe.neocalculator.streak.StreakDialog
import app.morphe.neocalculator.streak.StreakReminder
import app.morphe.neocalculator.update.UpdateCheck
import app.morphe.neocalculator.update.UpdateDialog
import app.morphe.neocalculator.update.UpdateReminder
import kotlin.concurrent.thread

class LaunchPopups(private val activity: Activity) {
    private val preferences = activity.getSharedPreferences("launches", Context.MODE_PRIVATE)
    private val updateCheck = UpdateCheck(activity)
    private val updateReminder = UpdateReminder()
    var updateRequired = false
        private set

    /** Shows at most one popup per launch. Only a new release can put a second one on top. */
    fun onLaunch() {
        val launches = preferences.getInt(LAUNCHES, 0) + 1
        preferences.edit { putInt(LAUNCHES, launches) }

        val ratingReminder = RatingReminder(activity)
        val streakReminder = StreakReminder(activity)
        val permissionRequest = PermissionRequest(activity)
        when {
            !Privacy(activity).isAnswered() -> PrivacyDialog(activity).show()
            updateReminder.isDue(launches, updateCheck.newerVersion()) -> requireUpdate()
            ratingReminder.isDue(launches) -> {
                ratingReminder.onShown(launches)
                RatingDialog(activity).show()
            }
            permissionRequest.isDue(launches) -> {
                permissionRequest.onShown()
                PermissionDialog(activity).show()
            }
            streakReminder.isDue() -> {
                streakReminder.onShown()
                StreakDialog(activity).show()
            }
            !SignatureCheck(activity).isOriginal() -> ModifiedAppDialog(activity).show()
        }
        checkForUpdate(launches)
    }

    fun requireUpdate() {
        updateRequired = true
        UpdateDialog(activity, updateCheck.newerVersion()).show()
    }

    private fun checkForUpdate(launches: Int) {
        thread {
            updateCheck.refresh()
            activity.runOnUiThread { onChecked(launches) }
        }
    }

    private fun onChecked(launches: Int) {
        if (updateRequired || activity.isFinishing || activity.isDestroyed) return
        val newerVersion = updateCheck.newerVersion() ?: return
        if (updateReminder.isDue(launches, newerVersion)) requireUpdate()
    }

    private companion object {
        const val LAUNCHES = "launches"
    }
}
