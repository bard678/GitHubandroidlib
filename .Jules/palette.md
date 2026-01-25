## 2024-07-25 - Blocking Operations Harm UX

**Learning:** Automatically executing long-running, blocking tasks like file generation on the main thread provides a poor user experience. It freezes the UI, offers no feedback, and removes user agency.

**Action:** All long-running operations should be moved off the main thread (e.g., using coroutines in Kotlin). They should be initiated by a clear user action (e.g., a button press) and provide immediate feedback, such as a loading indicator. The user should always be informed of the outcome with a success or error message.
