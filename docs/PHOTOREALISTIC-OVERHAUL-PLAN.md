# LibreCorsa Mobile — photorealistic overhaul implementation plan

## Purpose

This document turns the supplied [1,000-item photorealistic racing-game checklist](PHOTOREALISTIC-OVERHAUL-1000.md) into an implementation sequence for the existing LibreCorsa engine. It is a development backlog, not a claim that all 1,000 requirements are already implemented.

The target is a demanding, visually rich racing simulator with realistic cars, cockpit and engine-bay detail, convincing circuits and road environments, high-fidelity weather and lighting, measurable vehicle dynamics, full race systems, and a polished motorsport hub inspired by the presentation quality of modern racing games. The design must remain original: no copied Forza Horizon logos, proprietary artwork, licensed car models, audio, or exact screen layouts.

## Rules that govern every change

1. Work in the existing LibreCorsa engine and Android integration. Do not build a disconnected replacement.
2. Inspect the pinned source and its actual APIs before editing. A toggle is not a feature unless it changes the renderer, simulation, assets, or game flow.
3. Use original or properly licensed vehicle models, track models, textures, audio, fonts, and branding. Record source, author, license, and attribution.
4. Keep simulation and rendering independent. A quality setting must not change vehicle physics or lap validity.
5. Treat physics changes as engineering work: state parameter provenance, run deterministic tests, compare telemetry, and show before/after results.
6. Profile the actual Android WebView on physical devices. A desktop browser build is not proof of Android performance.
7. Do not call the result photorealistic until the real in-game result has been inspected and measured.

## Architecture and deployment status

The Android app is an online WebView client and still loads `https://librecorsa.org/play`. The writable engine fork now exists at `https://github.com/worstpossibleuserlol/librecorsa`; `engine/librecorsa` is pinned to `61fcb99c5764192e5d59a3a0afd8126c5ca5311d` on `mobile-photoreal-overhaul`.

