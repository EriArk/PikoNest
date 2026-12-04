# Android APK, device variety and external launch

For the current explicit external entry, download the [frontend profiles](launchers/README.md) and consult the [lab 0.0.97 checks](launchers/CHECKS.md).

2026-10-03. Owner-confirmed product requirements; implementation status below.

## Current delivery target

PikoNest is currently developed and delivered as an installable Android APK.
Retroid Pocket Classic is the available physical reference device. Linux handhelds
are occupied by the owner's TrainerOS development: Linux implementation/testing
is deferred, not an Android completion gate. Portable core and replaceable
runtime/storage/input boundaries remain required.

APK publication in GitHub Releases, including prereleases, requires the owner's
explicit confirmation of complete satisfaction and permission to release. Local
test builds, device updates and source commits are development work, not release
approval.

## Single-APK delivery requirement

Owner-confirmed 2026-10-07: one installable APK and one PikoNest launcher icon
must provide Play, Workshop, setup and runtime launch/return. A separately
installed runtime/helper APK is not an acceptable product prerequisite. Internal
activities, services or processes may remain separate behind the runtime port.
The official purchased PICO-8 runtime is still imported by the user, not bundled.

Before integration, Retroid inspection on 2026-10-07 found `art.pikoos.runtimelab` 0.0.69 and
`art.pikoos.runtimeexperiment` 1.6.6-pikoos.8 as separate launcher applications.
The 0.0.69 host targeted the latter: a real development dependency. `io.wip.pico8` is also
installed independently; do not assume it is disposable or part of the migration.

Lab 0.0.70 integrates the adapter in the main APK, with one launcher activity.
On Retroid, preparation, Play/Test/return and Home/resume passed with the old helper
disabled; 48 project/library files matched their backups. The independently
installed wrapper stayed untouched. Lab 0.0.71 adds a verified old-data merge,
cartdata retention, clean private installation and interrupted setup retry; full
factory-clean onboarding, frontend settings and boot/crash acceptance remain open. The owner approved interim target SDK 28; modern-target
execution is mandatory R10. See [the decision](SINGLE_APK.md) and
[evidence](showcase/0.0.71-en/README.md). Unknown/interrupted session recovery is part of
that package, not a reason to bypass the current session guard. Audit bundled
third-party components and distribution notices before shipping them. Existing
technical identifiers stay unchanged until the coordinated naming migration.
Retire obsolete development apps only after verified data transfer and successful
launch/return; hiding their icons does not satisfy the requirement.

Historical host 0.0.30 / Runtime Test 4 could prepare and launch an isolated runtime candidate
from the user's verified Raspberry Pi ZIP. Existing games still use the working
installation. The integrated path supersedes this two-app probe; see current evidence above.
See [setup](FIRST_RUN_SETUP.md) and [device evidence](design/android-runtime-probe-30/README.md).

## Adaptive handheld experience

The same app must accommodate square-ish, 4:3, 16:9 and wider displays, portrait
and landscape, different resolutions/densities and available window sizes.
Use available space to arrange panels, covers and contextual tools; preserve
readable pixel typography, visible focus and reachable primary actions.
Keep the game's square canvas proportional, with unused space or surrounding
controls as appropriate. Never stretch it to fill a different aspect ratio.

Controller actions remain semantic across D-pads, sticks, A/B label conventions,
shoulder-button availability and remapping. Provide reachable menu alternatives
for optional shortcuts. Test touch-enabled and controller-only workflows;
keyboard/mouse are optional. Android version, storage grants, chipset/GPU,
insets, suspend/resume and rotation are also validation dimensions.

Acceptance must cover Play, folders/setup, workshop, dialogs/errors and runtime
launch/return. Layout simulation on Retroid helps detect clipping and focus loss;
it does not prove hardware/runtime compatibility on other devices. Additional
physical Android devices can be validated when available. No Linux device is
needed for this stage.

## External launcher requirement

The owner wants to select a game in a third-party Android launcher and have
PikoNest run it using the user's official PICO-8. The ordinary PikoNest app icon still
opens Play. External play must bypass shelf selection and editor import, preserve
the original `.p8` / `.p8.png`, and reuse the same runtime launch workflow.

Product UX and integration contract (lab coverage and remaining gates below):

1. Receive one explicit game request; validate readability, format and supported
   dependencies using the shared launch workflow. Never forward arbitrary
   commands or caller-supplied runtime arguments.
2. If setup is complete, launch directly. If runtime setup or access is missing,
   explain the necessary action, retain the pending game where permissions allow,
   and continue after setup. Cancel returns without creating an editor project.
