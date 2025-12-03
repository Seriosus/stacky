package com.lyra.stacky.components.reactions.domain

import com.lyra.stacky.types.FeedItemType
import com.lyra.stacky.types.Parenting
import com.lyra.stacky.types.ReactionState

data class UserReactionState (
    val userId: String,
    val coolState: ReactionState,
    override val parentId: String,
    override val parentType: FeedItemType,
): Parenting