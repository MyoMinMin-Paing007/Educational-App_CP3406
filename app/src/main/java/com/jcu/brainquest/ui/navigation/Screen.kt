package com.jcu.brainquest.ui.navigation

sealed class Screen(val route: String) {
    object Landing : Screen("landing")
    object Activity : Screen("activity")
    object Settings : Screen("settings")
    object Statistics : Screen("statistics")
    object MemoryGame : Screen("memory_game")
}
