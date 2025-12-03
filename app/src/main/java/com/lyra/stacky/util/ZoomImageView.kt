// app/src/main/java/com/lyra/stacky/ui/ZoomImageView.kt
package com.lyra.stacky.util

import android.content.Context
import android.graphics.Matrix
import android.graphics.PointF
import android.graphics.RectF
import android.util.AttributeSet
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import androidx.appcompat.widget.AppCompatImageView
import kotlin.math.max
import kotlin.math.min

class ZoomImageView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : AppCompatImageView(context, attrs) {

    private val matrixValues = FloatArray(9)
    private val drawMatrix = Matrix()
    private val savedMatrix = Matrix()

    private var isDragging = false
    private var isScaling = false
    private var skipNextMove = false

    private var activePointerId = MotionEvent.INVALID_POINTER_ID
    private val last = PointF()

    var minScale = 1f
    var midScale = 4f
    var maxScale = 10f

    private val scaleDetector =
        ScaleGestureDetector(context, object : ScaleGestureDetector.SimpleOnScaleGestureListener() {
            override fun onScaleBegin(detector: ScaleGestureDetector): Boolean {
                isScaling = true
                return true
            }
            override fun onScale(detector: ScaleGestureDetector): Boolean {
                val factor = (currentScale() * detector.scaleFactor)
                    .coerceIn(minScale, maxScale) / currentScale()
                drawMatrix.postScale(factor, factor, detector.focusX, detector.focusY)
                fixTranslation()
                imageMatrix = drawMatrix
                return true
            }
            override fun onScaleEnd(detector: ScaleGestureDetector) {
                isScaling = false
                // Al terminar el pinch, evita que el PRIMER MOVE haga pan
                skipNextMove = true
            }
        })

    private val gestureDetector =
        GestureDetector(context, object : GestureDetector.SimpleOnGestureListener() {
            override fun onDoubleTap(e: MotionEvent): Boolean {
                val target = if (currentScale() < midScale) midScale else minScale
                val factor = target / currentScale()
                drawMatrix.postScale(factor, factor, e.x, e.y)
                fixTranslation()
                imageMatrix = drawMatrix
                return true
            }
        })

    init { super.setScaleType(ScaleType.MATRIX) }
    override fun setScaleType(scaleType: ScaleType?) = super.setScaleType(ScaleType.MATRIX)

    override fun onTouchEvent(ev: MotionEvent): Boolean {
        parent?.requestDisallowInterceptTouchEvent(true)

        gestureDetector.onTouchEvent(ev)
        scaleDetector.onTouchEvent(ev)

        when (ev.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                savedMatrix.set(drawMatrix)
                activePointerId = ev.getPointerId(0)
                last.set(ev.x, ev.y)
                isDragging = true
                skipNextMove = false
            }

            MotionEvent.ACTION_POINTER_UP -> {
                // Si soltaste el pointer activo, escoger otro y resetear 'last'
                val pointerIndex = ev.actionIndex
                val pointerId = ev.getPointerId(pointerIndex)
                if (pointerId == activePointerId) {
                    val newIndex = if (pointerIndex == 0) 1 else 0
                    if (newIndex < ev.pointerCount) {
                        activePointerId = ev.getPointerId(newIndex)
                        last.set(ev.getX(newIndex), ev.getY(newIndex))
                    } else {
                        activePointerId = MotionEvent.INVALID_POINTER_ID
                        isDragging = false
                    }
                }
                // Ignora el siguiente MOVE para evitar salto
                skipNextMove = true
            }

            MotionEvent.ACTION_MOVE -> {
                if (!isScaling && isDragging) {
                    val idx = ev.findPointerIndex(activePointerId).takeIf { it >= 0 } ?: 0
                    val x = ev.getX(idx)
                    val y = ev.getY(idx)

                    if (skipNextMove) {
                        last.set(x, y)
                        skipNextMove = false
                        return true
                    }

                    val dx = x - last.x
                    val dy = y - last.y
                    drawMatrix.postTranslate(dx, dy)
                    fixTranslation()
                    imageMatrix = drawMatrix
                    last.set(x, y)
                }
            }

            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                isDragging = false
                activePointerId = MotionEvent.INVALID_POINTER_ID
                skipNextMove = false
            }
        }
        return true
    }

    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        super.onLayout(changed, left, top, right, bottom)
        // Al asignar imagen o rotar, ajustamos a "fit center" pero con MATRIX
        drawable?.let { d ->
            val vw = (right - left).toFloat()
            val vh = (bottom - top).toFloat()
            val dw = d.intrinsicWidth.toFloat()
            val dh = d.intrinsicHeight.toFloat()

            drawMatrix.reset()

            // Fit-center manual
            val scale = min(vw / dw, vh / dh)
            minScale = scale
            midScale = minScale * 2.5f
            maxScale = minScale * 5f

            val dx = (vw - dw * scale) / 2f
            val dy = (vh - dh * scale) / 2f

            drawMatrix.postScale(scale, scale)
            drawMatrix.postTranslate(dx, dy)
            imageMatrix = drawMatrix
        }
    }

    private fun currentScale(): Float {
        drawMatrix.getValues(matrixValues)
        val sx = matrixValues[Matrix.MSCALE_X]
        val sy = matrixValues[Matrix.MSCALE_Y]
        return (sx + sy) / 2f
    }

    private fun fixTranslation() {
        val rect = getDisplayRect(drawMatrix) ?: return
        val vw = width.toFloat()
        val vh = height.toFloat()

        var deltaX = 0f
        var deltaY = 0f

        if (rect.width() <= vw) {
            // centrar horizontal
            deltaX = vw / 2f - rect.centerX()
        } else {
            if (rect.left > 0) deltaX = -rect.left
            if (rect.right < vw) deltaX = vw - rect.right
        }

        if (rect.height() <= vh) {
            // centrar vertical
            deltaY = vh / 2f - rect.centerY()
        } else {
            if (rect.top > 0) deltaY = -rect.top
            if (rect.bottom < vh) deltaY = vh - rect.bottom
        }

        drawMatrix.postTranslate(deltaX, deltaY)
    }

    private fun getDisplayRect(m: Matrix): RectF? {
        val d = drawable ?: return null
        val rect = RectF(0f, 0f, d.intrinsicWidth.toFloat(), d.intrinsicHeight.toFloat())
        m.mapRect(rect)
        return rect
    }
}
