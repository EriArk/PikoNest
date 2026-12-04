# External frontend checks, 4 December 2026

**Later on 4 December:** the owner freed the handheld. [Beta 3 device results](../release/beta3/README.md) cover the exact public APK, two real frontends and preservation. The emulator record below identifies the earlier builds.

[Issue 20](https://github.com/EriArk/PikoNest/issues/20) builds on the existing external Android entry. L03 and ACC-07 remain partial. The owner reserved the Retroid for another process. Before that instruction, a read-only inventory identified the installed beta 2 (code 96). All installations and app interactions in this batch used an isolated emulator.

## Local build

The final development APK is PikoNest-0.0.97.apk, code 97, 52,110,545 bytes. SHA-256 is a2a3b930b293f2a10e83098b713da66dc1d88721158c44e8d3e9ce5f9e5e0735. The package and signing certificate match beta 2. The single launcher icon, exported singleTask LaunchActivity with its own task affinity, target 28/min 26 and existing provider authorities were checked in the integrated manifest. APK signature, native alignment and the 263-entry Godot asset inventory passed. Build inputs used Android Platform 34 and D8 from Build Tools 36. The reviewed native/runtime payload is the same as beta 2. Published beta-2 artifacts retain their release identity.

## What ran

| Check | Result |
| --- | --- |
| Portable build | All 95 Java suites passed, including standalone PNG parsing, safe internal/SD path mapping, sibling includes, multicart file sets, session guards and backup/recovery. The new suite exercised setup snapshots for text, PNG and prepared file sets, stale tickets, cancellation, truncation and one-use consumption. |
| Android entry parser | FrontendIntentTest ran on Android 11 x86_64 against the intermediate host dex. VIEW, MAIN, SEND, URI precedence, Unicode/encoded paths, missing input and unsupported actions behaved as expected. |
| Update | Installed the signed beta 2 on a fresh test AVD, then upgraded in place to intermediate 0.0.97 (d3e2bf29954b4147a450f27f5a94a27de8c4d6f8edf46040444b68021f3a6669). No owner data or physical handheld was used for this installation. |
| Actual URI handoff on the emulator | A separate synthetic caller with a private read-only provider sent an encoded Unicode/space document name by VIEW (text) and SEND/EXTRA_STREAM (PNG). Each valid game reached Runtime setup. Back returned to that caller. A malformed text cart, unrelated PNG and missing read grant stayed at the external entry and Back returned to the caller. Normal MainActivity entry reached first-run setup on the empty installation. |
| Interrupted setup | While the system ZIP picker was foreground, the host process exited under am kill. The successful ZIP-selection → preparation → exact pending game journey was **not observed**. The AVD terminated during this experiment. Smaller replacement AVDs reached their container memory limit. |
| Final source | Added handling for overlapping cancel/new-intent delivery, a stale return callback, and legacy explicit intents with only a rom extra. Recompiled the affected Android classes, rebuilt and signed the APK. Comparison with the previous local build verified that only the host dex and signing data changed. Android lifecycle checks on this final hash are pending. |
| Frontend examples | Parsed the ES-DE XML and Daijishō JSON, checked the Android component, command placeholders and extension matches. These did not exercise frontend discovery/import. See the [per-launcher table](README.md). |

The [synthetic caller and parser checks](../../experiments/frontend-check/README.md) are separate from real frontend acceptance. No new third-party launcher or official-runtime gameplay result is claimed in this batch. The earlier [lab two-launcher checks](../design/android-external-24/README.md) and [beta-2 VIEW/gameplay checks](../release/beta2/DEVICE_ACCEPTANCE.md) identify their own builds.

## Next device session

Use a private backup and update in place. On an isolated test installation, launch a game before setup, cancel once, then complete setup. Repeat with process loss while the ZIP picker is open. Verify exactly one launch of the selected game and no residual launch after cancelling. Keep the owner installation configured.

Start with the existing Beacon and Retroid profiles on ARM64. For each installed frontend record its package/version, APK hash, action/data type and origin task. Test cold text and warm PNG, repeat, Home/resume and exit to the selected game. Test a second request during active Play, Workshop/Test and external sessions. Check the original game hashes, project list and a visible cartdata save before and after relaunch. Use a single cart separately from an include and a literal multicart pair in the authorized Games directory. Test a granted SD document, a revoked document and a missing sibling. Finish with Play and Workshop/Test return checks. Then check Daijishō, Pegasus and ES-DE where installed. Track broader hardware under issue 13 and identifier migration under issue 16.
