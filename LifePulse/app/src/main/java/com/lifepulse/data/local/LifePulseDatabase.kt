package com.lifepulse.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.lifepulse.data.local.dao.CustomQuestionDao
import com.lifepulse.data.local.dao.MoodEntryDao
import com.lifepulse.data.local.entity.CustomQuestion
import com.lifepulse.data.local.entity.MoodEntry

/**
 * Main Room database for LifePulse
 * Contains all tables and provides DAOs
 */
@Database(
    entities = [
        MoodEntry::class,
        CustomQuestion::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class LifePulseDatabase : RoomDatabase() {
    
    abstract fun moodEntryDao(): MoodEntryDao
    abstract fun customQuestionDao(): CustomQuestionDao

    companion object {
        const val DATABASE_NAME = "lifepulse_db"
    }
}
