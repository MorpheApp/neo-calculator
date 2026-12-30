package app.morphe.neocalculator.converter

import android.content.Context
import android.util.Log
import app.morphe.neocalculator.PatchTarget
import org.json.JSONException
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.time.LocalDate
import java.time.format.DateTimeParseException

class Rates(val date: LocalDate, val perDollar: Map<String, Double>)

class ExchangeRates(private val context: Context) {
    fun bundled(): Rates = parse(context.assets.open("rates.json").bufferedReader().use { it.readText() })

    /** Returns null when there is no connection or no usable answer. */
    @PatchTarget
    fun download(): Rates? {
        return try {
            val connection = URL(RATES_URL).openConnection() as HttpURLConnection
            connection.connectTimeout = TIMEOUT_MILLISECONDS
            connection.readTimeout = TIMEOUT_MILLISECONDS
            try {
                parse(connection.inputStream.bufferedReader().use { it.readText() })
            } finally {
                connection.disconnect()
            }
        } catch (e: IOException) {
            unavailable(e)
        } catch (e: JSONException) {
            unavailable(e)
        } catch (e: DateTimeParseException) {
            unavailable(e)
        }
    }

    private fun unavailable(cause: Exception): Rates? {
        Log.w("ExchangeRates", "Could not download the exchange rates", cause)
        return null
    }

    private fun parse(text: String): Rates {
        val json = JSONObject(text)
        val rates = json.getJSONObject("rates")
        val perDollar = CURRENCIES.associateWith { rates.getDouble(it) }
        if (perDollar.values.any { !it.isFinite() || it <= 0 }) throw JSONException("Rates must be above zero")
        return Rates(LocalDate.parse(json.getString("date")), perDollar)
    }

    private companion object {
        const val RATES_URL =
            "https://raw.githubusercontent.com/MorpheApp/neo-calculator/main/app/src/main/assets/rates.json"
        const val TIMEOUT_MILLISECONDS = 5000
        val CURRENCIES = listOf("USD", "EUR", "GBP", "INR", "JPY")
    }
}
