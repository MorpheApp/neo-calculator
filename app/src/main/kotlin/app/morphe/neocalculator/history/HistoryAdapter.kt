package app.morphe.neocalculator.history

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import app.morphe.neoads.NeoNativeAd
import app.morphe.neoads.NeoNativeAdView
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R
import app.morphe.neocalculator.calculator.NumberFormatter

class HistoryAdapter : BaseAdapter() {
    private var rows = emptyList<Any>()

    @PatchTarget
    fun setRows(rows: List<Any>) {
        this.rows = rows
        notifyDataSetChanged()
    }

    override fun getCount(): Int = rows.size

    override fun getItem(position: Int): Any = rows[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun isEnabled(position: Int): Boolean = rows[position] is HistoryEntry

    override fun areAllItemsEnabled(): Boolean = false

    override fun getViewTypeCount(): Int = 3

    override fun getItemViewType(position: Int): Int = when (rows[position]) {
        is HistoryEntry -> 0
        is NeoNativeAd -> 1
        else -> 2
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val row = rows[position]
        val layout = when (row) {
            is HistoryEntry -> R.layout.item_history_result
            is NeoNativeAd -> R.layout.item_history_ad
            else -> R.layout.item_history_day
        }
        val view = convertView ?: LayoutInflater.from(parent.context).inflate(layout, parent, false)
        when (row) {
            is HistoryEntry -> {
                view.findViewById<TextView>(R.id.history_expression).text = row.expression
                view.findViewById<TextView>(R.id.history_result).text = NumberFormatter.group(row.result)
            }
            is NeoNativeAd -> view.findViewById<NeoNativeAdView>(R.id.history_ad).setAd(row)
            else -> (view as TextView).text = row as String
        }
        return view
    }
}
