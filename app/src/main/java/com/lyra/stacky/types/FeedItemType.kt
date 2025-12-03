package com.lyra.stacky.types

import kotlinx.serialization.Serializable

@Serializable
enum class FeedItemType { POST, COMMENT, MEDIA_ASSET, MEDIA_ASSET_THUMBNAIL }