package com.lyra.stacky.util

import com.lyra.stacky.testData.DetailedFeedReaction
import com.lyra.stacky.testData.FakeAPI
import com.lyra.stacky.testData.ParentType
import com.lyra.stacky.testData.ReactionState
import kotlinx.coroutines.delay

object ReactionController {

    suspend fun toggleReaction(
        itemId: String,
        itemType: ParentType,
        current: DetailedFeedReaction,
        target: ReactionState
    ): DetailedFeedReaction? {
        return FakeAPI.updateReaction(itemId, itemType, target)
    }
}
