package com.lifepulse.domain.repository

import com.lifepulse.data.local.entity.CustomQuestion
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for custom questions
 */
interface CustomQuestionRepository {
    
    val allActiveQuestions: Flow<List<CustomQuestion>>
    val activeQuestionsCount: Flow<Int>
    
    suspend fun getAllQuestions(): List<CustomQuestion>
    suspend fun getQuestionById(id: Long): CustomQuestion?
    suspend fun insertQuestion(question: CustomQuestion): Long
    suspend fun updateQuestion(question: CustomQuestion)
    suspend fun deleteQuestion(question: CustomQuestion)
    suspend fun toggleQuestionActive(id: Long, isActive: Boolean)
}
