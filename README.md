# LibreCorsa Mobile

an android-focused adaptation of the open-source LibreCorsa racing simulator.

> **integration status:** the pinned engine source remains a git submodule. an initial android client now exists, but it is an **online WebView wrapper** around the official hosted simulator; it is not an offline bundle or native port.

## upstream engine

- source: https://github.com/librecorsa/librecorsa
- pinned revision: `0c8c1a1dbcf54fecdc40cc320063a0e1526a0b3b`
- engine stack: TypeScript, Three.js, WebGL2 and browser APIs
- license: AGPL-3.0-or-later, with upstream additional terms

the upstream project includes a complete touch-input path in its web runtime. the default mobile layout uses analogue slider steering and separate throttle/brake pedals, and its touch mode defaults to automatic detection on coarse-pointer devices. the android client loads that same simulator and preserves its existing input-to-physics connection.

## android client

the native wrapper lives in `android/` and launches `https://librecorsa.org/play` in a hardware-accelerated landscape WebView. it enables the web features needed by the simulator, keeps local web storage/cookies for player settings, releases held touch input when the app backgrounds, and sends external https links to the browser.

**network required:** the hosted site supplies the actual game and controls. the pinned submodule is not compiled into the APK, and the deployed website may differ from the pinned source revision.

see [android/README.md](android/README.md) for build instructions and limitations. the Android debug APK is built by [the Android workflow](.github/workflows/android.yml).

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
- `docs/UPSTREAM-INTEGRATION.md` — integration architecture, Android constraints and license obligations
- `docs/MOBILE-CONTROLS.md` — verified upstream touch-input architecture and mobile test checklist
- `LICENSES/LibreCorsa-LICENSE` — upstream AGPL license text

## required notices

the player-facing Android app is named **Gridline Mobile** to distinguish it from the official LibreCorsa app. its about dialog keeps a linked **Powered by LibreCorsa** notice. preserve upstream copyright, license, credits and trademark requirements in any future redistribution. see [ADDITIONAL-TERMS.md](https://github.com/librecorsa/librecorsa/blob/main/ADDITIONAL-TERMS.md) and [TRADEMARK.md](https://github.com/librecorsa/librecorsa/blob/main/TRADEMARK.md).

## verification status

the Android project and CI build workflow are committed. an APK is **not** claimed as built or device-tested until the workflow succeeds and the app is exercised on real Android hardware.
