package com.jcu.brainquest

import com.jcu.brainquest.data.local.dao.BrainQuestDao
import com.jcu.brainquest.data.local.entity.QuizQuestion
import com.jcu.brainquest.data.remote.ApiService
import com.jcu.brainquest.data.repository.QuizRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.Mockito.verify
import org.mockito.MockitoAnnotations

class QuizRepositoryTest {

    @Mock
    private lateinit var dao: BrainQuestDao

    @Mock
    private lateinit var api: ApiService

    private lateinit var repository: QuizRepository

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        repository = QuizRepository(dao, api)
    }

    @Test
    fun `getQuestions returns local data if not empty`() = runBlocking {
        val mockQuestions = listOf(
            QuizQuestion(1, "Science", "Q1", listOf("A", "B"), 0)
        )
        `when`(dao.getQuestionsBySubject("Science")).thenReturn(mockQuestions)

        val result = repository.getQuestions("Science")

        assertEquals(1, result.size)
        assertEquals("Q1", result[0].questionText)
    }

    @Test
    fun `getQuestions fetches from API when local data is empty`() = runBlocking {
        `when`(dao.getQuestionsBySubject("Science")).thenReturn(emptyList<QuizQuestion>())
        val apiQuestions = listOf(
            QuizQuestion(2, "Science", "Q2", listOf("C", "D"), 1)
        )
        `when`(api.fetchQuestions("Science")).thenReturn(apiQuestions)

        val result = repository.getQuestions("Science")

        assertEquals(1, result.size)
        assertEquals("Q2", result[0].questionText)
    }

    @Test
    fun `getQuestions caches API results to local database`() = runBlocking {
        `when`(dao.getQuestionsBySubject("Science")).thenReturn(emptyList<QuizQuestion>())
        val apiQuestions = listOf(
            QuizQuestion(2, "Science", "Q2", listOf("C", "D"), 1)
        )
        `when`(api.fetchQuestions("Science")).thenReturn(apiQuestions)

        repository.getQuestions("Science")

        verify(dao).insertQuestions(apiQuestions)
    }
}
