# Upstream engine integration

## What is being integrated

The source at [librecorsa/librecorsa](https://github.com/librecorsa/librecorsa) is the actual simulator engine. Its current architecture is a browser application built with TypeScript, React/Next.js and Three.js/WebGL2. The simulation includes a 500 Hz fixed-step vehicle model, 6-DOF chassis dynamics, tyre thermal/wear modelling, suspension geometry, aerodynamics and weather.

The source is linked at `engine/librecorsa` as a Git submodule pinned to commit `0c8c1a1dbcf54fecdc40cc320063a0e1526a0b3b`. Pinning makes builds reproducible and avoids silently tracking upstream changes.

## Android reality check

The upstream Android app is a Trusted Web Activity (TWA) wrapper. It opens the hosted `https://librecorsa.org/play` page in Chrome's fullscreen TWA mode (Android 7+; Chrome required). It is not a native Android port and does not currently bundle all hosted cars, tracks or game content.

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
