package app.morphe.neocalculator.converter

import android.app.Activity
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.core.widget.doAfterTextChanged
import app.morphe.neocalculator.R
import app.morphe.neocalculator.analytics.Analytics
import app.morphe.neocalculator.calculator.NumberFormatter
import app.morphe.neocalculator.facts.FactDialog
import app.morphe.neocalculator.fatigue.Fatigue
import java.math.BigDecimal
import java.math.MathContext
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.concurrent.thread
import kotlin.math.roundToLong

class ConverterScreen(private val activity: Activity) {
    private val exchangeRates = ExchangeRates(activity)
    private val fees = ConversionFees()
    private val analytics = Analytics(activity)
    private val from = activity.findViewById<Spinner>(R.id.converter_from)
    private val to = activity.findViewById<Spinner>(R.id.converter_to)
    private val amount = activity.findViewById<EditText>(R.id.converter_amount)
    private var rates = exchangeRates.bundled()
    private var category = UnitCategory.CURRENCY
    private var downloadStarted = false

    init {
        for ((id, category) in CATEGORIES) {
            activity.findViewById<View>(id).setOnClickListener { select(category) }
        }
        for (spinner in listOf(from, to)) {
            spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) = convert()
                override fun onNothingSelected(parent: AdapterView<*>) = Unit
            }
        }
        amount.doAfterTextChanged { convert() }
        activity.findViewById<View>(R.id.converter_swap).setOnClickListener { swap() }
        activity.findViewById<View>(R.id.converter_get_app).setOnClickListener {
            Toast.makeText(activity, R.string.converter_app_answer, Toast.LENGTH_LONG).show()
        }
        activity.findViewById<View>(R.id.converter_fact).setOnClickListener { FactDialog(activity, R.string.fee_fact).show() }
        select(UnitCategory.CURRENCY)
    }

    fun onShown() {
        activity.findViewById<View>(R.id.converter_result).alpha = Fatigue.current().opacity()
        if (downloadStarted) return
        downloadStarted = true
        thread {
            val downloaded = exchangeRates.download()
            activity.runOnUiThread {
                if (downloaded != null) showRates(downloaded) else downloadStarted = false
            }
        }
    }

    private fun showRates(downloaded: Rates) {
        rates = downloaded
        if (category == UnitCategory.CURRENCY) showUnits(from.selectedItemPosition, to.selectedItemPosition)
    }

    private fun select(category: UnitCategory) {
        this.category = category
        analytics.log("converter_opened")
        for ((id, other) in CATEGORIES) activity.findViewById<View>(id).isSelected = other == category
        val currencyOnly = if (category == UnitCategory.CURRENCY) View.VISIBLE else View.GONE
        activity.findViewById<View>(R.id.converter_bill).visibility = currencyOnly
        activity.findViewById<View>(R.id.converter_rates_date).visibility = currencyOnly
        activity.findViewById<View>(R.id.converter_fact).visibility = currencyOnly
        showUnits(0, 1)
    }

    private fun showUnits(fromPosition: Int, toPosition: Int) {
        val units = category.units(activity, rates)
        for (spinner in listOf(from, to)) {
            spinner.adapter = ArrayAdapter(activity, R.layout.item_unit, units).apply {
                setDropDownViewResource(R.layout.item_unit_dropdown)
            }
        }
        from.setSelection(fromPosition)
        to.setSelection(toPosition)
        convert()
    }

    private fun swap() {
        val position = from.selectedItemPosition
        from.setSelection(to.selectedItemPosition)
        to.setSelection(position)
        convert()
    }

    private fun convert() {
        val fromUnit = from.selectedItem as MeasureUnit
        val toUnit = to.selectedItem as MeasureUnit
        val converted = fromUnit.convert(amount.text.toString().toDoubleOrNull() ?: 0.0, toUnit)
        if (category == UnitCategory.CURRENCY) showReceipt(converted) else setText(R.id.converter_result, number(converted, 7))

        val rate = number(fromUnit.convert(1.0, toUnit), 5)
        setText(R.id.converter_rate, activity.getString(R.string.converter_rate, fromUnit.symbol, rate, toUnit.symbol))
        val date = DateTimeFormatter.ofPattern("d MMMM", Locale.ENGLISH).format(rates.date)
        setText(R.id.converter_rates_date, activity.getString(R.string.converter_rates_date, date))
    }

    private fun showReceipt(converted: Double) {
        val receipt = fees.receipt((converted * 100).roundToLong())
        setText(R.id.bill_converted, money(receipt.converted))
        setText(R.id.bill_fee, money(-receipt.fee))
        setText(R.id.bill_fee_fee, money(-receipt.feeForFee))
        setText(R.id.bill_total, money(receipt.total))
        setText(R.id.converter_result, money(receipt.total))
    }

    private fun money(cents: Long) =
        String.format(Locale.US, "%,.2f", BigDecimal.valueOf(cents, 2)).replace('-', '−')

    private fun number(value: Double, digits: Int) =
        NumberFormatter.group(NumberFormatter.format(BigDecimal(value).round(MathContext(digits))))

    private fun setText(id: Int, text: String) {
        activity.findViewById<TextView>(id).text = text
    }

    private companion object {
        val CATEGORIES = mapOf(
            R.id.converter_currency to UnitCategory.CURRENCY,
            R.id.converter_length to UnitCategory.LENGTH,
            R.id.converter_weight to UnitCategory.WEIGHT,
        )
    }
}
