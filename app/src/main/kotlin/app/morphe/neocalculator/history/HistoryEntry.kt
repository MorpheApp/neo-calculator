package app.morphe.neocalculator.history

/** In a release build nothing here tells [expression] and [result] apart, only the code that uses them does. */
class HistoryEntry(val expression: String, val result: String, val time: Long)
