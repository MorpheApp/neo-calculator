package app.morphe.neocalculator.streak

import android.content.Context
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class StreakDialog(context: Context) : PopupDialog(context, R.string.streak_title, R.string.streak_text) {
    init {
        setIcon(R.drawable.ic_streak)
        setSecondary(R.string.streak_dismiss)
        setPrimary(R.string.streak_accept)
    }
}
