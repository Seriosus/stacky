package com.lyra.stacky.services

import com.lyra.stacky.components.user.dto.EntityIn
import com.lyra.stacky.getFakedUsers
import com.lyra.stacky.polymorphic.getSerializer
//import com.lyra.stacky.usersComponent.User

val userSerializer = EntityIn.FeedUser.serializer()

fun getUserJsonString(userId: String): String? {
    val user: EntityIn.FeedUser = getFakedUsers().find { it.id == userId } ?: return null
    return getSerializer().encodeToString(userSerializer, user)
}

object UserAPI {
    fun getUserById(userId: String): EntityIn.FeedUser? {
        val fakeJson = getUserJsonString(userId) ?: return null
        return getSerializer().decodeFromString(userSerializer, fakeJson)
    }
}