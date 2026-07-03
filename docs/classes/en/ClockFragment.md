# Class: ClockFragment

## 1. General Information
*   **Class Name:** `ClockFragment`
*   **Type:** Fragment
*   **Purpose:** This screen presents the "Basic Training" mode. It gives the user a specific time (e.g., "08:30") and asks them to set that time on the interactive analog clock.
*   **Interaction:** It lives inside `MainActivity` and uses `ClockView` to display the clock.

---

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `targetHour` | `int` | The hour the user is supposed to set. | `generateNewTime()`, `checkButton.setOnClickListener()` |
| `targetMinute`| `int` | The minute the user is supposed to set. | `generateNewTime()`, `checkButton.setOnClickListener()` |
| `clockView` | `ClockView` | Reference to the interactive clock widget on the screen. | `onCreateView()`, `generateNewTime()`, check logic |
| `timeToSetTextView` | `TextView` | Displays the target time in text format (e.g., "03:45"). | `onCreateView()`, `generateNewTime()` |

---

## 3. Class Methods

### Method: `onCreateView(...)`
*   **Type:** `public`
*   **Return value:** `View` (the root layout of the fragment)
*   **What it does:**
    1.  Inflates (loads) the XML layout for this screen.
    2.  Finds the UI elements (`ClockView`, `TextView`, `Button`).
    3.  Calls `generateNewTime()` to start the first task.
    4.  Sets up the click listener for the "Check" button.
*   **When called:** When the fragment is being created and attached to the screen.

### Method: `generateNewTime()`
*   **Type:** `private`
*   **Return value:** `void`
*   **What it does:**
    1.  Uses `Random` to pick a random hour (0-11) and minute (0-59).
    2.  Updates the `targetHour` and `targetMinute` variables.
    3.  Updates the text on the screen so the user knows what to do.
    4.  Resets the clock hands to a default position (11:05) to clear the previous answer.
*   **When called:** When the fragment starts or after a correct answer.

---

## 4. Lifecycle
*   **`onCreateView()`:** Where the UI is built and logic starts.

---

## 5. Interface Interaction (UI)
*   **ClockView:** The main interactive element.
*   **Button:** `check_button` triggers the verification logic.
*   **TextView:** `time_to_set` shows the goal.

---

## 6. Interaction with other components
*   **ClockView:** It calls `clockView.isTimeCorrect(...)` to verify the user's input.

---

## 7. General logic of the class
1.  A random time is shown to the user.
2.  The user moves the hands of the clock.
3.  The user clicks "Check".
4.  If the hands match the random time, a "Correct!" message appears, and a new time is generated.

---

## 8. Simplified explanation
**Analogy:** It's like a flashcard game. The "card" shows a digital time, and you have to adjust a toy clock to match it. If you get it right, you get a new card!
