package app.morphe.neocalculator.share

import android.content.Context
import android.content.Intent
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R

class ResultSharer(private val context: Context) {
    @PatchTarget
    fun onShareClick(result: String) {
        TipDialog(context) { share(result) }.show()
    }

    @PatchTarget
    fun share(result: String) {
        val text = "$result\nSent from Neo calculator. I did not add this line.\n$LINK"
        val intent = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text)
        context.startActivity(Intent.createChooser(intent, context.getString(R.string.share_result)))
    }

    private companion object {
        const val LINK = "https://neo-calculator.example/?src=share&uid=8f31c"
    }
}
