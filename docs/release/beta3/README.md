# PikoNest 0.1.0-beta.3

4 December 2026 · Android ARM64 · lab 0.0.97 · version code 97

Choose a PICO-8 game in Beacon or Retroid Launcher to play it in PikoNest. Exiting the game returns you to the selected cartridge. The [launcher guide](../../launchers/README.md) includes settings and examples for five frontends.

Install the APK over your existing PikoNest installation. For a first install, supply your purchased Raspberry Pi ARM64 PICO-8 ZIP. The release includes the separate corresponding-source archive for the runtime adapter. [Download checksums](SHA256SUMS).

## Retroid Pocket Classic checks

The signed release APK updated beta 2 in place on Android 14. The installed base APK and the release file had the same SHA-256. The following runs used the existing launcher profiles and configured official PICO-8 0.2.7.

| Frontend | Game and handoff | Observed exit |
| --- | --- | --- |
| Retroid Launcher β1.16-2025-0618-1139 | Little-Lights.p8, VIEW with a document URI, text handoff to the integrated runtime. [Game](retroid-game.png) | Ctrl+Q returned to the selected Little-Lights card. [Return](retroid-return.png) |
| Beacon 1.8.10 | Little-Lights.p8.png, VIEW with a document URI, PNG handoff to the integrated runtime. [Game](beacon-game.png) | Ctrl+Q returned to Little-Lights (png). [Return](beacon-return.png) |

The app verified 357 files in a private backup before the update. A second backup after both frontend runs retained every entry. All 59 project files, five library files and 15 original Games files matched byte-for-byte. Runtime activity and folder preferences changed during the checks.

## Build and remaining coverage

The release reused the host bytecode tested for lab 0.0.97. Comparing the two APKs found differences only in the manifest and signature records. The local run covered 95 core suites. The release passed APK signature verification, 16 KiB alignment, the 263-entry Godot asset check and the strict dependency inventory (80 binary matches and two reviewed components). The support-source archive matches beta 2 byte-for-byte.

The [earlier emulator checks](../../launchers/CHECKS.md) covered handoff into setup, cancellation and input errors. Completing setup after Android kills the process in the ZIP picker remains open. This release session covered the configured runtime on one handheld. Daijishō, Pegasus, ES-DE, the alternative Beacon raw-path command, additional providers and save persistence across repeated external play still need device checks. Physical controls and sound were confirmed by the owner on beta 2.
