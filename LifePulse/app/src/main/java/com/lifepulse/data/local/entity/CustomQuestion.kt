package com.lifepulse.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Question type enum for custom questions
 */
enum class QuestionType {
    SLIDER,      // -3 to +3 scale
    SELECT,      // Multiple choice
    VOICE_ONLY,  // Audio only
    SCALE        // 0-100 scale
}

/**
 * Custom question entity - allows users to create their own tracking questions
 */
@Entity(tableName = "custom_questions")
data class CustomQuestion(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val text: String,
    val type: QuestionType = QuestionType.SLIDER,
    val optionsJson: String = "[]", // JSON array for SELECT type options
    val order: Int = 0,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)
