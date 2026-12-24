package app.morphe.neoads

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.os.SystemClock
import android.util.AttributeSet
import android.view.View
import androidx.core.graphics.createBitmap
import kotlin.math.hypot
import kotlin.math.max

/** Draws the rays once at a lower resolution, then only turns the picture. */
internal class SunburstView(context: Context, attrs: AttributeSet?) : View(context, attrs) {
    private val paint = Paint(Paint.FILTER_BITMAP_FLAG)
    private var background = 0
    private var rays = 0
    private var picture: Bitmap? = null

    fun setColors(background: Int, rays: Int) {
        this.background = background
        this.rays = rays
        picture = null
        invalidate()
    }

    override fun onSizeChanged(width: Int, height: Int, oldWidth: Int, oldHeight: Int) {
        picture = null
    }

    override fun onDraw(canvas: Canvas) {
        val picture = picture ?: drawPicture().also { picture = it }
        val x = width / 2f
        val y = height * CENTER
        val scale = radius() * 2 / picture.width
        canvas.translate(x, y)
        canvas.rotate(SystemClock.uptimeMillis() % TURN_MILLISECONDS * 360f / TURN_MILLISECONDS)
        canvas.scale(scale, scale)
        canvas.drawBitmap(picture, -picture.width / 2f, -picture.height / 2f, paint)
        postInvalidateOnAnimation()
    }

    private fun radius() = hypot(width / 2f, height * max(CENTER, 1 - CENTER))

    private fun drawPicture(): Bitmap {
        val size = radius().toInt().coerceAtLeast(1)
        val bitmap = createBitmap(size, size, Bitmap.Config.RGB_565)
        val canvas = Canvas(bitmap)
        val rayPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = rays }
        canvas.drawColor(background)
        for (i in 0 until RAYS) {
            canvas.drawArc(
                -size / 2f, -size / 2f, size * 1.5f, size * 1.5f,
                i * 360f / RAYS, 180f / RAYS, true, rayPaint,
            )
        }
        return bitmap
    }

    private companion object {
        const val CENTER = 0.36f
        const val RAYS = 14
        const val TURN_MILLISECONDS = 24_000L
    }
}
