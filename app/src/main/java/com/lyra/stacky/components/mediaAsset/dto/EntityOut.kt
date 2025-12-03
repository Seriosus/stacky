package com.lyra.stacky.components.mediaAsset.dto

import com.lyra.stacky.types.FeedItemType
import com.lyra.stacky.types.MediaAssetType
import com.lyra.stacky.types.Parenting
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

sealed class EntityOut {
    @Serializable
    @SerialName("mediaAsset")
    data class MediaAsset (
        val url: String,
        val type: MediaAssetType,
        override val parentId: String?,
        override val parentType: FeedItemType?
    ): EntityOut(), Parenting
}