3. Track entry origin separately: Play returns to its selection; workshop tests
   return to the editor; external play finishes its entry flow to return to the
   calling launcher when Android task state allows. Offer Play as a fallback.
   Do not invoke an arbitrary caller-provided callback to implement return.
4. Handle cold/warm entry, a new request while the app is open, duplicate delivery,
   process recreation and already-running games without launching twice or
   silently replacing a live game/unsaved editor session.
5. Publish a stable entry-point contract and tested launcher configurations only
   after implementation. Verify at least two real third-party launcher integrations;
   an ADB intent alone is not interoperability acceptance.

Android intents and permission-bearing content URIs are the initial technical
direction, based on [Android intents](https://developer.android.com/guide/components/intents-filters)
and [file sharing](https://developer.android.com/training/secure-file-sharing/share-file).
Lab 0.0.25 implements the explicit entry and scoped path adapter described below.
Do not assume every launcher supplies the same request or that an absolute path
grants access. Scope any path adapter to existing authorized storage. Do not
register PikoNest indiscriminately for all pictures merely because carts use PNG.

## Tested lab entry (0.0.25)

The project is now PikoNest. Installed APK labels and launcher profiles below
still use PIKOOS; keep those exact names and identifiers until the separate
[migration](PROJECT_NAME.md).

Explicit component: `art.pikoos.runtimelab/art.pikoos.runtimelab.LaunchActivity`.
It is separate from the app's Play/editor task. It accepts VIEW/MAIN with a
`content://` or `file://` data URI, SEND with a read-granted EXTRA_STREAM, or the
`rom` string extra used by path-oriented frontends. Prefer a permission-bearing
content URI. Raw paths only map to documents beneath the already authorized
Games folder; they never grant broad filesystem access. Internal storage aliases
and removable-volume paths are supported. No generic image intent filter.

The same bounded format/dependency checks and runtime backend as Play are used.
Standalone carts are copied unchanged into the read-only runtime snapshot;
0.0.27 additionally prepares includes in a temporary cart as described below. External
play never opens/imports an editor project. Missing access offers the system file
picker, retry, Play fallback and cancel. A/B follow the host's swap setting.
Backgrounded reads are invalidated. A persisted dispatch journal prevents an
automatic second launch after process loss; a duplicate/new request during a
dispatched game resumes its wrapper instead of replacing the snapshot.

### Beacon 1.8.10

Create a Custom platform, choose PIKOOS Runtime Lab as player and the same Games
folder. Enable custom launch; use this exact command:

```text
am start -n art.pikoos.runtimelab/art.pikoos.runtimelab.LaunchActivity -a android.intent.action.VIEW -d {file_uri}
```

The device profile is named **PICO-8 - PIKOOS**, short name **PIKOOS**. Existing
PICO8/RetroArch and other profiles remain. Beacon's placeholder syntax follows
the wrapper's [frontend documentation](https://github.com/Macs75/pico8-android/wiki/Frontends-Integration).

### Retroid Launcher beta 1.16 (2025-0618-1139)

Create a custom PikoNest platform/configuration:

| Field | Value |
| --- | --- |
| Package | `art.pikoos.runtimelab` |
| Activity | `art.pikoos.runtimelab.LaunchActivity` |
| Action | `android.intent.action.VIEW` |
| DataType / DataFilePathType | Leave empty |
| Extra key / value | `rom` / `{file.path}` |
| File suffixes | `p8`, `png` (without dots) |

Add the Games directory, select it in Synchronize and scan. These fields were
confirmed against the installed launcher and actual launches. Retroid extracts
the final extension, so `p8.png` is not a suffix here; unrelated PNGs can appear,
and PikoNest still validates their format. Unknown homebrew metadata may report
matching failures even though the game files were indexed. Choose **Safely Open**
when Retroid reports the PikoNest process already running. Force Open is unnecessary
and is not part of the tested workflow.

Both real launcher shelves now reach official PICO-8 and return to their selected
cart on the reference device. See [device evidence](design/android-external-24/README.md).

## Status and order

Lab 0.0.25 proves the external-launch slice for single `.p8`/`.p8.png` carts in
Beacon and Retroid Launcher. This is an experimental package/entry contract;
production naming and distribution are not frozen. Missing-runtime setup still
explains the requirement rather than completing an integrated import wizard.
Linked carts/files, runtime crash observation and reliable stale-session recovery
remain open. The interrupted-startup hang is fixed in adapter revision 2:
[resume evidence](design/android-resume-25/README.md). The wrapper cannot report a verified game result; returning is only
an Activity lifecycle event. Existing narrow/wide screenshots are layout checks
on one device, not a supported-device matrix.

The reproduced audio startup race is fixed in a separate test runtime adapter;
this two-APK development setup is not final product packaging. See the
[runtime experiment](../experiments/runtime-restart/README.md).

Lab 0.0.26 adds nested Games indexing with relative folder captions and stable
document identities. A failed child folder leaves other games available; traversal
is bounded and old scans stop cooperatively when leaving the shelf. Device/core
checks and remaining limits: [nested library evidence](design/android-nested-26/README.md).

Lab 0.0.27 prepares simple `#include` dependencies through the connected Games
tree for Play and external entry. It creates a temporary ordinary `.p8`, preserving
the original cart and linked files. [Scope](DEPENDENT_CARTRIDGES.md) ·
[Device evidence](design/android-includes-27/README.md).

Lab 0.0.28 / Runtime Test revision 3 adds direct literal sibling `.p8` load/reload
through a portable file-set port and private read-only runtime sessions. The
same preparer serves Play and external entry. Missing parts fail before dispatch;
ordinary calls remain unchanged. [Scope](DEPENDENT_CARTRIDGES.md) ·
[Device evidence](design/android-multicart-28/README.md).

Lab 0.0.29 adds archive selection/validation from Folders → R PICO-8. The portable
inspector checks the Raspberry Pi ZIP and ARM64 header; Android keeps an atomic
reference to a verified private copy, rechecks it on reopening and retains the
previous selection on error/cancel. Runtime Test revision 3 stays unchanged.
This is the archive step, not automatic runtime installation or proven readiness.
[Scope](FIRST_RUN_SETUP.md) · [Evidence](design/android-runtime-setup-29/README.md).

Lab 0.0.30 / adapter 4 adds isolated candidate preparation/test from the retained
archive; permanent activation and clean-device bootstrap remain open.
[Evidence](design/android-runtime-probe-30/README.md).

Current whole-product execution order is in [ROADMAP](ROADMAP.md), with runtime
R01–R08, Play L01–L03 and platform acceptance Q01–Q06 in [BACKLOG](BACKLOG.md).
Runtime/storage work proceeds alongside the missing general creator tools;
device/layout checks accompany each UI slice. These are Android release
requirements, not optional post-release Linux work.

### Controller return — lab 0.0.37 / adapter 6

For sessions dispatched by this host, Select or Android Back opens the PikoNest
game menu. D-pad or vertical hat/stick selects Continue/Finish; A confirms and B
cancels (following the workshop's A/B preference). Touch buttons and keyboard
Enter/Escape are alternatives. The initial selection always continues the game.

The adapter sends ordinary Ctrl+Q through the runtime's existing input path,
then relies on its normal process-exit monitor and Android caller return. It does
not force-finish the Activity or kill a process on timeout: after four seconds
without Activity exit it offers Continue/retry. This is not a successful-game
result or a general stop capability. Home cancels delayed menu work. The menu
replaces the wrapper's Select shortcut during these sessions; L1 settings and
normal gameplay forwarding remain upstream behavior. Direct wrapper setup/probe
and older host launches retain upstream controls. Full remapping is still Q02.
Known R03.2 gap: Test → Home → direct MAIN resume of the wrapper → exit can show
the last launcher instead of the workshop. The adapter currently relies on Android
task ordering, not an explicit persistent return destination. Ordinary Test/Play
and both external-launcher exits passed. Do not treat background/resume return as accepted.
[Implementation evidence and limits](design/android-exit-37/README.md).

### Observed session and explicit return — lab 0.0.38 / adapter 7

The R03.2 task-order gap above is fixed for the tested Test/Play/Beacon/Retroid paths.
Before launch, host and signature-protected adapter establish a tokenized session.
The process monitor records RUNNING/EXITED, with PID/start identity preventing reuse
of an old PID from appearing to revive a previous game. Host resume alone never
turns a tracked live/unknown session into a completed one. It presents a controller
Continue/back surface and preserves journals instead of sending another snapshot.

After observed process exit, the foreground adapter sends an immutable one-shot
host PendingIntent before Godot quits. MainActivity restores its workshop/Play state.
LaunchActivity remembers the original `android-app` referrer package and reopens
its launcher entry; this is a navigation hint, not an authentication or file-access
authority. Missing/unlaunchable callers fall back to the Android task stack.
No return callback pulls the user out of another app for a background exit.

Normal dispatch now requires Runtime Test 7; older wrappers get an update message.
The purchase/import model and canonical `.p8` are unchanged. General startup/crash
recovery, force-stop handling and other Android versions remain open R03/R04/Q01.
[Device evidence](design/android-return-38/README.md).
