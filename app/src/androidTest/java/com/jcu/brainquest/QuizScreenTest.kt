package com.jcu.brainquest

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@HiltAndroidTest
class QuizScreenTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun init() {
        hiltRule.inject()
    }

    @Test
    fun navigatingToQuiz_showsBackButton() {
        // Adjust "Start Science Quiz" to match the exact button text in LandingScreen.kt
        composeTestRule.onNodeWithText("Start Science Quiz").performClick()
        composeTestRule.onNodeWithContentDescription("Back").assertExists()
    }

    @Test
    fun quizScreen_backButton_returnsToLanding() {
        composeTestRule.onNodeWithText("Start Science Quiz").performClick()
        composeTestRule.onNodeWithContentDescription("Back").performClick()
        composeTestRule.onNodeWithText("Start Science Quiz").assertExists()
    }
}
