package com.example.welfareassist.logic

fun checkScam(text: String): String {
    val lower = text.lowercase()

    val scamWords = listOf(
        "otp",
        "click link",
        "urgent",
        "bank blocked",
        "win money",
        "free money"
    )

    return if (scamWords.any { lower.contains(it) }) {
        "⚠️ Scam Alert! This message looks suspicious."
    } else {
        "✅ No scam indicators detected."
    }
}