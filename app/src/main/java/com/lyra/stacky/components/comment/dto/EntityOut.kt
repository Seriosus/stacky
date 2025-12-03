package com.lyra.stacky.components.comment.dto

import com.lyra.stacky.components.mediaAsset.dto.EntityOut.MediaAsset
import com.lyra.stacky.types.FeedItemType
import com.lyra.stacky.types.Parenting
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

sealed class EntityOut {
    @Serializable
    @SerialName("comment")
    data class Comment (
        val body: String,
        val mediaAssets: List<MediaAsset>? = null,
        override val parentId: String?,
        override val parentType: FeedItemType?,
    ): EntityOut(), Parenting
}