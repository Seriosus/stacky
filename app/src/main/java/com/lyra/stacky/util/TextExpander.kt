package com.lyra.stacky.util

import android.text.TextUtils
import android.widget.TextView
import com.lyra.stacky.extension.onLineCountReady

class TextExpander(
    private val textView: TextView,
) {
    private var isOpened = false
    private var needsTruncation = false
    private var expanderReady = false

    private val text: CharSequence = textView.text
    private val defaultMaxLines = 5
    private val defaultEllipsize = TextUtils.TruncateAt.END

    init {
        textView.onLineCountReady { lineCount ->
            needsTruncation = (lineCount >= defaultMaxLines)
            if (needsTruncation) truncate() else expand()
            expanderReady = true
        }
    }

    private fun truncate() {
        // 👇 No cambies el texto, solo la forma de mostrarlo
        textView.maxLines = defaultMaxLines
        textView.ellipsize = defaultEllipsize
        isOpened = false
    }

    private fun expand() {
        textView.maxLines = Int.MAX_VALUE
        textView.ellipsize = null
        textView.text = text               // por si alguien cambió el text afuera
        isOpened = true
    }

    fun isTextOpened() = isOpened
    fun canExpand() = needsTruncation && expanderReady

    fun toggle() {
        if (!expanderReady || !needsTruncation) return
        if (isOpened) truncate() else expand()
    }

    fun setOpened(open: Boolean) {
        if (!expanderReady || !needsTruncation) return
        if (open) expand() else truncate()
    }
}
