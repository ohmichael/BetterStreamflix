package com.streamflixreborn.streamflix.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.util.AttributeSet
import android.view.View
import kotlin.math.max

class LuminaAuroraView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : View(context, attrs, defStyleAttr) {

    private data class Glow(
        val x: Float,
        val y: Float,
        val radiusFactor: Float,
        val rgb: Int,
        val centerAlpha: Int,
        val middleAlpha: Int,
    ) {
        val paint: Paint = Paint(Paint.ANTI_ALIAS_FLAG)
    }

    private val baseColor = Color.rgb(10, 13, 20)
    private val shadePaint = Paint(Paint.ANTI_ALIAS_FLAG)

    private val glows = listOf(
        Glow(-0.08f, 0.02f, 0.78f, Color.rgb(43, 184, 166), 54, 18),
        Glow(1.06f, 0.16f, 0.86f, Color.rgb(124, 92, 255), 48, 16),
        Glow(0.78f, 1.08f, 0.68f, Color.rgb(229, 9, 20), 28, 8),
    )

    init {
        importantForAccessibility = IMPORTANT_FOR_ACCESSIBILITY_NO
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        if (w <= 0 || h <= 0) return

        val largestSide = max(w, h).toFloat()
        glows.forEach { glow ->
            val centerColor = Color.argb(
                glow.centerAlpha,
                Color.red(glow.rgb),
                Color.green(glow.rgb),
                Color.blue(glow.rgb),
            )
            val middleColor = Color.argb(
                glow.middleAlpha,
                Color.red(glow.rgb),
                Color.green(glow.rgb),
                Color.blue(glow.rgb),
            )
            val edgeColor = Color.argb(
                0,
                Color.red(glow.rgb),
                Color.green(glow.rgb),
                Color.blue(glow.rgb),
            )
            glow.paint.shader = RadialGradient(
                w * glow.x,
                h * glow.y,
                largestSide * glow.radiusFactor,
                intArrayOf(centerColor, middleColor, edgeColor),
                floatArrayOf(0f, 0.48f, 1f),
                Shader.TileMode.CLAMP,
            )
        }

        shadePaint.shader = LinearGradient(
            0f,
            0f,
            0f,
            h.toFloat(),
            intArrayOf(Color.TRANSPARENT, Color.TRANSPARENT, Color.argb(84, 0, 0, 0)),
            floatArrayOf(0f, 0.58f, 1f),
            Shader.TileMode.CLAMP,
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(baseColor)
        glows.forEach { canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), it.paint) }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), shadePaint)
    }
}
