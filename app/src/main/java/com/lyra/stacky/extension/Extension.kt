package com.lyra.stacky.extension

import android.content.res.Resources
import android.graphics.Rect
import android.graphics.drawable.Drawable
import android.view.View
import android.view.ViewGroup
import android.view.ViewTreeObserver
import android.widget.ImageView
import android.widget.TextView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.bumptech.glide.Glide
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.target.Target
import kotlin.math.pow
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.math.abs


/**
 * Abrevia en K/M (LATAM). Sin "B".
 * - Siempre usa 2 decimales si `decimals > 0` (por defecto 2).
 * - 999.50K -> 1.00M (carry correcto)
 * - > 9,999 millones -> "9999M+"
 * - Acepta negativos (con signo).
 */
fun Long.toAbbrev(decimals: Int = 2): String {
    require(decimals >= 0)
    val sign = if (this < 0) "-" else ""
    val nAbs = abs(this)

    val CAP_MILLIONS = 9_999_000_000L
    if (nAbs > CAP_MILLIONS) return sign + "9999M+"

    val THOUSAND = BigDecimal(1_000)
    val MILLION  = BigDecimal(1_000_000)
    val bdAbs    = BigDecimal(nAbs)

    val (value, suffix) = when {
        nAbs < 1_000L -> {
            val v = if (decimals > 0)
                bdAbs.setScale(decimals, RoundingMode.HALF_UP)
            else
                bdAbs.setScale(0, RoundingMode.HALF_UP)
            v to ""
        }
        nAbs < 1_000_000L -> {
            val k = bdAbs.divide(THOUSAND, decimals, RoundingMode.HALF_UP)
            if (k >= BigDecimal(1000)) {
                val m = bdAbs.divide(MILLION, decimals, RoundingMode.HALF_UP)
                m to "M"
            } else k to "K"
        }
        else -> {
            val m = bdAbs.divide(MILLION, decimals, RoundingMode.HALF_UP)
            m to "M"
        }
    }

    val txt = if (decimals > 0) {
        // stripTrailingZeros para quitar .00 pero mantener decimales si no son todos ceros
        value.stripTrailingZeros().toPlainString()
    } else {
        value.setScale(0, RoundingMode.HALF_UP).toPlainString()
    }

    return sign + txt + suffix
}

fun Int.toAbbrev(decimals: Int = 2): String = this.toLong().toAbbrev(decimals)



fun ImageView.loadImageInto(
    url: String?,
    placeholder: Int? = null,
    placeholderDrawable: Drawable? = null,
    centerInside: Boolean = true,
    onLoaded: (() -> Unit)? = null,
    onFailed: (() -> Unit)? = null
) {
    if (url == null) return

    val request = Glide.with(this.context)
        .load(url)
        .dontAnimate() // <- TRUCO para que siempre dispare listener

    if (centerInside) {
        request.centerInside()
    } else {
        request.centerCrop()
    }

    var placeholderSet = false

    placeholderDrawable?.let {
        placeholderSet = true
        request.placeholder(it)
    }

    placeholder?.let {
        if (placeholderSet) return@let
        request.placeholder(it)
    }

    request
        .listener(object : RequestListener<Drawable> {
            override fun onLoadFailed(
                e: GlideException?,
                model: Any?,
                target: Target<Drawable?>,
                isFirstResource: Boolean
            ): Boolean {
                onFailed?.invoke()
                return false
            }

            override fun onResourceReady(
                resource: Drawable,
                model: Any,
                target: Target<Drawable?>,
                dataSource: DataSource,
                isFirstResource: Boolean
            ): Boolean {
                // 🔥 Este callback SE DISPARA incluso si viene de caché gracias a dontAnimate()
                onLoaded?.invoke()
                return false
            }
        })
        .into(this)
}

fun TextView.onLineCountReady(action: TextView.(lineCount: Int) -> Unit) {
    if (lineCount > 0) {
        action(lineCount)
        return
    }

    viewTreeObserver.addOnGlobalLayoutListener(object : ViewTreeObserver.OnGlobalLayoutListener {
        override fun onGlobalLayout() {
            if (lineCount > 0) {
                viewTreeObserver.removeOnGlobalLayoutListener(this)
                action(lineCount)
            }
        }
    })
}

fun TextView.getLineWithMostWords(): Pair<Int, Int> {
    val layout = this.layout ?: return -1 to 0 // si aún no se ha dibujado

    var maxWords = 0
    var lineWithMostWords = -1

    for (i in 0 until layout.lineCount) {
        val start = layout.getLineStart(i)
        val end = layout.getLineEnd(i)

        val lineText = text.substring(start, end).trim()
        val wordCount = lineText.split("\\s+".toRegex()).count { it.isNotBlank() }

        if (wordCount > maxWords) {
            maxWords = wordCount
            lineWithMostWords = i
        }
    }

    return lineWithMostWords to maxWords
}


fun TextView.getLineWithMostChars(): Pair<Int, Int> {
    val layout = this.layout ?: return -1 to 0

    var maxChars = 0
    var lineWithMostChars = -1

    for (i in 0 until layout.lineCount) {
        val start = layout.getLineStart(i)
        val end = layout.getLineEnd(i)

        val lineText = text.substring(start, end)
        val charCount = lineText.trimEnd('\n').length // por si Android mete \n internos

        if (charCount > maxChars) {
            maxChars = charCount
            lineWithMostChars = i
        }
    }

    return lineWithMostChars to maxChars
}

fun String?.takeOnDPI(
    baseChars: Float = 40f,
    baseDPI: Float = 160f,
    minChars: Int = 10,
    maxChars: Int = 100,
    dpiGamma: Float = 0.3f,
    fontScaleGamma: Float = 0.7f,
): String {
    if (this.isNullOrBlank()) return ""

    val metrics = Resources.getSystem().displayMetrics
    val dpi = metrics.densityDpi.toFloat()
    val scaledDensity = metrics.scaledDensity
    val fontScale = scaledDensity / metrics.density // 👈 es la proporción real del font size

    val dpiRatio = (dpi / baseDPI) - 1f
    val dpiFactor = 1f / (1f + (dpiRatio / dpiGamma).pow(2))

    val fontScaleRatio = (fontScale - 1f) // 0 = normal, >0 = más grande, <0 = más chico
    val fontScaleFactor = 1f / (1f + (fontScaleRatio / fontScaleGamma).pow(2))

    val combinedFactor = dpiFactor * fontScaleFactor

    val calculatedChars = (baseChars * combinedFactor).toInt().coerceIn(minChars, maxChars)

    val result = this.take(calculatedChars)
    return if (result.length == this.length) result else "$result..."
}


inline fun <reified T : ViewGroup.LayoutParams> View.updateLayoutParams(block: T.() -> Unit) {
    layoutParams = (layoutParams as T).apply(block)
}

fun View.isMostlyVisible(threshold: Float = 0.6f): Boolean {
    if (!isShown) return false
    val rect = Rect()
    val visible = getGlobalVisibleRect(rect)
    if (!visible) return false
    val visibleArea = rect.width() * rect.height()
    val totalArea = width * height
    if (totalArea <= 0) return false
    return visibleArea >= totalArea * threshold
}


fun ExoPlayer.prepareUrl(url: String) {
    val item = MediaItem.fromUri(url)
    setMediaItem(item)
    prepare()
}

fun ExoPlayer.setMuted(muted: Boolean) {
    volume = if (muted) 0f else 1f
}

fun ExoPlayer.setVolumePercent(p: Float) { // 0.0..1.0
    volume = p.coerceIn(0f, 1f)
}