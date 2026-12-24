package app.morphe.neocalculator.facts

import android.content.Context
import android.widget.TextView
import androidx.annotation.StringRes
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class FactDialog(context: Context, @StringRes fact: Int) : PopupDialog(context, R.string.fact_title, R.string.fact_text) {
    init {
        addContent(R.layout.popup_fact)
        findViewById<TextView>(R.id.fact).setText(fact)
        setPrimary(R.string.back)
    }
}
