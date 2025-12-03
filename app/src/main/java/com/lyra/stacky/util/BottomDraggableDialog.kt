package com.lyra.stacky.util

import android.animation.ValueAnimator
import android.content.Context
import android.util.Log
import android.view.*
import android.view.animation.DecelerateInterpolator
import android.widget.FrameLayout
import androidx.annotation.LayoutRes
import androidx.core.animation.doOnEnd
import com.lyra.stacky.R

private const val SNAP_MID = 0.40f
private const val SNAP_FULL = 0.92f
private const val SNAP_TOLERANCE = 0.08f // ±12%
private const val VELOCITY_THRESHOLD = 1200f

class BottomDraggableDialog(
    private val context: Context,
    private val layoutInflater: LayoutInflater,
    private val rootView: View,
    @LayoutRes private val layoutId: Int,
    private val onUntilReady: (View) -> Unit = {}, // 🔹 nuevo callback
    private val onReady: (View) -> Unit = {},
    private val onClose: () -> Unit = {}
) {
    private lateinit var dialogView: View
    private var isAnimating = false
    private var isVisible = false
    private var isDisposed = false

    private var dragHandle: View? = null

    private val screenHeight get() = context.resources.displayMetrics.heightPixels
    private val midHeight get() = (screenHeight * SNAP_MID).toInt()
    private val fullHeight get() = (screenHeight * SNAP_FULL).toInt()

    private fun log(msg: String) = Log.d("STACKYAPP", "BottomDialog → $msg")

    // ========== Public API ==========

    fun isBeingShown() = isVisible

    fun show() {
        if (isAnimating || isVisible || isDisposed) return
        isAnimating = true

        dialogView = layoutInflater.inflate(layoutId, null, false).apply {
            layoutParams = FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                0,
                Gravity.BOTTOM
            )
        }

        // 🔹 Aquí ya existe dialogView, así que llamamos onUntilReady
        onUntilReady(dialogView)

        val rootContainer = rootView.findViewById<FrameLayout>(android.R.id.content)
        rootContainer.addView(dialogView)

        animateHeight(0, midHeight, duration = 450) {
            dragHandle = dialogView.findViewById(R.id.verticalDragPlaceholder)
            enableDrag(dragHandle)
            isAnimating = false
            isVisible = true
            isDisposed = false
            onReady(dialogView)
        }
    }

    fun hide() {
        if (isAnimating || !isVisible || isDisposed) return
        isAnimating = true

        animateHeight(dialogView.height, 0, duration = 350) {
            // 👉 mueve dispose() al final y sin marcar el objeto como irrecuperable
            dragHandle?.setOnTouchListener(null)
            dialogView.animate().cancel()
            dialogView.setLayerType(View.LAYER_TYPE_NONE, null)
            (dialogView.parent as? ViewGroup)?.removeView(dialogView)

            isAnimating = false
            isVisible = false
            // OJO: no marcar isDisposed = true aquí
            onClose()
        }
    }


    fun toggle() = if (isVisible) hide() else show()

    /** 🔹 Limpieza manual desde la Activity */
    fun dispose() {
        if (isDisposed) return

        try {
            // Desactiva el listener si el handle sigue vivo
            dragHandle?.setOnTouchListener(null)

            // Evita manipular vistas que ya no están en pantalla
            if (this::dialogView.isInitialized && dialogView.isAttachedToWindow) {
                dialogView.animate().cancel()
                dialogView.setLayerType(View.LAYER_TYPE_NONE, null)
                (dialogView.parent as? ViewGroup)?.removeView(dialogView)
            }

            isDisposed = true
            log("disposed ✅")

        } catch (e: Exception) {
            // Safety net por si Android decide colapsar en mitad del destroy
            Log.w("STACKYAPP", "⚠️ dispose() ignorado: ${e.message}")
        }
    }


    // ========== Internal Logic ==========

    private fun setHeight(newHeight: Int) {
        val lp = dialogView.layoutParams as FrameLayout.LayoutParams
        if (lp.height != newHeight) {
            lp.height = newHeight
            dialogView.layoutParams = lp
        }
    }

    private fun animateHeight(from: Int, to: Int, duration: Long, onEnd: (() -> Unit)? = null) {
        ValueAnimator.ofInt(from, to).apply {
            interpolator = DecelerateInterpolator(1.5f)
            this.duration = duration
            addUpdateListener { anim -> setHeight(anim.animatedValue as Int) }
            doOnEnd { onEnd?.invoke() }
            start()
        }
    }

    @Suppress("ClickableViewAccessibility")
    private fun enableDrag(handle: View?) {
        if (handle == null) {
            log("⚠️ No se encontró el drag handle (R.id.verticalDragPlaceholder)")
            return
        }

        var startY = 0f
        var startHeight = 0
        var lastY = 0f
        var lastT = 0L
        var velocity = 0f
        var startedFromFull = false
        var startedFromMid = false

        val tolerancePx = screenHeight * SNAP_TOLERANCE // 📏 tolerancia absoluta en píxeles

        handle.setOnTouchListener { _, ev ->
            when (ev.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    startY = ev.rawY
                    startHeight = dialogView.height
                    lastY = startY
                    lastT = System.nanoTime()
                    velocity = 0f

                    val percentAtStart = startHeight / screenHeight.toFloat()
                    startedFromFull = percentAtStart >= SNAP_FULL - 0.01f
                    startedFromMid = percentAtStart in (SNAP_MID - 0.02f)..(SNAP_MID + 0.02f)
                    true
                }

                MotionEvent.ACTION_MOVE -> {
                    val dy = startY - ev.rawY
                    val newHeight = (startHeight + dy).toInt().coerceIn(0, fullHeight)
                    setHeight(newHeight)

                    val now = System.nanoTime()
                    val dt = (now - lastT) / 1_000_000f
                    if (dt > 0) velocity = (ev.rawY - lastY) / dt
                    lastY = ev.rawY
                    lastT = now
                    true
                }

                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    val percent = dialogView.height / screenHeight.toFloat()
                    val movedPx = ev.rawY - startY // movimiento en píxeles (positivo = down, negativo = up)
                    val absVel = kotlin.math.abs(velocity)
                    val movingUp = velocity < 0
                    val movingDown = velocity > 0

                    when {
                        // 🔹 FULL → MID
                        startedFromFull && movingDown &&
                                movedPx > tolerancePx -> {
                            animateHeight(dialogView.height, midHeight, 350)
                        }

                        // 🔹 MID → FULL
                        startedFromMid && movingUp &&
                                -movedPx > tolerancePx -> {
                            animateHeight(dialogView.height, fullHeight, 350)
                        }

                        // 🔹 MID → CLOSED
                        startedFromMid && movingDown &&
                                movedPx > tolerancePx -> {
                            hide()
                        }

                        // 🔹 Quick flicks
                        absVel > VELOCITY_THRESHOLD && movingDown -> hide()
                        absVel > VELOCITY_THRESHOLD && movingUp -> animateHeight(dialogView.height, fullHeight, 350)

                        // 🔹 Default snap fallback
                        percent > (SNAP_MID + SNAP_TOLERANCE / 2f) -> animateHeight(dialogView.height, fullHeight, 350)
                        percent > SNAP_MID -> animateHeight(dialogView.height, midHeight, 350)
                        else -> hide()
                    }
                    true
                }

                else -> false
            }
        }
    }

}





