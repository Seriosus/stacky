package com.lyra.stacky.components.comment.dto

import com.lyra.stacky.components.user.dto.EntityIn.FeedUser
import com.lyra.stacky.types.FeedItemType
import com.lyra.stacky.types.Parenting
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

sealed class EntityIn {
    @Serializable
    @SerialName("comment")
    data class Comment (
        val id: String,
        val author: FeedUser,
        val replyToCommentId: String? = null,
        val body: String,
        val createdAt: Long,
        val lastUpdatedAt: Long,
        override val parentId: String,
        override val parentType: FeedItemType,
    ): EntityIn(), Parenting
}