The first engine-source batch is committed and proposed in [engine PR #1](https://github.com/worstpossibleuserlol/librecorsa/pull/1). It preserves the existing Medium touch-device default and integrates the detailed LC-GT3 cockpit, static engine/cooling geometry and a cast-aluminium PBR material pipeline into the reference-car build scripts. Blender CI now generates the GLB and front/rear concept render; a radiator placement issue found in the first render has been corrected.

The remaining blocker is deployment and asset verification:
- The Android app still loads the official hosted simulator. Source changes in the fork do not affect the live Android app until a controlled staging build is deployed and the WebView URL is deliberately changed.
- The reference-car GLB has been generated with Blender and the exterior front/rear renders reviewed. The revised GLB has not yet been deployed or loaded in the hosted game.
- No separately hosted production car or track asset has been replaced.
- Physics parameters were intentionally not changed in this first visual/asset pass.
- The 1,000-item list remains a backlog; this commit does not implement all requirements.
The upstream source is AGPL-3.0-or-later with additional terms at the audited revision. Preserve required notices and audit each hosted asset separately; the code license does not automatically license all cars, circuits, sounds, or branding.

## Verified foundation in the pinned upstream source

These are source-level findings at the pinned engine revision. They establish that substantial systems already exist; they do not prove that every car, track, or deployed website uses every capability.

| Area | Existing source foundation | What the overhaul still needs |
|---|---|---|
| Renderer and materials | Three.js/WebGL2 renderer; car material systems; surface detail and material scanning | Audit material coverage per car/track; fill missing maps; verify the actual mobile render |
| Lighting and shadows | Physical sky, soft sun shadows, contact shadows, car shadow systems, circuit night lights | Per-scene quality audit, stability tests, better asset-specific contact detail |
| Ambient occlusion and reflections | Screen-space AO and car reflection-probe/mirror systems | Verify artifacts, coverage, quality on Mali GPUs, and car-by-car reflection results |
| Weather and atmosphere | Physical sky and volumetric cloud path; rain and rain-on-glass effects; dynamic session weather and time-of-day choices | More complete track/weather interactions, spray and puddle validation, transitions and Android tests |
| Track surfaces | Surface texture assets and ground/detail rendering systems | Larger audited material library, varied wear/deposits, surface-specific grip mapping and new licensed track assets |
| Car exteriors/interiors | Car material/lighting/render pipelines; cockpit and driver-rendering code; LC GT3 procedural cockpit/model scripts and material textures | Per-car geometry audit, better cockpit fidelity, engine-bay and underbody models where the source vehicle supports them, material/texture completeness |
| Wheels and tyres | Tyre shape/deformation/look, tyre sidewall and contact-shadow rendering, thermal/wear simulation | Validate visual state against physics state for every tyre compound and camera |
| Vehicle dynamics | Fixed-step 500 Hz vehicle simulation, substepped tyre/suspension work, brush tyre model, suspension kinematics/compliance, aero and brake thermal systems | Calibrate each vehicle against documented sources and tests; close gaps in damage, service, and per-car behaviour |
| Powertrain and sound | Granular engine model and engine-sound asset/build tooling | Verify per-car audio coverage, cabin/exterior mix, drivetrain transients, and thermal/mechanical failure behaviour |
| Race systems and AI | Race, pit, weather, opponent and adaptive-AI modules | Validate complete event rules, incidents, pit strategy, opponent behaviour and replay determinism |
| Cameras and HUD | Multiple camera/render modules and a configurable HUD/settings system | Mobile-safe layouts, camera-specific quality checks, photo/replay workflows |
| Mobile memory/performance | Device-aware quality, adaptive-quality governor, and a 96 MiB phone car-body texture budget | Profile target Android hardware; decide any budget change from measured GPU memory and sustained frame time—not from source texture size alone |

### Relevant source paths

- Rendering: `src/lib/render/physical-sky.ts`, `soft-sun-shadow.ts`, `contact-shadow.ts`, `screen-ao.ts`, `car-materials.ts`, `car-ext-materials.ts`, `rain-fx.ts`, `rain-glass-gpu.ts`, `tyre-deformation.ts`, `car-texture-budget.ts`.
- Vehicle dynamics: `src/lib/sim/f12026-car/VehiclePhysics.ts`, `brush-tyre.ts`, `suspension-compliance.ts`, `src/lib/sim/suspension-kinematics.ts`, `src/lib/sim/brake-physics.ts`, `src/lib/sim/weather.ts`.
- Car detail pipeline: `scripts/cars/lc_gt3_v2/lc_gt3_cockpit.py`, `scripts/cars/lc_gt3_v2/lc_gt3_materials.py`, and `scripts/cars/lc_gt3_v2/textures/`.
- Validation: `docs/physics/README.md`, `scripts/verify/`, and `scripts/physics/`.

The upstream physics report distinguishes real-car telemetry comparisons from reference-data and engineering-plausibility checks. Keep that distinction in all future claims. A single reference comparison is not proof that every car is physically exact.

## Implementation sequence

### Phase 0 — make the engine editable and deployable

- Create or designate a writable engine fork under an account/organization authorized to maintain it.
- Preserve upstream history, licenses, additional terms, attribution, and trademark requirements.
- Point this Android repository's submodule at the fork and pin an explicit commit.
- Establish a staging deployment of that fork. Change the WebView target only after the staging build is live and verified.
- Record the exact deployed commit in the Android app and build diagnostics.

**Exit gate:** a change to the fork can be deployed to staging and is the version actually loaded by the Android app.

### Phase 1 — establish visual and physics baselines

- Pick one reference car and one reference circuit as the vertical slice.
- Capture repeatable exterior, cockpit, wheel, engine-bay (when modeled), trackside, wet, night, and replay views.
- Record renderer preset, resolution, GPU, frame-time percentiles, memory, thermal state and device/browser versions.
- Run baseline physics/telemetry verification before changing any vehicle parameter.
- Add visual regression captures and deterministic physics checks to the fork's CI.

**Exit gate:** before/after comparisons are reproducible and rendering changes cannot alter simulation results.

### Phase 2 — one complete reference car

- Audit the car's exterior, cockpit, driver, glass, lamps, wheels, brakes, tyres, suspension visibility, underbody and engine bay.
- Create original/licensed geometry and complete PBR texture sets (albedo/base colour, normal, roughness, metallic/ORM, AO where useful).
- Correct UVs, texel density, material naming, panel gaps, seams, decals and transparent surfaces.
- Add LODs and mobile-appropriate texture variants without destroying close-up detail.
- Connect visual wear/heat/dirt states to the real simulation state where supported; do not fake them with static overlays.
- Verify cockpit visibility, seat position, steering wheel, dashboard displays, mirrors and camera clipping.

**Exit gate:** the reference car passes exterior/cockpit close-up review and memory/performance budgets on target Android hardware.

### Phase 3 — one complete reference circuit and environment

- Audit track topology, road mesh, kerbs, markings, runoff, pit lane and collision boundaries.
- Build a source-attributed PBR surface library for asphalt, concrete, rubber, paint, gravel, grass, metal and glass.
- Add trackside structures, vegetation, terrain transitions, distant vistas and night lighting with correct scale and LOD.
- Verify dry/wet transitions, standing water, spray, reflections, shadows and surface grip mapping.
- Ensure visual bumps and kerbs correspond to collision and suspension behaviour.

**Exit gate:** the reference circuit passes day/night, dry/wet, close/far and collision tests.

### Phase 4 — physics, weather and race depth

- Calibrate mass/inertia, weight transfer, suspension, tyres, aero, powertrain and brakes one vehicle at a time.
- Add tests for tyre temperature, pressure, wear, slip, combined grip, wet surfaces and brake temperatures.
- Extend damage and repair only where the simulation has reliable consequences and reset behaviour.
- Validate race starts, flags, penalties, pit stops, qualifying, AI traffic and finishes with deterministic scenarios.
- Add real telemetry comparisons when a licensed and documented dataset exists. Label estimated values honestly.

**Exit gate:** physics tests and telemetry reports pass independently of renderer quality.

### Phase 5 — complete mobile presentation

- Finish the original motorsport driver hub, garage, circuit selection, customization and photo/replay entry points.
- Ensure controls, pause/resume, safe areas, screen rotation, audio focus and lifecycle are robust on Android.
- Keep the demanding High visual profile as the target, but document the actual preset's mobile-specific limits.
- Test sustained sessions for frame pacing, heat, crashes, memory pressure and WebView recovery.
- Do not build or publish an APK until the user explicitly asks for that build step.

**Exit gate:** full Android session acceptance tests pass on representative target devices, including the user's recommended-tier device.

## Priority order for actual code changes

1. Engine fork + staging deployment (without this, changes will not reach the game players see).
2. Single-car visual vertical slice, including cockpit and a properly modeled engine bay where applicable.
3. Single-circuit PBR/environment vertical slice.
4. Renderer quality and mobile memory/performance work based on measurements.
5. Vehicle physics calibration and test coverage.
6. Race systems, customization, audio and broader asset coverage.
7. Expand from the reference car/circuit to the full catalogue and complete every checklist line.

## Completion tracking

Every checklist line must eventually have:
- an implementation commit or a clear reason it is not applicable;
- its real source path or asset identifier;
- its asset license/attribution when applicable;
- an automated or documented acceptance test;
- a status of `not started`, `in progress`, `verified`, or `not applicable`.

Do not mark a whole category complete because one subsystem file exists. Do not label the game photorealistic based on the launcher artwork or a graphics preset. The final claim requires verified in-game captures and Android measurements.


## Current implementation checkpoint — first connected engine batch

Fork commit: `61fcb99c5764192e5d59a3a0afd8126c5ca5311d`.

Implemented in source:
- the existing Medium touch-device graphics default is preserved; a separate High Fidelity launcher profile is user-selectable;
- detailed LC-GT3 cockpit and steering wheel integrated into the real GLB builder;
- original static front-mid engine and cooling package integrated into the BODY export;
- cast-aluminium PBR colour/normal/ORM map generation and material registration;
- regression checks for the mobile graphics profile.

Verified by CI on engine commit `61fcb99c5764192e5d59a3a0afd8126c5ca5311d`:
- targeted LC-GT3 integration/PBR checks, deterministic texture generation, Python compilation and TypeScript typecheck passed;
- Blender 4.5.18 generated the GLB and front/rear comparison; the exported PBR report has no missing required maps;
- visual review found and corrected the radiator being ahead of the front fascia; the corrected render shows the nose grille unobstructed;
- the Android branch now pins this exact engine commit as its `engine/librecorsa` submodule.

Still pending:
- the full simulator verification and static web build in [engine CI run 50753278631](https://github.com/worstpossibleuserlol/librecorsa/actions/runs/50753278631);
- in-game visual review after the fork is deployed; no vehicle physics constants were changed in this pass;
- Android WebView/GPU/thermal testing on real hardware;
- a controlled staging deployment. The current deployment workflow targets production only.

Next step: finish the full simulator/static-site CI, establish a separate staging target and credentials, deploy the fork there, and change the Android WebView origin only after the staging runtime and asset URLs are verified.
