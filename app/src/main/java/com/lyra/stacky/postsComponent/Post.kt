package com.lyra.stacky.postsComponent

import com.lyra.stacky.components.user.dto.EntityIn
// TODO
//import com.lyra.stacky.usersComponent.User
import kotlinx.serialization.Serializable

interface Coolable {
    var userCoolStates: List<UserCoolState>
    val id: String
}


@Serializable
data class MyReactions (
    val post: CoolState = CoolState.UNSPECIFIED,
    val comments: List<MyReactionsComments> = emptyList()
)

@Serializable
data class MyReactionsComments (
    val id: String,
    val coolState: CoolState
)


@Serializable
enum class CoolState { COOL, NOT_COOL, UNSPECIFIED }

@Serializable
data class UserCoolState(
    val userId: String,
    val state: CoolState,
)

@Serializable
data class CoolStateCount(
    val coolState: CoolState,
    val count: Int
)

@Serializable
data class PostComment(
    override val id: String,
    // TODO
    val user: EntityIn.FeedUser,
    val comment: String,
    val replyingTo: PostComment?,
    override var userCoolStates: List<UserCoolState> = emptyList(),
    val coolStatesCount: List<CoolStateCount> = emptyList(),
    val createdAt: Long,
    val updatedAt: Long,
) : Coolable {
}

@Serializable
data class PhotoBackground (
    val url: String,
)

@Serializable
data class Post(
    override val id: String,
    val userId: String,
    val caption: String? = null,
    val timestamp: Long,
    val photoBackground: PhotoBackground? = null,
    override var userCoolStates: List<UserCoolState> = emptyList(),
    val coolStatesCount: List<CoolStateCount> = emptyList(),
) : Coolable {
}

@Serializable
enum class PostMediaType { IMAGE, VIDEO }

@Serializable
data class PostMedia (
    val id: String,
    val url: String,
    val type: PostMediaType
)

@Serializable
data class PostDetail (
    val post: Post,
    // TODO
    val user: EntityIn.FeedUser,
    val media: List<PostMedia> = emptyList(),
    val comments: List<PostComment> = emptyList(),
    val myReactions: MyReactions = MyReactions(),
)

@Serializable
data class UserPost (
    // TODO
    val user: EntityIn.FeedUser,
    val post: Post,
)

fun Coolable.getCoolCounts(): Pair<Int, Int> {
    val coolCount = userCoolStates.count { it.state == CoolState.COOL }
    val notCoolCount = userCoolStates.count { it.state == CoolState.NOT_COOL }
    return Pair(coolCount, notCoolCount)
}


