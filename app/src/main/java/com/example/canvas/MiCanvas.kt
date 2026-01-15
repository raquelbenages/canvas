package com.example.canvas

import android.content.Context
import android.graphics.*
import android.view.View

class MiCanvas(context: Context) : View(context) {

    private val paint = Paint()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w = width.toFloat()
        val h = height.toFloat()

        // Fondo con gradiente
        paint.shader = LinearGradient(
            0f, 0f, w, h,
            Color.parseColor("#6A5ACD"),
            Color.parseColor("#D8BFD8"),
            Shader.TileMode.CLAMP
        )
        canvas.drawRect(0f, 0f, w, h, paint)

        // Círculo
        paint.shader = null
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 8f
        paint.color = Color.MAGENTA
        canvas.drawCircle(w / 2, h / 3, 200f, paint)

        // Punto central (drawPoints)
        paint.style = Paint.Style.FILL
        paint.color = Color.CYAN
        paint.strokeWidth = 12f
        paint.strokeCap = Paint.Cap.ROUND
        canvas.drawPoints(floatArrayOf(w / 2, h / 3), paint)

        // Cuadrados
        val size = 30f
        val margin = 40f

        paint.color = Color.RED
        canvas.drawRect(margin, margin, margin + size, margin + size, paint)

        paint.color = Color.BLUE
        canvas.drawRect(w - margin - size, margin, w - margin, margin + size, paint)

        paint.color = Color.GREEN
        canvas.drawRect(margin, h / 2, margin + size, h / 2 + size, paint)

        paint.color = Color.YELLOW
        canvas.drawRect(w - margin - size, h / 2, w - margin, h / 2 + size, paint)
    }
}
