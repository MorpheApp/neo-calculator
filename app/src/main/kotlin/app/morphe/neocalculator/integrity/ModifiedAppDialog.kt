package app.morphe.neocalculator.integrity

import android.content.Context
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class ModifiedAppDialog(context: Context) : PopupDialog(context, R.string.modified_title, R.string.modified_text) {
    init {
        setPrimary(R.string.modified_continue)
    }
}
