package app.morphe.neocalculator.share

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Toast
import app.morphe.neocalculator.R

class TipDialog(context: Context, private val next: () -> Unit) : Dialog(context, R.style.Theme_Neo_Dialog) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dialog_tip)
        for (id in listOf(R.id.tip_20, R.id.tip_25, R.id.tip_30)) {
            findViewById<View>(id).setOnClickListener {
                Toast.makeText(context, R.string.tip_thanks, Toast.LENGTH_LONG).show()
                proceed()
            }
        }
        findViewById<View>(R.id.tip_decline).setOnClickListener { proceed() }
    }

    private fun proceed() {
        dismiss()
        next()
    }
}
