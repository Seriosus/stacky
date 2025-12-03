package com.lyra.stacky.components.reactions.dto

import com.lyra.stacky.types.FeedItemType
import com.lyra.stacky.types.Parenting
import com.lyra.stacky.types.ReactionState
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

sealed class EntityOut {
    @Serializable
    @SerialName("userReactionState")
    data class UserReactionState (
        val userId: String,
        val coolState: ReactionState,
        override val parentId: String?,
        override val parentType: FeedItemType?,
    ): EntityOut(), Parenting

    @Serializable
    @SerialName("reactionStateCount")
    data class ReactionStateCount (
        val count: Int,
        val coolState: ReactionState,
        override val parentId: String?,
        override val parentType: FeedItemType?,
    ): EntityOut(), Parenting
}