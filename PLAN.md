# Development Plan: BrainQuest

This plan outlines the steps to complete the CP3406 Assessment 3.

## Phase 1: Project Setup (Current)
- [x] Create `README.md` with app overview and ethical considerations.
- [ ] Initialize Android project structure (Gradle, Manifest, basic activities).
- [ ] Add dependencies for Compose, Hilt, Room, Retrofit, and Navigation.

## Phase 2: Architecture & Data Layer
- [ ] **Room Database:** Define `UserStats` and `QuizQuestion` entities.
- [ ] **API Service:** Set up Retrofit for fetching educational facts (e.g., using a public API like numbersapi.com or a custom mock).
- [ ] **Repository Pattern:** Create `QuizRepository` to handle data source switching (Network vs Local).
- [ ] **Hilt Modules:** Dependency Injection setup.

## Phase 3: UI Development (Jetpack Compose)
- [ ] **Theme:** Implement Material 3 theme with a kid-friendly color palette.
- [ ] **Navigation:** Set up `NavHost` and `Screen` sealed class.
- [ ] **Landing Page:** Implement Fact of the Day and start buttons.
- [ ] **Activity Screen:** Create the quiz UI with state-driven transitions.
- [ ] **Settings Screen:** UI for preferences (using DataStore or Room).
- [ ] **Statistics Screen:** Progress charts and badge display.

## Phase 4: Business Logic & Testing
- [ ] **ViewModels:** `QuizViewModel`, `StatsViewModel` etc.
- [ ] **Unit Tests:** Test repository logic and ViewModel state transitions.
- [ ] **GUI Tests:** Basic Compose tests for navigation.

## Phase 5: Self-Reflection & Finalization
- [ ] Draft 1000-word reflection based on Gibbs' Cycle.
- [ ] Final code cleanup and documentation.
