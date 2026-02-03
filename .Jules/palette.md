## 2025-02-03 - [UX] Async Action Loading State
**Learning:** In Jetpack Compose, replacing an interactive element (like a Button) with a `CircularProgressIndicator` during an async operation prevents layout shifts and provides clear visual feedback of the "busy" state while maintaining accessibility through semantics.
**Action:** Use conditional replacement in a `Box` or `Column` for loading states to keep the UI stable and intuitive.
