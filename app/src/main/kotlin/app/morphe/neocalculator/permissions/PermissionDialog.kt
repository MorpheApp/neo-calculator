package app.morphe.neocalculator.permissions

import android.app.Activity
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class PermissionDialog(activity: Activity, askedBefore: Boolean = false) :
    PopupDialog(activity, R.string.permission_title, R.string.permission_text) {
    init {
        setCancelable(false)
        setIcon(R.drawable.ic_location_on)
        stackActions()
        setPrimary(R.string.permission_allow) { PermissionRequest(activity).ask() }
        if (askedBefore) {
            setSecondary(R.string.permission_stop)
        } else {
            setSecondary(R.string.permission_later) {
                activity.window.decorView.postDelayed({
                    if (!activity.isFinishing && !activity.isDestroyed) PermissionDialog(activity, askedBefore = true).show()
                }, 4000)
            }
        }
    }
}
