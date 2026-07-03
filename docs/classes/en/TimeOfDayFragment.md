# Class: TimeOfDayFragment

## 1. General Information
*   **Class Name:** `TimeOfDayFragment`
*   **Type:** Fragment
*   **Purpose:** This screen teaches users to associate a digital/analog time with a period of the day (Morning, Day, Evening, Night).
*   **Interaction:** It sets a random time on the `ClockView` and asks the user to press a button corresponding to the correct time of day.

---

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `correctTimeOfDay` | `TimeOfDay` | An enum (custom type) storing the right answer (e.g., MORNING). | `generateNewProblem()`, `checkAnswer()` |
| `problemHour` | `int` | The hour generated for the current question (0-23). | `generateNewProblem()`, `getTimeOfDay()` |

---

## 3. Class Methods

### Method: `getTimeOfDay(int hour)`
*   **Type:** `private`
*   **Return value:** `TimeOfDay` (MORNING, DAY, EVENING, or NIGHT)
*   **What it does:** Contains the rules for time periods.
    *   6:00 - 11:59 -> Morning
    *   12:00 - 17:59 -> Day
    *   18:00 - 21:59 -> Evening
    *   Otherwise -> Night
*   **When called:** Inside `generateNewProblem()` to determine the correct answer.

### Method: `generateNewProblem()`
*   **Type:** `private`
*   **Return value:** `void`
*   **What it does:**
    1.  Picks a random hour (0-23) and minute (0-59).
    2.  Calculates the correct time of day using `getTimeOfDay`.
    3.  Updates the text and the clock hands.
*   **When called:** When the fragment starts or after a correct answer.

### Method: `checkAnswer(TimeOfDay selectedTimeOfDay)`
*   **Type:** `private`
*   **Return value:** `void`
*   **What it does:** Compares the user's button press with the `correctTimeOfDay`. Shows "Correct!" or "Try again."
*   **When called:** When any of the four "Time of Day" buttons are clicked.

---

## 4. Lifecycle
*   **`onCreateView()`:** Sets up the UI and the multiple button click listeners.

---

## 5. Interface Interaction (UI)
*   **Buttons:** `morning_button`, `day_button`, `evening_button`, `night_button`.
*   **Hint Button:** Opens an `AlertDialog` explaining the time ranges.

---

## 6. Interaction with other components
*   **ClockView:** Displays the problem time.
*   **AlertDialog:** Used for the hint popup.

---

## 7. General logic of the class
1.  The app sets the clock to 14:00 (2:00 PM).
2.  The user looks at the clock and the text.
3.  The user clicks the "Day" button.
4.  The app says "Correct!" and moves to the next question.

---

## 8. Simplified explanation
**Analogy:** It's a quiz! You see a clock and you have to decide if it's time for breakfast (morning), lunch (day), dinner (evening), or sleep (night).
