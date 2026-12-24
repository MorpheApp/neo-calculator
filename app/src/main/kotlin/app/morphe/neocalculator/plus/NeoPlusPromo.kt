package app.morphe.neocalculator.plus

import android.app.Activity
import android.os.SystemClock
import android.view.View
import android.view.animation.CycleInterpolator
import android.widget.Chronometer
import app.morphe.neocalculator.PatchTarget
import app.morphe.neocalculator.R
import app.morphe.neocalculator.analytics.Analytics
import app.morphe.neocalculator.plans.PlansActivity

class NeoPlusPromo(private val activity: Activity) {
    private var ticks = 0

    @PatchTarget
    fun show() {
        if (NeoPlus(activity).isActive()) return
        val promo = activity.findViewById<View>(R.id.neo_plus_promo)
        promo.visibility = View.VISIBLE
        promo.setOnClickListener {
            Analytics(activity).log("promo_pressed")
            PlansActivity.open(activity)
        }
        startTimer(activity.findViewById(R.id.promo_timer))
    }

    /** The sale never ends. The timer stops by itself while it is not visible. */
    private fun startTimer(timer: Chronometer) {
        timer.format = activity.getString(R.string.promo_ends)
        timer.base = SystemClock.elapsedRealtime() + SALE
        timer.setOnChronometerTickListener {
            if (timer.base - SystemClock.elapsedRealtime() < 1000) {
                timer.format = activity.getString(R.string.promo_extended)
                timer.base = SystemClock.elapsedRealtime() + SALE
            }
            if (++ticks % 4 == 0) bounce(activity.findViewById(R.id.promo_button))
        }
        timer.start()
    }

    private fun bounce(button: View) {
        button.animate().scaleXBy(0.14f).scaleYBy(0.14f).setInterpolator(CycleInterpolator(1.5f)).setDuration(600).start()
    }

    private companion object {
        const val SALE = 5 * 60 * 1000L
    }
}
