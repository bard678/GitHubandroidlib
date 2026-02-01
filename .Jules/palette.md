## 2025-05-14 - Loading States and Accessibility in Jetpack Compose
**Learning:** To prevent layout shifts when showing a loading indicator, it is better to replace the interactive element (e.g., a Button) with the indicator rather than displaying both. Additionally, `CircularProgressIndicator` requires a `semantics` modifier with a `contentDescription` for screen readers to announce the progress state.
**Action:** Always wrap loading indicators in a `semantics` block with a meaningful description and ensure they replace the trigger element to maintain layout stability.

## 2025-05-14 - Manifest Activity Naming
**Learning:** If an activity's package name in the source code differs from the `namespace` defined in `build.gradle.kts`, the `AndroidManifest.xml` cannot use shorthand notation (e.g., `.MainActivity`). It must use the fully qualified class name.
**Action:** Use fully qualified class names in the manifest when there is a mismatch between package structure and the project namespace to avoid lint errors and runtime crashes.
