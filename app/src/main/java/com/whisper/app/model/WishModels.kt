package com.whisper.app.model

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

data class CustomDetail(
    val label: String = "",
    val value: String = ""
)

data class SavedWish(
    val id: String,
    val wishStatement: String,
    val senderName: String,
    val senderPhone: String,
    val city: String,
    val workMode: String,
    val timestamp: String
)

object WishConfig {
    // Coordinator contact details
    const val COORDINATOR_WHATSAPP = "919910276740"
    const val COORDINATOR_EMAIL = "sharmatutukumar@yahoo.in"

    fun generateWishId(): String {
        val num = Random.nextInt(1000, 9999)
        return "WSP-$num"
    }

    fun currentTimestamp(): String {
        return SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date())
    }
}
