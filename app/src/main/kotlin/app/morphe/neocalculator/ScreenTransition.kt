package app.morphe.neocalculator

import android.view.View
import android.view.animation.AccelerateInterpolator
import android.view.animation.DecelerateInterpolator
import androidx.core.view.OneShotPreDrawListener

/** Slides a screen in over the calculator and back out again. */
class ScreenTransition(private val calculator: View) {
    private val distance = DISTANCE_DP * calculator.resources.displayMetrics.density
    private var opening: OneShotPreDrawListener? = null

    /** The slide waits for the first layout. Otherwise a slow layout would use up the animation time. */
    fun open(screen: View) {
        if (screen.visibility == View.VISIBLE) return slideIn(screen)
        screen.alpha = 0f
        screen.translationY = distance
        screen.visibility = View.VISIBLE
        opening = OneShotPreDrawListener.add(screen) { slideIn(screen) }
    }

    private fun slideIn(screen: View) {
        screen.animate().cancel()
        screen.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(OPEN_MILLISECONDS)
            .setInterpolator(DecelerateInterpolator())
            .withEndAction { calculator.visibility = View.GONE }
    }

    fun close(screen: View) {
        opening?.removeListener()
        screen.animate().cancel()
        calculator.visibility = View.VISIBLE
        screen.animate()
            .alpha(0f)
            .translationY(distance)
            .setDuration(CLOSE_MILLISECONDS)
            .setInterpolator(AccelerateInterpolator())
            .withEndAction { screen.visibility = View.GONE }
    }

    private companion object {
        const val DISTANCE_DP = 48f
        const val OPEN_MILLISECONDS = 200L
        const val CLOSE_MILLISECONDS = 150L
    }
}
