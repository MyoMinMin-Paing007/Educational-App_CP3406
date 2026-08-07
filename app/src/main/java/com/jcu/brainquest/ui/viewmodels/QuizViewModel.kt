package com.jcu.brainquest.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcu.brainquest.data.local.entity.QuizQuestion
import com.jcu.brainquest.data.local.entity.UserProgress
import com.jcu.brainquest.data.repository.QuizRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class QuizUiState(
    val questions: List<QuizQuestion> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val isFinished: Boolean = false,
    val selectedOption: Int? = null,
    val feedbackMessage: String? = null
)

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val repository: QuizRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState

    init {
        loadQuestions()
    }

    private fun loadQuestions() {
        viewModelScope.launch {
            val questions = repository.getQuestions("Science")
            _uiState.value = _uiState.value.copy(questions = questions)
        }
    }

    fun selectOption(index: Int) {
        if (_uiState.value.selectedOption != null) return
        
        val currentQuestion = _uiState.value.questions[_uiState.value.currentQuestionIndex]
        val isCorrect = index == currentQuestion.correctAnswerIndex
        val newScore = if (isCorrect) _uiState.value.score + 1 else _uiState.value.score
        
        _uiState.value = _uiState.value.copy(
            selectedOption = index,
            score = newScore,
            feedbackMessage = if (isCorrect) "Correct! 🌟" else "Oops! The correct answer was: ${currentQuestion.options[currentQuestion.correctAnswerIndex]}"
        )
    }

    fun nextQuestion() {
        val nextIndex = _uiState.value.currentQuestionIndex + 1
        if (nextIndex < _uiState.value.questions.size) {
            _uiState.value = _uiState.value.copy(
                currentQuestionIndex = nextIndex,
                selectedOption = null,
                feedbackMessage = null
            )
        } else {
            finishQuiz()
        }
    }

    private fun finishQuiz() {
        _uiState.value = _uiState.value.copy(isFinished = true)
        viewModelScope.launch {
            repository.saveProgress(
                UserProgress(
                    subjectName = "Science",
                    highScore = _uiState.value.score,
                    quizzesCompleted = 1,
                    totalPoints = _uiState.value.score * 10
                )
            )
        }
    }
}
