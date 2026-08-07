package com.jcu.brainquest.data.repository

import com.jcu.brainquest.data.local.dao.BrainQuestDao
import com.jcu.brainquest.data.local.entity.Badge
import com.jcu.brainquest.data.local.entity.QuizQuestion
import com.jcu.brainquest.data.local.entity.UserProgress
import com.jcu.brainquest.data.remote.ApiService
import com.jcu.brainquest.data.remote.FactResponse
import kotlinx.coroutines.flow.Flow
import java.util.Calendar
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuizRepository @Inject constructor(
    private val dao: BrainQuestDao,
    private val api: ApiService
) {
    fun getAllProgress(): Flow<List<UserProgress>> = dao.getAllProgress()
    
    fun getAllBadges(): Flow<List<Badge>> = dao.getAllBadges()

    suspend fun getDailyFact(): Result<FactResponse> {
        return try {
            val calendar = Calendar.getInstance()
            val month = calendar.get(Calendar.MONTH) + 1
            val day = calendar.get(Calendar.DAY_OF_MONTH)
            Result.success(api.getDateFact(month, day))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getQuestions(subject: String): List<QuizQuestion> {
        val local = dao.getQuestionsBySubject(subject)
        return if (local.isEmpty()) {
            try {
                val remote = api.fetchQuestions(subject)
                dao.insertQuestions(remote)
                remote
            } catch (e: Exception) {
                // Fallback to seeds if API fails
                val seed = listOf(
                    QuizQuestion(subject = "Science", questionText = "What planet is known as the Red Planet?", options = listOf("Earth", "Mars", "Jupiter", "Venus"), correctAnswerIndex = 1),
                    QuizQuestion(subject = "Science", questionText = "Which gas do plants absorb?", options = listOf("Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"), correctAnswerIndex = 2),
                    QuizQuestion(subject = "Science", questionText = "What is the boiling point of water?", options = listOf("50°C", "100°C", "150°C", "200°C"), correctAnswerIndex = 1),
                    QuizQuestion(subject = "Science", questionText = "Which part of the cell is known as the powerhouse?", options = listOf("Nucleus", "Ribosome", "Mitochondria", "Cytoplasm"), correctAnswerIndex = 2),
                    QuizQuestion(subject = "Science", questionText = "How many legs does a spider have?", options = listOf("6", "8", "10", "12"), correctAnswerIndex = 1)
                )
                dao.insertQuestions(seed)
                seed
            }
        } else {
            local
        }
    }

    suspend fun saveProgress(progress: UserProgress) {
        dao.updateProgress(progress)
        
        // Ethical Design: Reward with badges for milestones
        if (progress.highScore >= 2) {
            dao.updateBadge(
                Badge(
                    badgeId = "${progress.subjectName.lowercase()}_novice",
                    name = "${progress.subjectName} Novice",
                    description = "Completed your first quiz with 2+ correct answers!",
                    iconName = "ic_badge_star",
                    isUnlocked = true,
                    unlockedAt = System.currentTimeMillis()
                )
            )
        }
    }
}
