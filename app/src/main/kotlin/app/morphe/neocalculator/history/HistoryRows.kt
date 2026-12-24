package app.morphe.neocalculator.history

import android.content.Context
import app.morphe.neoads.NeoNativeAd
import app.morphe.neocalculator.R
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

class HistoryRows(private val context: Context) {
    /** Mixes day names, results and ads into one list. */
    fun build(entries: List<HistoryEntry>): List<Any> {
        if (entries.isEmpty()) return listOf(context.getString(R.string.history_empty), NeoNativeAd.load())
        val rows = mutableListOf<Any>()
        var lastDay: LocalDate? = null
        entries.forEachIndexed { index, entry ->
            val day = Instant.ofEpochMilli(entry.time).atZone(ZoneId.systemDefault()).toLocalDate()
            if (day != lastDay) rows += name(day)
            lastDay = day
            rows += entry
            if (index in AD_POSITIONS) rows += NeoNativeAd.load()
        }
        return rows
    }

    private fun name(day: LocalDate): String {
        val today = LocalDate.now()
        return when (day) {
            today -> context.getString(R.string.history_today)
            today.minusDays(1) -> context.getString(R.string.history_yesterday)
            else -> DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH).format(day)
        }
    }

    private companion object {
        val AD_POSITIONS = setOf(0, 2, 6, 11, 17)
    }
}
