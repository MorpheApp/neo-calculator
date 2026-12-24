package app.morphe.neocalculator.cancel

import android.content.Context
import android.widget.TextView
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog
import java.math.BigDecimal

class CancelFeeDialog(context: Context) : PopupDialog(context, R.string.cancel_fee_title, R.string.cancel_fee_text) {
    init {
        val fee = CancellationFee().fee(MONTHLY_PRICE, MONTHS_LEFT)
        addContent(R.layout.popup_cancel_fee)
        findViewById<TextView>(R.id.cancel_fee_price).text = dollars(MONTHLY_PRICE)
        findViewById<TextView>(R.id.cancel_fee_months).text = context.getString(R.string.cancel_fee_months_value, MONTHS_LEFT)
        findViewById<TextView>(R.id.cancel_fee_total).text = dollars(fee)
        setFact(R.string.cancel_fee_fact)
        stackActions()
        setPrimary(R.string.cancel_stay)
        setSecondary(R.string.cancel_fee_pay) { CancelPaymentFailedDialog(context).show() }
    }

    private fun dollars(cents: Long) = "$" + BigDecimal.valueOf(cents, 2).toPlainString()

    private companion object {
        const val MONTHLY_PRICE = 699L
        const val MONTHS_LEFT = 10
    }
}

class CancelPaymentFailedDialog(context: Context) :
    PopupDialog(context, R.string.neo_plus_failed_title, R.string.cancel_fee_failed_text) {
    init {
        setPrimary(R.string.cancel_fee_failed_next) { CancelCallDialog(context).show() }
    }
}
