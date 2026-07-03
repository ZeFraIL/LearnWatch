# Class: ClockView

## 1. General Information
*   **Class Name:** `ClockView`
*   **Type:** Custom View
*   **Purpose:** This class is responsible for drawing a functional, interactive analog clock on the screen. It allows users to see the time and manually move the hour and minute hands by touching and dragging them.
*   **Interaction:** It is used by various Fragments (like `ClockFragment`, `ScenarioFragment`, `TimeCalculationFragment`, and `TimeOfDayFragment`) to provide a visual interface for time-related tasks.

---

## 2. Variables (Class Fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `circlePaint` | `Paint` | Defines the style (color, thickness) for the clock's outer circle. | `init()`, `onDraw()` |
| `handsPaint` | `Paint` | Defines the style for the clock hands and tick marks. | `init()`, `onDraw()` |
| `outerNumberPaint`| `Paint` | Style for numbers 1-12. | `init()`, `onDraw()` |
| `innerNumberPaint`| `Paint` | Style for numbers 13-24 (afternoon/night). | `init()`, `onDraw()` |
| `hour` | `int` | Stores the current hour shown on the clock (0-11). | `onDraw()`, `onTouchEvent()`, `setTime()`, `getHour()` |
| `minute` | `int` | Stores the current minute shown on the clock (0-59). | `onDraw()`, `onTouchEvent()`, `setTime()`, `getMinute()` |
| `isDraggingHour` | `boolean` | Tracks if the user is currently touching and moving the hour hand. | `onTouchEvent()` |
| `isDraggingMinute`| `boolean` | Tracks if the user is currently touching and moving the minute hand. | `onTouchEvent()` |
| `touchEnabled` | `boolean` | Flag to enable or disable user interaction with the clock. | `onTouchEvent()`, `setTouchEnabled()` |
| `textBounds` | `Rect` | Used to calculate the exact size of text to center numbers correctly. | `onDraw()` |

---

## 3. Class Methods

### Method: `init()`
*   **Type:** `private`
*   **Return value:** `void` (nothing)
*   **Parameters:** None
*   **What it does:** Initializes the `Paint` objects (tools for drawing). It sets colors, anti-aliasing (to make lines smooth), and stroke widths.
*   **When called:** Inside the constructor when the `ClockView` is first created.

### Method: `onDraw(Canvas canvas)`
*   **Type:** `protected`
*   **Return value:** `void`
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `canvas` | `Canvas` | The "drawing surface" where the clock is painted. |
*   **What it does:**
    1.  Calculates the center and radius of the clock based on view size.
    2.  Draws the outer circle.
    3.  Draws 60 tick marks (longer ones for every 5 minutes).
    4.  Draws outer numbers (1-12) using trigonometry (sine and cosine) to place them in a circle.
    5.  Draws inner numbers (13-24) for the 24-hour format.
    6.  Draws the hour and minute hands based on the current `hour` and `minute` values.
*   **When called:** Automatically by the Android system whenever the view needs to be refreshed (e.g., after `invalidate()` is called).

### Method: `onTouchEvent(MotionEvent event)`
*   **Type:** `public`
*   **Return value:** `boolean` (returns `true` if the touch event was handled).
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `event` | `MotionEvent` | Contains info about the touch (position, action like DOWN, MOVE, UP). |
*   **What it does:**
    1.  Checks if `touchEnabled` is true.
    2.  **ACTION_DOWN:** Checks if the user touched near the hour or minute hand.
    3.  **ACTION_MOVE:** If a hand is being dragged, it calculates the new angle from the center to the touch point and updates the `hour` or `minute` accordingly.
    4.  **ACTION_UP:** Stops the dragging state.
    5.  Calls `invalidate()` to force the clock to redraw with the new hand positions.
*   **When called:** Whenever the user touches the `ClockView`.

### Method: `isTimeCorrect(int targetHour, int targetMinute)`
*   **Type:** `public`
*   **Return value:** `boolean` (true if the clock matches the target time).
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `targetHour` | `int` | The hour we are checking against. |
    | `targetMinute`| `int` | The minute we are checking against. |
*   **What it does:** Compares the current position of the hands with the target time. It handles the "12 vs 0" hour logic.
*   **When called:** When the "Check" button is pressed in a Fragment.

---

## 4. Lifecycle (Custom View)
`ClockView` is a View, not an Activity, so it doesn't have the standard Activity lifecycle. However:
*   **Constructor:** Called when the view is inflated from XML. Calls `init()`.
*   **onDraw():** Called every time the state changes (like moving a hand).

---

## 5. Interface Interaction (UI)
*   **Drawing:** Uses `Canvas` to draw its own UI.
*   **Interaction:** Directly handles touch events via `onTouchEvent`.

---

## 6. Interaction with other components
*   **Fragments:** Fragments call `setTime()`, `getHour()`, `getMinute()`, and `isTimeCorrect()`.

---

## 7. General logic of the class
1.  The View draws itself based on `hour` and `minute` variables.
2.  When the user touches a hand, `onTouchEvent` calculates the rotation angle.
3.  The variables are updated, and the View is redrawn.
4.  External classes can check if the user set the "correct" time.

---

## 8. Simplified explanation
**Analogy:** Imagine a real mechanical clock where you can move the hands with your finger. `ClockView` is that clock. `onDraw` is the artist who paints the clock every time you move a hand. `onTouchEvent` is the sensor that detects where your finger is and decides which hand you are moving.

**Potential Improvements:** The math for "is near hand" uses a hardcoded value `4000`. It would be better to scale this based on screen density (DP) so it works consistently on different screen sizes.
