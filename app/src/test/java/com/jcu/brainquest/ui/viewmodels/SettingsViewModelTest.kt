package com.jcu.brainquest.ui.viewmodels

import com.jcu.brainquest.MainDispatcherRule
import com.jcu.brainquest.data.local.UserPreferencesRepository
import com.jcu.brainquest.data.local.dao.BrainQuestDao
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.times
import org.mockito.Mockito.verify
import org.mockito.MockitoAnnotations

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Mock
    private lateinit var preferencesRepository: UserPreferencesRepository

    @Mock
    private lateinit var dao: BrainQuestDao

    private lateinit var viewModel: SettingsViewModel

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)

        org.mockito.Mockito.`when`(preferencesRepository.soundEnabled)
            .thenReturn(flowOf(true))
        org.mockito.Mockito.`when`(preferencesRepository.notificationsEnabled)
            .thenReturn(flowOf(false))

        viewModel = SettingsViewModel(preferencesRepository, dao)
    }

    @Test
    fun `soundEnabled reflects value from preferences repository`() = runTest {
        advanceUntilIdle()
        assertTrue(viewModel.soundEnabled.value)
    }

    @Test
    fun `notificationsEnabled reflects value from preferences repository`() = runTest {
        advanceUntilIdle()
        assertEquals(false, viewModel.notificationsEnabled.value)
    }

    @Test
    fun `setSoundEnabled calls repository with new value`() = runTest {
        viewModel.setSoundEnabled(false)
        advanceUntilIdle()
        verify(preferencesRepository).setSoundEnabled(false)
    }

    @Test
    fun `setNotificationsEnabled calls repository with new value`() = runTest {
        viewModel.setNotificationsEnabled(true)
        advanceUntilIdle()
        verify(preferencesRepository).setNotificationsEnabled(true)
    }

    @Test
    fun `resetLearningData clears dao data and invokes callback`() = runTest {
        var callbackInvoked = false
        viewModel.resetLearningData { callbackInvoked = true }
        advanceUntilIdle()
        verify(dao, times(1)).clearAllUserData()
        assertTrue(callbackInvoked)
    }

    @Test
    fun `resetLearningData does not invoke callback before completion`() = runTest {
        var callbackInvoked = false
        viewModel.resetLearningData { callbackInvoked = true }
        assertEquals(false, callbackInvoked)
    }
}
