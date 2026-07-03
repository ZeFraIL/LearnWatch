# Class: TimeCalculationFragment

## 1. General Information
*   **Class Name:** `TimeCalculationFragment`
*   **Type:** Fragment
*   **Purpose:** This screen challenges the user to calculate a future time. For example: "If it is 3:00 now, what time will it be in 45 minutes?"
*   **Interaction:** It generates a math-based time problem and uses `ClockView` for the user to input the answer.

---

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `targetHour` | `int` | The calculated hour that the user must set. | `generateNewProblem()`, `checkButton` |
| `targetMinute`| `int` | The calculated minute that the user must set. | `generateNewProblem()`, `checkButton` |

---

## 3. Class Methods

### Method: `generateNewProblem()`
*   **Type:** `private`
*   **Return value:** `void`
*   **What it does:**
    1.  Picks a random start time.
    2.  Picks a random number of minutes to add (1 to 120).
    3.  Calculates the "Target Time" by converting everything to minutes, adding them, and converting back to hours/minutes.
    4.  Updates the instruction text on the screen.
*   **When called:** When the fragment starts or after a correct answer.

---

## 4. Lifecycle
*   **`onCreateView()`:** Standard initialization of UI elements and problem generation.

---

## 5. Interface Interaction (UI)
*   **instructionTextView:** Shows the math problem (e.g., "Set the time for 90 minutes after 04:15").
*   **checkButton:** Validates the user's answer.

---

## 6. Interaction with other components
*   **ClockView:** The user sets the "answer" time on this widget.

---

## 7. General logic of the class
1.  The app gives a starting time and a duration.
2.  The user adds the duration to the starting time in their head.
3.  The user sets the resulting time on the clock hands.
4.  The app checks if the math was correct.

---

## 8. Simplified explanation
**Analogy:** Imagine your friend says: "I'll meet you in an hour and a half, and it's 2:00 PM right now." You have to figure out that you'll meet at 3:30 PM. This screen helps you practice that calculation!