//package com.lyra.stacky.util
//
//import android.annotation.SuppressLint
//import android.content.Context
//import android.util.Log
//import android.view.Gravity
//import android.view.LayoutInflater
//import android.view.MotionEvent
//import android.view.VelocityTracker
//import android.view.View
//import android.view.ViewGroup
//import android.view.animation.AccelerateDecelerateInterpolator
//import android.view.animation.DecelerateInterpolator
//import android.widget.FrameLayout
//import android.widget.Toast
//import androidx.annotation.LayoutRes
//import com.lyra.stacky.R
//
//private const val MID_PERCENT = 0.50f   // 50%
//private const val FULL_SNAP = 0.51f     // >= 51% → full
//private const val HIDE_SNAP = 0.49f     // <= 49% → hide
//
//class BottomDraggableDialog(
//    private val context: Context,
//    private val layoutInflater: LayoutInflater,
//    private val rootView: View,
//    @LayoutRes private val layoutId: Int,
//    private val onReady: (View) -> Unit = {},
//    private val onClose: () -> Unit = {}
//) {
//    private var isDialogExpanding = false
//    private var isDialogClosing = false
//    private var isDialogExpanded = false
//    private lateinit var dialogPanel: View
//    private var dragVelocityTracker: VelocityTracker? = null
//
//    private fun llog(method: String, message: String) {
//        Log.d("STACKYAPP", "BottomDraggableDialog::$method -> $message")
//    }
//
//    @SuppressLint("ClickableViewAccessibility")
//    private fun enableVerticalDrag(handle: View) {
//        if (!this::dialogPanel.isInitialized) {
//            llog("enableVerticalDrag", "dialogPanel NOT initialized")
//            return
//        }
//
//        val scH = context.resources.displayMetrics.heightPixels
//        var touchStartY = 0f
//        var startY = 0f
//        var velocity = 0f
//        var lastY = 0f
//        var lastT = 0L
//        var state = "opened"
//        var movementVelocity = 0f
//
//        fun setHeight(h: Int) {
//            (dialogPanel.layoutParams as FrameLayout.LayoutParams).apply {
//                height = h
//                gravity = Gravity.BOTTOM
//                dialogPanel.layoutParams = this
//            }
//        }
//
//        var originalDialogHeight: Int? = null
//
//        val listener = View.OnTouchListener { _, ev ->
//            when (ev.actionMasked) {
//                MotionEvent.ACTION_DOWN -> {
//                    dialogPanel.animate().cancel()
//                    touchStartY = ev.rawY
//                    startY = dialogPanel.y
//                    lastY = ev.rawY
//                    lastT = System.nanoTime()
//                    dragVelocityTracker = VelocityTracker.obtain().also { it.addMovement(ev) }
//
//                    originalDialogHeight = dialogPanel.layoutParams.height
//                    dialogPanel.layoutParams.height = scH * 2
//                    true
//                }
//                MotionEvent.ACTION_MOVE -> {
//                    dragVelocityTracker?.apply {
//                        addMovement(ev)
//                        computeCurrentVelocity(1000)
//                        movementVelocity = yVelocity
//                    }
//
//                    val dy = ev.rawY - touchStartY
//                    val newY = (startY + dy).coerceIn(0f, scH.toFloat())
//                    dialogPanel.y = newY
//                    setHeight((scH - newY).toInt())
//
//                    val now = System.nanoTime()
//                    val dtMs = (now - lastT) / 1_000_000f
//                    if (dtMs > 0f) velocity = (ev.rawY - lastY) / dtMs
//                    lastY = ev.rawY
//                    lastT = now
//                    true
//                }
//                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
//                    if (originalDialogHeight != null) dialogPanel.layoutParams.height = originalDialogHeight
//
//                    val flingDown = velocity > 1.2f
//                    val flingUp = velocity < -1.2f
//                    val visiblePercent = 1f - (dialogPanel.y / scH.toFloat())
//
//                    if ((state == "opened" || state == "full") && movementVelocity < -700f) {
//                        state = "closed"
//                        hide()
//                        return@OnTouchListener true
//                    }
//
//                    dragVelocityTracker?.recycle()
//                    dragVelocityTracker = null
//
//                    when {
//                        flingUp || visiblePercent >= FULL_SNAP -> {
//                            state = "full"
//                            dialogPanel.animate()
//                                .y(lastY)
//                                .setDuration(0)
//                                .setInterpolator(DecelerateInterpolator())
//                                .withEndAction {
//                                    setHeight(scH - 200)
//                                    dialogPanel.requestLayout()
//                                }
//                                .start()
//                        }
//                        flingDown || visiblePercent <= HIDE_SNAP -> {
//                            state = "closed"
//                            hide()
//                        }
//                        else -> state = "opened"
//                    }
//                    true
//                }
//                else -> false
//            }
//        }
//
//        handle.setOnTouchListener(listener)
//    }
//
//    private fun midHeight(scH: Int) = (scH * MID_PERCENT).toInt()
//    private fun midTop(scH: Int) = (scH - midHeight(scH)).toFloat()
//
//    @SuppressLint("NewApi")
//    fun show() {
//        if (isDialogExpanding || isDialogExpanded || isDialogClosing) return
//
//        isDialogExpanding = true
//        dialogPanel = layoutInflater.inflate(layoutId, null, false)
//
//        val scH = context.resources.displayMetrics.heightPixels
//        val hMid = midHeight(scH)
//
//        dialogPanel.layoutParams = FrameLayout.LayoutParams(
//            FrameLayout.LayoutParams.MATCH_PARENT, hMid
//        ).apply { gravity = Gravity.BOTTOM }
//
//        val root = rootView.findViewById<FrameLayout>(android.R.id.content)
//        root.addView(dialogPanel, root.childCount)
//        dialogPanel.isClickable = true
//        dialogPanel.focusable = View.FOCUSABLE
//        dialogPanel.isFocusableInTouchMode = true
//        dialogPanel.bringToFront()
//        dialogPanel.elevation = 1000f
//
//        isDialogExpanded = true
//
//        dialogPanel.y = scH.toFloat()
//        dialogPanel.post {
//            dialogPanel.animate()
//                .y(midTop(scH))
//                .setDuration(350)
//                .setInterpolator(AccelerateDecelerateInterpolator())
//                .start()
//        }
//
//
//        enableVerticalDrag(dialogPanel.findViewById(R.id.verticalDragPlaceholder))
//
//        llog("show", "WTF")
//
//        onReady(dialogPanel)
//        isDialogExpanding = false
//        isDialogExpanded = true
//    }
//
//    fun isBeingShown() = isDialogExpanded
//
//    fun toggle() = if (isBeingShown()) hide() else show()
//
//    fun hide() {
//        if (isDialogClosing || !isDialogExpanded || isDialogExpanding) return
//
//        isDialogClosing = true
//        dispose() // limpieza centralizada antes de animar
//
//        if (!this::dialogPanel.isInitialized) {
//            llog("hide", "dialogPanel NOT initialized")
//            isDialogClosing = false
//            isDialogExpanded = false
//            return
//        }
//
//        val scH = context.resources.displayMetrics.heightPixels
//        dialogPanel.animate()
//            .y(scH.toFloat())
//            .setDuration(350)
//            .setInterpolator(AccelerateDecelerateInterpolator())
//            .withEndAction {
//                (dialogPanel.parent as? ViewGroup)?.removeView(dialogPanel)
//                isDialogClosing = false
//                isDialogExpanded = false
//                onClose()
//            }
//            .start()
//    }
//
//    /** 🔹 Limpieza centralizada para evitar leaks y listeners colgando */
//    fun dispose() {
//        if (::dialogPanel.isInitialized) {
//            dialogPanel.findViewById<View?>(R.id.verticalDragPlaceholder)
//                ?.setOnTouchListener(null)
//            dialogPanel.animate().cancel()
//            dialogPanel.setLayerType(View.LAYER_TYPE_NONE, null)
//        }
//        dragVelocityTracker?.recycle()
//        dragVelocityTracker = null
//    }
//}
