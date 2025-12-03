package com.lyra.stacky.components.post.domain

import com.lyra.stacky.components.comment.domain.Comment
import com.lyra.stacky.components.mediaAsset.domain.MediaAsset
import com.lyra.stacky.components.reactions.domain.ReactionStateCount
import com.lyra.stacky.components.reactions.domain.UserReactionState
import com.lyra.stacky.components.user.domain.User
import com.lyra.stacky.types.FeedItemType
import com.lyra.stacky.types.ReactionState
import com.lyra.stacky.types.RowItem
import com.lyra.stacky.types.actionables.CommentSupport
import com.lyra.stacky.types.actionables.DeleteSupport
import com.lyra.stacky.types.actionables.EditSupport
import com.lyra.stacky.types.actionables.ReactionSupport

data class Post (
    val id: String,
    val author: User,
    val backgroundThumbnailUrl: String? = null,
    val body: String,
    val createdAt: Long,
    val lastUpdatedAt: Long,
): RowItem, ReactionSupport, CommentSupport, EditSupport<Post>, DeleteSupport<Post> {
    val feedItemType = FeedItemType.POST

    override suspend fun addComment(body: String, mediaAssets: List<MediaAsset>?): Result<Comment> {
        TODO("Not yet implemented")
    }

    override suspend fun setReactionState(reactionState: ReactionState): Result<ReactionStateCount> {
        TODO("Not yet implemented")
    }

    override suspend fun getUserReactionStates(reactionState: ReactionState, offset: Int, limit: Int): Result<List<UserReactionState>> {
        TODO("Not yet implemented")
    }

    override suspend fun edit(body: String?, mediaAssets: List<MediaAsset>?): Result<Post?> {
        TODO("Not yet implemented")
    }

    override suspend fun delete(): Result<Post?> {
        TODO("Not yet implemented")
    }
}