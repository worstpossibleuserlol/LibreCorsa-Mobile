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

The simulator is still loaded from `https://librecorsa.org/play`; the Android app's submodule now points to the writable project fork at `worstpossibleuserlol/librecorsa`, pinned to `61fcb99c5764192e5d59a3a0afd8126c5ca5311d`. The engine preserves the upstream Medium touch-device default. It connects the detailed LC-GT3 cockpit, static engine/cooling geometry and new cast-aluminium PBR maps to the reference-car GLB build pipeline. The engine changes are in [engine PR #1](https://github.com/worstpossibleuserlol/librecorsa/pull/1).

The fork is not deployed yet. The currently running hosted simulator still serves the official site's runtime, not this fork. Blender CI now builds the reference-car GLB and renders front/rear comparisons. Visual review found and fixed a radiator initially placed ahead of the front fascia; the corrected render shows the nose grille unobstructed. The generated GLB is only a review artifact; the separately hosted production car/circuit packages have not been replaced.

The upstream engine already contains a substantial rendering and simulation stack (PBR materials, soft sun and contact shadows, car reflections, screen-space ambient occlusion, wet-road rendering, rain effects, a 500 Hz vehicle model, hardpoint suspension, dynamic aerodynamics and thermal tyre simulation). A true engine overhaul must modify a writable fork of that source and audit each hosted asset's separate license before bundling or deploying it.

## Mobile constraints

The upstream performance guide describes Medium as the default mobile preset, with mobile-class texture budgets and compressed circuit textures. High is available as a selectable graphics preset, but it is not desktop Ultra: Ultra's WebGPU renderer is intended for supported desktop hardware. The High profile in this app is deliberately demanding; sustained performance, memory use and device temperature still need real-device profiling.

## Verification status

- Source changes are committed on the `mobile-visual-overhaul` branch.
- The Android CI workflow must pass before this change is considered build-verified.
- No APK build, real-device WebView test, GPU benchmark, texture-budget increase or engine-source modification is claimed here.


## 1,000-item photorealistic overhaul backlog

The full copy of the user's 1,000 numbered requirements is now tracked in [PHOTOREALISTIC-OVERHAUL-1000.md](PHOTOREALISTIC-OVERHAUL-1000.md). The execution sequence and source audit are in [PHOTOREALISTIC-OVERHAUL-PLAN.md](PHOTOREALISTIC-OVERHAUL-PLAN.md).

## Pinned-engine audit

The source revision pinned by this app already has major visual and simulation systems: a physically based sky/volumetric cloud path, rain and wet-road rendering, soft sun/contact-shadow code, screen-space AO, car material/reflection systems, tyre deformation/thermal simulation, suspension kinematics/compliance, aero and brake thermal models, and a fixed-step 500 Hz vehicle solver. Its physics documentation separates real-car telemetry from reference-data and engineering-plausibility checks.

The audit also confirmed mobile-specific limits: the phone car-body texture budget is 96 MiB with automatic downscaling, and the High preset is not desktop Ultra/WebGPU. The current High Fidelity profile therefore selects a demanding existing mobile-compatible path; it does not create new shaders, textures, car geometry, circuits or physics features.

## Next actual engine work

A writable engine fork plus a controlled staging deployment is the prerequisite for engine commits to reach the running game. The immediate content target is one fully audited reference car (exterior, cockpit, wheels, underbody and engine bay where applicable) plus one complete circuit, with before/after visual captures, GPU/memory profiling and physics regression checks. The full phase gates are documented in the implementation plan.

**Not completed:** the 1,000 requirements have not all been implemented. The initial engine fork, detailed LC-GT3 cockpit/engine-bay source, cast-aluminium PBR generator and Blender GLB/render pipeline are committed and the generated preview has been visually reviewed. A complete new circuit pack, broader renderer/shader overhaul, physics recalibration, deployment to a staging runtime and Android device test are still outstanding.


## Engine-source batch now committed

The connected engine batch is committed at `61fcb99c5764192e5d59a3a0afd8126c5ca5311d`:

- the existing Medium touch-device graphics default is preserved; the Android hub's High Fidelity profile remains an explicit user-selected setting;
- detailed LC-GT3 cockpit and steering wheel wired into `scripts/cars/build_lc_gt3_body.py`;
- original static front-mid engine/cooling assembly in `scripts/cars/lc_gt3_v2/lc_gt3_engine_bay.py`;
- generated cast-aluminium PBR colour, normal and ORM maps through `make_lc_gt3_textures.py` and `lc_gt3_materials.py`.

The renderer governor remains enabled and physics code/parameters were not changed. The Blender GLB build and external front/rear concept render have passed; the model has not yet been loaded into the hosted game. Android device profiling and staging deployment remain outstanding. This is the first implemented vertical slice, not the completed 1,000-feature overhaul.
