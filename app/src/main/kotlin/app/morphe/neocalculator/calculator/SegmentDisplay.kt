package app.morphe.neocalculator.calculator

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.widget.TextView

/** Draws its text as calculator segments. It is a TextView, so setText() and getText() work as usual. */
class SegmentDisplay @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
) : TextView(context, attrs) {
    private class Cell(val segments: String, var point: Boolean = false)

    private val segmentPaint = Paint(Paint.ANTI_ALIAS_FLAG)

    override fun onDraw(canvas: Canvas) {
        val cells = cells()
        val scale = minOf(height / CELL_HEIGHT, width / (cells.size * CELL_WIDTH))
        canvas.save()
        canvas.translate(width - cells.size * CELL_WIDTH * scale, height - CELL_HEIGHT * scale)
        canvas.scale(scale, scale)
        for (cell in cells) {
            for ((name, path) in SEGMENTS) {
                segmentPaint.color = if (name in cell.segments) currentTextColor else dimColor()
                canvas.drawPath(path, segmentPaint)
            }
            segmentPaint.color = if (cell.point) currentTextColor else dimColor()
            canvas.drawCircle(41f, 69f, 3.2f, segmentPaint)
            canvas.translate(CELL_WIDTH, 0f)
        }
        canvas.restore()
    }

    private fun cells(): List<Cell> {
        val cells = ArrayDeque<Cell>()
        for (character in text) {
            if (character == '.' && cells.isNotEmpty()) cells.last().point = true
            else cells += Cell(CHARACTERS[character].orEmpty())
        }
        while (cells.size < MIN_CELLS) cells.addFirst(Cell(""))
        return cells
    }

    private fun dimColor() = (currentTextColor and 0xFFFFFF) or (DIM_ALPHA shl 24)

    private companion object {
        const val CELL_WIDTH = 46f
        const val CELL_HEIGHT = 74f
        const val MIN_CELLS = 8
        const val DIM_ALPHA = 18

        val CHARACTERS = mapOf(
            '0' to "abcdef", '1' to "bc", '2' to "abged", '3' to "abgcd", '4' to "fgbc",
            '5' to "afgcd", '6' to "afgedc", '7' to "abc", '8' to "abcdefg", '9' to "abcdfg",
            '-' to "g", '−' to "g", 'E' to "afged", 'e' to "afged", 'r' to "eg", 'o' to "gcde",
        )

        val SEGMENTS = mapOf(
            'a' to path(6, 2, 34, 2, 29, 8, 11, 8),
            'b' to path(36, 4, 36, 33, 33, 36, 30, 32, 30, 10),
            'c' to path(36, 39, 36, 68, 30, 62, 30, 40, 33, 36),
            'd' to path(6, 70, 34, 70, 29, 64, 11, 64),
            'e' to path(4, 39, 4, 68, 10, 62, 10, 40, 7, 36),
            'f' to path(4, 4, 4, 33, 7, 36, 10, 32, 10, 10),
            'g' to path(8, 36, 12, 33, 28, 33, 32, 36, 28, 39, 12, 39),
        )

        fun path(vararg points: Int) = Path().apply {
            moveTo(points[0].toFloat(), points[1].toFloat())
            for (i in 2 until points.size step 2) lineTo(points[i].toFloat(), points[i + 1].toFloat())
            close()
        }
    }
}
