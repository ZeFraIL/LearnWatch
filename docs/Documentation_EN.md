📱 Android Application Documentation: LearnWatch (LEVEL 10/10)
________________________________________
🧾 General Information
Project Name:
LearnWatch
Author(s):
Zeev Fraiman
Date:
May 2024
Language:
Java
Development Environment:
Android Studio
Android Version (minSdk / targetSdk):
28 / 36
________________________________________
🎯 Project Goals
•	The app is designed to teach users (primarily children) how to read time on analog and digital clocks.
•	Understanding time is a fundamental life skill, and interactive learning increases engagement.
•	Target Audience: Preschool and primary school children, as well as anyone learning the 24-hour time format.
________________________________________
📌 Application Requirements
Functional Requirements
•	Display an analog clock with hour and minute hands.
•	Interactive movement of clock hands by the user.
•	Generation of random time-setting tasks.
•	Modules for time interval calculation and time-of-day identification.
•	Daily Scenario tasks.
Non-functional Requirements
•	Performance: Instant response when dragging clock hands.
•	Usability: Large controls, intuitive interface.
•	Reliability: Stable operation without freezes when switching between modules.
________________________________________
🧠 General Architecture
•	Chosen Approach:
–	Standard Android Architecture based on Activity and Fragments (close to MVC).

•	Why it was chosen:
–	The project has a clear modular structure (each learning task is a separate fragment). This simplifies navigation and minimizes code complexity.

•	Main System Components:
–	MainActivity: Main container and navigation provider.
–	Fragments (Clock, Scenario, TimeCalculation, TimeOfDay): Logic for specific educational modules.
–	ClockView: Custom component for rendering and interacting with the clock.
________________________________________
🧩 UML Diagram (Description)
[MainActivity] –> [ClockFragment] –> [ClockView]
[MainActivity] –> [ScenarioFragment] –> [Scenario / ScenarioStep]
[MainActivity] –> [TimeCalculationFragment]
[MainActivity] –> [TimeOfDayFragment]
________________________________________
Explanation: - The package structure is flat due to the compact nature of the project.
- Logic is separated by fragments, making it easy to add new types of exercises (scalability).
________________________________________
🧩 Detailed Class Description
📌 Class: MainActivity
Role: Entry point.
Responsibility: Managing the application lifecycle, initializing the Edge-to-Edge interface, and switching between learning modules via navigation.
Main Methods: - onCreate() — sets up the UI and loads the initial fragment.
- loadFragment() — replaces the current fragment in the container.
Interaction with other classes: Creates and displays fragments.
________________________________________
📌 Class: ClockView (Custom View)
Role: Clock visualization.
Why it is used: Standard Android widgets do not provide the necessary interactivity (dragging hands).
Main Methods: - onDraw() — renders the clock face, numbers, and hands.
- onTouchEvent() — handles touch events and calculates hand rotation angles.
- isTimeCorrect() — checks if the set time matches the target.
________________________________________
📌 Class: Scenario / ScenarioStep
Role: Data models for educational scenarios.
________________________________________
🔄 Application Workflow
1. User selects a module (e.g., ClockFragment).
2. The app generates a random time (e.g., 10:15).
3. User rotates the hands in ClockView.
4. User clicks "Check".
5. The app compares the time and shows a Toast (Correct/Try again).
________________________________________
🎨 UI/UX Analysis
•	The interface is minimalist to avoid distracting from learning.
•	Principles:
–	Simplicity: No unnecessary settings.
–	Logic: Action buttons are always accessible.
–	Accessibility: High-contrast colors for hands and numbers.
•	What can be improved: Add sound feedback and reward animations.
________________________________________
⚙️ Threading
•	Used: - UI Thread.
•	Why this method was chosen: Operations do not require heavy computations or network requests; execution on the UI thread ensures drawing synchronicity.
•	Prevention:
–	ANR: Drawing code is optimized within onDraw().
–	Memory Leaks: No long-lived static references to Context.
________________________________________
💾 Data Management
•	Data (tasks) are generated dynamically in memory in the current version.
•	Why: A learning trainer does not strictly require persistent progress saving at this stage.
________________________________________
🌐 Networking
•	None. The app is fully offline.
________________________________________
🧪 Testing
•	Manual testing of UI interactions (rotating hands).
•	Logic verification for isTimeCorrect().
________________________________________
🐞 Error Handling
•	Input validation (where applicable).
•	NullPointerException protection during fragment transactions.
________________________________________
⚡ Performance
•	Optimized rendering in ClockView by using Paint objects and avoiding object allocation inside onDraw().
________________________________________
🚀 Expansion Opportunities
•	Adding difficulty levels.
•	Multi-language support within the app.
•	Achievement system and progress saving using Room or SharedPreferences.
________________________________________
📊 Project Self-Assessment
Criterion	Score (1–10)
Architecture	8
Code	9
UI/UX	8
Reliability	10
Overall Level	9
________________________________________
🏁 Conclusion
•	The custom ClockView with smooth interaction is the highlight.
•	Mathematical calculation of hand angles upon touch was the most challenging part.
•	Skills in creating Custom Views and working with FragmentManager were consolidated.
