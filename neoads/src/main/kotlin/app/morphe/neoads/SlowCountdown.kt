package app.morphe.neoads

/** Counts 5, 4, 3, 2.9, 2.8 and so on. Every step takes a full second, and it never reaches zero. */
internal object SlowCountdown {
    private const val STEP_MILLISECONDS = 1000L
    private val steps = listOf("05", "04", "03") +
        (29 downTo 1).map { "0${it / 10}.${it % 10}" } +
        (9 downTo 1).map { "00.0$it" } +
        (9 downTo 1).map { "00.00$it" }

    val milliseconds = steps.size * STEP_MILLISECONDS

    fun textAfter(elapsed: Long): String = steps[(elapsed / STEP_MILLISECONDS).toInt().coerceAtMost(steps.lastIndex)]
}
