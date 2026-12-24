package app.morphe.neocalculator.privacy

import android.content.Context
import android.widget.Toast
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class DataSharingDialog(context: Context) : PopupDialog(context, R.string.data_no_title, R.string.data_no_text) {
    init {
        stackActions()
        setPrimary(R.string.data_no_accept)
        setSecondary(R.string.data_no_read) { Toast.makeText(context, R.string.data_no_answer, Toast.LENGTH_LONG).show() }
    }
}
