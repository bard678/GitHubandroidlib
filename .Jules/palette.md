## 2025-05-14 - [Interactive Async PDF Generation]
**Learning:** Performing blocking I/O (like PDF generation) on the main thread without user trigger or feedback is a poor UX pattern that can lead to ANRs and user confusion. Providing a clear trigger (Button), a loading state (CircularProgressIndicator with semantics), and post-operation feedback (Toast) significantly improves perceived performance and accessibility.
**Action:** Always ensure long-running operations are user-initiated, performed on background threads, and accompanied by immediate visual feedback and accessibility metadata.
