package app.morphe.neocalculator.fatigue

import app.morphe.neocalculator.PatchTarget

/** In a release build these methods are identical, and only the code that uses a value shows which is which. */
class Fatigue(
    private val opacity: Float,
    private val size: Float,
    private val tilt: Float,
) {
    @PatchTarget
    fun opacity(): Float = opacity

    @PatchTarget
    fun size(): Float = size

    @PatchTarget
    fun tilt(): Float = tilt

    companion object {
        private const val EXHAUSTED = 8
        private var calculations = 0

        /** Calculating is hard work. Only restarting the app helps, as it always does. */
        fun onCalculation() {
            if (calculations < EXHAUSTED) calculations++
        }

        fun current(): Fatigue {
            val fatigue = calculations / EXHAUSTED.toFloat()
            return Fatigue(opacity = 1 - 0.55f * fatigue, size = 1 - 0.25f * fatigue, tilt = 5 * fatigue)
        }
    }
}
