# mobile controls integration

## upstream controls verified

the pinned LibreCorsa revision already contains the touch-input path. do not replace it with a parallel control layer.

verified upstream files at `0c8c1a1dbcf54fecdc40cc320063a0e1526a0b3b`:

- `src/components/hud/TouchControls.tsx` — driving HUD, pointer capture, multi-touch handling and lost-lift protection.
- `src/lib/input/touch-input.ts` — shared per-frame state consumed by the simulation.
- `src/lib/input/touch-layout.ts` — safe-area-aware control placement and sizing.
- `src/lib/input/tilt-steer.ts` — device-orientation steering calculations.
- `src/lib/touch-ui.ts` — short-landscape touch layout detection.
- `src/components/LibreCorsaSimulator.tsx` — selects touch mode automatically when the device reports a coarse pointer and the saved setting is `auto`.
- `src/components/F1TelemetryHud.tsx` — mounts `TouchControls` in the live HUD when touch controls are enabled.

the default touch settings are `mode: "auto"` and `layout: "sliders"`. the slider layout gives the left thumb analogue steering and the right thumb separate throttle and brake pedals. the upstream component also supports virtual-wheel steering, digital steering buttons, tilt steering, shift actions, reverse/drive, boost/overtake and camera cycling where the current car supports them. The Android driver hub now has a **Cockpit + Gamepad Touch** profile. It writes `camera: "cockpit"`, `touch.mode: "on"`, `touch.layout: "buttons"`, `autoGearbox: true` and `gamepadAssist: true` into the existing `bugesera.settings.v1` record. The digital layout uses the simulator's native left/right, throttle and brake hold controls; it is not a decorative overlay.

## android client integration

the Android client in `android/` opens the official `https://librecorsa.org/play` page as a top-level WebView. this avoids an embedded iframe, so the upstream official-site gate is not triggered. the WebView leaves the browser user-agent intact and enables JavaScript, DOM storage, hardware acceleration and landscape orientation; the upstream touch HUD remains the single source of driving input.

the wrapper dispatches a window blur event before pausing its WebView so held touch inputs are released when Android backgrounds the app. it does not inject substitute steering or pedal values.

the Android URL allowlist is covered by JVM tests: the official host and its subdomains are accepted, case-insensitively, while lookalike and suffix-attack hostnames are rejected.

## automated checks and APK

The Android workflow runs the mobile-hub JavaScript smoke test, JVM unit tests, Android lint, Java compilation, then `:app:assembleDebug` and uploads the debug APK as a 14-day GitHub Actions artifact. This verifies packaging, not store signing or installation on a physical device. Passing CI does not prove real-device touch or WebGL behaviour.

## device acceptance checks

- [ ] On a coarse-pointer Android device with touch mode set to `auto`, the touch HUD appears during a drive.
- [ ] Steering, throttle and brake affect the actual simulator inputs, not just HUD animation.
- [ ] Steering + throttle, steering + brake, and throttle + brake work simultaneously.
- [ ] Pointer-up, pointer-cancel and app background/resume return held controls to neutral.
- [ ] Control placement respects landscape safe areas and avoids system gesture regions.
- [ ] Camera, shifting and pause actions remain reachable while driving.
- [ ] Tilt steering works where the browser exposes device orientation; touch steering remains usable without sensor access.
- [ ] Keyboard, gamepad and wheel input remain unaffected in the upstream runtime.
- [ ] Test on a real Android device and record device/GPU, Android version and results.

## current status

the repository contains an Android WebView client, URL-policy unit tests, a tested hub-settings smoke test and a CI workflow that assembles a debug APK. the touch input/physics path is supplied by the hosted upstream website, not bundled from the submodule. the hub now selects the existing cockpit camera and digital touch-control layout before launching `/play`. no real-device control, GPU, thermal or WebGL test is claimed. The application still loads the official hosted runtime rather than the fork.
