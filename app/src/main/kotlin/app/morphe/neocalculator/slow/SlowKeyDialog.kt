package app.morphe.neocalculator.slow

import android.content.Context
import android.widget.Toast
import androidx.core.content.edit
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class SlowKeyDialog(context: Context) : PopupDialog(context, R.string.slow_title, R.string.slow_text) {
    init {
        setIcon(R.drawable.ic_hourglass_bottom)
        setFact(R.string.slow_fact)
        setSecondary(R.string.slow_wait)
        setPrimary(R.string.slow_buy) { Toast.makeText(context, R.string.slow_answer, Toast.LENGTH_LONG).show() }
    }

    companion object {
        private const val SHOWN = "slow_key_explained"

        fun showOnce(context: Context) {
            val preferences = context.getSharedPreferences("slow_key", Context.MODE_PRIVATE)
            if (preferences.getBoolean(SHOWN, false)) return
            preferences.edit { putBoolean(SHOWN, true) }
            SlowKeyDialog(context).show()
        }
    }
}
