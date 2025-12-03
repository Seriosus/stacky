package com.lyra.stacky.util

import com.lyra.stacky.R
import android.content.Context
import androidx.annotation.ColorInt
import androidx.core.content.ContextCompat
import com.lyra.stacky.testData.ReactionState

object ReactionRegistry {
    fun default(context: Context) = mapOf(
        ReactionState.COOL to ReactionUIConfig(
            color = ContextCompat.getColor(context, R.color.cool_button_blue),
            label = "cool",
            labelFormat = "\$label (\$count)"
        ),
        ReactionState.NOT_COOL to ReactionUIConfig(
            color = ContextCompat.getColor(context, R.color.cool_button_red),
            label = "not cool",
            labelFormat = "\$label (\$count)"
        )
    )
}

data class ReactionUIConfig(
    @ColorInt val color: Int,
    val label: String,
    val labelFormat: String
)
