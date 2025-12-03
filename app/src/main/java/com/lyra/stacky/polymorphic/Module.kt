package com.lyra.stacky.polymorphic

import com.lyra.stacky.types.AuthMethodType
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@OptIn(ExperimentalSerializationApi::class)
val module = SerializersModule {
    polymorphic(AuthMethodType::class) {
        subclass(AuthMethodType.Email::class, AuthMethodType.Email.serializer())
        subclass(AuthMethodType.PhoneNumber::class, AuthMethodType.PhoneNumber.serializer())
        subclass(AuthMethodType.TOTP::class, AuthMethodType.TOTP.serializer())
    }

    // Add more polymorphic Entities if needed
}

fun getSerializer() = Json {
    serializersModule = module
    classDiscriminator = "type" // Nombre de la property-subclass de cada @Polymorphic
    ignoreUnknownKeys = true
}