# Class: ScenarioFragment

## 1. General Information
*   **Class Name:** `ScenarioFragment`
*   **Type:** Fragment
*   **Purpose:** This class manages the "Daily Scenario" mode. It guides the user through a sequence of time-related steps that follow a story (e.g., a "Morning Routine").
*   **Interaction:** It interacts with `Scenario` and `ScenarioStep` data models and uses `ClockView` to let the user set the time for each step.

---

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `clockView` | `ClockView` | Interactive clock for setting time. | `onCreateView()`, `checkStep()` |
| `scenarios` | `List<Scenario>` | A list containing all available learning stories. | `loadScenarios()`, `startNewScenario()` |
| `currentScenario` | `Scenario` | The specific story currently being played. | `startNewScenario()`, `displayCurrentStep()`, `checkStep()` |
| `currentStepIndex` | `int` | Tracks which part of the story the user is on (e.g., step 1, 2, or 3). | `startNewScenario()`, `displayCurrentStep()`, `checkStep()` |

---

## 3. Class Methods

### Method: `loadScenarios()`
*   **Type:** `private`
*   **Return value:** `void`
*   **What it does:** Hardcodes the training data. It creates `Scenario` objects like "Morning Routine" and "Movie Night," each with multiple `ScenarioStep`s.
*   **When called:** When the fragment is first created.

### Method: `startNewScenario()`
*   **Type:** `private`
*   **Return value:** `void`
*   **What it does:** Randomly picks a scenario from the list, resets the progress (`currentStepIndex = 0`), and updates the UI.
*   **When called:** When the fragment starts or when a scenario is finished.

### Method: `displayCurrentStep()`
*   **Type:** `private`
*   **Return value:** `void`
*   **What it does:** Gets the current step data and updates the `TextView`s on the screen to show the story description to the user.
*   **When called:** When a new scenario starts or when moving to the next step.

### Method: `checkStep()`
*   **Type:** `private`
*   **Return value:** `void`
*   **What it does:**
    1.  Gets the target time from the current `ScenarioStep`.
    2.  Asks `clockView` if the hands match this time.
    3.  If correct, moves to the next step or finishes the scenario.
    4.  Shows a "Correct!" or "Try again" message using a `Toast`.
*   **When called:** When the user clicks the "Check" button.

---

## 4. Lifecycle
*   **`onCreateView()`:** Initializes the UI, loads scenarios, and starts the game logic.

---

## 5. Interface Interaction (UI)
*   **TextViews:** `scenario_title_text_view` (Story name) and `scenario_step_text_view` (The instruction).
*   **Button:** `check_button` to verify the answer.

---

## 6. Interaction with other components
*   **ClockView:** Used to input and verify time.
*   **Scenario/ScenarioStep:** Acts as the data source for the logic.

---

## 7. General logic of the class
1.  A scenario (story) is chosen.
2.  The user is told a story part: "I wake up at 7:00 AM."
3.  The user sets the clock and clicks check.
4.  The story continues until all steps are done.

---

## 8. Simplified explanation
**Analogy:** Imagine reading a book where some pages are missing a picture of a clock. To move to the next page, you have to "draw" the correct time on a magic clock. `ScenarioFragment` is the storyteller who checks your drawings.
