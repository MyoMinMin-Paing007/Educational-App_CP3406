# CP3406 Assessment 3: Self-Reflection
**Student Name:** [Your Name]
**App Name:** BrainQuest

## 1. Description
BrainQuest is an educational quiz application designed for primary school students (ages 7-11). It aims to support cognitive development and knowledge retention through interactive learning modules. The design was informed by ethical issues identified in Assessment 2, specifically regarding Privacy by Design and Persuasive Design Ethics. By using local storage (Room) for all user progress and minimal external API calls, the app ensures that no personally identifiable information (PII) is shared.

## 2. Feelings
Throughout the project, I felt a strong sense of responsibility when designing for children. Applying ethical principles to technical decisions—like choosing to keep data local instead of using a cloud database—felt rewarding because it prioritized user safety over developer convenience. There were moments of frustration when implementing Hilt for dependency injection, but seeing the architecture become more modular and testable was satisfying.

## 3. Evaluation
What went well:
- The integration of the NumbersAPI for the "Fact of the Day" adds value and encourages daily engagement without being addictive.
- The MVVM architecture and Repository pattern effectively separated the data logic from the UI.

What did not go well:
- Initial navigation setup was complex due to type-safety requirements in modern Compose.
- I struggled to implement complex animations within the quiz screen, settling for immediate feedback instead.

## 4. Analysis
My understanding of accessibility shaped the UI; I used high-contrast colors and large touch targets (Material 3) to suit children's motor skills. The decision to use local Room storage was a direct response to the ethical principle of "Privacy by Design" explored in Assessment 2. By avoiding dark patterns and instead using "Knowledge Badges," I applied positive reinforcement in a way that aligns with ACS principles.

## 5. Conclusion
I learned that ethical mobile development is not just about following rules but about making proactive choices that protect the user. Technically, I mastered Jetpack Compose and modern Android architecture. Professionally, I realized that transparency in how user data is handled builds trust, especially in educational tools.

## 6. Action Plan
Next time, I would spend more time on UI animations to further enhance student engagement. I will continue to apply "Privacy by Design" to all my future projects, ensuring that data minimization is a primary goal from the start of the development process.
