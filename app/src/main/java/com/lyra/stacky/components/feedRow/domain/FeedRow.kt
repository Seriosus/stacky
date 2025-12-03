package com.lyra.stacky.components.feedRow.domain

import com.lyra.stacky.components.comment.domain.Comment
import com.lyra.stacky.components.mediaAsset.domain.MediaAssetThumbnail
import com.lyra.stacky.components.post.domain.Post
import com.lyra.stacky.components.reactions.domain.ReactionStateCount
import com.lyra.stacky.components.reactions.domain.UserReactionState
import com.lyra.stacky.types.ReactionState

sealed class FeedRow {
    data class FeedPostRow (
        val post: Post,
        val comments: List<Comment> = emptyList(),
        val mediaAssetThumbnails: List<MediaAssetThumbnail> = emptyList(),
        val reactionState: ReactionState,
        val reactionStateCounts: List<ReactionStateCount> = emptyList(),
        val usersReactionStates: List<UserReactionState> = emptyList(),
    ): FeedRow()

    data class FeedAdRow (
        val post: Post,
        val comments: List<Comment> = emptyList(),
        val mediaAssetThumbnails: List<MediaAssetThumbnail> = emptyList(),
        val reactionState: ReactionState,
        val reactionStateCounts: List<ReactionStateCount> = emptyList(),
        val usersReactionStates: List<UserReactionState> = emptyList(),
    ): FeedRow()
}