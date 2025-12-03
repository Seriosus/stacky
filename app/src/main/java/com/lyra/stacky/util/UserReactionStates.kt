package com.lyra.stacky.util

import android.content.Context
import android.widget.Button
import androidx.annotation.ColorInt
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import com.lyra.stacky.R
import com.lyra.stacky.extension.toAbbrev
import com.lyra.stacky.services.PostAPI
import com.lyra.stacky.testData.DetailedFeedReaction
import com.lyra.stacky.testData.ParentType
import com.lyra.stacky.testData.ReactionCountTuple
import com.lyra.stacky.testData.ReactionState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

suspend fun <T> retry(
    times: Int = 3,
    initialDelay: Long = 150,
    factor: Double = 2.0,
    block: suspend () -> T
): T {
    var currentDelay = initialDelay
    repeat(times - 1) {
        try {
            return block()
        } catch (e: Exception) {
            delay(currentDelay)
            currentDelay = (currentDelay * factor).toLong()
        }
    }
    return block() // final intent
}

fun applyConfig(button: Button, config: ReactionConfig) {
    when (config) {
        is ReactionConfigSingle -> {
            val txt = config.labelFormat
                .replace("\$label", config.label)
                .replace("\$count", config.count.toAbbrev())

            button.text = txt
            button.setTextColor(config.textColor)
        }

        is ReactionConfigDouble -> {
            val txt = config.labelFormat
                .replace("\$label", config.label)
                .replace("\$count", config.totalCount.toAbbrev())

            button.text = txt
            button.setTextColor(config.textColor)
        }
    }
}

fun renderReaction(
    context: Context,
    button: Button,
    entityData: DetailedFeedReaction,
    itemId: String
) {
    logd("renderReaction RUN")
    logd(entityData.toString())
    val registry = ReactionRegistry.default(context)


    val config = if (entityData.root != null) {
        val state = entityData.root ?: ReactionState.UNSPECIFIED
        val count = getReactionCount( entityData, state)

        logd("COUNT - renderReaction: $count")

        val ui = registry[state]!!

        ReactionConfigSingle(
            userReaction = state,
            count = count,
            textColor = ui.color,
            label = ui.label,
            labelFormat = ui.labelFormat
        )
    } else {
        ReactionConfigDouble(
            totalCount = entityData.total,
            textColor = ContextCompat.getColor(context, R.color.cool_button_white),
            label = "react",
            labelFormat = "\$label (\$count)"
        )
    }

    applyConfig(button, config)
}



sealed class ReactionConfig(
    @ColorInt val textColor: Int,
    val label: String,
    val labelFormat: String
)

class ReactionConfigSingle(
    val userReaction: ReactionState,
    val count: Int,
    @ColorInt textColor: Int,
    label: String,
    labelFormat: String
) : ReactionConfig(textColor, label, labelFormat)

class ReactionConfigDouble(
    val totalCount: Int,
    @ColorInt textColor: Int,
    label: String,
    labelFormat: String
) : ReactionConfig(textColor, label, labelFormat)


fun getReactionCount(
    reactable: DetailedFeedReaction,
    reactionState: ReactionState
): Int {
    return reactable.counts
        .find { it.reaction == reactionState }
        ?.count ?: 0
}

fun reactableStateInit(
    context: Context,
    cycle: LifecycleOwner,
    itemId: String,
    itemType: ParentType,
    reactableButton: Button,
    entityDataInitial: DetailedFeedReaction,
    onAfterReaction: (DetailedFeedReaction) -> Unit = {}   // ← NUEVO
) {
    var entityData = entityDataInitial
    renderReaction(context, reactableButton, entityData, itemId)

    reactableButton.setOnClickListener {
        val target = when (entityData.root) {
            null -> ReactionState.COOL               // UNSPECIFIED → COOL
            ReactionState.UNSPECIFIED -> ReactionState.COOL
            ReactionState.COOL -> ReactionState.NOT_COOL
            ReactionState.NOT_COOL -> ReactionState.UNSPECIFIED
        }

        cycle.lifecycleScope.launch {
            try {
                reactableButton.isEnabled = false
                reactableButton.alpha = 0.6f

                val updated = retry {
                    ReactionController.toggleReaction(
                        itemId = itemId,
                        itemType = itemType,
                        current = entityData,
                        target = target
                    )
                }

                if (updated != null) {
                    logd("REACTION UPDATED")
                    logd(updated.toString())
                    popAnimation(reactableButton)
                    entityData = updated
                    renderReaction(context, reactableButton, entityData, itemId)
                    onAfterReaction(updated)
                }
            } finally {
                reactableButton.isEnabled = true
                reactableButton.alpha = 1f
            }
        }
    }
}