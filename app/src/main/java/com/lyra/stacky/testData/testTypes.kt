package com.lyra.stacky.testData

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

interface HasReactions
interface RootItem {
    val createdAt: Long
    val lastUpdatedAt: Long?
}

@Serializable
enum class MediaAssetType { IMAGE, VIDEO }

@Serializable
data class ReactionCountTuple (
    val reaction: ReactionState,
    val count: Int,
)

@Serializable
data class FastFeedReaction (
    val total: Int,
    val highest: ReactionState?,
    val root: ReactionState?,
)

@Serializable
data class DetailedFeedReaction (
    val total: Int,
    val highest: ReactionState?,
    val counts: List<ReactionCountTuple> = emptyList(),
    var root: ReactionState?,
)

// ------------------------------------------------------------------------------

@Serializable
data class AppSession (
    val id: String,
    val user: SessionUser,
    val createdAt: Long,
)

@Serializable
data class SessionUser (
    val id: String,
    val userName: String,
    val avatarUrl: String,
)

// ---------------------------------------------------------------------------

@Serializable
enum class ReactionState { COOL, NOT_COOL, UNSPECIFIED }

@Serializable
enum class ParentType { POST, COMMENT, MEDIA_ASSET }

@Serializable
data class FastFeedPost (
    val id: String,
    val body: String,
    val thumbnailUrl: String?,
    val createdAt: Long,
    val lastUpdatedAt: Long?,
)

@Serializable
data class FastFeedAuthor (
    val id: String,
    val userName: String,
    val avatarUrl: String,
)

@Serializable
data class FastFeedItem (
    val post: FastFeedPost,
    val reactions: FastFeedReaction,
    val author: FastFeedAuthor
): HasReactions

// -------------------------------------------------

@Serializable
data class PostEntity (
    val id: String,
    val body: String,
    val createdAt: Long,
    val lastUpdatedAt: Long?,
)

@Serializable
data class CommentEntity (
    val id: String,
    val body: String,
    val createdAt: Long,
    val lastUpdatedAt: Long?,
)

@Serializable
data class AuthorEntity (
    val id: String,
    val userName: String,
    val avatarUrl: String,
)

@Serializable
data class Parent (
    val id: String,
    val type: ParentType,
)

@Serializable
data class MediaEntity (
    val id: String,
    val url: String,
    val type: MediaAssetType,
    val thumbnailUrl: String,
)

@Serializable
data class DetailedComment (
    val parent: Parent,
    val author: AuthorEntity,
    val comment: CommentEntity,
    val media: List<MediaEntity> = emptyList(),
    val comments: List<DetailedComment> = emptyList(),
    val repliesCount: Int = 0,
    val reactions: DetailedFeedReaction,
): HasReactions

@Serializable
data class DetailedFeedItem (
    val post: PostEntity,
    val reactions: DetailedFeedReaction,
    val comments: List<DetailedComment> = emptyList(),
    val author: AuthorEntity,
    val media: List<MediaEntity> = emptyList(),
): HasReactions

val feedSerialization = Json {
    prettyPrint = true
    ignoreUnknownKeys = true
    isLenient = false
    encodeDefaults = true
}



