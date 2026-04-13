package com.lifepulse.presentation.ui.theme

import androidx.compose.ui.graphics.Color

// Mood Colors based on score (-3 to +3)
val MoodTerrible = Color(0xFFFF5252)  // -3
val MoodBad = Color(0xFFFF9800)       // -2
val MoodLow = Color(0xFFFFC107)       // -1
val MoodNeutral = Color(0xFF9E9E9E)   // 0
val MoodGood = Color(0xFF4CAF50)      // +1
val MoodGreat = Color(0xFF2196F3)     // +2
val MoodAmazing = Color(0xFF9C27B0)   // +3

fun getMoodColor(score: Int): Color {
    return when (score) {
        -3 -> MoodTerrible
        -2 -> MoodBad
        -1 -> MoodLow
        0 -> MoodNeutral
        1 -> MoodGood
        2 -> MoodGreat
        3 -> MoodAmazing
        else -> MoodNeutral
    }
}

fun getMoodEmoji(score: Int): String {
    return when (score) {
        -3 -> "😫"
        -2 -> "😞"
        -1 -> "😕"
        0 -> "😐"
        1 -> "🙂"
        2 -> "😊"
        3 -> "🤩"
        else -> "😐"
    }
}

// Gradient backgrounds for different moods
val GradientRed = listOf(Color(0xFFFF6B6B), Color(0xFFFF8E8E))
val GradientOrange = listOf(Color(0xFFFF9800), Color(0xFFFFB74D))
val GradientYellow = listOf(Color(0xFFFFC107), Color(0xFFFFEB3B))
val GradientGreen = listOf(Color(0xFF4CAF50), Color(0xFF81C784))
val GradientBlue = listOf(Color(0xFF2196F3), Color(0xFF64B5F6))
val GradientPurple = listOf(Color(0xFF9C27B0), Color(0xFFBA68C8))

fun getGradientForMood(score: Int): List<Color> {
    return when (score) {
        -3 -> GradientRed
        -2 -> GradientOrange
        -1 -> GradientYellow
        0 -> listOf(MoodNeutral, Color(0xFFBDBDBD))
        1 -> GradientGreen
        2 -> GradientBlue
        3 -> GradientPurple
        else -> listOf(MoodNeutral, Color(0xFFBDBDBD))
    }
}
