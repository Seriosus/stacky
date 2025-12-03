package com.lyra.stacky.types

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
sealed class AuthMethodType {
    @Serializable
    @SerialName("totp")
    data class TOTP(
        val secret: String,
        val issuer: String,
        val qrCode: String
    ) : AuthMethodType()

    @Serializable
    @SerialName("email")
    data class Email(
        val email: String
    ) : AuthMethodType()

    @Serializable
    @SerialName("phoneNumber")
    data class PhoneNumber(
        val phoneNumber: String
    ) : AuthMethodType()
}