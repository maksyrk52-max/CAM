package com.lifepulse.data.repository.impl

import com.lifepulse.data.local.dao.CustomQuestionDao
import com.lifepulse.data.local.dao.MoodEntryDao
import com.lifepulse.data.local.dao.MoodDistribution
import com.lifepulse.data.local.dao.WeeklyPattern
import com.lifepulse.data.local.entity.CustomQuestion
import com.lifepulse.data.local.entity.MoodEntry
import com.lifepulse.domain.repository.CustomQuestionRepository
import com.lifepulse.domain.repository.MoodEntryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of MoodEntryRepository
 * Single source of truth for mood entry data operations
 */
@Singleton
class MoodEntryRepositoryImpl @Inject constructor(
    private val moodEntryDao: MoodEntryDao
) : MoodEntryRepository {

    override val allEntries: Flow<List<MoodEntry>> = moodEntryDao.getAllEntries()
    override val totalEntriesCount: Flow<Int> = moodEntryDao.getTotalEntriesCount()

    override suspend fun getLatestEntry(): MoodEntry? = moodEntryDao.getLatestEntry()

    override suspend fun getEntriesBetween(startTime: Long, endTime: Long): List<MoodEntry> =
        moodEntryDao.getEntriesBetween(startTime, endTime)

    override fun getEntriesBetweenFlow(startTime: Long, endTime: Long): Flow<List<MoodEntry>> =
        moodEntryDao.getEntriesBetweenFlow(startTime, endTime)

    override suspend fun getAverageMood(startTime: Long, endTime: Long): Double? =
        moodEntryDao.getAverageMood(startTime, endTime)

    override suspend fun getAverageEnergy(startTime: Long, endTime: Long): Double? =
        moodEntryDao.getAverageEnergy(startTime, endTime)

    override suspend fun getAverageSleep(startTime: Long, endTime: Long): Double? =
        moodEntryDao.getAverageSleep(startTime, endTime)

    override suspend fun getEntriesForDay(dayTimestamp: Long): List<MoodEntry> =
        moodEntryDao.getEntriesForDay(dayTimestamp)

    override suspend fun insertEntry(entry: MoodEntry): Long =
        moodEntryDao.insertEntry(entry)

    override suspend fun updateEntry(entry: MoodEntry) =
        moodEntryDao.updateEntry(entry)

    override suspend fun deleteEntry(entry: MoodEntry) =
        moodEntryDao.deleteEntry(entry)

    override suspend fun deleteEntryById(id: Long) =
        moodEntryDao.deleteEntryById(id)

    override suspend fun getMoodDistribution(): List<MoodDistribution> =
        moodEntryDao.getMoodDistribution()

    override suspend fun getWeeklyPattern(): List<WeeklyPattern> =
        moodEntryDao.getWeeklyPattern()
}
