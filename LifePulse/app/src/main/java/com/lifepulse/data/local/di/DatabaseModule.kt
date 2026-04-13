package com.lifepulse.data.local.di

import android.content.Context
import androidx.room.Room
import com.lifepulse.data.local.dao.CustomQuestionDao
import com.lifepulse.data.local.dao.MoodEntryDao
import com.lifepulse.data.local.LifePulseDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for database dependencies
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): LifePulseDatabase {
        return Room.databaseBuilder(
            context,
            LifePulseDatabase::class.java,
            "lifepulse_database"
        )
            .fallbackToDestructiveMigration() // For alpha/beta - use proper migrations in production
            .build()
    }

    @Provides
    @Singleton
    fun provideMoodEntryDao(database: LifePulseDatabase): MoodEntryDao {
        return database.moodEntryDao()
    }

    @Provides
    @Singleton
    fun provideCustomQuestionDao(database: LifePulseDatabase): CustomQuestionDao {
        return database.customQuestionDao()
    }
}
