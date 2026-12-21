# Android client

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
- the browser Gamepad API handles compatible connected controllers through the upstream input layer.

the Android wrapper preserves the upstream touch UI rather than injecting a second input system. its `onPause` handler sends a browser `blur` event before pausing WebView rendering, allowing the upstream pointer lifecycle to release active holds.

## native quick menu

press the Android Back action at the top-level game page to open the native quick menu. it exposes:

- **Graphics profile:** fixed High (automatic step-down off), High with adaptive quality, or Medium mobile-balanced.
- **First-person camera:** save Cockpit, Dash or Chase as the default driving camera.
- **About:** keeps the required linked upstream attribution.

these actions merge only the chosen fields into the upstream `bugesera.settings.v1` localStorage object, preserve other saved settings, and reload the game so its normal settings parser applies them. the Ultra/WebGPU preset is intentionally not offered from the phone menu because upstream reserves it for supported desktop browsers. the fixed High option may reduce frame rate or increase heat on some devices; the player chooses it knowingly.

## build a debug APK

requirements:

- JDK 17
- Android SDK platform 36
- Android build tools 36.0.0
- Gradle 8.11.1 (the CI workflow installs this version)

run:

```sh
gradle --no-daemon -p android :app:assembleDebug
```

the output is:

```
android/app/build/outputs/apk/debug/app-debug.apk
```

GitHub Actions runs unit tests, Android lint, Java compilation and `:app:assembleDebug` on matching pushes, pull requests and manual workflow runs. a successful run uploads **LibreCorsa_Mobile-debug-APK**, containing `LibreCorsa_Mobile-debug.apk`, for 14 days.

this is a debug APK for installation/testing. it is not a signed production release. production signing, Play distribution and real-device acceptance tests are not configured or claimed.

## validation

CI runs:

```sh
gradle --no-daemon -p android \\
  :app:testDebugUnitTest \\
  :app:lintDebug \\
  :app:compileDebugJavaWithJavac \\
  :app:assembleDebug
```

the unit tests cover exact-host and subdomain matching, including lookalike-domain rejection. they do not replace on-device testing of WebView multi-touch, tilt sensors, WebGL performance, system-bar gestures or lifecycle behaviour.

## limitations

- internet access is required.
- this is not an offline build or a native vehicle-physics port.
- the WebView uses the website's currently deployed runtime, not necessarily the exact source commit pinned in this repository.
- car and circuit assets are hosted separately by upstream; they are not automatically copied into this APK.
- an APK build passing does not prove that the full simulator runs correctly on every phone. test WebGL2, GPU memory, heat, touch and controller behaviour on target devices.
- upstream car, circuit, sound and other asset licenses may differ from the code license. audit each asset before redistributing it.

the player-facing Android shell is **Gridline Mobile** to distinguish it from the official app. the About dialog retains the required linked **Powered by LibreCorsa** notice.
