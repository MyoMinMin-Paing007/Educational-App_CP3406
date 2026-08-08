package com.jcu.brainquest.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcu.brainquest.data.local.UserPreferencesRepository
import com.jcu.brainquest.data.local.dao.BrainQuestDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesRepository: UserPreferencesRepository,
    private val dao: BrainQuestDao
) : ViewModel() {

    val soundEnabled = preferencesRepository.soundEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    val notificationsEnabled = preferencesRepository.notificationsEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setSoundEnabled(enabled) }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setNotificationsEnabled(enabled) }
    }

    /**
     * Clears all locally stored learning data (quiz history, stats).
     * Implements the data-minimisation / user-control principle from the
     * Assessment 2 ethics research — users should have a clear, simple
     * way to delete data collected about them.
     */
    fun resetLearningData(onComplete: () -> Unit) {
        viewModelScope.launch {
            dao.clearAllUserData()
            onComplete()
        }
    }
}
