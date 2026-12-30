package app.morphe.neocalculator.history

import android.content.Context
import androidx.core.content.edit
import app.morphe.neocalculator.PatchTarget
import org.json.JSONArray
import org.json.JSONObject

class HistoryStore(context: Context) {
    private val preferences = context.getSharedPreferences("history", Context.MODE_PRIVATE)

    /** Newest first. */
    fun entries(): List<HistoryEntry> {
        val json = JSONArray(preferences.getString(RESULTS, "[]"))
        return List(json.length()) {
            val entry = json.getJSONObject(it)
            HistoryEntry(entry.getString("expression"), entry.getString("result"), entry.getLong("time"))
        }
    }

    fun add(expression: String, result: String) {
        val entries = entries().toMutableList()
        entries.add(0, HistoryEntry(expression, result, System.currentTimeMillis()))
        trim(entries)
        val json = JSONArray()
        for (entry in entries) {
            json.put(
                JSONObject()
                    .put("expression", entry.expression)
                    .put("result", entry.result)
                    .put("time", entry.time),
            )
        }
        preferences.edit { putString(RESULTS, json.toString()) }
    }

    fun clear() = preferences.edit { remove(RESULTS) }

    @PatchTarget
    fun trim(entries: MutableList<HistoryEntry>) {
        while (entries.size > LIMIT) entries.removeAt(entries.lastIndex)
    }

    private companion object {
        const val LIMIT = 20
        const val RESULTS = "results"
    }
}
