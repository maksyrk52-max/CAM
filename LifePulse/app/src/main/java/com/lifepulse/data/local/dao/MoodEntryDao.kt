package com.lifepulse.data.local.dao

import androidx.room.*
import com.lifepulse.data.local.entity.MoodEntry
import kotlinx.coroutines.flow.Flow

/**
 * DAO for mood entries - optimized queries for analytics
 */
@Dao
interface MoodEntryDao {

    @Query("SELECT * FROM entries ORDER BY timestamp DESC")
    fun getAllEntries(): Flow<List<MoodEntry>>

    @Query("SELECT * FROM entries ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestEntry(): MoodEntry?

    @Query("SELECT * FROM entries WHERE timestamp >= :startTime AND timestamp <= :endTime ORDER BY timestamp ASC")
    suspend fun getEntriesBetween(startTime: Long, endTime: Long): List<MoodEntry>

    @Query("SELECT * FROM entries WHERE timestamp >= :startTime AND timestamp <= :endTime ORDER BY timestamp ASC")
    fun getEntriesBetweenFlow(startTime: Long, endTime: Long): Flow<List<MoodEntry>>

    @Query("SELECT AVG(moodScore) FROM entries WHERE timestamp >= :startTime AND timestamp <= :endTime")
    suspend fun getAverageMood(startTime: Long, endTime: Long): Double?

    @Query("SELECT AVG(energyLevel) FROM entries WHERE timestamp >= :startTime AND timestamp <= :endTime")
    suspend fun getAverageEnergy(startTime: Long, endTime: Long): Double?

    @Query("SELECT AVG(sleepQuality) FROM entries WHERE timestamp >= :startTime AND timestamp <= :endTime")
    suspend fun getAverageSleep(startTime: Long, endTime: Long): Double?

    @Query("SELECT * FROM entries WHERE date(timestamp / 86400000) = date(:dayTimestamp / 86400000)")
    suspend fun getEntriesForDay(dayTimestamp: Long): List<MoodEntry>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: MoodEntry): Long

    @Update
    suspend fun updateEntry(entry: MoodEntry)

    @Delete
    suspend fun deleteEntry(entry: MoodEntry)

    @Query("DELETE FROM entries WHERE id = :id")
    suspend fun deleteEntryById(id: Long)

    @Query("SELECT COUNT(*) FROM entries")
    fun getTotalEntriesCount(): Flow<Int>

    @Query("SELECT moodScore, COUNT(*) as count FROM entries GROUP BY moodScore")
    suspend fun getMoodDistribution(): List<MoodDistribution>

    @Query("""
        SELECT 
            CAST(strftime('%w', timestamp / 1000, 'unixepoch') AS INTEGER) as dayOfWeek,
            AVG(moodScore) as avgMood
        FROM entries 
        GROUP BY dayOfWeek
        ORDER BY dayOfWeek
    """)
    suspend fun getWeeklyPattern(): List<WeeklyPattern>
}

data class MoodDistribution(val moodScore: Int, val count: Int)
data class WeeklyPattern(val dayOfWeek: Int, val avgMood: Double)
