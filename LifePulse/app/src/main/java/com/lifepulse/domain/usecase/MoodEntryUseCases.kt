package com.lifepulse.domain.usecase

import com.lifepulse.data.local.entity.MoodEntry
import com.lifepulse.domain.repository.MoodEntryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Use case for saving a mood entry
 */
@Singleton
class SaveMoodEntry @Inject constructor(
    private val repository: MoodEntryRepository
) {
    suspend fun execute(entry: MoodEntry): Long {
        return repository.insertEntry(entry)
    }
}

/**
 * Use case for getting all entries as Flow
 */
@Singleton
class GetAllEntries @Inject constructor(
    private val repository: MoodEntryRepository
) {
    operator fun invoke(): Flow<List<MoodEntry>> = repository.allEntries
}

/**
 * Use case for getting entries in a date range
 */
@Singleton
class GetEntriesBetween @Inject constructor(
    private val repository: MoodEntryRepository
) {
    suspend fun execute(startTime: Long, endTime: Long): List<MoodEntry> {
        return repository.getEntriesBetween(startTime, endTime)
    }
}

/**
 * Use case for deleting an entry
 */
@Singleton
class DeleteMoodEntry @Inject constructor(
    private val repository: MoodEntryRepository
) {
    suspend fun execute(entry: MoodEntry) {
        repository.deleteEntry(entry)
    }
}
