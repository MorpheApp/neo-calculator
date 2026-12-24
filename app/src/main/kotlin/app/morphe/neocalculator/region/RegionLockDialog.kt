package app.morphe.neocalculator.region

import android.content.Context
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class RegionLockDialog(context: Context, useOtherNumber: () -> Unit) :
    PopupDialog(context, R.string.region_title, R.string.region_text) {
    init {
        setIcon(R.drawable.ic_public)
        setSecondary(R.string.region_wait)
        setPrimary(R.string.region_replace, action = useOtherNumber)
    }
}
