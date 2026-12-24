package app.morphe.neocalculator.plus

import android.content.Context
import app.morphe.neocalculator.R
import app.morphe.neocalculator.plans.PlansActivity
import app.morphe.neocalculator.popup.PopupDialog

class FreeVersionDialog(context: Context) : PopupDialog(context, R.string.free_title, R.string.free_text) {
    init {
        setFact(R.string.free_fact)
        stackActions()
        setPrimary(R.string.free_paid) { PlansActivity.open(context) }
        setSecondary(R.string.free_wanted) { FreeVersionFoundDialog(context).show() }
    }
}

class FreeVersionFoundDialog(context: Context) : PopupDialog(context, R.string.free_found_title, R.string.free_found_text) {
    init {
        setSecondary(R.string.free_add)
        setPrimary(R.string.free_see_plus) { PlansActivity.open(context) }
    }
}
