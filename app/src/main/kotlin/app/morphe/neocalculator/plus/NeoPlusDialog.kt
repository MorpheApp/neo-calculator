package app.morphe.neocalculator.plus

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import app.morphe.neocalculator.R

class NeoPlusDialog(context: Context) : Dialog(context, R.style.Theme_Neo_Dialog) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dialog_neo_plus)
        findViewById<View>(R.id.neo_plus_decline).setOnClickListener { dismiss() }
        findViewById<View>(R.id.neo_plus_buy).setOnClickListener { showPaymentFailed() }
    }

    private fun showPaymentFailed() {
        findViewById<TextView>(R.id.neo_plus_title).setText(R.string.neo_plus_failed_title)
        findViewById<TextView>(R.id.neo_plus_text).setText(R.string.neo_plus_failed_text)
        findViewById<View>(R.id.neo_plus_note).visibility = View.VISIBLE
        findViewById<View>(R.id.neo_plus_decline).visibility = View.GONE
        findViewById<Button>(R.id.neo_plus_buy).apply {
            setText(R.string.neo_plus_failed_close)
            setOnClickListener { dismiss() }
        }
    }
}
