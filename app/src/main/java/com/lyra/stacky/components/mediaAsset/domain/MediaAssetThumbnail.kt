package com.lyra.stacky.components.mediaAsset.domain

import com.lyra.stacky.types.FeedItemType
import com.lyra.stacky.types.RowItem
import com.lyra.stacky.types.actionables.MediaAssetSupport

data class MediaAssetThumbnail (
    val id: String,
    val mediaAssetId: String,
    val url: String,
): RowItem, MediaAssetSupport {
    val feedItemType = FeedItemType.MEDIA_ASSET_THUMBNAIL

    override suspend fun getMedia(): Result<MediaAsset> {
        TODO("Not yet implemented")
    }
}