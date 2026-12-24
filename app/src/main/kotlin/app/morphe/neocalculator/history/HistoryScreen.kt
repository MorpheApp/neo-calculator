package app.morphe.neocalculator.history

import android.app.Activity
import android.widget.ListView
import android.widget.TextView
import app.morphe.neocalculator.R
import app.morphe.neocalculator.outlet.Outlet
import app.morphe.neocalculator.outlet.OutletDialog
import app.morphe.neocalculator.ownership.Ownership
import app.morphe.neocalculator.ownership.OwnershipDialog

class HistoryScreen(private val activity: Activity, onEntryClick: (HistoryEntry) -> Unit) {
    private val store = HistoryStore(activity)
    private val rows = HistoryRows(activity)
    private val adapter = HistoryAdapter()
    private val ownership = Ownership()
    private val outlet = Outlet()

    init {
        val list = activity.findViewById<ListView>(R.id.history_list)
        list.adapter = adapter
        list.setOnItemClickListener { _, _, position, _ ->
            val entry = adapter.getItem(position) as? HistoryEntry ?: return@setOnItemClickListener
            if (ownership.isExpired()) OwnershipDialog(activity, entry.result) { onEntryClick(entry) }.show()
            else onEntryClick(entry)
        }
    }

    fun onShown() {
        val entries = store.entries()
        activity.findViewById<TextView>(R.id.history_count).text =
            activity.resources.getQuantityString(R.plurals.history_count, entries.size, entries.size)
        adapter.setRows(rows.build(entries))
        if (outlet.isOpen()) OutletDialog(activity).show()
    }
}
