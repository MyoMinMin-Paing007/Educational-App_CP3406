# BrainQuest

BrainQuest is a privacy-conscious educational Android application designed for primary school students (ages 7–11). It combines interactive learning through science quizzes and memory-matching games with a robust architectural foundation, built entirely using Jetpack Compose and modern Android development practices.

---

## Table of Contents
1. [Overview](#overview)
2. [Features](#features)
3. [Architecture](#architecture)
4. [Tech Stack](#tech-stack)
5. [Project Structure](#project-structure)
6. [Ethical Design Considerations](#ethical-design-considerations)
7. [Setup Instructions](#setup-instructions)
8. [Testing](#testing)
9. [Known Limitations & Future Improvements](#known-limitations--future-improvements)
10. [Author](#author)

---

## Overview
BrainQuest serves as a high-quality educational tool that supports cognitive development and memory retention. Designed around ethical and accessible mobile development principles, the app provides a safe environment for young learners to test their knowledge and track their progress without compromising their personal data.

---

## Features

### 🧠 Science Quest
- Interactive multiple-choice quiz module with subject-specific questions.
- Visual progress tracking using a linear progress indicator.
- Immediate feedback on answers with both color-coded states and iconography (Check/Close) for accessibility.

### 🧩 Memory Match
- A symbol-based matching game designed to improve concentration.
- Real-time tracking of moves and matches found.
- Accessible card states (Hidden, Showing, Matched) with full screen-reader support.

### 📊 User Statistics & Achievements
- Dashboard showing high scores and completion metrics for different subjects.
- "Knowledge Badges" system that rewards milestones.
- Badge status is communicated via themed icons (Star/Lock) with clear accessibility labels.

### ⚙️ Settings & Privacy
- Persistent user preferences for sound and daily reminders using DataStore.
- "Reset Learning Data" feature with a double-confirmation dialog, allowing users to wipe their local history.

### 📅 Fact of the Day
- Daily educational facts fetched from a remote API (NumbersAPI).
- Local caching fallback to ensure a fun fact is always available even when offline.

### ♿ Accessibility First
- Non-color-only feedback (icons paired with colors).
- Explicit screen-reader semantics for interactive elements like cards and progress bars.
- Material 3 "DayNight" theme support for high readability.

---

## Architecture

The project follows a clean **MVVM (Model-View-ViewModel)** architecture combined with the **Repository Pattern** to ensure a scalable and testable codebase.

### Data Flow
```text
UI (Jetpack Compose Screens)
        ↓
ViewModel (StateFlow / UI State)
        ↓
Repository (Data Mediator)
        ↓                        ↓
Room (Local Database)     Retrofit (Remote API)
        ↓                        ↓
User Stats & Badges      Educational Facts
```

- **MVVM**: Separation of concerns where ViewModels manage UI state and survive configuration changes.
- **Hilt (DI)**: Dependency injection is used throughout to manage lifecycle-aware components.
- **Navigation Compose**: Type-safe navigation using a sealed `Screen` class and a central `NavGraph`.

---

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material 3
- **Dependency Injection**: Google Hilt
- **Local Persistence**: Room Database
- **Settings Persistence**: Jetpack DataStore Preferences
- **Networking**: Retrofit + Gson
- **Testing**:
    - Unit: JUnit 4, Mockito, kotlinx-coroutines-test
    - Instrumented: Compose UI Testing, Hilt Android Testing, Espresso

---

## Project Structure

```text
com.jcu.brainquest/
├── data/
│   ├── local/       (Room Database, entities for Progress/Badges, DataStore)
│   ├── remote/      (Retrofit ApiService for educational facts)
│   └── repository/  (QuizRepository mediating network and DB sources)
├── di/              (Hilt modules providing App and Network dependencies)
├── ui/
│   ├── navigation/  (Navigation Graph and Screen route definitions)
│   ├── screens/     (Landing, Quiz, MemoryGame, Stats, and Settings screens)
│   ├── theme/       (Material 3 Color, Typography, and Theme configuration)
│   └── viewmodels/  (Hilt-injected ViewModels managing screen state)
└── BrainQuestApp.kt (Application class with Hilt annotation)
```

---

## Ethical Design Considerations

BrainQuest was developed with a primary focus on the ethical treatment of young users, directly informed by research from Assessment 2 (CP3406). 
- **Data Minimisation**: The app utilizes a local-first storage strategy via Room; no personally identifiable information is transmitted to external servers. 
- **User Autonomy**: The inclusion of a data-reset feature ensures users have complete control over their learning history and local storage footprint. 
- **Inclusivity**: Accessibility was integrated from the start, ensuring that learners with diverse needs can interact with the app via screen readers and clear visual indicators that do not rely solely on color.

---

## Setup Instructions

1. **Prerequisites**:
    - Android Studio Hedgehog (2023.1.1) or newer.
    - JDK 17.
    - An Android device or emulator running **API 24** (Android 7.0) or higher.

2. **Clone the Repository**:
   ```bash
   git clone https://github.com/your-username/Educational-App_CP3406.git
   ```

3. **Open and Sync**:
    - Open the project in Android Studio.
    - Click **"Sync Project with Gradle Files"** and wait for dependencies to download.

4. **Run**:
    - Select your device and click the **Run** (Green Play) button.
    - *Note: For the best experience with instrumented tests, use an API 33 emulator.*

---

## Testing

The project includes a comprehensive suite of tests to ensure stability:

### Unit Tests
- `QuizRepositoryTest`: Validates the repository's logic for fetching questions and caching API results.
- `SettingsViewModelTest`: Tests the persistence of user preferences and the data-reset flow.
- Covers model stability and repository-to-ViewModel interactions.

### Instrumented (GUI) Tests
- `QuizScreenTest`: Uses **HiltAndroidRule** and a custom **HiltTestRunner** to verify UI behavior.
- Verifies navigation flows and the presence of critical accessibility elements.
- **Environment Note**: Due to a known platform bug in Espresso on Android 14+ (API 34+), instrumented tests are verified to pass on **API 33**.

---

## Known Limitations & Future Improvements
- **Question Bank**: Currently contains a seeded bank of science questions; future versions could fetch dynamic quizzes from a dedicated backend.
- **Offline Sync**: Statistics are currently local-only; adding an optional secure cloud sync would allow progress tracking across multiple devices.
- **Enhanced Gamification**: More complex animations and sound effects could be added to further increase engagement for the target age group.

---

## Author

**Paing**
CP3406/CP5307 — James Cook University Singapore
