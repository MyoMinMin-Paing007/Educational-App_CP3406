# REFLECTION.md — Self-Reflection: BrainQuest Development
**Course:** CP3406 Assessment 3  
**Student Name:** Myo Min Min Paing - 14744975  

## 1. Description
BrainQuest is an interactive educational mobile application designed for primary school students (ages 7-11), focused on cognitive development through science quizzes and memory games. The project’s core objective was to translate the ethical research conducted in Assessment 2 into a functional, professional Android application. Specifically, I focused on two key ethical pillars: **Privacy by Design** and **Accessibility**. 

To implement these, I built several concrete features. First, I utilized **local-first Room storage** to ensure that user progress and scores never leave the device, avoiding the collection of personally identifiable information (PII). Second, I implemented a **"Reset Learning Data"** feature via a Settings screen, giving users total autonomy over their data. Finally, I conducted an **accessibility pass** across all five screens, moving beyond simple visual design to include screen-reader semantics and non-color-dependent feedback.

## 2. Feelings
The development process was a mixture of technical satisfaction and moments of genuine frustration. One of the most challenging moments occurred when I attempted to upgrade the **Android Gradle Plugin (AGP)**. The upgrade broke the project’s compatibility with the existing Kotlin and Hilt versions, leading to a series of build failures. I felt a significant amount of pressure; it was frustrating to see a "maintenance" task jeopardize the entire schedule. I felt conflicted about reverting to version 8.2.2—wondering if it was a "lazy" choice—but eventually realized that prioritizing a stable, buildable environment for a student project was the more professional engineering decision.

Additionally, when I reviewed the initial UI against the accessibility rubric, I felt a sense of disappointment in my own "blind spots." I had spoken at length in Assessment 2 about the importance of inclusive design, yet I had initially built a quiz that relied almost entirely on color (green/red) for feedback. Realizing that my "default" coding style was not as inclusive as my "researched" ethics was a sobering experience that made me more mindful during the final stages of the build.

## 3. Evaluation
**What worked well:**
The **Repository Pattern** and **Dependency Injection (Hilt)** were highly successful. They allowed me to add the API-fallback logic—where the app fetches data from the NumbersAPI but defaults to local seeds if the network fails—without having to modify any UI code. This separation of concerns made the app feel robust and professional. I am particularly proud of the **unit testing suite**; seeing all nine tests pass, including the complex coroutine tests for the ViewModels, gave me confidence in the app’s stability.

**What was difficult:**
The most difficult aspect was managing the **state of the Settings screen**. Initially, I built a stateless UI, but retrofitting it with a `SettingsViewModel` and `DataStore` for persistence required re-doing a significant amount of logic. Furthermore, understanding the `MainDispatcherRule` for coroutine testing presented a steep learning curve. I spent several hours debugging why my tests were finishing before the ViewModels had updated their state, which was a valuable but time-consuming lesson in asynchronous programming.

## 4. Analysis
The gap between my Assessment 2 research and my initial Assessment 3 implementation happened because, under time pressure, it is easy to default to the "path of least resistance." In theory, I knew that color-only feedback is an accessibility failure, but in practice, my focus was on "getting the feature to work." This project highlighted that **ethical implementation is an active task**, not a passive result of knowing the principles.

Applying the ACS Code’s **"Trustworthiness"** principle became concrete through the "Reset Learning Data" feature. In a presentation, "user control" is a vague concept; in an app, it is a button that must be wired to a DAO to delete rows in a database. Building this taught me that professional ethics require technical foresight—if I hadn't used a modular architecture, adding a "clear all" function late in the project would have been much harder. 

The decision to revert the AGP upgrade also reflected a key engineering trade-off. While "having the newest version" is a common goal, **stability is often more important for a deliverable product**. Choosing to stay on a stable version (8.2.2) rather than fighting a broken build for days showed me that real-world development is about managing risk as much as it is about writing code.

## 5. Conclusion
If I were to start BrainQuest again, I would change my approach to UI state from day one. I would build every screen with a **ViewModel and state-holder pattern** immediately, rather than starting with simple composables and "upgrading" them later. I would also integrate accessibility checks (like TalkBack testing) into my development of each individual component, rather than doing a "pass" at the very end.

This project taught me that the "Knowing-Doing" gap in ethics is real. It is one thing to present on WCAG guidelines and another to remember to add `contentDescription` to every icon you place. Technically, I feel much stronger in **MVVM architecture**, but I still feel my skills in **Git workflows** (handling merge conflicts and push rejections) and **complex Compose animations** are areas for improvement. I realized that while I can build a functional app, making it "feel" professional through motion and seamless version control is my next big challenge.

## 6. Action Plan
In my next Android project, I will implement an **Accessibility-First Checklist**. Before a screen is considered "done," it must pass a TalkBack audit and a color-blindness check. This will move accessibility from an "afterthought" to a core requirement of my development workflow.

Furthermore, I plan to carry these lessons into my long-term goal of building an **order-management app for SME sellers in Myanmar**. For that project, the data privacy lessons from BrainQuest (using Room for local-first storage) will be essential, as many small business owners are wary of cloud costs and data security. I will prioritize local data autonomy and transparent "Reset" features to build trust with that specific user base, just as I did with the young learners in BrainQuest.
