# LibreCorsa Mobile

an Android-focused adaptation of the open-source LibreCorsa racing simulator.

> **integration status:** the pinned engine source remains a git submodule. an initial Android client exists as an **online WebView wrapper** around the official hosted simulator; it is not an offline bundle or native port.

## upstream engine

- canonical upstream: https://github.com/librecorsa/librecorsa
- working engine fork: https://github.com/worstpossibleuserlol/librecorsa
- pinned engine revision: `3358a776bcc39794e3a2703bbebd470c95c01a3a` (branch `mobile-photoreal-overhaul`)
- engine PR: https://github.com/worstpossibleuserlol/librecorsa/pull/1
- engine stack: TypeScript, Three.js, WebGL2 and browser APIs
- license: AGPL-3.0-or-later, with upstream additional terms

the upstream project already has touch steering, separate throttle/brake pedals, configurable control layouts and multi-touch pointer handling. The Android hub can select the actual driver-eye cockpit camera and native digital gamepad-style touch controls by writing to the existing settings record. the Android wrapper loads that same simulator so there is only one input-to-physics path.

## Android client

the native wrapper lives in `android/` and opens a bundled landscape driver hub in a hardware-accelerated WebView. the hub links to the live simulator, car catalogue and circuit browser, and offers a one-tap High graphics + Full realism profile using the simulator's own `bugesera.settings.v1` settings record. driving still takes place at `https://librecorsa.org/play`; the wrapper keeps local web storage/cookies and dispatches a blur event when the app backgrounds so upstream touch controls can release held inputs. The hub now has a selectable **Festival UI** theme with a shared `bugesera.mobile.ui.theme` preference; the engine fork adds the matching theme toggle and palette to the simulator title menu and UI tokens. The theme is an original open-road festival-racing presentation, not Forza branding or copied artwork. The currently hosted production runtime does not include the fork's matching in-game theme yet.

**network required:** the hosted website supplies the actual game and controls. the pinned submodule is not compiled into the app, and the deployed website may differ from the pinned source revision.

see [android/README.md](android/README.md) for setup and limitations. CI runs the mobile-hub JavaScript/settings-profile smoke test, JVM unit tests, Android lint, Java compilation, and debug APK assembly/upload. The debug APK is unsigned and uses the official hosted game runtime.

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

- `engine/librecorsa/` — the project-owned engine fork, pinned to a reviewed commit
- `android/` — Android WebView client with a bundled driver hub and live online simulator
- `docs/UPSTREAM-INTEGRATION.md` — integration architecture and licensing obligations
- `docs/MOBILE-CONTROLS.md` — verified upstream touch-input architecture and mobile acceptance checks
- `engine/librecorsa/docs/cars/mobile-concept-import.md` — licensed fictional concept-car candidates and the 232-car import acceptance gates
- `engine/librecorsa/scripts/cars/sources/mobile-concept-candidates.json` — machine-readable non-playable import manifest
- `docs/MOBILE-VISUAL-OVERHAUL.md` — mobile graphics profile and verified engine integration status
- `docs/PHOTOREALISTIC-OVERHAUL-1000.md` — the complete 1,000-item master checklist
- `docs/PHOTOREALISTIC-OVERHAUL-PLAN.md` — pinned-engine audit, architecture blocker and phased implementation gates
- `LICENSES/LibreCorsa-LICENSE` — upstream AGPL license text

## required notices

**LibreCorsa Mobile** is an unofficial adaptation and is not endorsed by the upstream project. its About dialog keeps a linked **Powered by LibreCorsa** notice. preserve upstream copyright, license, credits and trademark requirements in any future redistribution. see [ADDITIONAL-TERMS.md](https://github.com/librecorsa/librecorsa/blob/main/ADDITIONAL-TERMS.md) and [TRADEMARK.md](https://github.com/librecorsa/librecorsa/blob/main/TRADEMARK.md).

## verification status

The latest recorded Android CI run assembled and uploaded a debug APK after JVM tests, Android lint and Java compilation. A real-device touch/WebGL test remains outstanding.

## photorealistic overhaul

The 1,000-item backlog and implementation sequence are tracked in `docs/PHOTOREALISTIC-OVERHAUL-1000.md` and `docs/PHOTOREALISTIC-OVERHAUL-PLAN.md`. A writable engine fork is now pinned at `3358a776bcc39794e3a2703bbebd470c95c01a3a`. The engine batch preserves the existing Medium touch-device default, integrates the detailed LC-GT3 cockpit and static engine/cooling geometry into the reference-car GLB builder, adds cast-aluminium PBR textures and upgrades the LC-GT3 tyre PBR maps to 1024px with 128-segment tyre geometry. Blender CI now exports the GLB and renders a front/rear comparison; the corrected preview places the radiator behind the front fascia. Five CC BY 4.0 concept-car models are recorded as non-playable import candidates with fictional marques; they are not yet in the picker, and the 232-car target is not met. The fork PR remains open for review.

**Important:** the Android app still loads `https://librecorsa.org/play`. The fork is not deployed to staging or production, so its changes are not visible in the live Android game. The generated GLB is a CI review artifact; it has not replaced the separately hosted production car asset.
