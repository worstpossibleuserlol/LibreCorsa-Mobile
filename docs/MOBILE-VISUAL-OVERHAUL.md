# mobile visual profile and overhaul status

## Implemented in this repository

The Android launcher now starts in an original, landscape-first driver hub with high-contrast navigation, direct routes to the hosted car catalogue, circuit browser and simulator, and a cinematic racing-game visual treatment. The design takes broad inspiration from modern open-world racing-game hubs without copying another game's logo, art or exact layout.

The **Drive Now** and **Enter the Simulator** actions apply the High Fidelity + Full Realism profile before launching. The separate **High Fidelity + Full Realism** button saves the same profile without immediately leaving the hub. Both write only the following fields into the upstream simulator's existing `bugesera.settings.v1` record, preserving all other saved settings:

| Setting | Value | Effect |
|---|---:|---|
| `graphics.quality` | `high` | Selects the upstream High WebGL graphics preset |
| `graphics.renderScale` | `1.1` | Sets 110% internal render scale |
| `graphics.driverBody` | `true` | Enables driver body/arms where supported |
| `graphics.autoQuality` | `true` | Keeps the engine's sustained-load quality governor enabled |
| `graphics.autoQualityMinScale` | `1.0` | Prevents automatic scaling below native resolution; other effects can still be reduced |
| `graphics.sharpen` | `true` | Enables post-scale image sharpening |
| `graphics.roadDetailBlur` | `true` | Enables directional road-detail blur |
| `graphics.maxVisibleCars` | `0` | Uses the engine's all-visible-cars choice |
| `graphics.carMirrors` | `true` | Forces the car's live mirrors on |
| `realism` | `full` | Enables the full tyre wear, temperature and wet-grip realism model |

Automatic quality stays on intentionally: it can reduce visual effects if the phone cannot sustain the selected load. Physics runs independently of that visual governor.

## What is not changed yet

The simulator is still loaded from `https://librecorsa.org/play`; the pinned `engine/librecorsa` entry is a read-only submodule at `0c8c1a1dbcf54fecdc40cc320063a0e1526a0b3b`. This repository does not currently contain a writable engine fork or the separately hosted car/circuit packages. The launcher hub and graphics profile therefore do not modify the upstream renderer source, vehicle models, track textures, shader code, collision meshes or physics constants.

The upstream engine already contains a substantial rendering and simulation stack (PBR materials, soft sun and contact shadows, car reflections, screen-space ambient occlusion, wet-road rendering, rain effects, a 500 Hz vehicle model, hardpoint suspension, dynamic aerodynamics and thermal tyre simulation). A true engine overhaul must modify a writable fork of that source and audit each hosted asset's separate license before bundling or deploying it.

## Mobile constraints

The upstream performance guide describes Medium as the default mobile preset, with mobile-class texture budgets and compressed circuit textures. High is available as a selectable graphics preset, but it is not desktop Ultra: Ultra's WebGPU renderer is intended for supported desktop hardware. The High profile in this app is deliberately demanding; sustained performance, memory use and device temperature still need real-device profiling.

## Verification status

- Source changes are committed on the `mobile-visual-overhaul` branch.
- The Android CI workflow must pass before this change is considered build-verified.
- No APK build, real-device WebView test, GPU benchmark, texture-budget increase or engine-source modification is claimed here.
