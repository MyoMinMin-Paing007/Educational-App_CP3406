# BrainQuest: Educational App for Primary Learners

## Overview
**BrainQuest** is an interactive educational mobile application designed for primary school students (ages 7-11). The app aims to support cognitive development and knowledge retention through engaging quizzes and interactive learning modules. Built with a focus on ethical design and modern Android practices, BrainQuest provides a safe and stimulating environment for young learners.

## Target Audience
- **Primary School Students (Ages 7-11):** Designed with large touch targets, vibrant colors, and simple language to suit their cognitive and motor skills.

## Core Screens
1.  **Landing Page:** The entry point featuring a "Fact of the Day" (fetched via API), progress shortcuts, and navigation to the main quiz.
2.  **Activity Screen (The Quest):** An interactive quiz module where students answer questions on various subjects. Includes animations and immediate feedback to encourage learning.
3.  **Settings Screen:** Allows parents or students to adjust sound effects, notification preferences, and reset learning data.
4.  **User Statistics Screen:** A visual dashboard showing "Knowledge Badges," high scores, and subject-wise progress.

## Ethical and Professional Design
Drawing from Assessment 2, BrainQuest implements the following ethical principles:
- **Privacy by Design:** Minimal data collection. All progress is stored locally using Room, and no personally identifiable information (PII) is transmitted.
- **Accessibility:** Adheres to WCAG guidelines using Material 3, ensuring high contrast, screen reader support, and age-appropriate typography.
- **Persuasive Design Ethics:** Avoids addictive loops; instead, uses positive reinforcement (badges) to encourage healthy learning habits.
- **Transparency:** Clear settings for data management and simple explanations for app permissions.

## Technical Implementation
- **UI:** 100% Jetpack Compose with Material Design 3.
- **Architecture:** MVVM (Model-View-ViewModel) with the Repository pattern.
- **Dependency Injection:** Hilt for managing dependencies.
- **Networking:** Retrofit/OkHttp for fetching educational content and daily facts.
- **Local Storage:** Room Database for persisting user scores, badges, and settings.
- **Navigation:** Jetpack Navigation Component for type-safe screen transitions.
- **Testing:** JUnit and Mockito for model logic testing; Compose Testing library for UI components.

## Development Requirements
- Developed using Android Studio.
- Minimum SDK: 24 (Android 7.0).
- Language: Kotlin.

---
*Developed for CP3406 Assessment 3: Education App.*
