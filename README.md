# LibreCorsa Mobile

an Android-focused adaptation of the open-source LibreCorsa racing simulator.

> **integration status:** the pinned engine source remains a git submodule. the Android app is currently an **online WebView wrapper** around the official hosted simulator; it is not yet a locally bundled engine build.

## upstream engine

- source: https://github.com/librecorsa/librecorsa
- pinned revision: `0c8c1a1dbcf54fecdc40cc320063a0e1526a0b3b`
- engine stack: TypeScript, React, Three.js/WebGL2 and browser APIs, with an optional WebGPU renderer
- license: AGPL-3.0-or-later, with upstream additional terms

the pinned engine already includes configurable graphics quality, PBR materials, lighting and shadow systems, adaptive quality controls, cockpit/chase cameras, touch controls, gamepad input, and detailed vehicle/tyre simulation. the Android wrapper currently loads the live website, so the deployed game can differ from the exact source revision pinned here.

## Android client

the native wrapper lives in `android/` and launches `https://librecorsa.org/play` in a hardware-accelerated landscape WebView. it enables the web features needed by the simulator, keeps local web storage/cookies for player settings, and dispatches a blur event when the app backgrounds so upstream touch controls can release held inputs.

**network required:** the hosted website supplies the actual game and controls. the pinned submodule is retained for auditing and engine work; it is not compiled into the Android app or bundled as an offline game.

## build a debug APK

requirements: JDK 17, Android SDK platform 36, Android build tools 36.0.0, and Gradle 8.11.1.

```sh
gradle --no-daemon -p android :app:assembleDebug
```

the APK is created at:

```
android/app/build/outputs/apk/debug/app-debug.apk
```

GitHub Actions also runs unit tests, Android lint, Java compilation and the debug APK build. Each successful workflow run uploads an artifact named **LibreCorsa_Mobile-debug-APK** containing `LibreCorsa_Mobile-debug.apk`.

the debug APK is installable for testing but is not a signed production release. release signing and real-device validation are separate steps.

## clone

```sh
git clone --recurse-submodules https://github.com/worstpossibleuserlol/LibreCorsa-Mobile.git
cd LibreCorsa-Mobile
```

for an existing clone:

```sh
git submodule update --init --recursive
```

## layout

- `engine/librecorsa/` — upstream simulator source, pinned to a known commit
- `android/` — online Android WebView client
- `docs/UPSTREAM-INTEGRATION.md` — integration architecture and licensing obligations
- `docs/MOBILE-CONTROLS.md` — verified upstream touch-input architecture and mobile acceptance checks
- `docs/ENGINE-OVERHAUL.md` — graphics, car, track and asset integration status
- `LICENSES/LibreCorsa-LICENSE` — upstream AGPL license text

## required notices

the Android client is named **Gridline Mobile** to distinguish it from the official LibreCorsa app. its About dialog keeps a linked **Powered by LibreCorsa** notice. preserve upstream copyright, license, credits and trademark requirements in any future redistribution. see [ADDITIONAL-TERMS.md](https://github.com/librecorsa/librecorsa/blob/main/ADDITIONAL-TERMS.md) and [TRADEMARK.md](https://github.com/librecorsa/librecorsa/blob/main/TRADEMARK.md).

## verification status

CI checks source compilation, unit tests, Android lint and debug APK assembly. these checks do not replace installation and testing on a real Android device, and they do not claim that the hosted game is bundled offline.
