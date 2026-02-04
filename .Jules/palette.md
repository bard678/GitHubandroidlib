## 2024-11-20 - [Preventing Layout Shifts with Loading Indicators]
**Learning:** In Jetpack Compose, replacing an interactive element (like a Button) with a loading indicator (like a CircularProgressIndicator) during asynchronous operations prevents layout shifts and provides a clearer state transition than showing both conditionally.
**Action:** Use a conditional `if-else` block to switch between the interactive element and the loading indicator in the same layout position.
