package com.lyra.stacky.util

import android.util.Log

val packageName = "com.lyra.stacky."
fun Any.logd(msg: String, error: Throwable? = null) {
    // 👇 esto obtiene el nombre completo (package + outer + inner)
    val fullName = this::class.qualifiedName ?: "unknowntag"

    // Quitamos el package y reemplazamos los $ (inner classes)
    val tag = fullName.replace(packageName, "")

    Log.d("--- STACKY --- |> $tag", msg, error)
}

fun logd(msg: String, error: Throwable? = null) {
    Log.d("--- STACKY ---", msg, error)
}