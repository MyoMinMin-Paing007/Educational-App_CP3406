package com.jcu.brainquest.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.jcu.brainquest.data.local.entity.Badge
import com.jcu.brainquest.data.local.entity.QuizQuestion
import com.jcu.brainquest.data.local.entity.UserProgress
import kotlinx.coroutines.flow.Flow

@Dao
interface BrainQuestDao {
    @Query("SELECT * FROM user_progress")
    fun getAllProgress(): Flow<List<UserProgress>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateProgress(progress: UserProgress)

    @Query("SELECT * FROM questions WHERE subject = :subject")
    suspend fun getQuestionsBySubject(subject: String): List<QuizQuestion>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<QuizQuestion>)

    @Query("SELECT * FROM badges")
    fun getAllBadges(): Flow<List<Badge>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateBadge(badge: Badge)

    @Query("DELETE FROM user_progress")
    suspend fun clearAllUserData()
}
