package app.morphe.neocalculator.splash

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PathMeasure
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import android.view.animation.LinearInterpolator
import app.morphe.neocalculator.R

/** A calculator that switches on, smiles at you and sees money. */
class SplashLogo @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : View(context, attrs) {
    private class Key(val bounds: RectF, val color: Int)
    private class Stroke(path: Path, val width: Float, val start: Float, val end: Float) {
        val measure = PathMeasure(path, false)
    }

    private val body = context.getColor(R.color.logo_body)
    private val screen = context.getColor(R.color.logo_screen)
    private val screenOff = context.getColor(R.color.logo_screen_off)

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG)
    private val pen = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        color = context.getColor(R.color.logo_ink)
    }
    private val keys = keys(context.getColor(R.color.logo_key), context.getColor(R.color.logo_equals))
    private val strokes = listOf(Stroke(mouth(), 8f, 1.25f, 1.45f)) + eye(50f) + eye(118f)
    private val written = Path()

    private var seconds = 0f
    private val animator = ValueAnimator.ofFloat(0f, LENGTH_SECONDS).apply {
        duration = (LENGTH_SECONDS * 1000).toLong()
        interpolator = LinearInterpolator()
        addUpdateListener {
            seconds = it.animatedValue as Float
            invalidate()
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        animator.start()
    }

    override fun onDetachedFromWindow() {
        animator.cancel()
        super.onDetachedFromWindow()
    }

    override fun onDraw(canvas: Canvas) {
        canvas.scale(width / WIDTH, height / HEIGHT)
        fill.color = body
        canvas.drawRoundRect(0f, 0f, WIDTH, HEIGHT, 32f, 32f, fill)
        keys.forEachIndexed { index, key ->
            val start = 0.1f + index * 0.08f
            fill.color = key.color
            fill.alpha = (255 * (0.3f + 0.7f * progress(start, start + 0.12f))).toInt()
            canvas.drawRoundRect(key.bounds, 7f, 7f, fill)
        }
        drawScreen(canvas, screenOff, 1f)
        drawScreen(canvas, screen, progress(1.05f, 1.25f))
        for (stroke in strokes) write(canvas, stroke)
    }

    private fun drawScreen(canvas: Canvas, color: Int, opacity: Float) {
        fill.color = color
        fill.alpha = (Color.alpha(color) * opacity).toInt()
        canvas.drawRoundRect(18f, 18f, 150f, 118f, 16f, 16f, fill)
    }

    private fun write(canvas: Canvas, stroke: Stroke) {
        val length = stroke.measure.length * progress(stroke.start, stroke.end)
        if (length == 0f) return
        written.rewind()
        stroke.measure.getSegment(0f, length, written, true)
        pen.strokeWidth = stroke.width
        canvas.drawPath(written, pen)
    }

    private fun progress(start: Float, end: Float) = ((seconds - start) / (end - start)).coerceIn(0f, 1f)

    /** The = key is last, and two columns wide. */
    private fun keys(color: Int, equalsColor: Int): List<Key> = buildList {
        for (row in 0..2) for (column in 0..3) {
            if (row == 2 && column == 3) continue
            val left = 18f + column * 35
            val top = 132f + row * 28
            val isEquals = row == 2 && column == 2
            val width = if (isEquals) 62f else 27f
            add(Key(RectF(left, top, left + width, top + 22), if (isEquals) equalsColor else color))
        }
    }

    private fun mouth() = Path().apply {
        moveTo(66f, 94f)
        quadTo(84f, 108f, 102f, 94f)
    }

    /** A dollar sign around [x], as the curve and then the line through it. */
    private fun eye(x: Float): List<Stroke> {
        val curve = Path().apply {
            moveTo(x + 14, 45f)
            cubicTo(x + 14, 38f, x + 7, 35f, x, 35f)
            cubicTo(x - 9, 35f, x - 14, 40f, x - 14, 46f)
            cubicTo(x - 14, 54f, x - 6, 56f, x, 58f)
            cubicTo(x + 6, 60f, x + 14, 62f, x + 14, 70f)
            cubicTo(x + 14, 76f, x + 9, 81f, x, 81f)
            cubicTo(x - 7, 81f, x - 14, 78f, x - 14, 71f)
        }
        val line = Path().apply { moveTo(x, 28f); lineTo(x, 88f) }
        return listOf(
            Stroke(curve, 8f, 1.5f, 1.9f),
            Stroke(line, 6f, 1.9f, LENGTH_SECONDS),
        )
    }

    private companion object {
        const val WIDTH = 168f
        const val HEIGHT = 230f
        const val LENGTH_SECONDS = 2.1f
    }
}
