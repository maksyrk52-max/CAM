package com.lifepulse.data.local.dao

import androidx.room.*
import com.lifepulse.data.local.entity.CustomQuestion
import kotlinx.coroutines.flow.Flow

/**
 * DAO for custom questions
 */
@Dao
interface CustomQuestionDao {

    @Query("SELECT * FROM custom_questions WHERE isActive = 1 ORDER BY `order` ASC")
    fun getAllActiveQuestions(): Flow<List<CustomQuestion>>

    @Query("SELECT * FROM custom_questions ORDER BY `order` ASC")
    suspend fun getAllQuestions(): List<CustomQuestion>

    @Query("SELECT * FROM custom_questions WHERE id = :id")
    suspend fun getQuestionById(id: Long): CustomQuestion?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestion(question: CustomQuestion): Long

    @Update
    suspend fun updateQuestion(question: CustomQuestion)

    @Delete
    suspend fun deleteQuestion(question: CustomQuestion)

    @Query("UPDATE custom_questions SET isActive = :isActive WHERE id = :id")
    suspend fun toggleQuestionActive(id: Long, isActive: Boolean)

    @Query("SELECT COUNT(*) FROM custom_questions WHERE isActive = 1")
    fun getActiveQuestionsCount(): Flow<Int>
}
