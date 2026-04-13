package com.lifepulse.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Main mood entry entity - optimized for fast writes and queries
 */
@Entity(tableName = "entries")
data class MoodEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val moodScore: Int, // -3 to +3
    val tags: String = "[]", // JSON array of selected tags/answers
    val audioNotePath: String? = null,
    val energyLevel: Int = 50, // 0-100%
    val sleepQuality: Int = 50, // 0-100%
    val note: String = ""
)
