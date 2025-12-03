package com.lyra.stacky.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit
import kotlin.ranges.contains

fun timestampToText(postTime: Long): String {
    val now = System.currentTimeMillis()
    val diffMillis = now - postTime

    val postDate = Calendar.getInstance().apply { timeInMillis = postTime }
    val nowDate = Calendar.getInstance()

    val diffMinutes = TimeUnit.MILLISECONDS.toMinutes(diffMillis)
    val diffHours = TimeUnit.MILLISECONDS.toHours(diffMillis)
    val diffDays = TimeUnit.MILLISECONDS.toDays(diffMillis)
    val diffYears = nowDate.get(Calendar.YEAR) - postDate.get(Calendar.YEAR)

    val result = when {
        diffMinutes < 1 -> "just now"
        diffMinutes == 1L -> "a min ago"
        diffMinutes < 60 -> "$diffMinutes mins ago"
        diffHours == 1L -> "an hour ago"
        diffHours < 24 -> "$diffHours hours ago"
        diffDays == 1L -> "yesterday"
        diffDays in 2..6 -> {
            val dayName = SimpleDateFormat("EEEE", Locale.ENGLISH).format(Date(postTime))
            "$dayName"
        }
        diffYears == 0 -> {
            val dateFormat = SimpleDateFormat("d 'of' MMMM", Locale.ENGLISH)
            "on ${dateFormat.format(Date(postTime))}"
        }
        diffYears == 1 -> "posted last year"
        else -> "$diffYears years ago"
    }

    return result.lowercase(Locale.ENGLISH)
}