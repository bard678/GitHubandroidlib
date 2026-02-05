## 2025-05-14 - Improve PDF generation UX
**Learning:** Automatically triggering long-running operations like PDF generation on app startup creates a poor user experience (blocking composition/main thread). It's better to use explicit user interaction, a background thread (coroutines), and clear visual feedback (loading indicators and Toasts).
**Action:** Always move side-effect-heavy logic behind user actions and use non-blocking patterns with appropriate UX feedback.
