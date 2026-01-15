package com.example.canvas


import android.content.Context
import android.graphics.*
import android.view.View

class MiCanvas(context: Context) : View(context) {

    private val fondoPaint = Paint()
    private val circlePaint = Paint()
    private val pointPaint = Paint()
    private val rectPaint = Paint()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w = width.toFloat()
        val h = height.toFloat()

        // 🔹 Fondo con gradiente
        fondoPaint.shader = LinearGradient(
            0f, 0f, w, h,
            Color.parseColor("#6A5ACD"),
            Color.parseColor("#D8BFD8"),
            Shader.TileMode.CLAMP
        )
        canvas.drawRect(0f, 0f, w, h, fondoPaint)

        // 🔹 Círculo magenta
        circlePaint.style = Paint.Style.STROKE
        circlePaint.strokeWidth = 8f
        circlePaint.color = Color.MAGENTA
        canvas.drawCircle(w / 2, h / 3, 200f, circlePaint)

        // 🔹 Punto central (drawPoints)
        pointPaint.color = Color.CYAN
        pointPaint.strokeWidth = 10f
        pointPaint.strokeCap = Paint.Cap.ROUND
        canvas.drawPoints(floatArrayOf(w / 2, h / 3), pointPaint)

        // 🔹 Cuadrados (drawRect)
        val size = 30f
        val margin = 40f

        rectPaint.color = Color.RED
        canvas.drawRect(margin, margin, margin + size, margin + size, rectPaint)

        rectPaint.color = Color.BLUE
        canvas.drawRect(w - margin - size, margin, w - margin, margin + size, rectPaint)

        rectPaint.color = Color.GREEN
        canvas.drawRect(margin, h / 2, margin + size, h / 2 + size, rectPaint)

        rectPaint.color = Color.YELLOW
        canvas.drawRect(w - margin - size, h / 2, w - margin, h / 2 + size, rectPaint)
    }
}
