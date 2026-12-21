# android client

## current approach

the Android app is a landscape, hardware-accelerated WebView client. it first displays the bundled `src/main/assets/mobile-hub.html` driver hub, with a cinematic motorsport background and direct routes into the upstream car catalogue, circuit browser and simulator. The hub includes a persistent **Festival UI** switch, using the same `bugesera.mobile.ui.theme` preference as the engine fork's in-game title menu. Its open-road festival-racing look is an original theme with warm orange and aqua accents; it does not use Forza logos, assets or copied screens.

The **High Fidelity + Full Realism** action updates the simulator's existing `bugesera.settings.v1` record before navigating to `/play`: High graphics, 110% render scale, driver body, sharpening, road-detail blur, all visible cars, live mirrors and Full simulation realism. It also selects the actual `cockpit` camera and native digital touch controls (`touch.mode: on`, `touch.layout: buttons`), with automatic gearbox and gamepad assistance. A separate **Cockpit + Gamepad Touch** action applies just the driving-control profile. Automatic graphics quality remains enabled as a sustained-load safety fallback.

This is still an online client: the actual simulator is served from `https://librecorsa.org/play`. the source under `engine/librecorsa/` is a project-owned fork retained for development and audit; it is not compiled into the APK or locally hosted. the fork's current changes are not running in the Android app until a staging deployment is built and the WebView target is switched. Blender CI now builds and visually reviews the reference-car GLB, but that preview has not replaced the separately hosted production asset. a network connection is required, and the website can change independently of the pinned source revision.

## driving controls

the official web runtime remains responsible for driving controls and the physics simulation:

- `src/components/hud/TouchControls.tsx` renders the touch HUD inside the live telemetry HUD.
- `src/lib/input/touch-input.ts` exposes steering, throttle, brake and one-shot touch actions to the simulation.
- `src/components/LibreCorsaSimulator.tsx` enables the touch HUD automatically when the browser reports a coarse pointer and the saved touch mode is `auto`.
- the default touch layout is analogue slider steering with separate throttle and brake pedals. tilt steering is optional.

the Android wrapper preserves the upstream touch UI rather than injecting a second input system. its `onPause` handler sends a browser `blur` event before pausing WebView rendering, allowing the upstream pointer lifecycle to release active holds.

## validation and APK packaging

the CI workflow checks the bundled hub's routes, inline JavaScript, theme persistence and actual settings writes; it then runs JVM unit tests, Android lint and Java compilation, assembles a debug APK and uploads the APK as a 14-day Actions artifact. The workflow does not sign a release APK. The tests cover exact-host/subdomain matching and the launch profile's camera/touch settings, but they do not replace on-device testing of WebView multi-touch, tilt sensors, WebGL performance, system-bar gestures or lifecycle behaviour.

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


## engine fork status

The pinned submodule points to [worstpossibleuserlol/librecorsa](https://github.com/worstpossibleuserlol/librecorsa), forked from the canonical [librecorsa/librecorsa](https://github.com/librecorsa/librecorsa) source. The engine batch is proposed in [engine PR #1](https://github.com/worstpossibleuserlol/librecorsa/pull/1): detailed reference-car cockpit, static engine/cooling geometry, a cast-aluminium PBR map set, and a reproducible Blender GLB/render job. The engine keeps LibreCorsa's existing Medium touch-device default.

The engine source has not yet been deployed. This online wrapper still uses the upstream hosted URL, not the fork. The hub's Festival UI theme works locally; its matching in-game title-menu theme is in the fork but still waiting for a verified staging runtime. The new mobile profile writes settings into the official site's browser storage; it does not make the fork live. The reference-car GLB has now been generated in Blender and visually reviewed; the first render's radiator overlay was corrected by moving the cooling pack behind the fascia. The preview remains an unhosted review artifact and does not replace the hosted car asset.
