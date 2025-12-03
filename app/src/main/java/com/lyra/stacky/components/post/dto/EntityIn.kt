package com.lyra.stacky.components.post.dto

import com.lyra.stacky.components.user.dto.EntityIn.FeedUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

sealed class EntityIn {
    @Serializable
    @SerialName("post")
    data class Post (
        val id: String,
        val author: FeedUser,
        val backgroundThumbnailUrl: String? = null,
        val body: String,
        val createdAt: Long,
        val lastUpdatedAt: Long,
    ): EntityIn()
}