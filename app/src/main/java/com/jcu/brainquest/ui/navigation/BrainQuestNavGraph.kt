package com.jcu.brainquest.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jcu.brainquest.ui.screens.LandingScreen
import com.jcu.brainquest.ui.screens.QuizScreen
import com.jcu.brainquest.ui.screens.MemoryGameScreen
import com.jcu.brainquest.ui.screens.SettingsScreen
import com.jcu.brainquest.ui.screens.StatsScreen

@Composable
fun BrainQuestNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Landing.route
    ) {
        composable(Screen.Landing.route) {
            LandingScreen(
                onStartQuiz = { navController.navigate(Screen.Activity.route) },
                onStartMemoryGame = { navController.navigate(Screen.MemoryGame.route) },
                onViewStats = { navController.navigate(Screen.Statistics.route) },
                onOpenSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        composable(Screen.Activity.route) {
            QuizScreen(onNavigateBack = { navController.popBackStack() })
        }
        composable(Screen.MemoryGame.route) {
            MemoryGameScreen(onNavigateBack = { navController.popBackStack() })
        }
        composable(Screen.Statistics.route) {
            StatsScreen(onNavigateBack = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}
