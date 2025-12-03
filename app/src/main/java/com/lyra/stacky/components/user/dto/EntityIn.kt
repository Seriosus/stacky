package com.lyra.stacky.components.user.dto

import com.lyra.stacky.types.AuthMethodType
import kotlinx.serialization.Polymorphic
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("entityIn")
sealed class EntityIn {

    @Serializable
    @SerialName("feedUser")
    data class FeedUser(
        val id: String,
        val userName: String,
        val avatarUrl: String,
    ) : EntityIn()

    @Serializable
    @SerialName("user")
    data class User(
        val id: String,
        val username: String,
        val auth: @Polymorphic AuthMethodType,
        val userAvatarUrl: String,
        val createdAt: Long
    ) : EntityIn()
}