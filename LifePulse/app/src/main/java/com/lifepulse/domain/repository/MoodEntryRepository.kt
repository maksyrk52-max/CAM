package com.lifepulse.domain.repository

import com.lifepulse.data.local.entity.CustomQuestion
import com.lifepulse.data.local.entity.MoodEntry
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for mood entries
 * Defines the contract for data operations
 */
interface MoodEntryRepository {
    
    val allEntries: Flow<List<MoodEntry>>
    val totalEntriesCount: Flow<Int>
    
    suspend fun getLatestEntry(): MoodEntry?
    suspend fun getEntriesBetween(startTime: Long, endTime: Long): List<MoodEntry>
    fun getEntriesBetweenFlow(startTime: Long, endTime: Long): Flow<List<MoodEntry>>
    
    suspend fun getAverageMood(startTime: Long, endTime: Long): Double?
    suspend fun getAverageEnergy(startTime: Long, endTime: Long): Double?
    suspend fun getAverageSleep(startTime: Long, endTime: Long): Double?
    
    suspend fun getEntriesForDay(dayTimestamp: Long): List<MoodEntry>
    suspend fun insertEntry(entry: MoodEntry): Long
    suspend fun updateEntry(entry: MoodEntry)
    suspend fun deleteEntry(entry: MoodEntry)
    suspend fun deleteEntryById(id: Long)
    
    suspend fun getMoodDistribution(): List<MoodDistribution>
    suspend fun getWeeklyPattern(): List<WeeklyPattern>
}

data class MoodDistribution(val moodScore: Int, val count: Int)
data class WeeklyPattern(val dayOfWeek: Int, val avgMood: Double)
