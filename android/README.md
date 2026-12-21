# android client

## current approach

the Android app is a landscape, hardware-accelerated WebView client. it first displays the bundled `src/main/assets/mobile-hub.html` driver hub, with a cinematic motorsport background and direct routes into the upstream car catalogue, circuit browser and simulator.

The **High Fidelity + Full Realism** action updates the simulator's existing `bugesera.settings.v1` record before navigating to `/play`: High graphics, 110% render scale, driver body, sharpening, road-detail blur, all visible cars, live mirrors and Full simulation realism. Automatic quality remains enabled as a sustained-load safety fallback.

This is still an online client: the actual simulator is served from `https://librecorsa.org/play`. the pinned source under `engine/librecorsa/` is retained for auditing and future adaptation, but the app does **not** bundle or locally host the Next.js simulator. a network connection is required, and the website can change independently of the pinned source revision.

## driving controls

the official web runtime remains responsible for driving controls and the physics simulation:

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

The About dialog retains the required linked **Powered by LibreCorsa** notice.
