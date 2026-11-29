# nNad maintenance v1

Base: KotatsuApp/Kotatsu 34f6e5232bf7f0bcdf8f3fbddb986697518e82a4 (9.4.1).
Parser: glitch-228/kaisoku-parsers b63e4bcdeed8b3ec48bad9a1b3248dd39ff213e9.

Backports from AppFuton/Futon: 21f5cc9d287e, 6376811a73a1, 96aacf3a3e73, acb4e67569bd, af2688f02b32, bb6eb67bfe3a, bcb45d0edc36.
Backports from Kotatsu-Redo/Kotatsu-Redo: 8fa6ad0771fa, ddc4be1f17e6.

Application ID changed; Kotlin namespace preserved to avoid changing parser API package names. Sync provider and account identifiers isolated. Original upstream workflows preserved outside the active workflow directory to prevent unrelated automation. Release APKs are unsigned, split for ARM 32-bit and ARM 64-bit.

Parser WebView network interception is not integrated; sources requiring it may not function. Other upstream issues remain open. No local build or device test performed.

Original GPL-3.0 license retained.

## v2

- Fixed missing sdkmanager in CI using Android SDK setup action.
- Upgraded toolchain and 29 dependency entries with pinned versions. Android 6/API 23 remains supported: WebKit 1.15.0, WorkManager 2.11.2, Biometric alpha07. Conscrypt retained due to upstream crash warning. Compile SDK 37; target SDK unchanged.
- Ordered asynchronous history writes, rejected stale/invalid reader page callbacks, corrected double-page invalid positions and updated stored chapter counts when reading progress is recalculated. Addresses aspects of upstream #1589, #1580 and reading-progress race; runtime verification still required.

## v3

- Corrected Android SDK package identifier from platforms;android-37 to platforms;android-37.0, verified against Google SDK repository metadata.

## v4

- Enabled AGP resource value generation to preserve the existing Telegram backup token resource and fix release configuration.

## v5

- Removed the obsolete transitive Kotlin Android Extensions runtime from dependency resolution; modern Parcelize runtime supplies the overlapping classes.

## v6

- Fixed Kotlin 2.4 compilation errors in five classes: atomic source backup restoration without nonexistent merge flag, explicit SQL argument array types, Biometric alpha07 default cancellation API, and required Webtoon image child nullability.

## v7

- Enabled non-final Android resource IDs required by AGP optimized R8 resource shrinking. Preserves minification and resource shrinking.

## v8

- Migrated native library extraction to AGP packagingOptions.jniLibs.useLegacyPackaging, preserving existing extraction behavior.

## v9

- Replaced Kaisoku Parsers with the actively maintained Kotatsu-Redo library at 8e4b04f3df (2026-11-23), using the same JitPack coordinates as Futon and Kotatsu-Redo.
- Adapted the app to the new ParserMangaSource and ParsersBundle contracts, keeping bundled parsers only and preserving source-name based persistence. No remote executable bundle loading added.
- Upstream Voratoon now uses the browse HTML payload instead of the removed proxy API. Ikiru upstream still uses the retired API; a separate parser repair is required.
