# Upstream engine integration

## What is being integrated

The canonical simulator is [librecorsa/librecorsa](https://github.com/librecorsa/librecorsa), a browser application built with TypeScript, React/Next.js and Three.js/WebGL2. Its simulation includes a 500 Hz fixed-step vehicle model, 6-DOF chassis dynamics, tyre thermal/wear modelling, suspension geometry, aerodynamics and weather.

A writable project fork now lives at [worstpossibleuserlol/librecorsa](https://github.com/worstpossibleuserlol/librecorsa). The Android repository's `engine/librecorsa` submodule is pinned to fork commit `61fcb99c5764192e5d59a3a0afd8126c5ca5311d` on `mobile-photoreal-overhaul`. The initial source changes are proposed in [engine PR #1](https://github.com/worstpossibleuserlol/librecorsa/pull/1). Pinning the commit keeps the checkout reproducible; upstream changes do not silently enter the app.


## Android runtime and deployment status

LibreCorsa Mobile is currently a native Android WebView wrapper with a bundled driver hub. It still opens the official hosted `https://librecorsa.org/play` simulator. The app does not compile the TypeScript engine as a native library and does not currently bundle all hosted cars, tracks or game content.

The engine fork is source-controlled and pinned, but no staging deployment is configured yet. Changes to `engine/librecorsa` are **not** visible in the Android app until the fork is built/deployed to a controlled HTTPS origin and the WebView target is changed to that verified deployment.

A practical mobile adaptation should proceed in stages:

1. **Reproduce the upstream Android wrapper build** using the upstream `android/` Gradle project and its Bubblewrap/TWA configuration. Do not reuse the upstream package ID `org.librecorsa.app` for an independently distributed fork.
2. **Create a renamed app identity** (application ID, launcher label, icon, web origin and asset links) only after selecting a distinct product name and domain.
3. **Profile the real browser runtime** on target Android GPUs and devices. Confirm WebGL2, touch input, memory use, frame pacing and thermal behavior before changing rendering quality.
4. **Local/offline delivery:** audit the static export, dynamic content, hosted car/track assets, authentication and online services. A TWA that points to the upstream domain is not an offline/local engine bundle.
5. **Native integration only if justified:** isolate and document physics interfaces before attempting Kotlin/JNI or a native renderer. The TypeScript simulation cannot simply be imported as a native Android library.

## Build and verification policy

- Never claim an APK exists until Gradle actually builds it.
- Never claim a local/offline mode until assets and runtime dependencies are demonstrably bundled and tested without network access.
- Keep the upstream commit pin explicit; update it only after reviewing upstream changes and rerunning checks.
- Record device, Android version, GPU, build variant, test steps and results for every mobile performance claim.

## License and branding obligations

The upstream repository currently declares **AGPL-3.0-or-later** and supplies additional terms. The upstream states that code released before 15 November 2026 remains under its prior MIT license; later code is under AGPL with additional terms. Preserve the upstream license and copyright notices for all included code and verify the license of individual assets before bundling them.

The additional terms require a visible **Powered by LibreCorsa** notice in the About, Credits or legal notices screen when conveying the covered program or a work based on it, or making it available over a network. Keep that notice readable and link it to https://librecorsa.org.

The code license does not grant rights to the LibreCorsa name or logos. Before publishing a changed version to players, rename it, replace upstream branding, and follow the upstream trademark policy. Do not imply endorsement. Upstream also notes that some cars, circuits and sounds are hosted separately and are not included in the repository or covered by its code license; do not copy those assets without confirming their separate terms.

References:
- [Upstream README](https://github.com/librecorsa/librecorsa/blob/main/README.md)
- [Upstream Android/download notes](https://github.com/librecorsa/librecorsa/blob/main/docs/DOWNLOADS.md)
- [Additional terms](https://github.com/librecorsa/librecorsa/blob/main/ADDITIONAL-TERMS.md)
- [Trademark policy](https://github.com/librecorsa/librecorsa/blob/main/TRADEMARK.md)


## First fork implementation batch

At fork commit `61fcb99c5764192e5d59a3a0afd8126c5ca5311d`:

- The default touch-device graphics profile selects High, 110% render scale, driver body, sharpening, road-detail blur, live mirrors and all visible cars. The adaptive quality governor remains enabled with a 100% render-resolution floor; it may still step down other effects.
- The reference LC-GT3 builder now imports the detailed cockpit/steering-wheel generator, adds an original static engine/cooling assembly, and passes those assets through the existing PBR material and UV exporter.
- A tileable cast-aluminium base-colour, normal and ORM texture set is included.

This is an initial vertical slice, not completion of the 1,000-item backlog. The existing LC-GT3 panel system already animates its BONNET node to a 42-degree opening; the new engine components are static beneath it, with no animated internals or service simulation. Blender 4.5.18 now builds the reference-car GLB and a front/rear concept comparison. The first render exposed a radiator placed ahead of the fascia; the cooling pack was moved behind it and the corrected render shows the grille unobstructed. This is a review artifact, not a deployed production car.
