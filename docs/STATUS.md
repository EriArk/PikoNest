# Состояние PikoNest

**4 December 2026, beta 3.** L03 / ACC-07 remain partial. Beacon and Retroid Launcher opened and returned from the selected game on the signed integrated APK. Setup interruption and additional frontends remain open. [Device evidence](release/beta3/README.md).

**2026-11-11 — Beta 2, lab 0.0.96:** pressure plates derive On/Off from overlap
with a selected element, drive passage links and state animation/goal, and trigger
press SFX on a rising edge. Ordinary Lua, no mandatory hero or runtime extension.
Journal v14 retains older recovery including v13 interaction Cancel. 94 core suites,
final 16,442-check plate suite and four desktop Lua variants passed. Retroid update
preserved 58 project/five library files. Native Blank game, draft Test/return,
Save/Undo/Redo/reopen/export and independent win/restart passed; official probe
passed 13 checks. Owner explicitly authorized beta-2 publication and afterwards
confirmed working physical buttons and audible sound on Retroid. Novice and
broader acceptance remain open. [Exact evidence](release/beta2/README.md).

**2026-11-10 — Lab 0.0.95, switch-operated passages:** existing toggles open
selected wall cells to empty when On or Off. Up to 32 cell bindings share the world
draft; closing waits for moving rectangles to leave. Restart restores initial
states through ordinary mset calls. Linked resources/targets are protected, earlier
object deletion reindexes references, and stale external-map bindings can be removed.
Journal v13 reads older drafts; real v11/v12 fixtures and settings/animation recovery
are covered. 93 core suites passed; the final focused passage suite passed 17,235
checks. Five generated carts pass desktop-Lua gameplay/closure checks. Android
source compilation, host layouts and local APK packaging are recorded separately
from official-runtime/device acceptance. [Evidence](showcase/0.0.95-en/README.md).

**2026-11-10 — Lab 0.0.94, functional wall-tile authoring:** World map options and
the tile picker can mark a tile type as wall/walkable with all-use review. Bounded
moving elements stop at tile edges and slide along walls; optional wall rules emit
ordinary Lua without taking sprite flags. Tile copies retain the rule and can be
made walkable independently. One world Save/Undo, isolated Test and journal v12
include wall rules; v1–11 remain readable. Unknown Lua stays protected.
92 portable suites passed, including the new 17,003-check workflow; emitted Lua
passed desktop-Lua collision/gameplay checks, including animation/audio bindings.
Android source compilation and compact/wide host rendering passed. These are not
official-runtime, physical or Android-lifecycle acceptance. The owner paused device
access and requested functional work first. [Evidence](showcase/0.0.94-en/README.md).

