package com.lyra.stacky.components.mediaAsset.dto

import com.lyra.stacky.components.user.dto.EntityIn.FeedUser
import com.lyra.stacky.types.FeedItemType
import com.lyra.stacky.types.MediaAssetType
import com.lyra.stacky.types.Parenting
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

sealed class EntityIn {
    @Serializable
    @SerialName("mediaAsset")
    data class MediaAsset (
        val id: String,
        val author: FeedUser,
        val url: String,
        val type: MediaAssetType,
        val createdAt: Long,
        override val parentId: String,
        override val parentType: FeedItemType,
    ): EntityIn(), Parenting

    @Serializable
    @SerialName("mediaAssetThumbnail")
    data class MediaAssetThumbnail (
        val id: String,
        val mediaAssetId: String,
        val url: String,
    ): EntityIn()
}