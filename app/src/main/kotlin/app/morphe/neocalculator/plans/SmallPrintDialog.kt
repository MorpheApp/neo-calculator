package app.morphe.neocalculator.plans

import android.content.Context
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class SmallPrintDialog(context: Context) : PopupDialog(context, R.string.small_print_title, R.string.small_print_text) {
    init {
        setFact(R.string.cancel_fee_fact)
        setPrimary(R.string.small_print_close)
    }
}
