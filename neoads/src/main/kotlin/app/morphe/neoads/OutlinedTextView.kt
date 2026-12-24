package app.morphe.neoads

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.widget.TextView

internal class OutlinedTextView(context: Context, attrs: AttributeSet?) : TextView(context, attrs) {
    init {
        setLayerType(LAYER_TYPE_HARDWARE, null)
    }

    override fun onDraw(canvas: Canvas) {
        canvas.save()
        canvas.translate(totalPaddingLeft.toFloat(), totalPaddingTop.toFloat())
        paint.style = Paint.Style.STROKE
        paint.strokeJoin = Paint.Join.ROUND
        paint.strokeWidth = textSize / 5
        paint.color = Color.BLACK
        layout.draw(canvas)
        canvas.restore()
        paint.style = Paint.Style.FILL
        super.onDraw(canvas)
    }
}
