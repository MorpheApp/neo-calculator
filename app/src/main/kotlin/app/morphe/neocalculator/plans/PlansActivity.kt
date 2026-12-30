package app.morphe.neocalculator.plans

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.TextView
import androidx.annotation.StringRes
import app.morphe.neocalculator.NeoActivity
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R
import java.math.BigDecimal

class PlansActivity : NeoActivity() {
    private class Plan(@StringRes val name: Int, @StringRes val text: Int, val cents: Long, val popular: Boolean = false)

    private val prices = mutableListOf<TextView>()
    private var increase = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Prices go up while you look at them, so nobody should have a picture of the old ones.
        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        setContentView(R.layout.activity_plans)
        fitSystemBars()
        showTopBar(R.string.settings_plans_title)

        val list = findViewById<ViewGroup>(R.id.plans)
        for (plan in PLANS) {
            val view = layoutInflater.inflate(R.layout.item_plan, list, false)
            view.findViewById<TextView>(R.id.plan_name).setText(plan.name)
            view.findViewById<TextView>(R.id.plan_text).setText(plan.text)
            view.findViewById<View>(R.id.plan_popular).visibility = if (plan.popular) View.VISIBLE else View.GONE
            view.setOnClickListener { raisePrices() }
            prices += view.findViewById<TextView>(R.id.plan_price)
            list.addView(view)
        }
        findViewById<View>(R.id.plans_small_print).setOnClickListener { SmallPrintDialog(this).show() }
        showPrices()
    }

    @PatchTarget
    fun raisePrices() {
        increase += 100
        findViewById<TextView>(R.id.plans_note).setText(R.string.plans_raised)
        showPrices()
    }

    private fun showPrices() = PLANS.forEachIndexed { index, plan ->
        prices[index].text = getString(R.string.plan_price, BigDecimal.valueOf(plan.cents + increase, 2).toPlainString())
    }

    companion object {
        fun open(context: Context) = context.startActivity(Intent(context, PlansActivity::class.java))

        private val PLANS = listOf(
            Plan(R.string.plan_basic, R.string.plan_basic_text, 299),
            Plan(R.string.plan_standard, R.string.plan_standard_text, 699),
            Plan(R.string.plan_premium, R.string.plan_premium_text, 1499, popular = true),
            Plan(R.string.plan_family, R.string.plan_family_text, 2499),
        )
    }
}
