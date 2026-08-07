package com.jcu.brainquest.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcu.brainquest.data.repository.QuizRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LandingViewModel @Inject constructor(
    private val repository: QuizRepository
) : ViewModel() {

    private val _dailyFact = MutableStateFlow("Loading fun fact...")
    val dailyFact: StateFlow<String> = _dailyFact

    init {
        fetchFact()
    }

    private fun fetchFact() {
        viewModelScope.launch {
            repository.getDailyFact().onSuccess {
                _dailyFact.value = it.text
            }.onFailure {
                _dailyFact.value = "Did you know? Learning every day keeps your brain sharp!"
            }
        }
    }
}
