# Data Models: Scenario & ScenarioStep

## 1. General Information
*   **Class Names:** `Scenario` and `ScenarioStep`
*   **Type:** Normal Class / POJO (Plain Old Java Object)
*   **Purpose:** These are simple data structures used to store information about the learning stories. `Scenario` represents a whole story, while `ScenarioStep` represents a single event within that story.
*   **Interaction:** They are created in `ScenarioFragment` and used to store the logic of the "Daily Scenarios" mode.

---

## 2. Variables (ScenarioStep)
| Name | Type | Purpose |
| :--- | :--- | :--- |
| `description` | `String` | The text of the step (e.g., "I wake up"). |
| `hour` | `int` | The correct hour for this step. |
| `minute` | `int` | The correct minute for this step. |

## 3. Variables (Scenario)
| Name | Type | Purpose |
| :--- | :--- | :--- |
| `title` | `String` | The name of the scenario (e.g., "Morning Routine"). |
| `steps` | `List<ScenarioStep>` | A list of all steps that belong to this story. |

---

## 4. Class Methods
Both classes primarily use **Constructors** to set the data and **Getter methods** (like `getTitle()`, `getDescription()`) to retrieve it. They do not contain complex logic; they only hold data.

---

## 5. Interaction with other components
*   **ScenarioFragment:** This fragment creates a list of `Scenario` objects and reads their data to update the UI.

---

## 6. General logic
These classes act like a "Recipe" (Scenario) and the "Steps of the recipe" (ScenarioStep). The `ScenarioFragment` "cooks" the game using this information.

---

## 7. Simplified explanation
**Analogy:** If `ScenarioFragment` is the storyteller, then `Scenario` is the **book title** and `ScenarioStep` is a **single page** in that book.
