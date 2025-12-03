package com.lyra.stacky.components.feedRow.dto

import com.lyra.stacky.components.post.dto.EntityIn.Post
import com.lyra.stacky.components.comment.dto.EntityIn.Comment
import com.lyra.stacky.components.mediaAsset.dto.EntityIn.MediaAssetThumbnail
import com.lyra.stacky.components.reactions.dto.EntityIn.ReactionStateCount
import com.lyra.stacky.components.reactions.dto.EntityIn.UserReactionState
import com.lyra.stacky.types.ReactionState
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

sealed class EntityIn {
    @Serializable
    @SerialName("feedRow")
    sealed class FeedRow {

        @Serializable
        @SerialName("postRow")
        data class FeedPostRow (
            val post: Post,
            val comments: List<Comment> = emptyList(),
            val mediaAssetThumbnails: List<MediaAssetThumbnail> = emptyList(),
            val reactionState: ReactionState,
            val reactionStateCounts: List<ReactionStateCount> = emptyList(),
            val usersReactionStates: List<UserReactionState> = emptyList(),
        ): FeedRow()

        @Serializable
        @SerialName("adRow")
        data class FeedAdRow (
            val post: Post,
            val comments: List<Comment> = emptyList(),
            val mediaAssetThumbnails: List<MediaAssetThumbnail> = emptyList(),
            val reactionState: ReactionState,
            val reactionStateCounts: List<ReactionStateCount> = emptyList(),
            val usersReactionStates: List<UserReactionState> = emptyList(),
        ): FeedRow()
    }
}