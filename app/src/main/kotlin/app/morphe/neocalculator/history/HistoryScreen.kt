package app.morphe.neocalculator.history

import android.app.Activity
import android.view.View
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import app.morphe.neocalculator.R
import app.morphe.neocalculator.flags.FeatureFlags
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
        if (FeatureFlags(activity).isEnabled(FeatureFlags.CLEAR_HISTORY, percentOfUsers = 0)) showClearButton()
    }

    fun onShown() {
        showEntries()
        if (outlet.isOpen()) OutletDialog(activity).show()
    }

    private fun showEntries() {
        val entries = store.entries()
        activity.findViewById<TextView>(R.id.history_count).text =
            activity.resources.getQuantityString(R.plurals.history_count, entries.size, entries.size)
        adapter.setRows(rows.build(entries))
    }

    private fun showClearButton() = activity.findViewById<View>(R.id.history_clear).run {
        visibility = View.VISIBLE
        setOnClickListener {
            store.clear()
            showEntries()
            Toast.makeText(activity, R.string.history_cleared, Toast.LENGTH_LONG).show()
        }
    }
}
