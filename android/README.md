# android client

## current approach

the android app is a landscape, hardware-accelerated WebView client. it opens the official simulator at:

- https://librecorsa.org/play

this is intentionally a thin client. the pinned source under `engine/librecorsa/` is retained for auditing and future adaptation, but this app does **not** bundle or locally host that Next.js simulator. a network connection is required, and the website can change independently of the pinned source revision.

## driving controls

the official web runtime already contains its touch-control path:

- `src/components/hud/TouchControls.tsx` renders the touch HUD inside the live telemetry HUD.
- `src/lib/input/touch-input.ts` exposes steering, throttle, brake and one-shot touch actions to the simulation loop.
- `src/components/LibreCorsaSimulator.tsx` enables the touch HUD automatically when the browser reports a coarse pointer and the saved touch mode is `auto`.
- the default touch layout is analogue slider steering with separate throttle and brake pedals. tilt steering is optional; it is not required for touch driving.

the android client keeps the upstream controls intact. it does not add a second steering or pedal system.

## build

requirements:

- jdk 17
- android sdk platform 36
- gradle 8.11.1 or a compatible newer 8.x release

from the repository root:

```sh
gradle --no-daemon -p android assembleDebug
```

the debug apk is written to:

```
android/app/build/outputs/apk/debug/app-debug.apk
```

the github actions workflow also builds this apk and uploads it as an artifact on pushes to `main`, pull requests and manual runs.

## limitations

- internet access is required.
- this is not an offline build or a native vehicle-physics port.
- the WebView uses the website's current deployed runtime, not necessarily the exact source commit pinned in this repository.
- external https links open in the device browser.
- hardware/device testing is still required for multi-touch, device tilt, system-bar gestures, WebGL stability and Android lifecycle behaviour.

the player-facing app name is **Gridline Mobile** so it cannot be mistaken for the official LibreCorsa app. the about dialog retains the required linked **Powered by LibreCorsa** notice.
