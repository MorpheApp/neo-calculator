package app.morphe.neocalculator.privacy

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R
import java.util.Locale

class PrivacyDialog(context: Context) : Dialog(context, R.style.Theme_Neo_Dialog) {
    private val privacy = Privacy(context)
    private val partners = context.resources.getStringArray(R.array.privacy_partners)
    private var rejected = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setCancelable(false)
        setContentView(R.layout.dialog_privacy)
        findViewById<View>(R.id.privacy_accept).setOnClickListener { onAcceptClick() }
        findViewById<View>(R.id.privacy_reject).setOnClickListener { showNextPartner() }
        findViewById<View>(R.id.privacy_reject_rest).setOnClickListener { onRejectClick() }
    }

    @PatchTarget
    fun onAcceptClick() {
        privacy.acceptAll()
        dismiss()
    }

    @PatchTarget
    fun onRejectClick() {
        privacy.rejectAll()
        dismiss()
    }

    private fun showNextPartner() {
        rejected++
        findViewById<TextView>(R.id.privacy_title).text =
            context.getString(R.string.privacy_partner_title, count(rejected))
        findViewById<TextView>(R.id.privacy_text).text =
            context.getString(R.string.privacy_partner_text, partners[(rejected - 1) % partners.size])
        findViewById<Button>(R.id.privacy_reject).setText(R.string.privacy_partner_reject)
        if (rejected < PARTNERS_BEFORE_SHORTCUT) return
        findViewById<Button>(R.id.privacy_reject_rest).apply {
            visibility = View.VISIBLE
            text = context.getString(R.string.privacy_reject_rest, count(Privacy.PARTNERS - rejected + 1))
        }
        if (rejected == Privacy.PARTNERS) findViewById<View>(R.id.privacy_reject).visibility = View.GONE
    }

    private fun count(number: Int) = String.format(Locale.US, "%,d", number)

    private companion object {
        const val PARTNERS_BEFORE_SHORTCUT = 4
    }
}
