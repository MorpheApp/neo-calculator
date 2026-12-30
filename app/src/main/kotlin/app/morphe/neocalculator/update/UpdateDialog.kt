package app.morphe.neocalculator.update

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.util.Log
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class UpdateDialog(private val activity: Activity, newerVersion: String? = null) : PopupDialog(
    activity,
    activity.getString(R.string.update_title),
    if (newerVersion == null) activity.getString(R.string.update_text)
    else activity.getString(R.string.update_real_text, newerVersion, UpdateCheck(activity).installedVersion),
) {
    init {
        setCancelable(false)
        setSecondary(R.string.update_close) { activity.finishAffinity() }
        setPrimary(R.string.update_now, closes = false, ::openDownloads)
    }

    private fun openDownloads() {
        try {
            activity.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(DOWNLOADS)))
        } catch (e: ActivityNotFoundException) {
            Log.w("UpdateDialog", "No browser to open the downloads", e)
        }
    }

    private companion object {
        const val DOWNLOADS = "https://github.com/MorpheApp/neo-calculator/releases/latest"
    }
}
