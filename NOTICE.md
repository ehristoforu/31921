# Vendored sources and licences

`vendor/` contains source trees copied from `examples/` (excluding `.git`,
build outputs, local SDK paths and binary artifacts). Each tree keeps its
original licence file.

| Directory | Licence |
|---|---|
| `vendor/MRTT` | PolyForm Noncommercial 1.0.0 |
| `vendor/csqtt` | PolyForm Noncommercial 1.0.0 |
| `vendor/proxy-turn-vk-android` | GPLv3 |
| `vendor/RawlineMobile` | GPLv3 |
| `vendor/WireTurn` | GPLv3 |
| `vendor/OpenFlux` | GPLv3 |
| `vendor/OpenFluxAndroid` | GPLv3 |
| `vendor/olcrtc` | WTFPL 2.0 |
| `vendor/olcbox` | MIT |
| `vendor/primp` | MIT |
| `vendor/webrtc` | MIT / Apache-2.0 |
| `vendor/netstack-smoltcp` | MIT / Apache-2.0 |

The Netless shell itself is separate code. Vendoring does not mean the cores
are linked into the APK. Linking a GPLv3 core into this app has licence
consequences; linking a PolyForm Noncommercial core restricts commercial use.
Check the specific licence before distributing a build that contains a core.
