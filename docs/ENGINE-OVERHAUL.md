# Engine overhaul: graphics, cars, tracks and mobile integration

## Repository boundary

This repository currently contains two separate pieces:

1. `android/` is a native Android WebView shell. It opens the live simulator at `https://librecorsa.org/play`.
2. `engine/librecorsa` is a Git submodule pinned to upstream commit `0c8c1a1dbcf54fecdc40cc320063a0e1526a0b3b`.

The submodule is not compiled into the Android application. The live website may run code or assets newer than the pinned source. A real engine overhaul must be developed in a maintained engine fork, then pinned here; changing only the Android shell cannot replace the game's renderer, physics, 3D car models or circuits.

## Existing upstream capabilities at the pinned revision

The checked source tree contains:

- Three.js/WebGL2 rendering and a separate optional WebGPU renderer.
- PBR vehicle/scenery materials, tone mapping, adaptive quality, render scaling, shadows, reflections, sky/weather, particles and post-processing modules.
- Car exterior and cockpit rendering, cockpit/chase/free camera systems, mirrors, lights and tyre/wheel rendering.
- Touch steering, separate throttle/brake touch controls, tilt steering support, keyboard and gamepad input.
- Vehicle dynamics and tyre models, including tyre temperature/pressure/wear-related systems and suspension/vehicle simulation.
- Car and circuit registries plus a mod/content system.

The above are source-level capabilities, not proof that every feature or hosted asset is packaged in this Android app.

## Requested overhaul acceptance targets

### Rendering and environment
- Retain the high-detail renderer and PBR workflow; do not downgrade the visual target to accommodate weak hardware.
- Validate high/ultra quality, shadows, reflections, ambient occlusion, tone mapping, weather, rain, road surfaces, particles and lighting on real Android GPUs.
- Profile GPU time, memory, thermal throttling and frame pacing before choosing defaults. Keep graphics options user-selectable; do not silently force an unstable preset.
- Add or improve texture sets only when their source files, resolution, material channels and redistribution licenses are verified.

### Cars and tyres
- The target catalogue is 232 original/fictitious-brand vehicles. This is **not implemented by creating 232 names or empty registry rows**.
- Each playable vehicle needs an actual model, UVs, PBR textures, wheels/tyres, interior/cockpit, LODs, collision geometry, mass/inertia, suspension, drivetrain, gearing, torque/brake data, audio and a validated handling setup.
- Add distinct tyre geometry/materials, tread and sidewalls, wheel fitment, deformation/contact visuals and matching physical grip/thermal behaviour.
- Keep fictional manufacturers, badges and model names; avoid unlicensed real-world logos or copied vehicle assets.

### Tracks and world
- Add original or properly licensed environments with road mesh, collision surface, terrain, scenery, vegetation, buildings, barriers, lighting, sky and weather support.
- Every circuit needs verified geometry, pit/start layout, collision, AI lines, timing sectors and performance testing.
- A map entry without its world assets and drivable collision is not a completed map.

### Cameras and controls
- Verify cockpit/first-person camera, chase camera and camera cycling on touch devices.
- Preserve the upstream multi-touch controls, safe-area layout, separate throttle/brake, tilt option and gamepad path; do not overlay a competing input implementation.
- Test simultaneous steering + throttle/brake, pointer cancellation, background/resume, controller reconnect and camera access.

### Android packaging
- The wrapper now builds a debug APK through the Android CI workflow and uploads it as an artifact.
- The APK is still an online WebView client. It does not yet bundle the engine, 232 vehicles, circuits or large texture packs.
- A genuinely offline/high-content APK requires a separate engine integration, asset bundling strategy, storage budget, license audit and device profiling.
- A CI-built debug APK is not a signed store release.

## Current honest status

| Area | Status |
|---|---|
| Android WebView shell | Present |
| Debug APK CI artifact | Configured by this commit; must pass the next Actions run |
| Touch HUD | Present in the upstream web runtime |
| Gamepad support | Present in the upstream web runtime where supported by the device/browser |
| High-detail renderer and vehicle physics | Present in pinned upstream source; not bundled into Android |
| First-person/cockpit camera | Existing upstream camera modes; device acceptance testing still required |
| 232 original vehicles | Not implemented |
| New custom vehicle models and texture packs | Not implemented |
| New custom maps/world assets | Not implemented |
| Offline engine + asset bundle | Not implemented |
| Signed production APK | Not configured |

## Required next engineering stage

Create and maintain a writable engine fork of `librecorsa/librecorsa`, implement and test renderer/vehicle/track changes there, publish only original or properly licensed assets, and update this repository's submodule pin after the fork's changes pass upstream typechecks and verification suites. Do not mark a vehicle, map, graphics feature or offline build complete until the actual asset/runtime path is present and tested.
