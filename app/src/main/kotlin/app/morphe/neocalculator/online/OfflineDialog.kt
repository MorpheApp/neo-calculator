package app.morphe.neocalculator.online

import android.content.Context
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class OfflineDialog(context: Context, question: String, hasConnection: Boolean, tryAgain: () -> Unit) : PopupDialog(
    context,
    if (hasConnection) context.getString(R.string.offline_title, question) else context.getString(R.string.no_connection_title),
    if (hasConnection) context.getString(R.string.offline_text) else context.getString(R.string.no_connection_text, question),
) {
    init {
        setIcon(R.drawable.ic_cloud_off)
        setSecondary(R.string.offline_fingers)
        setPrimary(R.string.offline_retry, action = tryAgain)
    }
}
