# Mobile controls audit

## Existing upstream implementation

The pinned LibreCorsa revision already contains a complete touch-input path. Do not replace it with a parallel control layer.

Verified upstream files at `0c8c1a1dbcf54fecdc40cc320063a0e1526a0b3b`:

- `src/components/hud/TouchControls.tsx` — on-screen driving HUD and pointer/multi-touch handling.
- `src/lib/input/touch-input.ts` — shared per-frame input state consumed by the simulation.
- `src/lib/input/touch-layout.ts` — safe-area-aware placement and sizing calculations.
- `src/lib/input/tilt-steer.ts` — device-orientation steering calculations.
- `src/lib/touch-ui.ts` — short-landscape touch layout detection.
- `src/components/LibreCorsaSimulator.tsx` — simulator integration imports the touch input and touch-device detection.

The touch HUD supports analogue steering, a virtual steering wheel, digital left/right steering, throttle and brake pedals/buttons, tilt steering, multi-touch holds, camera cycling, pause, and additional car/gearbox actions depending on the active vehicle and settings. The touch input module exposes live steering, throttle and brake values plus one-shot actions to the game loop.

## Mobile adaptation order

1. Keep the existing touch-input singleton and game-loop consumer as the source of truth.
2. Verify the overlay is mounted during an actual drive on a coarse-pointer device.
3. Verify simultaneous steering + throttle, steering + brake, and throttle + brake with separate pointer IDs.
4. Verify pointer cancellation, app background/resume, orientation changes, safe-area insets, and control release when a finger leaves the screen.
5. Verify tilt permission and fallback behavior; never require motion permission to use on-screen steering.
6. Check control placement on narrow landscape phones and tablets, and preserve the existing touch-layout settings.
7. Only after the above passes, add mobile-specific refinements or new control options.

## Acceptance checks

- [ ] Steering, throttle and brake affect the actual simulator inputs, not just HUD animation.
- [ ] Multi-touch can hold two or more controls at once without one pointer releasing another.
- [ ] Every control returns to neutral after pointer-up, pointer-cancel, focus loss or app pause.
- [ ] No control overlaps the speed/telemetry HUD, notch or system gesture area.
- [ ] Touch targets remain usable at phone landscape dimensions.
- [ ] Camera and pause actions remain reachable while driving.
- [ ] Keyboard, gamepad and wheel input still work after touch changes.
- [ ] Run upstream typecheck, verification suite and UI checks after source changes.
- [ ] Test on a real Android device and record device/GPU, Android version and results.

## Current status

This repository currently links the upstream source as a submodule; it does not yet contain a separate Android app/runtime that mounts the simulator. The controls listed above are verified in the pinned upstream source, but they have **not** been built or tested as part of a LibreCorsa-Mobile APK. The next implementation step is to establish the mobile runtime/wrapper and then run the acceptance checks above before changing graphics settings.
