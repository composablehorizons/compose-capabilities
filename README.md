# Compose Interaction Capabilities

Tiny Compose Multiplatform utility for reading the current environment's factual interaction capabilities.

Use it when a design system needs to adapt component sizing, spacing, or interaction affordances based on whether touch, pointer, or keyboard input is available.

This is a small helper library until Compose media query APIs are stable and available across Compose Multiplatform targets.

## Install

```kotlin
dependencies {
    implementation("com.composables:compose-interaction-capabilities:1.1.0")
}
```

## Usage

```kotlin
import androidx.compose.runtime.Composable
import com.composables.interactioncapabilities.currentInteractionCapabilities

@Composable
fun Component() {
    val capabilities = currentInteractionCapabilities()
    val useTouchSizes = capabilities.hasTouch

    // Map capabilities to your own design-system sizing rules.
}
```

## Platform Behavior

- Web and Wasm use browser media queries:
  - `hasTouch = matchMedia("(any-pointer: coarse)").matches`
  - `hasPointer = matchMedia("(any-pointer: fine)").matches`
  - `hasStylus = false`
  - `hasKeyboard = true`
  - Compose state updates when the media query result changes.
- JVM Desktop uses AWT to detect headless environments and pointer availability. `hasTouch` and `hasStylus` remain `false` because standard JVM/AWT does not expose reliable touch or stylus capability queries. `hasKeyboard` reports whether desktop keyboard input is available through AWT, not a low-level hardware inventory.
- Android checks `PackageManager` for touch support and `InputDevice`/configuration for pointer, stylus, and keyboard devices. `hasPointer` is limited to mouse and touchpad-style pointer input; stylus is reported separately through `hasStylus`.
- iOS returns `hasTouch = true`, `hasPointer = false`, `hasStylus = false`, and uses `GCKeyboard` to report whether a hardware keyboard is currently connected. Pointer and stylus remain conservative because iOS/iPadOS exposes interactions and events, not reliable public connected-device queries for this tiny Compose-only API.

## Targets

- Android
- JVM Desktop
- JS browser
- WasmJS browser
- iOS Arm64
- iOS Simulator Arm64

## Demo

The `:demo` project renders the current `InteractionCapabilities` result using the published API from this repository.

```bash
./gradlew :demo:run
./gradlew :demo:jsBrowserDevelopmentRun
./gradlew :demo:wasmJsBrowserDevelopmentRun
./gradlew :demo:installDebug
```

For iOS, the demo module builds an `InteractionCapabilitiesDemo` framework with a `MainViewController()` entry point.
