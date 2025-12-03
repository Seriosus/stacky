package com.lyra.stacky.components.post.dto

import com.lyra.stacky.components.mediaAsset.dto.EntityOut.MediaAsset
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

sealed class EntityOut {
    @Serializable
    @SerialName("post")
    data class Post (
        val body: String,
        val mediaAssets: List<MediaAsset>? = null,
        val backgroundThumbnailUrl: String? = null,
    ): EntityOut()
}