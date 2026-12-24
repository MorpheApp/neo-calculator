package app.morphe.neocalculator.calculator

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.widget.LinearLayout
import androidx.annotation.AttrRes
import app.morphe.neocalculator.R

/** The frame and screen of the calculator, with a notch in both top corners for the history and converter buttons. */
class DisplayPanel @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : LinearLayout(context, attrs) {
    private val density = resources.displayMetrics.density
    private val layers = listOf(
        Layer(color(R.attr.neoDisplayFrame), inset = 0f, shadow = 0f),
        Layer(color(R.attr.neoDisplayShadow), inset = 7f, shadow = 0f),
        Layer(color(R.attr.neoDisplay), inset = 7f, shadow = 5f),
    )

    init {
        setWillNotDraw(false)
    }

    override fun onSizeChanged(width: Int, height: Int, oldWidth: Int, oldHeight: Int) {
        super.onSizeChanged(width, height, oldWidth, oldHeight)
        for (layer in layers) layer.resize(width / density, height / density)
    }

    override fun onDraw(canvas: Canvas) {
        canvas.save()
        canvas.scale(density, density)
        for (layer in layers) canvas.drawPath(layer.path, layer.paint)
        canvas.restore()
    }

    private fun color(@AttrRes attribute: Int): Int {
        val colors = context.obtainStyledAttributes(intArrayOf(attribute))
        return colors.getColor(0, 0).also { colors.recycle() }
    }

    private class Layer(color: Int, private val inset: Float, private val shadow: Float) {
        val path = Path()
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).also { it.color = color }

        fun resize(width: Float, height: Float) {
            val left = inset
            val top = inset + shadow
            val right = width - inset
            val bottom = height - inset
            val notchLeft = left + NOTCH
            val notchRight = right - NOTCH
            val notchBottom = top + NOTCH
            val corner = 2 * (CORNER - inset)
            val notchCorner = 2 * (NOTCH_CORNER + inset)
            path.rewind()
            path.arcTo(notchLeft, top, notchLeft + corner, top + corner, 180f, 90f, true)
            path.arcTo(notchRight - corner, top, notchRight, top + corner, 270f, 90f, false)
            path.arcTo(notchRight, notchBottom - notchCorner, notchRight + notchCorner, notchBottom, 180f, -90f, false)
            path.arcTo(right - corner, notchBottom, right, notchBottom + corner, 270f, 90f, false)
            path.arcTo(right - corner, bottom - corner, right, bottom, 0f, 90f, false)
            path.arcTo(left, bottom - corner, left + corner, bottom, 90f, 90f, false)
            path.arcTo(left, notchBottom, left + corner, notchBottom + corner, 180f, 90f, false)
            path.arcTo(notchLeft - notchCorner, notchBottom - notchCorner, notchLeft, notchBottom, 90f, -90f, false)
            path.close()
        }
    }

    private companion object {
        const val CORNER = 17f
        const val NOTCH = 54f
        const val NOTCH_CORNER = 16f
    }
}
