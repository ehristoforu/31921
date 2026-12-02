# Netless

Single Android client shell for all protocol cores present in `examples/`,
with Material 3 black-and-white UI, profile storage and a VPS deploy seam.

## What this is

A host application with:

- a catalog of all 12 vendored cores (`TransportCatalog.kt`);
- full source trees in `vendor/` copied from `examples/`;
- a runtime adapter registry (`TransportAdapter.kt`);
- inert connection profiles (`Profile.kt`);
- an SSH deploy seam (`SshDeploy.kt`);
- a Jetpack Compose Material 3 monochrome UI;
- unit tests and GitHub Actions CI that runs tests and builds a debug APK.

## What is not done

The network cores are **not compiled into this app**. Their full sources are
vendored in `vendor/`, but they are separate applications written in Rust, Go,
Kotlin and Swift, and most ship no reusable library artifact. Every adapter therefore
reports `available = false` and `connect()` fails explicitly instead of
pretending a tunnel is up. Linking a core means adding a `TransportAdapter`
implementation backed by that core's native library; this is the integration
seam, not a finished tunnel.

Rewriting all cores natively in one language is not a task completable in one
change: `webrtc-rs`, olcRTC, sing-box/Xray, netstack-smoltcp and the TURN call
cores are independent multi-year codebases with incompatible licences
(PolyForm Noncommercial, GPLv3, MIT/Apache). They are referenced here, not
copied.

## Layout

```
app/src/main/java/com/netless/app/
  MainActivity.kt
  transport/TransportCatalog.kt   all local cores, one registry
  core/TransportAdapter.kt        runtime seam for a linked core
  data/Profile.kt                 inert profile store
  deploy/SshDeploy.kt             VPS deploy seam
  ui/theme/Theme.kt               monochrome Material 3
  ui/screens/MainScreen.kt        catalog, profiles, deploy
app/src/test/...                   unit tests (no Android device needed)
.github/workflows/android.yml      tests + debug APK build
vendor/                            full upstream sources (no .git/binaries)
examples/                          original local copies
NOTICE.md                          vendored source licences
```

## CI

`.github/workflows/android.yml` runs on push, pull request and manually:

1. `./gradlew testDebugUnitTest`
2. `./gradlew assembleDebug`
3. uploads the APK as an artifact.

No local build or lint was run while producing this repository.

## Licence

This shell is original code. The `examples/` trees keep their own licences;
check them before redistributing a linked core.
