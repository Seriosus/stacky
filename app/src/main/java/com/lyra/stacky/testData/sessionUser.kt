package com.lyra.stacky.testData

import kotlinx.serialization.json.Json

val sessionUserJSON = """{
    "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
    "userName": "alekz",
    "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
}""".trimIndent()

val userSessionSerialization = Json {
    prettyPrint = true
    ignoreUnknownKeys = false
    isLenient = false
    encodeDefaults = true
}
