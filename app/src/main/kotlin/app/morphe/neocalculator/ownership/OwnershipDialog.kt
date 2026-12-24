package app.morphe.neocalculator.ownership

import android.content.Context
import android.widget.Toast
import app.morphe.neocalculator.R
import app.morphe.neocalculator.calculator.NumberFormatter
import app.morphe.neocalculator.popup.PopupDialog

class OwnershipDialog(context: Context, result: String, useResult: () -> Unit) : PopupDialog(
    context,
    context.getString(R.string.ownership_title, NumberFormatter.group(result)),
    context.getString(R.string.ownership_text),
) {
    init {
        setFact(R.string.ownership_fact)
        setSecondary(R.string.ownership_look)
        setPrimary(R.string.ownership_buy) { Toast.makeText(context, R.string.fake_shop, Toast.LENGTH_LONG).show() }
        setOnDismissListener { useResult() }
    }
}
