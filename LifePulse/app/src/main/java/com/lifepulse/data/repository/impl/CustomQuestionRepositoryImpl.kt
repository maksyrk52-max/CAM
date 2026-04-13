package com.lifepulse.data.repository.impl

import com.lifepulse.data.local.dao.CustomQuestionDao
import com.lifepulse.data.local.entity.CustomQuestion
import com.lifepulse.domain.repository.CustomQuestionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of CustomQuestionRepository
 */
@Singleton
class CustomQuestionRepositoryImpl @Inject constructor(
    private val customQuestionDao: CustomQuestionDao
) : CustomQuestionRepository {

    override val allActiveQuestions: Flow<List<CustomQuestion>> = 
        customQuestionDao.getAllActiveQuestions()
    
    override val activeQuestionsCount: Flow<Int> = 
        customQuestionDao.getActiveQuestionsCount()

    override suspend fun getAllQuestions(): List<CustomQuestion> =
        customQuestionDao.getAllQuestions()

    override suspend fun getQuestionById(id: Long): CustomQuestion? =
        customQuestionDao.getQuestionById(id)

    override suspend fun insertQuestion(question: CustomQuestion): Long =
        customQuestionDao.insertQuestion(question)

    override suspend fun updateQuestion(question: CustomQuestion) =
        customQuestionDao.updateQuestion(question)

    override suspend fun deleteQuestion(question: CustomQuestion) =
        customQuestionDao.deleteQuestion(question)

    override suspend fun toggleQuestionActive(id: Long, isActive: Boolean) =
        customQuestionDao.toggleQuestionActive(id, isActive)
}
