package app.morphe.neocalculator.plus

import android.content.Context
import android.view.View
import android.widget.TextView
import androidx.annotation.StringRes
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog
import app.morphe.neocalculator.settings.NeoTheme
import app.morphe.neocalculator.settings.VibrationStrength

/** Offers one locked option on its own, or everything. */
class LockedDialog private constructor(context: Context, name: String, @StringRes text: Int) :
    PopupDialog(context, context.getString(R.string.locked_title, name), context.getString(text)) {
    constructor(context: Context, theme: NeoTheme) :
        this(context, context.getString(theme.label), R.string.locked_theme_text)

    constructor(context: Context, vibration: VibrationStrength) :
        this(context, context.getString(vibration.fullName), R.string.locked_vibration_text)

    init {
        setIcon(R.drawable.ic_lock)
        addContent(R.layout.popup_offers)
        findViewById<TextView>(R.id.offer_one_name).text = context.getString(R.string.offer_one, name)
        for (id in listOf(R.id.offer_one, R.id.offer_everything)) {
            findViewById<View>(id).setOnClickListener {
                dismiss()
                LockedPaymentFailedDialog(context, name).show()
            }
        }
        setSecondary(R.string.locked_decline)
    }
}

class LockedPaymentFailedDialog(context: Context, name: String) : PopupDialog(
    context,
    context.getString(R.string.neo_plus_failed_title),
    context.getString(R.string.locked_failed_text, name),
) {
    init {
        setPrimary(R.string.locked_failed_close)
    }
}
