package com.lyra.stacky.components.user.dto

import com.lyra.stacky.types.AuthMethodType
import com.lyra.stacky.types.FeedItemType
import com.lyra.stacky.types.Parenting
import kotlinx.serialization.Polymorphic
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("entityOut")
sealed class EntityOut {

    @Serializable
    @SerialName("user")
    data class User(
        val id: String,
        val username: String,
        val auth: @Polymorphic AuthMethodType,
        val userAvatarUrl: String,
    ) : EntityOut()
}