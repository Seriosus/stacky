package com.lyra.stacky.components.mediaAsset.domain

import com.lyra.stacky.components.comment.domain.Comment
import com.lyra.stacky.components.reactions.domain.ReactionStateCount
import com.lyra.stacky.components.reactions.domain.UserReactionState
import com.lyra.stacky.components.user.domain.User
import com.lyra.stacky.types.FeedItemType
import com.lyra.stacky.types.MediaAssetType
import com.lyra.stacky.types.Parenting
import com.lyra.stacky.types.ReactionState
import com.lyra.stacky.types.RowItem
import com.lyra.stacky.types.actionables.CommentSupport
import com.lyra.stacky.types.actionables.DeleteSupport
import com.lyra.stacky.types.actionables.ReactionSupport

data class MediaAsset (
    val id: String,
    val author: User,
    val url: String,
    val type: MediaAssetType,
    val createdAt: Long,
    override val parentId: String,
    override val parentType: FeedItemType,
): RowItem, Parenting, ReactionSupport, CommentSupport, DeleteSupport<MediaAsset> {
    val feedItemType = FeedItemType.MEDIA_ASSET

    override suspend fun addComment(body: String, mediaAssets: List<MediaAsset>?): Result<Comment> {
        TODO("Not yet implemented")
    }

    override suspend fun setReactionState(reactionState: ReactionState): Result<ReactionStateCount> {
        TODO("Not yet implemented")
    }

    override suspend fun getUserReactionStates(reactionState: ReactionState, offset: Int, limit: Int): Result<List<UserReactionState>> {
        TODO("Not yet implemented")
    }

    override suspend fun delete(): Result<MediaAsset?> {
        TODO("Not yet implemented")
    }
}