# Play cartridges from an Android frontend

Select a local game in your frontend to open it directly in official PICO-8. The one-APK build and the existing host lab declare the same external component. Install PikoNest and prepare your purchased Raspberry Pi ARM64 runtime. Lab 0.0.97 can also take you through preparation when you first launch a game. Use **Exit game** to return.

| Frontend | Configuration | PikoNest gameplay and return evidence |
| --- | --- | --- |
| ES-DE | Merge the emulator entry from [es_find_rules.xml](es-de/es_find_rules.xml) into the rules in your chosen ES-DE data directory under custom_systems. Merge the PikoNest command into your current pico8 system, keeping its other commands and extension list. [es_systems.xml](es-de/es_systems.xml) supplies a standalone definition for a new system. Restart ES-DE and select PikoNest. | Configuration example. Real ES-DE acceptance pending. |
| Daijishō | Import [PikoNest.json](daijisho/PikoNest.json) through Settings → Library → Import platform. Add your cartridge directory under Paths, sync and select the PikoNest player. | Configuration example. Real Daijishō acceptance pending. |
| Pegasus | Put [metadata.pegasus.txt](pegasus/metadata.pegasus.txt) beside your games or merge its collection into your existing metadata. Add the directory in settings. | Configuration example. Real Pegasus acceptance pending. |
| Beacon | Create a Custom platform, choose PikoNest and the ROM directory, use Standard file handling and enable custom launch. Use the command below. Existing working profiles can keep their file_uri placeholder. | Beacon 1.8.10 opened a PNG cart via a document URI on beta 3 and returned to the selected card. The alternative file_path command still needs a device check. [Evidence](../release/beta3/README.md). |
| Retroid Launcher | Set package to art.pikoos.runtimelab, activity to art.pikoos.runtimelab.LaunchActivity and action to android.intent.action.VIEW. Leave data type and data path type empty. Add the string extra rom with value {file.path}, suffixes p8 and png, and sync. Choose Safely Open. Select the same Games tree in PikoNest. | Retroid Launcher β1.16-2025-0618-1139 opened a text cart on beta 3 and returned to the selected card. [Evidence](../release/beta3/README.md). |

Beacon custom command (Standard handling):

```text
am start -n art.pikoos.runtimelab/art.pikoos.runtimelab.LaunchActivity -a android.intent.action.VIEW -d {file_path} --grant-read-uri-permission
```

Use a folder of .p8 and .p8.png games. Some frontends filter by final suffix and also display ordinary PNG artwork. PikoNest checks the display name and game data. Turn off any kill-before-launch setting. [Historical Beacon/Retroid evidence](../design/android-external-24/README.md) and [reference audit](REFERENCE.md).

## Android contract

Send an explicit android.intent.action.VIEW to the component above. Put the readable content URI in Intent.data and grant FLAG_GRANT_READ_URI_PERMISSION. Android handles encoded spaces and Unicode. SEND with a single Uri in EXTRA_STREAM and MAIN with game data are also supported. A local file URI or a VIEW/MAIN rom extra containing an absolute internal or SD-card path maps into the user's previously connected Games document tree. A raw path grants no permissions. The explicit activity has no image intent filter.

A single cart can come from a read-only provider. Text carts with supported sibling includes or literal load/reload calls need matching documents under the authorized Games tree. Provider aliases with unrelated document IDs may require choosing the game from that tree. Binary PNG companion discovery, arbitrary Lua paths and writable companion operations have no general resolver. The original files stay with their provider. Play uses a private snapshot and the usual runtime home for cartdata. Repeated requests do not import Workshop projects.

While another session owns the runtime snapshot, finish that game before choosing a replacement. The external task finishes on exit or Back and Android chooses the preceding task. Caller task flags and Android task history affect which screen reappears. Play and Workshop continue to use their own return destinations.

## Developer smoke check

With the Games folder already connected and containing this fixture:

```sh
adb shell am start -n art.pikoos.runtimelab/.LaunchActivity -a android.intent.action.VIEW -d file:///sdcard/Documents/PIKOOS/Games/Little-Lights.p8
```

A provider test must use a URI readable by the sending app. A shell command alone cannot manufacture a provider grant. [Issue 20 checks and device handoff](CHECKS.md).
