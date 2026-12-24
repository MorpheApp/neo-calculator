package app.morphe.neoads

import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import android.animation.ValueAnimator
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateDecelerateInterpolator

/** Moves every view that asks for it with its tag. */
internal object AdMotion {
    fun start(view: View) {
        when (view.tag) {
            "pulse" -> move(view, 450, View.SCALE_X to 1.07f, View.SCALE_Y to 1.07f)
            "wiggle" -> {
                view.rotation = -9f
                move(view, 380, View.ROTATION to 9f)
            }
            "blink" -> move(view, 550, View.ALPHA to 0.25f)
            "poke" -> {
                val distance = -16 * view.resources.displayMetrics.density
                move(view, 400, View.TRANSLATION_Y to distance, View.TRANSLATION_X to distance / 2)
            }
        }
        if (view is ViewGroup) for (i in 0 until view.childCount) start(view.getChildAt(i))
    }

    private fun move(view: View, milliseconds: Long, vararg targets: Pair<android.util.Property<View, Float>, Float>) {
        view.setLayerType(View.LAYER_TYPE_HARDWARE, null)
        val values = targets.map { (property, target) -> PropertyValuesHolder.ofFloat(property, property.get(view), target) }
        ObjectAnimator.ofPropertyValuesHolder(view, *values.toTypedArray()).apply {
            duration = milliseconds
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.REVERSE
            interpolator = AccelerateDecelerateInterpolator()
            start()
        }
    }
}
