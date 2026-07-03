# Class: MainActivity

## 1. General Information
*   **Class Name:** `MainActivity`
*   **Type:** Activity
*   **Purpose:** This is the main entry point of the application. It acts as a "container" for the different learning modules (Fragments). Its primary job is to provide navigation between the Clock training, Scenario tasks, and Time Calculation modes.
*   **Interaction:** It manages and switches between `ClockFragment`, `TimeCalculationFragment`, `ScenarioFragment`, and `TimeOfDayFragment`.

---

## 2. Variables (Class Fields)
The current implementation of `MainActivity` does not use global class variables to store state, as most of the logic is handled within the methods or passed to Fragments.

---

## 3. Class Methods

### Method: `onCreate(Bundle savedInstanceState)`
*   **Type:** `protected`
*   **Return value:** `void`
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `savedInstanceState` | `Bundle` | Contains saved data if the activity is being recreated. |
*   **What it does:**
    1.  Enables "Edge-to-Edge" display (making the app go behind the status bar/navigation bar).
    2.  Sets the layout from `activity_main.xml`.
    3.  Sets up "Window Insets" to ensure the UI isn't covered by system bars (like the notch).
    4.  Assigns click listeners to navigation buttons.
    5.  Loads the default fragment (`ClockFragment`) if the app is starting for the first time.
*   **When called:** Automatically by Android when the app starts.

### Method: `loadFragment(Fragment fragment)`
*   **Type:** `private`
*   **Return value:** `void`
*   **Parameters:**
    | Name | Type | Description |
    | :--- | :--- | :--- |
    | `fragment` | `Fragment` | The specific screen/module to be displayed. |
*   **What it does:**
    1.  Uses `FragmentManager` and `FragmentTransaction`.
    2.  Replaces the content of the `R.id.fragment_container` with the provided fragment.
    3.  Commits the transaction to make the change visible.
*   **When called:** When a navigation button is clicked or during initialization.

---

## 4. Lifecycle
*   **`onCreate()`:** Initializes the screen and navigation.
*   **`onStart()`, `onResume()`, etc.:** Not explicitly overridden, so they use the standard Android behavior.

---

## 5. Interface Interaction (UI)
*   **Buttons:** Uses `findViewById` to find navigation buttons (e.g., `button_clock_fragment`).
*   **Container:** Uses a `FrameLayout` (or similar) with ID `fragment_container` to host fragments.

---

## 6. Interaction with other components
*   **Fragments:** It is the parent of all fragments in the app. It decides which one is currently visible.

---

## 7. General logic of the class
1.  The app starts and `MainActivity` appears.
2.  It shows a menu (or buttons) and a default training screen.
3.  When the user clicks a button, `MainActivity` "swaps" the current screen for a new one without closing the app.

---

## 8. Simplified explanation
**Analogy:** Think of `MainActivity` as a TV set. The TV itself doesn't change, but you can change the "channels" (Fragments). The buttons on the remote control are the navigation buttons in the app. `loadFragment` is the mechanism that switches the channel.
