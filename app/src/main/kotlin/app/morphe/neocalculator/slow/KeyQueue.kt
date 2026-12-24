package app.morphe.neocalculator.slow

import android.os.Handler
import android.os.Looper
import android.os.SystemClock

/** Keeps keys in the order they were pressed, even when one of them is slow. */
class KeyQueue {
    private val handler = Handler(Looper.getMainLooper())
    private var waiting = 0
    private var freeAt = 0L

    fun add(delay: Long, action: () -> Unit) {
        if (delay == 0L && waiting == 0) return action()
        freeAt = maxOf(freeAt, SystemClock.uptimeMillis()) + delay
        waiting++
        handler.postAtTime({
            waiting--
            action()
        }, freeAt)
    }
}
