package com.lifepulse.data.local

import androidx.room.TypeConverter
import com.lifepulse.data.local.entity.QuestionType

/**
 * Type converters for Room database
 * Handles conversion of complex types to/from primitive types
 */
class Converters {

    @TypeConverter
    fun fromQuestionType(value: QuestionType): String {
        return value.name
    }

    @TypeConverter
    fun toQuestionType(value: String): QuestionType {
        return QuestionType.valueOf(value)
    }
}
