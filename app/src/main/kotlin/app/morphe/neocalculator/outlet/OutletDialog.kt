package app.morphe.neocalculator.outlet

import android.content.Context
import android.graphics.Paint
import android.view.ViewGroup
import android.widget.TextView
import app.morphe.neocalculator.R
import app.morphe.neocalculator.popup.PopupDialog

class OutletDialog(context: Context) : PopupDialog(context, R.string.outlet_title, R.string.outlet_text) {
    init {
        setIcon(R.drawable.ic_sell)
        setFact(R.string.outlet_fact)
        addContent(R.layout.popup_outlet)
        val offers = findViewById<ViewGroup>(R.id.outlet_offers)
        for ((number, oldPrice, price) in OFFERS) {
            val row = layoutInflater.inflate(R.layout.item_outlet_offer, offers, false)
            row.findViewById<TextView>(R.id.offer_number).text = number
            row.findViewById<TextView>(R.id.offer_old_price).run {
                text = oldPrice
                paintFlags = paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            }
            row.findViewById<TextView>(R.id.offer_price).text = price
            offers.addView(row)
        }
        setPrimary(R.string.outlet_leave)
    }

    private companion object {
        val OFFERS = listOf(
            Triple("3,840", "$99", "$4"),
            Triple("963.125", "$80", "$3"),
            Triple("36", "$75", "$2"),
        )
    }
}
