package com.lyra.stacky.util

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RecyclerSpacingItemDecoration(
    private val spacing: Int,
    private val fallbackSpanCount: Int = 1
) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        val position = parent.getChildAdapterPosition(view)
        val itemCount = parent.adapter?.itemCount ?: return

        // 🔹 Detecta el span real del layout manager
        val realSpan = (parent.layoutManager as? GridLayoutManager)?.spanCount ?: fallbackSpanCount

        val column = position % realSpan
        val row = position / realSpan

        // 🔹 Total de filas reales (redondeando hacia arriba)
        val totalRows = kotlin.math.ceil(itemCount.toDouble() / realSpan.toDouble()).toInt()
        val isLastRow = row == totalRows - 1

        // 🔹 Espaciado horizontal proporcional (bordes y columnas alineadas)
        outRect.left = spacing - column * spacing / realSpan
        outRect.right = (column + 1) * spacing / realSpan

        // 🔹 Espaciado vertical (sin hueco debajo de la última fila)
        outRect.top = spacing
        outRect.bottom = if (isLastRow) 0 else spacing
    }
}
