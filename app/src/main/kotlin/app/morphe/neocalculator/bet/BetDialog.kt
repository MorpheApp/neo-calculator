package app.morphe.neocalculator.bet

import android.content.Context
import android.view.View
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class BetDialog(context: Context, question: String, limit: String, showResult: () -> Unit) : PopupDialog(
    context,
    context.getString(R.string.bet_title, question, limit),
    context.getString(R.string.bet_text),
) {
    init {
        setIcon(R.drawable.ic_trending_up)
        setFact(R.string.bet_fact)
        addContent(R.layout.popup_bet)
        for (id in listOf(R.id.bet_yes, R.id.bet_no)) {
            findViewById<View>(id).setOnClickListener {
                dismiss()
                showResult()
                BetResultDialog(context).show()
            }
        }
        setPrimary(R.string.bet_skip, action = showResult)
        setOnCancelListener { showResult() }
    }
}

class BetResultDialog(context: Context) : PopupDialog(context, R.string.bet_result_title, R.string.bet_result_text) {
    init {
        setIcon(R.drawable.ic_trending_up)
        setPrimary(R.string.close)
    }
}
