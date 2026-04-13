package com.lifepulse.data.repository.di

import com.lifepulse.data.repository.impl.CustomQuestionRepositoryImpl
import com.lifepulse.data.repository.impl.MoodEntryRepositoryImpl
import com.lifepulse.domain.repository.CustomQuestionRepository
import com.lifepulse.domain.repository.MoodEntryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for repository bindings
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindMoodEntryRepository(
        impl: MoodEntryRepositoryImpl
    ): MoodEntryRepository

    @Binds
    @Singleton
    abstract fun bindCustomQuestionRepository(
        impl: CustomQuestionRepositoryImpl
    ): CustomQuestionRepository
}
