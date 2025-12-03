package com.lyra.stacky.testData

import com.lyra.stacky.util.logd
import kotlinx.coroutines.delay
import kotlinx.serialization.builtins.ListSerializer

fun List<DetailedComment>.toDeepMutable(): MutableList<DetailedComment> =
    this.map { comment ->
        comment.copy(
            comments = comment.comments.toDeepMutable()
        )
    }.toMutableList()


fun List<DetailedFeedItem>.deepMutableCopy(): MutableList<DetailedFeedItem> =
    this.map { item ->
        item.copy(
            comments = item.comments.toDeepMutable()
        )
    }.toMutableList()


private data class CommentRef(
    val list: MutableList<DetailedComment>,
    val index: Int,
    val item: DetailedComment
)

private data class MediaRef(
    val list: MutableList<MediaEntity>,
    val index: Int,
    val item: MediaEntity
)

private fun findMediaInComments(
    comments: MutableList<DetailedComment>,
    itemId: String
): MediaRef? {
    comments.forEach { comment ->
        val mediaList = comment.media as MutableList<MediaEntity>
        val indexInComment = mediaList.indexOfFirst { it.id == itemId }
        if (indexInComment != -1) {
            return MediaRef(mediaList, indexInComment, mediaList[indexInComment])
        }
        val nested = findMediaInComments(comment.comments as MutableList, itemId)
        if (nested != null) return nested
    }

    return null
}

private fun findInList(
    list: MutableList<DetailedComment>,
    itemId: String
): CommentRef? {
    list.forEachIndexed { i, c ->
        if (c.comment.id == itemId) {
            return CommentRef(list, i, c)
        }
        val nestedList = c.comments as MutableList<DetailedComment>
        val nested = findInList(nestedList, itemId)
        if (nested != null) return nested
    }
    return null
}


object FakeAPI {
    private val commentReactionCache = mutableMapOf<String, ReactionState>()
    private var detailedFeed: MutableList<DetailedFeedItem> = mutableListOf()
    private var fastFeed: MutableList<FastFeedItem> = mutableListOf()

    private fun findCommentReference(itemId: String): CommentRef? {
        detailedFeed.forEach { feedItem ->
            val result = findInList(feedItem.comments as MutableList, itemId)
            if (result != null) return result
        }
        return null
    }


    fun initialize() {
        if (fastFeed.isEmpty() || detailedFeed.isEmpty()) {
            fastFeed = feedSerialization.decodeFromString(
                ListSerializer(FastFeedItem.serializer()),
                fastFeedData
            ).toMutableList()

            detailedFeed = feedSerialization.decodeFromString(
                ListSerializer(DetailedFeedItem.serializer()),
                detailedFeedData
            ).deepMutableCopy()
        }
    }

    object Session {
        suspend fun getUserSession(): SessionUser {
            delay(100)
            return SessionUser(
                id = "019a6208-e158-7858-a3df-e361f9ab7b4a",
                userName = "alekz",
                avatarUrl = "https://images.unsplash.com/photo-1611001440551-e2e835b003e2",
            )
        }
    }

    fun getFastFeed(offset: Int = 0, limit: Int = 15): List<FastFeedItem> {
        logd("Feed Size: ${fastFeed.size}")
        val size = fastFeed.size

        if (offset >= size) return emptyList()
        return fastFeed.drop(offset).take(limit)
    }

    fun getFeedDetailById(postId: String): DetailedFeedItem? {
        return detailedFeed.find { it.post.id == postId }
    }

    private fun updatePostReaction(
        itemId: String,
        reaction: ReactionState?
    ): DetailedFeedReaction? {
        val index = detailedFeed.indexOfFirst { it.post.id == itemId }
        if (index == -1) return null

        val feedItem = detailedFeed[index]
        val old = feedItem.reactions

        val oldRoot = old.root ?: ReactionState.UNSPECIFIED

        val rawNewRoot = when {
            reaction != null -> reaction

            oldRoot == ReactionState.COOL -> ReactionState.NOT_COOL
            oldRoot == ReactionState.NOT_COOL -> ReactionState.UNSPECIFIED
            oldRoot == ReactionState.UNSPECIFIED -> ReactionState.COOL

            else -> ReactionState.UNSPECIFIED
        }

        val newRoot: ReactionState? =
            if (rawNewRoot == ReactionState.UNSPECIFIED) null else rawNewRoot

        val oldCounts = old.counts.toMutableList()
        val newCounts = if (oldCounts.isNotEmpty()) {
            val actualCountIndex = oldCounts.indexOfFirst { it.reaction == rawNewRoot }
            if (actualCountIndex == -1) {
                oldCounts.add(ReactionCountTuple(rawNewRoot, 1))
            } else {
                val actualCount = oldCounts[actualCountIndex]
                oldCounts[actualCountIndex] = actualCount.copy(count = actualCount.count + 1)
            }

            oldCounts
        } else {
            mutableListOf(ReactionCountTuple(rawNewRoot, 1))
        }

        logd("FAKEAPI - NEWCOUNTS ${newCounts}")

        val newTotal = newCounts.sumOf { it.count }
        val newHighest = newCounts.maxByOrNull { it.count }?.reaction

        val updatedReaction = old.copy(
            root = newRoot,
            total = newTotal,
            highest = newHighest,
            counts = newCounts
        )

        logd("FAKEAPI - RIGHT AFTER UPDATE ${updatedReaction}")


        detailedFeed[index] = feedItem.copy(reactions = updatedReaction)
        logd("FAKEAPI - RIGHT AFTER DETAILED FEED ${detailedFeed[index]}")
        return updatedReaction
    }


    private fun updateCommentReaction(
        itemId: String,
        reaction: ReactionState?
    ): DetailedFeedReaction? {

        val ref = findCommentReference(itemId) ?: return null
        val original = ref.item

        val oldRoot = original.reactions.root ?: ReactionState.UNSPECIFIED

        val rawNewRoot = reaction
            ?: when (oldRoot) {
                ReactionState.COOL -> ReactionState.NOT_COOL
                ReactionState.NOT_COOL -> ReactionState.UNSPECIFIED
                ReactionState.UNSPECIFIED -> ReactionState.COOL
            }

        val finalNewRoot: ReactionState? =
            if (rawNewRoot == ReactionState.UNSPECIFIED) null else rawNewRoot

        val updated = original.copy(
            reactions = original.reactions.copy(root = finalNewRoot)
        )

        ref.list[ref.index] = updated
        return updated.reactions
    }


    private fun updateMediaAssetReaction(
        itemId: String,
        reaction: ReactionState?
    ): DetailedFeedReaction? {
        return null
    }


    suspend fun updateReaction(
        itemId: String,
        itemType: ParentType,
        reaction: ReactionState?
    ): DetailedFeedReaction? {
        return when (itemType) {
            ParentType.POST -> {
                updatePostReaction(itemId, reaction)
            }

            ParentType.COMMENT -> {
                updateCommentReaction(itemId, reaction)
            }

            ParentType.MEDIA_ASSET -> {
                updateMediaAssetReaction(itemId, reaction)
            }
        }
    }
}