**2026-11-02 — First public early beta:** the owner explicitly approved the exact
installed APK and its disclosed limitations. [Release 0.1.0-beta.1](https://github.com/EriArk/PikoNest/releases/tag/v0.1.0-beta.1).
Physical/audio, wider-device, provider/interruption and multicart checks remain
open; approval did not convert them into passed tests. Follow-up is feedback and
that deferred matrix, then broader creation workflows.

**2026-11-02 — Refreshed early-beta candidate and authorized device checks:**
Dependency review/materials are complete for the recorded payload: 82 native files,
80 official matches, 185 retained inputs and strict completion pass. Final APK
`e496a14c…224f` is installed on Retroid. In-place update preserved 56 project and
four library files byte-for-byte. Independent setup, Splore/offline title launch,
blank art/movement/export, both starter wins, SFX/music preview, external intent
resume and clean-project restore passed within the recorded scopes. Native thumbnail
and setup-error fixes are included. 91 core suites and 20 audit tests passed.
[Device/build boundaries](release/beta1/DEVICE_ACCEPTANCE.md) ·
[Native gallery](showcase/beta1-en/README.md).
Q05 distribution review is complete; beta/physical/novice/owner acceptance is not.
Remaining provider interruption/reconnect, device matrix, audible audio and multicart
checks stay open. No public release yet. This current note supersedes older paused
device and unresolved dependency counts below; historical records are retained.

**2026-11-02 — PRoot source recovery (Q05 partial):**
Three shipped PRoot files match an archived 5.1.107-65 package. Source commit and
checksum match the official Termux recipe; notices are retained. The secondary
archive is explicitly weaker evidence, not added to the 60 official matches.
Fourteen files remain unidentified; PRoot authenticity/source and Android review
remain open. Seventeen audit tests passed; all 79 native hashes, 63 classified
matches, signed PulseAudio chain and 158 materials verified offline. Partial bundle
r3 retained; no runtime replacement, rebuild, device access or release.
[Evidence](release/beta1/DEPENDENCIES.md). Next: BusyBox configuration and remaining
linked-library/Android source and notice review, avoiding repeated broad mirror scans.

**2026-11-02 — Signed PulseAudio recovery and license review (Q05 partial):**
Official artifact matches increased to 60/79: all 16 shipped PulseAudio files
match the Termux 17.0-1 package. Its historical InRelease signature, index and
package checksum chain passed with the official bootstrap key. Exact upstream
source/recipe snapshots and notices are retained; 17 native files remain unresolved.
Material bundle r2 has 155 source inputs and two catalogs. Fifteen focused tests
passed. [Research](release/beta1/LICENSING_REVIEW.md) · [Evidence](release/beta1/dependency-evidence.json).
Source-only/permissive review is no longer incorrectly required to produce an
official binary hash match. Android dependency inventory remains incomplete: six
version markers contain invalid Gradle task text. No binary replacement, rebuild,
device use or release. Next: remaining source/notice review, then authorized acceptance.

**2026-11-02 — Native source recovery and audit tooling (Q05 partial):**
All 79 candidate native files now have a checked inventory. Forty-four match
official binary artifacts (36 Ubuntu, six Termux, two Godot), and 153 source
archives/patches are collected with pinned hashes. SDL's embedded revision and
the pinned shim source are recorded separately; 33 other Termux files remain
unresolved. Source-only bundle creation, native drift checks and ten negative/boundary
tests are implemented. [Distribution evidence](release/beta1/DEPENDENCIES.md).
Original license notices enter the next APK packaging pass; no runtime binary or
candidate APK changed, no full application rebuild, device access or publication.
Next: resolve/replace the remaining Android native layer from pinned sources,
finish non-native notice/replacement review, then perform authorized device tests.

**2026-11-02 — Lab 0.0.93, first early beta preparation (P08/R07/Q05 partial):**
Owner selected `0.1.0-beta.1`, superseding the earlier alpha name without claiming
complete no-Lua creation. [Current scope](BETA_SCOPE.md). Checked ZIP backup and
retained-version restore now cover active projects/library, persisted drafts/settings
and runtime saves/downloads; restore normalizes to internal storage and requires
fresh preference reload. Portable interruption/conflict checks do not close native
provider/process/power-loss acceptance. [Data contract](BACKUP_RESTORE.md).

Play connects official Splore and indexes its persistent BBS cache, including when
no Games folder is selected. Return refreshes the combined shelf; downloaded carts
retain labels/names/favorites/recents and launch in their original runtime home.
[Splore contract](SPLORE.md). Network/real-cache/offline/multicart and external
Downloads-folder synchronization remain open. The candidate keeps the package/signing
identity, disables debugging and remains local. [Evidence](showcase/0.0.93-en/README.md).

A 77-ELF bootstrap inventory exposes unresolved exact native source provenance;
complete corresponding-source/notices before distribution. No device use or APK
publication occurred. Next: close that source package, then complete the authorized
[candidate journeys](release/beta1/README.md), owner review and explicit publication.

**2026-11-02 — Lab 0.0.92, alpha scope and version-independent archive discovery:**
Owner now targets an alpha with Lua allowed outside bounded visual workflows;
full no-Lua creation remains a later product milestone. [Scope](ALPHA_SCOPE.md).
Runtime import discovers one ARM64 `pico8_64` with sibling `pico8.dat` regardless of
outer ZIP name or inner directory. Readme is optional. Both installation and probe
consume the same inspected entry mapping; outputs retain fixed private names.
Multiple runtimes, missing sibling data, wrong ABI and unsafe/damaged archives
are refused. The guide no longer shows a fixed runtime version and offers a
creation-folders action without dismissing setup or launching PICO-8.
Local core checks and host layouts are recorded in
[0.0.92 evidence](showcase/0.0.92-en/README.md). No device use or release.
Native wizard, runtime-version matrix and physical/novice/owner acceptance remain
open. New ZIP layouts tested synthetically do not prove older/newer runtime execution.

**2026-11-02 — Lab 0.0.91, external working library (partial P02/P08/R08):**
Sprite assets, parameter presets and the shared sprite buffer now use a portable
LibraryRepository with local/SAF adapters. Folders → Asset library → Start opens
checked activation, reconnect and explicit older-internal selection. Activation
preserves raw resource bytes, compares typed snapshots and exercises retained-version
saves on the candidate before committing an independent atomic library location.
Names/categories/favorites, preset settings and buffer content follow that location;
source cartridges stay unchanged. Historical preset labels permit explicit metadata
edits without falsely reporting a source conflict. Pending journals are recovered
before enumeration so an interrupted rename cannot silently hide a resource.
89 core suite invocations and integrated packaging are recorded in
[0.0.91 evidence](showcase/0.0.91-en/README.md); LibraryRepositoryTest adds 288
assertions (256 pixel comparisons). Actual native/provider/visual/physical/novice
acceptance remains open. Owner reaffirmed no handheld use on 2 November.
Full reinstall backup/restore, automatic merge/cleanup, additional reusable asset
types and Splore ownership remain unfinished. [Library contract](EXTERNAL_LIBRARY.md).
Next complete a bounded full-backup/restore workflow while device use is paused.

**2026-11-01 — Lab 0.0.90, external working projects (partial P02/P03/R08):**
Folders → Projects → Start opens project storage controls. Activation creates and
verifies a fresh workspace, exercises retained-version saves and file/directory
renames on the candidate, then commits its location in a checked AtomicFile. MainActivity reopens through
the SAF project adapter. Internal originals stay untouched; writes to those
originals are gated during activation. Create/import/save/reopen/export use ordinary
external `projects/<id>/game.p8` files. Pending save journals recover complete old
or new versions; unknown changes remain blocked with all evidence retained.
Reconnect restores the original tree grant. Explicit return to older internal
originals is a separate workspace choice, not a merge. Library and runtime data
remain private. Local recovery tests pass; actual Android activation/provider,
physical/visual and owner acceptance remain open. Console use stays paused.
[Contract](EXTERNAL_PROJECTS.md) · [evidence](showcase/0.0.90-en/README.md).
88 core suite invocations and integrated package checks are recorded there;
RecoverableReplaceTest has 61 assertions. Next connect library persistence and
activation; complete real external-storage journeys when device use is authorized.

**2026-11-01 — Lab 0.0.89, shared project persistence (partial P02/P03/R08):**
Project create/import/list/title/read/save now use the portable ProjectRepository
storage contract. MainActivity no longer accesses project directories or AtomicFile
objects. The local adapter retains existing IDs, paths, staged publication and
AtomicFile writes, adds source recheck at the write boundary and verifies staged
cart/title bytes before publication. Read/replace/publication share a process lock.
Repository readback reports an unverified save; no-op edits avoid writing.
40 new checks include real WorkshopSession Save/Undo/Redo through the repository,
failed Undo, stale sources, a race after the initial read, import retry/metadata,
input/output ownership and unsafe IDs. 87 core suite invocations passed; integrated
compilation/packaging evidence is recorded in [0.0.89](showcase/0.0.89-en/README.md).
This is persistence groundwork, with no new external working-storage activation.
Projects and library stay app-private; verified copies remain available. Library
stores still need the corresponding port. Next implement the external project
adapter and journaled activation/access-loss recovery, followed by library storage.
Console use stays paused; native/provider/physical/owner acceptance remains open.

**2026-11-01 — Lab 0.0.88, verified external copies (partial P02/P08, R08):**
Folders → Projects or Asset library → Start opens an explicit copy workflow.
New copy creates its own uniquely named folder; Resume rechecks the prior candidate.
Projects include ordinary cart files and on-disk metadata; library includes sprites,
parameter presets and the persistent sprite buffer. Original files are never
written or deleted. SHA-256 readback and a final source/destination pass precede
the completion receipt. Cancellation between files can resume; an incomplete or
conflicting existing file requires a new copy and is retained for review.
The durable destination record survives process loss; Android lifecycle/grant
behavior still needs device validation. Working storage remains app-private;
this is not activation or a complete app/save/draft backup.
[Contract and limits](STORAGE_COPY.md) · [local evidence](showcase/0.0.88-en/README.md).
86 local suites and integrated APK packaging passed; 36 new transfer checks and
11 supplemental checks of the real local source adapter passed. Console use stays
paused. Next replace direct filesystem persistence with a shared storage port,
then activate external project/library storage using verified transfer/recovery.

**2026-11-01 — Lab 0.0.87, optional setup guide (partial R08/P02):**
First entry now connects Games, current data locations and the purchased Raspberry
Pi ZIP in a skippable English guide. Progress is saved; Folders → Select reopens
it. A verified Games tree feeds the existing Play index. Cancelled/stale checks
cannot publish a replacement. Runtime import continues into preparation without
launching; Test is a separate choice, and a failed preparation can retry the saved
verified archive. Active games/data imports prevent preparation; a pending archive
job prevents a concurrent game launch. Existing project/library destinations stay
app-private; other selected folders are explicitly reserved, not active storage.
[Setup contract](FIRST_RUN_SETUP.md) · [local evidence and host previews](showcase/0.0.87-en/README.md).
85 local suite invocations and integrated APK packaging passed. Android provider,
process-death, official runtime, physical-controller and novice/owner journeys for
this batch remain unperformed. Console use stays paused; ACC-06/R08 are not closed.
Next: verified project/library destination migration and activation, then remaining
Splore ownership/indexing and backup/update work. Preserve originals throughout.

**2026-11-01 — Lab 0.0.86, editable starters and contextual help (partial UX09/T01, H01/H02):**
New project defaults to Blank, then offers Little explorer and Light puzzle with
original art, starting-layout previews and controls. Both use the existing general
model/tools for movement or hero-free switches, goals, animation, sounds and map.
New IDs preserve old projects; creation/copy/export use the existing storage paths.
X / Help explains actions and opens their tools, including missing-element setup
in Blank and All tools for unfamiliar Lua. Journal v11 retains v1–10 readers.
[Guide](STARTER_GAMES.md) · [local checks, carts and host previews](showcase/0.0.86-en/README.md).
84 local suite invocations and integrated packaging passed; actual official/device,
physical-input and novice/owner acceptance remain open. Console use stays paused.
The starter pair and help do not complete learning progress, a genre catalogue or
ACC-09. Next complete independent first-run folder/runtime setup and recoverable
failures; continue remaining core/library operations and device journeys when allowed.

**2026-10-23 — Lab 0.0.85, tile art inside the map (partial G01–G04, UX08):**
Create an 8×8 tile directly from the map, paint with controller/touch, review it
and keep it as the brush and selected cell without creating a game object. Existing
tiles offer explicit edit-all or an independent copy; references and flags are
preserved, with lower/shared tiles copied into safe upper storage. Nested tile
strokes/history, Test, map placement, flags and world settings share source-checked
recovery and one Save/Undo. Journal v10 reads earlier v1–9 drafts. [Guide](WORLD_EDITOR.md) ·
[local checks and host previews](showcase/0.0.85-en/README.md). Console use remains
paused; no installation or new official-runtime/physical/owner acceptance. New
allocation is upper tiles 1–127 in recognized projects; broader map operations,
collision, door triggers and parallax stay unfinished. Next connect two small
editable starter journeys through the same general tools; complete outstanding
device journeys when authorized.

**2026-10-23 — Lab 0.0.84, Game view world/map/camera (partial G03/G04, N02, UX08):**
Recognized projects now configure field size, paint/erase upper-map tiles and choose
fixed, element-follow or room-step cameras from Game view. The editor pans when
selecting/moving off-screen elements; generated movement uses world bounds, and
HUD drawing resets the camera. One source-checked draft/save/Undo covers map and
wiring. Old v1–8 drafts remain readable (current journal v9); animation/audio and
shared-memory data are preserved. [Contract](WORLD_EDITOR.md) ·
[local validation](showcase/0.0.84-en/README.md). Native/official-runtime, physical,
novice and owner acceptance remain open; console use is paused. This connected
map brush uses existing tiles and upper rows only; new-tile creation in context,
collision, door transitions, parallax and broader map operations remain partial.
Next finish in-context tile creation, then two small editable starter journeys
using the same tools. Device journeys resume only when authorized.

**2026-10-23 — Lab 0.0.83, connected music composition (partial S01/S04/S05, UX08):**
A general Music tool edits ordinary 64-pattern/four-part sequences, loop/stop flags,
shared phrase selection and confirmed copy/clear. The existing SFX editor opens
inside the composition; phrase creation/copy/editing, pattern references and game
start binding save as one recoverable Undo transaction. Three-part music explicitly
reserves part 4 for effects; four-part music preserves it with interruption disclosed.
Generated Lua restarts music on reset and stops it before result SFX. Unknown Lua
uses explicit resources without guessed wiring. [Contract](MUSIC_EDITOR.md) ·
[local validation](showcase/0.0.83-en/README.md). Console use remains paused; no
native playback, installation or release. Range/library/advanced-audio work and
physical/novice/owner acceptance remain open. Next connect map/camera authoring to
the simpler Game view workflow; validate outstanding visual/audio journeys when authorized.

**2026-10-23 — Lab 0.0.82, sound creation and event binding (partial S01–S03/S05, UX08):**
A general SFX tool now edits 32-note sequences, pitch/volume/instrument/effect,
speed/loop, note copy/rest and transpose. Explicit Listen prepares an isolated
runtime cart; Test uses the game draft. Known Game view projects allocate safe
slots and bind start, interaction, win/loss sounds without Lua. Unknown code stays
unchanged and uses explicit slots. Shared-use review, independent copies,
source-checked recovery and atomic resource/binding Save/Undo are implemented.
[Tool contract](SFX_EDITOR.md) · [local validation](showcase/0.0.82-en/README.md).
Advanced audio data remains preserved but read-only. Music editing/channel policy,
range operations, asset reuse and official audio/device acceptance remain open.
Console use is paused; no installation, playback or public release is claimed.
Next connect music patterns/composition and their safe shared-SFX/channel workflow;
complete the outstanding visual/audio device journeys when authorized.

**2026-10-23 — Lab 0.0.81, goal choices and a connected rules overview (partial UX07/UX08, #17):**
Game rules opens a read-only overview of the recognized game's goal, background,
movement, interactions and animations. Named entries open the relevant existing
editor; save/discard returns to that rule or the same element if the rule was
removed. Goals use explicit choices, participant outlines and missing-rule hints.
Dependency errors name linked elements or animation requirements. Source-checked
recovery and Undo/Redo retain the overview context. Ordinary Lua semantics are unchanged.
[Scope and local validation](showcase/0.0.81-en/README.md). Native/runtime,
physical-controller, novice and owner acceptance remain open; console use is paused.
The next independent code block is general SFX creation/event binding, while the
complete visual journeys await authorized device access. Issue #17 stays open.

**2026-10-23 — Lab 0.0.80, named elements and explicit behavior choices (partial UX07/UX08, #17):**
Elements can now be named with a controller/touch keyboard. Names appear in the
list and relationship picker, survive supported layout/frame edits, and travel
with the ordinary `.p8` as optional comments. Duplicate labels are disambiguated;
clearing a name restores the visual description. Movement and interaction fields
now open explicit choice lists. Contact actions continue directly to the visual
target picker; cancelling that step restores the prior interaction.
Focused core checks pass, including named animation reorder/allocation/recovery.
No device actions or new official-runtime execution occurred; console use remains
paused. [Scope and validation](showcase/0.0.80-en/README.md). Goal selection,
overview/return ergonomics and native/novice/owner acceptance keep #17 open.

**2026-10-23 — Lab 0.0.79, first visual relationship slice (partial UX07/UX08, [issue #17](https://github.com/EriArk/PikoNest/issues/17)):**
Game view now lists element thumbnails with color-based descriptions, opens actions
from a canvas selection, and picks contact targets / linked switches visually.
Candidates have field outlines and a connection line; the same list reaches
transparent, overlapping and off-field placements with a controller. A confirms,
B cancels, and Test previews the highlighted candidate without saving it.
Recovery retains the candidate and return field; Save/Undo still commits one
ordinary-Lua change. The starting layout is explicitly labelled as a preview.
Full local tests/build passed; console use remains paused. No device installation,
new runtime pass or native screenshots are claimed. Custom names, the wider
contextual behavior flow, physical/novice/owner acceptance and issue #17 remain open.
[Scope and evidence](showcase/0.0.79-en/README.md). This UX work precedes the next audio block.

**2026-10-23 — Lab 0.0.78, Game view animation (partial N01/G04/UX08):**
Selected sprites now have editable frame sequences, independent copies, painting,
per-frame durations/order/removal and Loop / When moving / When on bindings.
One Save/Undo covers pixels and ordinary Lua; source-checked drafts retain frame
edits and field revert. Existing 0.0.77 carts round-trip exactly. The full local
suite and Android build passed; final focused checks cover recovery fixes.
An initial APK was installed and a safe project copy opened. The owner then
requested no further console use. Animation playback, final-APK install/native
journey, export, screenshots and physical/owner acceptance are **not yet checked**.
[Tool contract](GAME_ANIMATION.md) · [validation record](showcase/0.0.78-en/README.md).
Audio remains a separate unfinished block; no beta or APK release claim.

**2026-10-18 — Lab 0.0.77, connected small-game loop (partial UX07/UX08):**
Game view now connects selected-sprite movement, contact collection/win/loss,
linked switches, goals and restart through ordinary Lua. Native Blank authoring
produced a collection game and a hero-free switch game; both reopened and
exported exactly. Official PICO-8 outcomes/reset, draft recovery, Undo/Redo and
isolated Test/return/cancel and final-APK reopening passed. The collection export also ran
outside PikoNest. 73 core suites plus final focused checks (16,504 / 96) passed;
59 existing project/library/save files stayed unchanged. [Evidence, eleven
captures and two carts](showcase/0.0.77-en/README.md); [tool contract](GAME_BEHAVIORS.md).
This remains a bounded 16-sprite recipe, not arbitrary Lua editing or a completed
beta. Animation/audio/map connections, broader rules and physical/novice/owner
acceptance remain open. Next connect N/S tools to this same creation path.

**2026-10-11 — Lab 0.0.76, first native Game view (partial UX07):**
Blank → draw → place → select → edit/duplicate → Test/return now works without
manual sprite-sheet slots or coordinate bindings in a conservative static-draw
subset. Safe upper-sheet allocation reserves pixels, transparent draw references,
map references, flags and tile zero. Shared appearance offers edit-all or an
independent copy. Done uses the existing atomic save/Undo path; source-checked
pixel/placement drafts recover after process closure. 72 core suites passed;
native recovery, exact Undo/Redo, independent coloring and official PICO-8 Test
passed, with 16,384 frame pixels matching. All 52 prior project/library files
were unchanged. [Six captures, cartridge and limits](showcase/0.0.76-en/README.md).
Rules/behavior, animation/camera/map/audio and library insertion are not yet
connected to Game view; All tools remains available. UX07 and physical/novice/
owner acceptance stay open. No APK release.

**2026-10-08 — пересмотр опыта создания, UX06 (дизайн):** согласовано направление
простого конструктора: game view, действия выбранного элемента, безопасная
автоматическая подготовка и изменяемые жанровые старты. Подготовлены
[сценарии и ограничения](CREATION_EXPERIENCE.md),
[обсуждаемый макет](design/creation-flow-2026-10-08/README.md), обновлены очередь и
ACC-09. Конкретные экраны ещё не приняты. APK и native-код в этом срезе не менялись;
макет не доказывает совместимость/аллокатор/экспорт. Lab 0.0.75 остаётся базисом.

**Lab 0.0.75 - connected sprite strokes and buffer (partial G01/G02):** touch
brush/eraser drags and controller strokes collect one recoverable pixel draft;
Cancel/Test preserve saved bytes and Apply creates one Undo transaction. Shared
sprite/map consequences are reviewed once for the complete stroke. A persistent
sprite buffer copies independent pixels between projects through existing paste
review. Native Blank authoring, buffer/stroke process-death recovery, byte-exact
Undo/Redo and official PICO-8 draft Test/return passed; all 16,384 frame pixels
matched. All 52 previous project/library files stayed unchanged. [Evidence and
limits](showcase/0.0.75-en/README.md). Richer zoom/pan, allocation and remaining map
operations keep package 3 open; physical and owner acceptance remain separate.

**Lab 0.0.74 - shared sprite operations (partial G01-G03):** full-sheet copy
and library insertion, overlapping snapshot copy/move, flips/rotation and color
replacement now use the shared map/gfx review. Back retains operation intent;
Apply saves one Undo transaction; recovery requires matching source and operation.
Ready forms support isolated draft Test. Native Blank copy/recovery/flip/recolor/move,
byte-exact Undo/Redo and official PICO-8 Test/return passed. All 51 previous
project/library files stayed unchanged. [Evidence and limits](showcase/0.0.74-en/README.md).
Continuous strokes, richer zoom/pan, cross-project buffers, allocation and remaining
map operations still keep package 3 open. Physical/owner acceptance is separate.

**Lab 0.0.73 - shared sprite/map painting (partial G01-G03):** full-sheet
selection, lower-half sprite brushes/fill/shapes and full-map brushes/rectangle/fill
prepare a before/after review. Apply saves both resources as one Undo transaction;
Cancel and draft Test preserve saved bytes, recovery retains the source-hashed
proposal. Native Blank authoring, process-death recovery, byte-exact Undo/Redo and
official PICO-8 draft Test/return passed; all 49 old project/library files stayed
unchanged. [Evidence and exact limits](showcase/0.0.73-en/README.md).
Shared sprite copy/move/transform/recolor, allocation, continuous strokes and
physical/owner acceptance remain open. Continue package 3 before presets.

**Lab 0.0.72 — rules → resource coordinates:** sprite/map destination X/Y can
follow recognized numeric starting values. Shared placement forms preserve field
revert, draft Test, Apply/Undo and journal v7 recovery. On Retroid, an original
Blank project was painted and configured entirely in UI, then ran in official
PICO-8: held Right moves a heart, the goal stops it, reset returns it to start.
Save/reopen, placement Undo/Redo and exact SAF export passed; all 48 old
project/library files stayed unchanged. [Evidence and exported game](showcase/0.0.72-en/README.md).
This remains partial C02.4/G04: physical-controller/owner acceptance, independent
export execution, state-linked animation/audio and the full ACC-01 remain open.
Next: package 3, general sprite/map editors, including shared-memory painting.

**Lab 0.0.71 - runtime data import and isolated clean setup:** old PICO-8 data
is selected read-only through SAF, reviewed for conflicts, copied and verified
before atomically switching homes. On Retroid: 84 source files unchanged, 48
project/library files unchanged; ordinary cartdata survived the switch (1 to 2).
An empty private validation installation imported the purchased archive, prepared
its own backend and ran Play plus Workshop Test/return. Interrupted setup no longer
leaves a stale dispatched flag. The disposable package was removed after EXITED;
independent apps/data stayed intact and audio stayed muted.
[Evidence and exact limits](showcase/0.0.71-en/README.md). This is not complete
factory-clean onboarding, frontend-settings migration, boot/crash acceptance or
modern-target support. Coordinate bindings follow in the 0.0.72 entry above.

**Lab 0.0.70 — первый единый APK:** Play, Workshop и адаптер официального runtime
собраны в `art.pikoos.runtimelab`, одна иконка PikoNest. По решению владельца
временно используется target SDK 28. На Retroid проверены подготовка купленного
архива внутри приложения, Play, Test проекта и возврат, Home/resume с тем же
PID/сеансом. Старый helper отключён; все 48 прежних файлов проектов/библиотеки
совпали побайтно. [Снимки и проверки](showcase/0.0.70-en/README.md),
[решение и ограничения](SINGLE_APK.md). Это частичный R09/R03: чистая установка,
полный перенос старых сохранений/настроек, crash/boot-матрица и современный target
ещё не закрыты. Физическая приёмка контроллера остаётся отдельной.

**Lab 0.0.69 — первый связный путь правил C02.4:** из «In the game» кнопка X
открывает **Rules & state**. Начальные числовые значения, правила по обновлению/
нажатию/удержанию, дополнительное сравнение, прибавление/присваивание/сброс и вывод
значения создаются без курсора Lua. Формы заново читаются из обычных `_init`,
`_update` и `print`; можно менять порядок правил, копировать, удалять, отменять
и восстанавливать черновик. [Сценарий и проверки](showcase/0.0.69-en/README.md).
Это ограниченный числовой цикл без героя, не весь ACC-01. Связи переменных с
координатами ресурсов, событийной анимацией и звуком ещё предстоят; проверка
официального runtime и приёмка владельца остаются отдельными воротами.

**Lab 0.0.68 — фоновые слои через «In the game», UX04:** создание из blank,
выбор области спрайт-листа, Y/скорость/параллакс/видимость, повторное открытие,
копия, порядок соседних слоёв и удаление доступны без курсора Lua. Общие формы
сохраняют отмену поля, Test отдельного черновика и одну операцию Apply/Undo.
Journal v5 восстанавливает фоновый черновик и читает v1–v4.
[Снимки и границы проверки](showcase/0.0.68-en/README.md).
Это существующие горизонтальные полосы, не новые рецепты N03.3 и не завершённый
создатель игр. Последовавший пакет C02.4 описан выше. Физический Test/возврат и runtime recovery
остаются отдельными открытыми проверками.

**Lab 0.0.67 — формы анимации/камеры UX03:** общий английский экран
«In the game», формы, выбор области, preview и Apply. A начинает/заканчивает
правку поля; B восстанавливает прежнее значение, включая восстановление процесса.
Start из готовой формы или review запускает отдельный снимок черновика без записи
проекта; Apply сохраняет одну операцию Undo. Незаконченный выбор области сначала
нужно подтвердить. Старые журналы v1–v3 читаются; новый v4 хранит отмену поля.
[Снимки и границы проверки](showcase/0.0.67-en/README.md).
Это ограниченный срез UX03, не полная локализация, не физическая приёмка и не
устранение прежнего неизвестного runtime-сеанса. Последовавший пакет UX04 описан
выше; runtime recovery остаётся отдельной задачей.

**Lab 0.0.66 — первый пакет общего интерфейса UX02:** Play и полка проектов
используют общий список/превью/фокус/меню. Английские полки и диалоги создания,
копирования, импорта/экспорта входят в обычную сборку. Copy требует подтверждения;
B с полки проектов ведёт в Play, с главного экрана проекта — на полку.
Технические идентификаторы и пользовательские имена/файлы не переименованы.
[Снимки и границы проверки](showcase/0.0.66-en/README.md).
Это первый реализованный срез UX02, не полная локализация Q07, не миграция всех
редакторов/настроек и не приёмка владельцем. Следовавший интерфейс форм UX03 описан выше; непокрытые состояния и runtime recovery остаются в плане.

**Аудит UX, 2026-10-04:** по [issue #2](https://github.com/EriArk/PikoNest/issues/2)
подготовлены [наблюдения и пакеты](UX_AUDIT.md), [общие правила](UX_DIRECTION.md).
На этапе аудита UI/APK не изменялись. Затем владелец согласовал направление
«интерфейс сначала, на английском»; первый срез реализации описан выше в 0.0.66.
Визуальная приёмка конкретных экранов и полного продукта остаётся отдельной.
Осмотр Retroid в ходе аудита ограничился экраном неизвестного
runtime-сеанса; редакторы сверены по исходникам/свидетельствам 0.0.65. Причина
runtime gate не установлена, полный новый контроллерный прогон не заявляется.

**Lab 0.0.65 — камера из мастерской N02.3/G04:** положение, слежение и комнаты
доступны из общего списка размещений, без поиска строки Lua. Камера для диапазона
добавляет возврат к прежним координатам; отдельный переход к экрану оставляет
следующие элементы неподвижными. Есть повторная форма, preview, удаление,
одна Undo/Redo и восстановление черновика. 76 новых проверок ядра; на Retroid
пройдены диапазон, повторная правка, копия внутри камеры, reset/Cancel/Undo,
compact recovery и Test/возврат. Восемь официальных кадров совпали по всем
16 384 точкам; все 47 прежних файлов сохранены.
[Свидетельства и ограничения](design/android-camera-uses-65/README.md).
Это известная плоская отрисовка, не произвольная сцена или готовая связь камеры
с игровым объектом. Далее **существующие фоновые слои в общем пути N03/G04**,
затем связный M2 с вводом, состоянием и событиями. Полная игра без Lua ещё не готова.

**Lab 0.0.64 — управление анимациями N01.3/G04:** известные анимации теперь
находятся в общем списке размещений. Можно добавить анимацию из области листа,
оживить выбранный спрайт с сохранением положения, повторно открыть кадры,
скопировать/удалить, отменить правку и восстановить форму без открытия Lua.
81 новая проверка ядра; на Retroid пройдены преобразование, длительности,
восстановление, копия, удаление/Undo и Test/возврат. Восемь официальных кадров
по 16 384 точки совпали, оба состояния анимации наблюдались. Все 46 прежних файлов
сохранены. [Свидетельства и границы](design/android-animation-uses-64/README.md).
Поддержка ограничена известными блоками плоской отрисовки; отсчёт идёт от запуска
cart, привязки к событиям/состояниям ещё нет. Следовавшая камера описана выше.

**Lab 0.0.63 — области карты G03.4:** выделение, копирование, перенос и очистка
прямоугольников всей стандартной карты 128×64. Перекрытие сохраняет исходные тайлы;
правка общей памяти отдельно показывает изменяемый фрагмент спрайт-листа и требует
подтверждения. Есть preview/Cancel, одна Undo/Redo и восстановление черновика.
69 новых проверок ядра, контроллерные события ADB на Retroid, native/compact,
сохранение/возврат и официальный кадр без расхождений (16 384 точки).
Все 45 прежних файлов проектов/библиотеки сохранены; работа шла в новой копии.
[Свидетельства и ограничения](design/android-map-regions-63/README.md).
Кисть/заливка/прямоугольник пока ограничены верхом карты; shared-рисование спрайтов,
межпроектный буфер, remapped RAM и физическая UX-приёмка остаются открытыми.
Следовавший пакет управления анимациями описан выше в 0.0.64.

**Lab 0.0.62 — ограниченный G04.2:** спрайты/карта → список размещений →
создание/копия/повторная форма/удаление → Save/Test/возврат, без открытия Lua.
Через UI из blank создана статическая сцена, пройдены 92 проверки ядра,
восстановление и compact; 16 384 точек официального кадра совпали. Все 44 прежних
файла сохранены. Поддерживается простой плоский draw-контекст; сложный Lua,
анимации/камера в этом списке и полный игровой цикл ещё не закрыты.
[Свидетельства и границы](design/android-uses-62/README.md).
Следовавший пакет областей карты описан выше в 0.0.63.

**Уточнение приоритета 2026-10-04:** [аудит базовых инструментов](CORE_TOOLS.md)
по коду `89bee5c` / lab 0.0.61 отделяет работающие операции от законченных путей.
Первым выбран G04.2: ресурс → использование в игре → повторная правка.
Расширение N03.3 и наполнение каталогов отложены относительно этой основы.
Это изменение плана; новых device/runtime-проверок и закрытия этапов здесь нет.

Аудит 2026-10-03, код `f98e27a`: Android lab 0.0.30 / Runtime Test 4.
Это сверка документации, исходников и сохранённых проверок. Новые проверки на
устройстве в рамках пересборки плана не выполнялись. Ранее полученные результаты
не означают приёмку всего продукта. Готового полного цикла создания игры ещё нет.

Обновление после аудита: lab **0.0.31** добавляет первый общий редактор Lua
с контроллерным набором, черновиком, выделением/буфером и отменой. В этом срезе
выполнены новые проверки на Retroid: ввод → восстановление → сохранение →
официальный runtime → исправление ошибки. [Свидетельства и ограничения](design/android-code-31/README.md).

Lab **0.0.32** продолжает C02.1: 17 вставок Lua/API, параметры и preview, одна отмена,
восстановление незавершённой формы. Из пустого проекта через UI собрана игра
«дойти до пяти»: ввод, состояние, условие цели и сброс проверены в официальном runtime.
[Новые свидетельства](design/android-insert-32/README.md). Это не закрывает C02/C03,
полную приёмку M1 или физическую эргономику контроллера.

Lab **0.0.33** добавляет C03.1: выбор общих имён текущего черновика и восьми выражений
PICO-8 в параметрах вставки. Локальные имена консервативно исключены, полного
разбора областей видимости нет. Через UI связаны `score` и радиус круга, добавлен
вывод `time()`; официальный runtime показал результат. [Свидетельства](design/android-symbols-33/README.md).

Lab **0.0.34** добавляет ограниченный C02.2: формы существующих вызовов, preview
«было/будет» и замена только изменённых аргументов. Радиус и цвет ранее созданного
круга изменены через UI, проверены в официальном runtime; остальные байты cart
сохранены. [Свидетельства](design/android-parameters-34/README.md).

Lab **0.0.35** добавляет ограниченный C03.2: функции текущего черновика, переход
по номеру строки, preview, возврат и восстановление состояния. На Retroid пройдены
переходы контроллерными событиями ADB; cart побайтно не изменился. Это не закрывает
физическую UX-приёмку, диагностику или полный авторский цикл.
[Свидетельства](design/android-navigation-35/README.md).

Lab **0.0.36 / Runtime Test 5** добавляет ограниченный C06.1: явная четырёхсекундная
проба копии Lua-черновика официальным PICO-8, исходное сообщение и переход к строке
при подтверждённом соответствии. На Retroid проверены синтаксическая ошибка,
ошибка выполнения, исправление/повтор, отмена, восстановление и компактный экран.
Это не диагностика всего интерактивного сеанса: `#include` пока отклоняется,
автопереход ограничен tab 0. C06, R03/Q02 и ACC-01 остаются открытыми.
[Свидетельства и ограничения](design/android-diagnostics-36/README.md).

Lab **0.0.37 / Runtime Test 6** добавляет меню игры PikoNest на Select/Back:
продолжить либо завершить официальный runtime и вернуться к месту запуска.
На Retroid контроллерными событиями ADB проверены Test/Play и возврат в оба
установленных лаунчера, A/B, повторный запуск, Home/resume и компактный экран.
После Home и прямого resume runtime обнаружен возврат в последний лаунчер вместо
мастерской; обычный Test возвращается правильно. На этом шаге выделен R03.2:
надёжный адрес возврата после переключения задач, затем ACC-01.
R03/Q02 остаются частичными: физическая приёмка и общий recovery ещё впереди.
[Свидетельства](design/android-exit-37/README.md).

Lab **0.0.38 / Runtime Test 7** исправляет воспроизведённый R03.2: после Home/resume
игра возвращает к своему источнику запуска, а посещение host показывает «Игра ждёт»
и не завершает сеанс. Проверены мастерская/Play, оба внешних лаунчера, сохранение
живого процесса игры при перезапуске host и компактный экран. Все 22 файла проектов
и библиотеки сохранены побайтно. Общий runtime crash recovery не закрыт.
[Свидетельства](design/android-return-38/README.md).

Lab **0.0.39** фиксирует технический сквозной ACC-01: новый blank через UI,
ввод/состояние/цель/сброс, правка правила и Undo/Redo, ошибка официального runtime
и исправление, перезапуск, экспорт и независимое исполнение через исходную
PICO-8-оболочку. Исправлена устаревшая подсказка blank; новые игровые инструменты
этот срез не добавляет. Все прежние 22 файла проектов/библиотеки сохранены.
Авторство проверено инъекцией контроллерных событий ADB, системный Save — touch.
ACC-01/M1 остаются открытыми для физической и пользовательской приёмки.
[Свидетельства и UX-долги](design/android-acc01-39/README.md).

Lab **0.0.40** добавляет C02.3: поля условий `if/elseif`, простых присваиваний
`=`/`+=` и `local ... = ...`. У простого сравнения порог и знак меняются стрелками.
Preview, Cancel, одна отмена и восстановление работают на существующем Lua;
тело блока/комментарии сохраняются. На копии ACC-01 через UI изменены старт,
прибавка и цель; официальный PICO-8 показал 2 → 6 → 8/победа → сброс к 2.
Все 23 старых файла сохранены. [Проверки и ограничения](design/android-rules-40/README.md).
Далее G04.1 — выбор собственного спрайта/области и явная вставка использования
в обычный draw-код. Q02.1 и физическая приёмка остаются открытыми.

Lab **0.0.41 / Runtime Test 8** по просьбе владельца улучшает читаемость:
Monocraft вместо Tiny5, крупнее мелкие подписи, корректные метрики курсора Lua,
компактные подписи действий и единый шрифт меню игры. Проверены native/compact
экраны и возврат из официального PICO-8; все 24 файла проектов/библиотеки сохранны.
[Скриншоты, лицензия и ограничения](design/android-type-41/README.md).
G04.1 остаётся следующим функциональным срезом, Q02 не закрывается этой правкой.

Lab **0.0.42** реализует ограниченный G04.1: выбор области листа, положение,
preview и явная вставка `sspr` в Lua; восстановление предложения, Undo/Redo,
поля существующего вызова и Test. На новом blank через UI нарисован спрайт и
дважды использован в игре; официальный PICO-8 воспроизвёл ожидаемые 16384 пикселя.
Все 24 старых файла сохранены. [Скриншоты и ограничения](design/android-sprites-42/README.md).
Далее G03.1 — карта/поле и обычный `map()`; родительские G04/M1/M2 остаются открытыми.

Lab **0.0.43** добавляет ограниченный G03.1: выбор тайлов, кисть по клеткам,
просмотр карты 128×64, редактирование верхних 128×32, Undo/Redo и повторное открытие.
Нижняя половина общей gfx/map-памяти защищена от записи. Вставка обычного `map()`
и поля его шести аргументов доступны в коде. Из blank через UI нарисованы тайлы
и собрано поле; все 16384 пикселя результата совпали с официальным PICO-8.
Все 25 прежних файлов сохранены. [Скриншоты и границы](design/android-map-43/README.md).
Далее G03.2 — прямоугольник/заливка тайлами; G03/G04/M2 ещё не закрыты.

Lab **0.0.44** добавляет G03.2: прямоугольник и связную заливку карты с preview,
числом изменяемых клеток, подтверждением/отменой и единой записью истории.
Предложение переживает перезапуск, привязано к исходному cart и не запускается
через Start до подтверждения. На копии поля проверены 8/9 клеток, Undo/Redo,
компактный экран и 16384 пикселя результата в официальном runtime; Lua/gfx не менялись.
26 прежних файлов сохранены. [Свидетельства](design/android-map-tools-44/README.md).
Далее G03.3 — стандартные флаги тайлов; камеры/переходы N02/M05 остаются планом.

Lab **0.0.45** добавляет G03.3: восемь стандартных флагов выбранного тайла,
черновик с явным Save/Cancel, восстановление и Undo/Redo. Правится только
`__gff__`; Lua/gfx/map сохранены. На Retroid проверены 17=129 и 255=64,
отдельные биты и фильтр карты в официальном PICO-8. Все 27 прежних файлов сохранены.
[Скриншоты и ограничения](design/android-flags-45/README.md).
Далее M01.1 / M03.1 — настраиваемая проверка препятствий по флагу обычным Lua.
Автоматической физики, камеры и переходов этот срез не добавляет.

Lab **0.0.46** добавляет ограниченный M01.1 / M03.1: форма функции проверки
точки карты по флагу, размер поля и поведение за краем, явный Lua в начале файла,
проверка конфликтов, черновик/отмена. В официальном runtime получены true/false
для отмеченного/обычного тайла. Дополнительная headless-проверка границ не запустилась
из-за отдельного proot-стенда; её результаты не засчитаны. Все 28 прежних файлов
сохранены. [Свидетельства и ограничения](design/android-tile-probe-46/README.md).
Далее M03.2 — площадь объекта и основа ограничения движения; перед этим runtime-границы.

Lab **0.0.47** добавляет M03.2a: функция проверки всех клеток площади объекта,
полный прокручиваемый Lua-preview с восстановлением и единой отменой. Через
обычный runtime-путь закрыты 21 отложенная проверка точки и 36 проверок области.
В UI собран пример: точка свободна, область 16×8 пересекает отмеченный тайл.
29 прежних файлов сохранены. [Свидетельства и найденные C02/R03-границы](design/android-area-47/README.md).
Далее M03.2b — ограничение перемещения по площади и пути шага; автоматической
физики пока нет. Физическая эргономика и общая библиотека механик остаются открытыми.

Lab **0.0.48** добавляет M03.2b: перемещение прямоугольника с проверкой всего пути
по X, затем по Y, флагами карты и отдельной формой вызова. Через UI собран
управляемый объект; шаг 12 остановился перед тайлом и движение вниз продолжилось.
33 проверки ядра, 22 проверки официального PICO-8, Undo/Redo и восстановление
прошли; 30 прежних файлов сохранены. [Свидетельства и ограничения](design/android-motion-48/README.md).
Далее N01.1 — кадры/время анимации и применение в игре; M01/M03 и физическая
приёмка остаются открытыми. Host 0.0.48 установлен, APK release не создан.

Lab **0.0.49** добавляет ограниченный N01.1: выбор областей/порядка/времени кадров,
Play/Pause/Stop, loop/once и явная вставка в `_draw` обычных `time/sspr`.
В UI собрана двухкадровая анимация; оба кадра подтверждены пикселями официального
runtime. 52 проверки ядра, 16 runtime-проверок, восстановление и Undo/Redo прошли;
31 прежний файл сохранён. [Свидетельства](design/android-animation-49/README.md).
Далее N01.2 — повторное открытие и безопасная правка известного блока анимации,
затем камера N02. N01/M2 и физическая приёмка остаются открытыми; APK release нет.

Lab **0.0.50** добавляет N01.2: L открывает известную анимацию на любой строке
её блока, правка сравнивает «было/будет» и заменяет только этот диапазон.
Неизвестная ручная логика не переписывается. 156 новых проверок, восстановление,
Undo/Redo и изменённая игра в официальном runtime прошли; 32 прежних файла
сохранены. [Свидетельства](design/android-animation-edit-50/README.md).
Далее N02.1 — камера/прокрутка, границы и неподвижный HUD; N01/M2 остаются
частичными. APK 0.0.50 установлен для разработки, release не создан.

Lab **0.0.51** добавляет ограниченный N02.1: положение камеры, follow точки мира
с границами поля и сброс перед HUD. Формы доступны без героя, открываются повторно,
сравнивают Lua и сохраняют правку одной отменой. 69 новых проверок, 13/13 в
официальном PICO-8 и пример поля 256×256 с неподвижной надписью прошли; 33 прежних
файла сохранены. [Свидетельства и ограничения](design/android-camera-51/README.md).
Далее N02.2 — комнаты/экраны; N02/M2 остаются частичными. APK установлен для
разработки, release не создан. Известные R03/Q02-разрывы не закрыты.

Lab **0.0.52** добавляет N02.2: камера по комнатам 128×128, число комнат и безопасная
смена follow/rooms с сохранением размеров мира. 69 новых проверок, 18/18 в PICO-8,
восстановление, Undo/Redo, компактный экран и повторная форма прошли. В примере
камера переключается только на границе, HUD неподвижен; 34 прежних файла сохранены.
[Свидетельства и ограничения](design/android-rooms-52/README.md). Далее M05.1 —
область/дверь с явным назначением и защитой от повторного перехода. N02/M2 остаются
частичными; APK установлен для разработки, release не создан, звук выключен.

Lab **0.0.53** добавляет ограниченный M05.1: парный переход между областями,
редактируемые X/Y/размеры и память до выхода из обеих областей. Общий каталог
вставок, сравнение, повторная форма, Undo и recovery; 114 проверок ядра и 17/17
в PICO-8 прошли. 35 прежних файлов сохранены. Жанр/герой/спрайт не требуются;
это ещё не общий редактор событий или сцен. [Свидетельства](design/android-transitions-53/README.md).
По вопросу владельца о жанровом перекосе приоритет следующего среза — M02.1:
условия, счёт и состояния без движения.

Lab **0.0.54** добавляет условие «если / иначе», разделы и избранное каталога
Lua/параметрических инструментов, категории библиотечных спрайтов. Из blank через
UI собрана числовая игра без героя/движения: оба исхода, остановка счёта, сброс и
изменение цели проверены в официальном runtime. 113 новых проверок, полный build
прошёл; избранное общее для проектов, категории/выбор восстанавливаются.
33 прежних файла проектов сохранены побайтно; три спрайта получили категории,
с сохранением пикселей и происхождения. [Свидетельства](design/android-catalogue-54/README.md).
M02/B01 остаются частичными: действия в ветвях размещаются курсором Lua,
сохранённых наборов параметров и избранных ресурсов ещё нет.
Далее M02.2/B01.2. Release нет.

Lab **0.0.55** добавляет первый M02.2: «Условия · действия» в общем каталоге.
Можно выбрать ветвь с контекстом функции, открыть первое действие для обычной
правки или вставить новое в конец ветви. Выбор и предложение восстанавливаются;
изменение отменяется целиком. На копии 21 через UI добавлен счётчик остатка только
для активной фазы; официальный runtime подтвердил его появление/исчезновение и
правку цвета существующего действия. 37 прежних файлов целы.
[Свидетельства](design/android-branches-55/README.md). Синтаксический охват ограничен,
порядок/удаление отдельных действий ещё требуют общего редактора. Далее B01.2.

Lab **0.0.56** добавляет первый B01.2: Select из формы открывает именованные наборы
этого инструмента. Сохранение, избранное, восстановление и применение в другом
проекте проходят через явный просмотр. Lua изменяется только при подтверждении
самой формы; имена/выражения/ссылки на ресурсы не переносятся автоматически.
[Свидетельства и оставшаяся работа](design/android-presets-56/README.md).
Далее избранные ресурсы B01.2; Release нет.

Lab **0.0.57** добавляет избранные спрайты B01.2: Y в библиотеке, L из «Все» в
«Избранное», переименование через Select → Y. Отметка общая для проектов,
сохраняется после перезапуска, переименования и смены категории. Проверены пустой
фильтр, отмена размещения и compact; cart и пиксели не менялись.
[Свидетельства](design/android-favorites-57/README.md). Далее M02.2 — отдельные
действия в ветвях; остальное управление библиотекой ещё впереди. Release нет.

Lab **0.0.58** продолжает M02.2: отдельные действия выбранной ветви, вход в форму
параметров и возврат к той же записи. Вложенный и незнакомый Lua открывается в коде.
Проверены отмена/Undo/Redo, восстановление, compact и официальный runtime на копии
числовой игры; все 40 прежних файлов сохранены. [Свидетельства](design/android-actions-58/README.md).
Далее безопасное удаление/перестановка; M02.2 остаётся частичным. Release нет.

Lab **0.0.59** добавляет перестановку и удаление действий в простых распознанных
ветвях: Select → операция → было/будет → подтверждение, одна отмена и восстановление.
Сложный Lua/local остаются в исходном редакторе. Проверены compact, контроллерные
события ADB и официальный runtime; все 41 прежний файл сохранены.
[Свидетельства](design/android-actions-59/README.md). Далее N03 — фоновые слои и
параллакс; сложные операции M02.2 остаются открытыми. Release нет.

Lab **0.0.60** добавляет N03.1: повторяющуюся горизонтальную полосу из спрайт-листа,
скорость, параллакс и видимость каждого слоя. Область выбирается контроллером;
настройки повторно открываются из обычного Lua, просмотр и выбор восстанавливаются.
Через UI собраны два независимых слоя; официальный PICO-8 прошёл 10/10 проверок
повторения, камеры и состояния рисования. Все 42 прежних файла сохранены.
[Свидетельства и ограничения](design/android-background-60/README.md).
N03 остаётся частичным: далее список и порядок слоёв, затем другие варианты фона.
Release нет; физическая UX-приёмка остаётся за пользователем.

Lab **0.0.61** закрывает пакет управления известными фоновыми полосами N03.2:
список с миниатюрами, параметры и возврат, добавление, дублирование, удаление,
перестановка соседних блоков, просмотр, Undo/Redo и восстановление.
В официальном runtime проверено изменение перекрытия двух слоёв; все 43 прежних
файла сохранены. [Свидетельства](design/android-layers-61/README.md).
N03 ещё частичный: далее движение/повторение по двум осям и связь с анимацией;
map-фоны остаются отдельной задачей. Release нет.

## Как читать статус

- **Работает в ограниченном сценарии** — есть код и указанное свидетельство проверки.
- **Частично** — часть пользовательского пути есть, другие обязательные шаги отсутствуют.
- **Не реализовано** — требование/дизайн существует, рабочего общего инструмента нет.
- **Исследование** — даже способ реализации ещё нужно доказать.
- **Принято владельцем** — только явно одобренное направление или проверенный им результат.

Не складываем количество тестов, коммитов и экранов в процент готовности.
Каждая будущая задача закрывается по [правилам приёмки](ACCEPTANCE.md).

## Картина по возможностям

| Область | Подтверждённая основа | Что ещё не готово | Свидетельства / задачи |
| --- | --- | --- | --- |
| Android-приложение | Устанавливаемый host, отдельная runtime-оболочка; переносимые Java-модели рядом с Android-адаптерами | Решение о производственной структуре/UI; воспроизводимая поставка всей среды без ручной настройки | [Границы](ARCHITECTURE.md), A01–A06, R02 |
| `.p8` | Побайтовый no-op round-trip, правки отдельных секций, сохранение неизвестных данных | Полные семантические модели карты/флагов/аудио, P8SCII, анализ Lua и бюджетов | [Parser](../experiments/p8-roundtrip/README.md), A03–A04, C03–C05 |
| Официальный runtime | Запуск, возврат, исправления повторного запуска/Home; отдельная проба из проверенного ZIP | Постоянная активация с откатом, чистая установка, общая модель всех сеансов и сбоев, версии/возможности | [Проба](design/android-runtime-probe-30/README.md), R01–R06 |
| Папки и первый запуск | Выбор четырёх назначений, постоянные разрешения, проверка доступа; Games используется для чтения | Projects/Data ещё не заменили app-private stores; полный мастер, миграция, Splore | [Папки](FIRST_RUN_SETUP.md), P02, R07–R08 |
| Просто играть | Отдельная полка Play, избранное/недавние, обложки `.p8`/`.p8.png`, вложенные папки | Несколько корней, rename/move identity, богатые сведения, полнота совместимости и восстановление | [Play](design/android-play-21/README.md), [PNG](design/android-png-22/README.md), [вложенные папки](design/android-nested-26/README.md), L01–L02 |
| Внешние лаунчеры | Испытаны Beacon и Retroid Launcher, отдельный вход и возврат | Производственный контракт, возобновление через setup, больше входных форм/отказов | [Вход](ANDROID_APP.md), L03, R03 |
| Создать/открыть проект | Пустой картридж, Moon Garden, Lights; копии; импорт одиночного текстового `.p8` | Полный проектный менеджер, активные пользовательские папки, PNG/зависимости, безопасные внешние изменения | [Без героя](design/android-herofree-08/README.md), [импорт](design/android-import-12/README.md), P01–P03, P05, P07 |
| Сохранить/экспортировать | Атомарные локальные правки; отдельный `.p8` с чтением записанного результата | Экспорт набора зависимостей/проекта/библиотеки, резервные копии и восстановление | [Экспорт](design/android-export-13/README.md), P03, P06, P08 |
| История | Undo/Redo до 32 правок в текущем сеансе; черновики ряда инструментов восстанавливаются | Постоянная история, контрольные копии, единые транзакции нескольких ресурсов/файлов | [История](design/android-history-17/README.md), A02, P04 |
| Код | 0.0.36: короткая runtime-проба черновика и переход к ошибке tab 0; переходы к функциям/строкам и возврат; формы пяти видов вызовов, общие имена и 8 выражений API; 17 вставок Lua/API с параметрами, общий текстовый черновик, курсор/выделение, контроллерный набор, копирование/вставка, отмена, save/Test | Локальные области видимости, inline completion, формы остальных вызовов/блоков, P8SCII/IME, табы/поиск, полная диагностика и бюджеты; длительная физическая эргономика | [Редактор](design/android-code-31/README.md), [Диагностика](design/android-diagnostics-36/README.md), C01–C06 |
| Спрайты | Кисть/ластик/заливка/линия/пипетка, прямоугольники/овалы, копия/перенос, замена цвета/отражения, крупные области; флаги 0–255 через выбор тайла | Полный лист с общей gfx/map-памятью, флаги из произвольной области редактора спрайтов, полноценный буфер/штрихи/поворот прямоугольных областей, использования | [Инструменты](../experiments/android-host/README.md), G01–G02 |
| Карта и окружение | G03.1–3: тайлы, кисть/прямоугольник/заливка верхних 128×32, чтение общей половины, preview/Undo/reopen, map(), флаги тайлов с явным сохранением | Области/copy/move, масштаб, безопасная запись общей памяти, коллизии/камера/переходы | G03–G04 частично; [флаги](design/android-flags-45/README.md) |
| Анимации | Можно нарисовать несколько изображений | Последовательности, тайминг, просмотр, состояния и вставка обычного Lua | [Требования](UX_DIRECTION.md), N01 |
| Камера/фон/параллакс | N02.1–2: положение, follow с границами, комнаты, reset перед HUD; N03.1–2: горизонтальные полосы, параметры, список/создание/копия/удаление/порядок | Плавность, произвольные комнаты, вертикальные/map-фоны и анимация; перенос слоёв через произвольный Lua | N02/N03/M05 частично; [слои](design/android-layers-61/README.md) |
| Механики и игровые правила | Параметры известного платформера; Lights; вставляемые Lua-функции проверки точки/площади карты по флагу с параметрами, preview и отменой | Общая библиотека/зависимости/изменение/удаление механик; движение объектов, враги, события, UI | [Площадь объекта](design/android-area-47/README.md), M01–M05 |
| Частицы/VFX | Исследование и требования | Генератор обычного Lua, параметры, предпросмотр/остановка, событийная привязка, нагрузка | [VFX](VISUAL_EFFECTS.md), M06 |
| SFX/музыка | Секции сохраняются при посторонних правках; официальный runtime воспроизводит игры | Создание нот/фраз/паттернов, инструменты, прослушивание, композиция, связь с событиями/каналами | [Звук](UX_DIRECTION.md), S01–S05 |
| Библиотека ресурсов | Независимые пиксельные снимки спрайтов, имя, источник, вставка с preview/undo | Все другие типы, зависимости/перенумерация, версии/наборы/фильтры, постоянная внешняя папка | [Ресурсы](ASSET_LIBRARY.md), B01–B03 |
| Peek Inside / Remix | Можно импортировать `.p8` копией, посмотреть код и извлечь спрайт | Прямой путь из Play, PNG, просмотр аудио/карты, связь оригинала и ремикса | P05, P07, B04 |
| Includes / multicart | Ограниченные literal `#include`, `load`, `reload` для Play и внешнего запуска | Общий проект глав, импорт/экспорт зависимостей, динамические пути, долговременные записи/сохранения | [Контракт](DEPENDENT_CARTRIDGES.md), C04, P05–P06, R05, B05 |
| Шаблоны | Несколько принадлежащих проекту примеров | Жанровые стартовые наборы на общих инструментах, без скрытых обязательных компонентов | T01 |
| Обучение/справка | Короткие объяснения известных параметров; каталог источников в docs | Встроенный справочник, рецепты/примеры, связь с редактором, необязательная книга понятий | [Материалы](PICO8_LEARNING_RESOURCES.md), H01–H03 |
| Контроллер/экраны | Абстрактные действия, A/B swap, пиксельная основа; проверки ряда экранов на Retroid | Полный remapping, новые инструменты, системные picker-границы, физическая эргономика, матрица устройств | [UX](UX_DIRECTION.md), A05, Q01–Q04 |
| Linux/Link/Online | Направление и концепты | Порты/транспорт/синхронизация/привязки пока не доказаны | X01–X05, [online](ONLINE_CARTRIDGES.md) |

## Критические разрывы полного цикла

1. Первый буквальный редактор C01.1 уже позволяет менять обычный Lua в пустом
   проекте. C02.1 добавляет ввод, состояние и цель через каталог; C03.1 даёт общие имена,
   C03.2 — переходы внутри Lua; диагностика и области видимости ещё нужны; полноценный
   путь M1 ещё не принят. Напечатанная строка не считается созданной игрой.
2. Нарисовать спрайт не означает использовать его в игре. Подключение отрисовки,
   событий и поведения требует явного редактируемого кода/известной привязки: G04, M01.
3. Нет инструментов карты, анимации, звука и музыки. Сохранение этих секций
   парсером не считается их редактированием.
4. Запуск связан с подготовленной тестовой оболочкой. Выбор ZIP и удачная проба
   не завершают установку, настройку папок и Splore: R01–R08, P02.
5. Внутреннее атомарное сохранение и разовый экспорт не заменяют постоянную
   историю, внешний проект, резервную копию и полный перенос зависимостей.

## GitHub и границы аудита

Проверен приватный репозиторий [EriArk/PikoNest](https://github.com/EriArk/PikoNest),
ветка `main`. Issues включены; запросы открытых и закрытых issues/PR вернули пустые
списки, milestones также отсутствуют. Следовательно, отдельного трекера задач,
который мог бы дополнить документацию, сейчас нет.

[BACKLOG.md](BACKLOG.md) вводит стабильные локальные ID и проверяемые задачи.
Это **не номера GitHub issues**. При переносе задачи в GitHub сохранить ID в
названии и добавить ссылку сюда, не вести два независимых статуса.

Основания аудита: AGENTS, все тематические документы в `docs/`, текущий host README,
контракты runtime/parser, проектное хранилище, состав core/тестов и связанные
материалы `docs/design/`. Старый роадмап сохранён в [истории](ROADMAP_HISTORY.md).
Официальный [мануал 0.2.7](https://www.lexaloffle.com/dl/docs/pico-8_manual.html)
проверен как исходная карта инструментов/API; это не повторная runtime-проверка
всех описанных возможностей.

## Принятые ограничения планирования

Android сейчас; Linux позже. Обычный `.p8` и официальный runtime остаются основой.
Герой, жанр и шаблон не ограничивают доступ к общим инструментам. Принятая
пиксельная стилистика сохраняется; одобрение её основы не означает приёмку всех
новых экранов. GitHub APK release/prerelease возможен только после явного
подтверждения владельца, что результат полностью устраивает, и разрешения выпуска.
