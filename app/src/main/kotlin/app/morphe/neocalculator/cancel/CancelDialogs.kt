package app.morphe.neocalculator.cancel

import android.content.Context
import android.view.View
import android.widget.Toast
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class CancelDialog(context: Context) : PopupDialog(context, R.string.cancel_start_title, R.string.cancel_start_text) {
    init {
        setFact(R.string.cancel_fact)
        setSecondary(R.string.cancel_next) { CancelReasonDialog(context).show() }
        setPrimary(R.string.cancel_stay)
    }
}

class CancelReasonDialog(context: Context) : PopupDialog(context, R.string.cancel_reason_title, R.string.cancel_reason_text) {
    init {
        addContent(R.layout.popup_cancel_reasons)
        for (id in listOf(R.id.cancel_accident, R.id.cancel_love, R.id.cancel_forced)) {
            findViewById<View>(id).setOnClickListener {
                dismiss()
                CancelFeeDialog(context).show()
            }
        }
        setPrimary(R.string.cancel_stay)
    }
}

class CancelCallDialog(context: Context) : PopupDialog(context, R.string.cancel_call_title, R.string.cancel_call_text) {
    init {
        setIcon(R.drawable.ic_call)
        setSecondary(R.string.cancel_save_date) { Toast.makeText(context, R.string.cancel_no_date, Toast.LENGTH_LONG).show() }
        setPrimary(R.string.cancel_stay)
    }
}
