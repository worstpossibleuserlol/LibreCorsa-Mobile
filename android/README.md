# android client

## current approach

the Android app is a landscape, hardware-accelerated WebView client. it opens the official simulator at:

- https://librecorsa.org/play

this is intentionally a thin online client. the pinned source under `engine/librecorsa/` is retained for auditing and future adaptation, but the app does **not** bundle or locally host the Next.js simulator. a network connection is required, and the website can change independently of the pinned source revision.

## driving controls

the official web runtime already contains its touch-control path:

- `src/components/hud/TouchControls.tsx` renders the touch HUD inside the live telemetry HUD.
- `src/lib/input/touch-input.ts` exposes steering, throttle, brake and one-shot touch actions to the simulation.
- `src/components/LibreCorsaSimulator.tsx` enables the touch HUD automatically when the browser reports a coarse pointer and the saved touch mode is `auto`.
- the default touch layout is analogue slider steering with separate throttle and brake pedals. tilt steering is optional.

the Android wrapper preserves the upstream touch UI rather than injecting a second input system. its `onPause` handler sends a browser `blur` event before pausing WebView rendering, allowing the upstream pointer lifecycle to release active holds.

## validation (no APK)

the CI workflow currently runs:

```sh
gradle --no-daemon -p android :app:testDebugUnitTest :app:lintDebug :app:compileDebugJavaWithJavac
```

these tasks compile the app and run JVM unit tests without calling `assembleDebug` or creating an APK artifact.

the unit tests cover exact-host and subdomain matching, including lookalike-domain rejection. they do not replace on-device testing of WebView multi-touch, tilt sensors, WebGL performance, system-bar gestures or lifecycle behaviour.

## requirements

- JDK 17
- Android SDK platform 36
- Android build tools 36.0.0
- Gradle 8.11.1 (or a compatible newer 8.x release)

## limitations

- internet access is required.
- this is not an offline build or a native vehicle-physics port.
- the WebView uses the website's currently deployed runtime, not necessarily the exact source commit pinned in this repository.
- external HTTPS links open in the device browser.
- a real Android device test is still required for touch behaviour.

the player-facing app name is **Gridline Mobile** to distinguish it from the official app. the About dialog retains the required linked **Powered by LibreCorsa** notice.
