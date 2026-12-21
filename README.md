# LibreCorsa Mobile

An Android-focused adaptation of the open-source LibreCorsa racing simulator.

> **Integration status:** upstream engine source is pinned as a Git submodule. Android-native integration and APK builds are not yet implemented or verified.

## Upstream engine

- Source: https://github.com/librecorsa/librecorsa
- Pinned revision: `0c8c1a1dbcf54fecdc40cc320063a0e1526a0b3b`
- Engine stack: TypeScript, Three.js, WebGL2 and browser APIs
- License: AGPL-3.0-or-later, with upstream additional terms

The upstream project includes an Android Trusted Web Activity (TWA) wrapper. It launches the hosted game at `https://librecorsa.org/play`; it does **not** bundle the complete simulator engine as a native Android library. This repository links the actual upstream source and will adapt its web runtime for Android rather than pretending a native port already exists.

## Clone

```sh
git clone --recurse-submodules https://github.com/worstpossibleuserlol/LibreCorsa-Mobile.git
cd LibreCorsa-Mobile
```

For an existing clone:

```sh
git submodule update --init --recursive
```

## Layout

- `engine/librecorsa/` — upstream simulator source, pinned to a known commit
- `docs/UPSTREAM-INTEGRATION.md` — integration architecture, Android constraints and license obligations
- `docs/MOBILE-CONTROLS.md` — verified upstream touch-input architecture and Android control acceptance checks
- `LICENSES/LibreCorsa-LICENSE` — upstream AGPL license text

## Required notices

Preserve upstream copyright, license, credits and the **Powered by LibreCorsa** notice in the About/Credits/legal screen. The LibreCorsa name and logos are trademarks and are not granted by the code license. A player-facing fork must be renamed and follow the upstream trademark policy. See [ADDITIONAL-TERMS.md](https://github.com/librecorsa/librecorsa/blob/main/ADDITIONAL-TERMS.md) and [TRADEMARK.md](https://github.com/librecorsa/librecorsa/blob/main/TRADEMARK.md).

No APK, Android runtime test, or native-engine integration is claimed by this source-linking commit.
