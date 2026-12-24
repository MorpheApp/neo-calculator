package app.morphe.neoads

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.math.ceil

/** A ring that fills up while the seconds count down. */
internal class CountdownView(context: Context, attrs: AttributeSet?) : View(context, attrs) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private var left = 0L
    private var total = 1L

    fun setTime(left: Long, total: Long) {
        this.left = left
        this.total = total
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        val center = width / 2f
        val stroke = width / 12f
        paint.style = Paint.Style.FILL
        paint.color = 0x99000000.toInt()
        canvas.drawCircle(center, center, center, paint)

        paint.color = Color.WHITE
        paint.textSize = width * 0.42f
        val seconds = ceil(left / 1000.0).toInt().coerceAtLeast(1)
        canvas.drawText(seconds.toString(), center, center - (paint.ascent() + paint.descent()) / 2, paint)

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = stroke
        val sweep = 360f * (total - left) / total
        canvas.drawArc(stroke, stroke, width - stroke, height - stroke, -90f, sweep, false, paint)
    }
}
