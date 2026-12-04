# AGENTS.md — PikoNest contributor instructions

Current owner instruction (2026-12-04): the owner freed the Retroid for device checks and approved publishing this update and refreshing the website. Beta 3 (lab 0.0.97) passed direct text and PNG gameplay and return on Retroid Launcher and Beacon. See docs/release/beta3/README.md for exact scope. Issue 20 has remaining frontend and setup coverage. Future releases need separate approval.

Previous owner authorization and result (2026-11-11): the owner made the Retroid
available and explicitly instructed to finish and release the next beta. This
supersedes earlier device pauses and authorizes `v0.1.0-beta.2`, not future releases.
Beta 2 (lab 0.0.96) adds walls, switch passages and contact-driven pressure plates.
The exact APK is installed; native Blank authoring, draft Test/return, Save/Undo/Redo,
reopen, exact export, independent win/restart and a 13-check official PICO-8 probe
passed. All 58 prior project files and five library files survived the update
byte-for-byte. See `docs/release/beta2/DEVICE_ACCEPTANCE.md` and its exact hashes.
94 core suites and final focused checks passed. After publication on 2026-11-11,
the owner confirmed that physical buttons and audible sound work on the Retroid.
This is owner evidence, separate from the injected/muted automated checks.
Next: richer connected state/event gameplay alongside beta feedback and remaining
novice/provider/device acceptance. Preserve backups and purchased files
outside Git; GitHub Actions remain disabled.

Previous owner direction (2026-11-10): the handheld is unavailable. Do not access
or operate it until the owner reauthorizes device work. Prioritize functional
creation features over Help/community links, save-state research or housekeeping.
Lab 0.0.95 adds switch-operated passage cells on top of 0.0.94 walls: ordinary
mset Lua, On/Off bindings, occupancy-safe closing, protected references, Save/Undo
and journal v13 with real older fixtures. Local tests and host previews are evidence
only; official-runtime/device acceptance remains deferred. See
docs/showcase/0.0.95-en/README.md. Next proposed functional slice: contact-driven
activation/pressure plates. Beta 1 remains the public release; approval of that APK
does not authorize a later release.

Current owner decision and queue (2026-11-02): the owner has explicitly freed the
handheld for final checks. This supersedes older device-pause notes below. Early
beta `0.1.0-beta.1` (lab 0.0.93) now has a refreshed, reviewed support payload and
bounded device acceptance. Follow `docs/release/beta1/DEVICE_ACCEPTANCE.md` for
exact candidate hashes, demonstrated journeys and remaining physical/provider/owner
limits. Do not turn automated input or muted previews into physical/audio acceptance.
The owner explicitly approved publishing this exact early beta with the stated
untested physical/audio/provider/device limits. Release tag: `v0.1.0-beta.1`. This
is not blanket approval of future APK releases. Keep private backups and purchased
archives out of Git. Next: early-beta feedback and deferred acceptance, then broader
no-Lua genre creation, modern target and other product work.

Owner milestone decision (2026-11-02): target an alpha first. Ordinary Lua may
be required beyond supported visual workflows; complete no-Lua genre creation is
a later milestone. Keep the full-product requirements below as the long-term
contract, not a claim of alpha completeness. Setup, source/data preservation,
declared supported paths and the separate owner APK release gate remain required.
Runtime import must not whitelist a PICO-8 version or outer archive filename;
validate supported payload/architecture and distinguish inspection, preparation
and actual execution. See [alpha scope](docs/ALPHA_SCOPE.md). Device use remains paused.

This repository contains a working Android lab and product/architecture documents;
it is not yet a complete creator. Treat this file as the primary implementation
brief for Codex and other AI coding agents.

Current planning entry points: `docs/STATUS.md` records demonstrated scope,
`docs/ROADMAP.md` orders complete user workflows, `docs/BACKLOG.md` owns task IDs
and status, and `docs/ACCEPTANCE.md` defines end-to-end acceptance. Historical lab
version notes are evidence, not current task order or completed-product claims.

Owner naming decision (2026-10-04): the product and repository are **PikoNest**.
Technical identifiers will be migrated later with data preservation. Keep existing
package IDs, `.pikoos/` metadata and integration strings until that coordinated
migration; see `docs/PROJECT_NAME.md`. Historical screenshots retain their original
branding, and documented installed-app labels must remain accurate.

## 1. Product in one sentence

PikoNest is a **cute, handheld-first PICO-8 workshop** for playing, creating, remixing, learning, testing and eventually sharing PICO-8 games, using the user's **official PICO-8 runtime** as the authoritative execution engine.

The intended emotional experience is closer to a creative toy than to a desktop IDE.

## 2. Platform strategy

### Android first

The first production target is Android gaming handhelds with physical controls.

Owner clarification (2026-10-07): the Android product must install from **one APK**,
with one PikoNest launcher icon and no separately installed runtime/helper app.
Integrate the runtime adapter inside the application while preserving the portable
backend boundary. The purchased official PICO-8 runtime remains user-imported,
never bundled. Preserve projects, saves, library and runtime setup during the
transition; remove obsolete development apps only after verified migration.

Owner-approved interim decision (2026-10-07): first integrate using the current
runtime's target SDK 28 compatibility mode. A modern-target runtime remains an
explicit required follow-up; see `docs/SINGLE_APK.md`. At the end of each work
turn, state the next task and recommend a model and reasoning level for it.

Owner clarification (2026-10-03): the current deliverable is an installable Android
APK application. Linux handhelds are occupied by TrainerOS work; Linux porting and
device validation are deferred and must not block Android. Keep portable boundaries.

Owner release gate (2026-10-03): publish an APK as a GitHub Release only after
the owner explicitly confirms they are 100% satisfied with the result and approves
that release. Continuing development, passing tests, installing local test APKs,
or pushing source commits is not release approval. Keep development builds local;
do not create/upload a GitHub APK release or prerelease before that confirmation.

Support both the PikoNest Play shelf and game launch from third-party Android
launchers through PikoNest. External play must not require editor/project import.
Adaptive screen/controller support and external-launch acceptance are part of the
Android release scope; see `docs/ANDROID_APP.md` for requirements and pending design.

Do **not** architect PikoNest around the Retroid Pocket Classic or any other single device. Devices will vary in:

- display aspect ratio and resolution;
- touch availability;
- D-pad / stick / button layouts;
- shoulder buttons;
- Android version;
- storage model;
- chipset and GPU;
- whether they expose keyboard/mouse peripherals.

Retroid Pocket Classic is an excellent design/reference target, not a platform contract.

### Linux later

A Linux port is a planned product direction, including ARM handhelds such as RG DS-class devices.

Anything that is not inherently platform-specific should live outside Android-specific code. The editor, project model, mechanics library, teaching system, PICO-8 parser/writer, cartridge library model and UI state should be portable.

Use a replaceable platform/runtime boundary from the beginning.

## 3. Non-negotiable compatibility rules

1. **`.p8` is the canonical editable project format.**
2. Standard PikoNest projects must remain valid ordinary PICO-8 projects.
3. Do not invent custom Lua syntax for normal projects.
4. Do not silently depend on a custom runtime API in normal projects.
5. Mechanics/templates must emit ordinary PICO-8 Lua/data.
6. The user-supplied official PICO-8 runtime is the authoritative compatibility test.
7. A project that passes normal verification should continue to run when opened outside PikoNest in ordinary PICO-8.
8. Optional PikoNest extensions (network bridge, achievements, etc.) must be explicit and separable from standard compatibility.
9. PikoNest must never bundle proprietary PICO-8 binaries. The user imports their own purchased runtime.
10. **The base product follows the real PICO-8 rules.** Its resource model,
    editing operations, generated code and validation must respect the official
    PICO-8 semantics and limits for the targeted runtime version.

### Real console rules vs prototype scope

Owner-confirmed requirement (2026-10-02): design the base around PICO-8 itself.

- Before designing or extending a tool, check the relevant official manual/API,
  resource layout and limits. Verify implemented behavior with focused data tests
  and the user's official runtime where applicable; document remaining uncertainty.
- Do not turn a temporary PikoNest restriction into a claimed PICO-8 restriction
  or a permanent domain-model invariant. For example, the experiment's eight
  16×16 images are a bounded editor slice, not PICO-8's sprite size or capacity.
  Larger and rectangular images must fit the standard sprite-sheet model.
- Partial implementation is allowed. Identify unsupported editing operations
  as PikoNest limitations, preserve their source data, and refuse unsafe edits.
  A valid PICO-8 feature missing from our editor is not an incompatible cartridge.
- Do not silently expand or shrink console limits, change API behavior, or invent
  a different graphics, map, audio or execution model for standard projects.
- Improve the controller-first interface freely within that contract. Friendly
  objects, templates and tools must map to ordinary PICO-8 Lua/data; matching the
  original desktop editor's layout or keyboard workflow is not required.
- PikoNest-only behavior remains an explicit, separable extension, never an
  accidental requirement of the base creation workflow.

See `docs/PICO8_COMPATIBILITY.md`.

## 4. UX principles

### Cute, not childish

The UI should feel warm, playful and alive, but it must never talk down to the user.

Good:

- small celebratory reactions;
- clear icons and large actions;
- gentle animation;
- plain-language explanations;
- friendly error handling;
- visual cartridge/project metaphors;
- immediate feedback.

Bad:

- baby-talk;
- excessive mascots/dialogue blocking work;
- fake gamification that slows down experienced users;
- hiding real errors forever;
- turning every action into a tutorial.

### Simplicity before completeness

A beginner should be able to create something playable quickly.

Prefer progressive disclosure. Advanced controls should appear when useful rather than occupying the first screen.

Owner decision (2026-10-08): measure simplicity across the complete creation
journey. The proposed project home is the game view with contextual actions for
the selected element; automate safe resource placement and ordinary Lua wiring
in supported authored projects. Keep templates as editable starting content and
all tools available in blank and genre-neutral projects. Direction is approved;
specific screens remain proposals pending owner review. See
`docs/CREATION_EXPERIENCE.md`, UX06–UX09 and the current queue at the top of
`docs/ROADMAP.md`. This supersedes historical "next" notes below, including the
immediate zoom/map expansion. Existing editor, preservation and runtime work
remains required; do not turn a design prototype into an implemented-feature claim.

### Tools are independent of templates and genres

All general tools must be available in every project, including blank and
imported cartridges. A template supplies initial content and configured mechanics;
it must not enable, hide or lock whole tools by genre or by the presence of a hero.
This applies to sprites, animation, maps/backgrounds, code, SFX/music, effects,
particles, asset reuse and the mechanics catalogue. Genre filters are suggestions,
not capability restrictions. Context may require selecting a resource, object,
event or compatible code binding; explain that prerequisite and offer its setup.
Never invent a hero or silently rewrite unfamiliar Lua to satisfy an action.
Keep technical limitations of an unfinished tool explicit and separate from this
product rule. A template-only parameter adapter is not the general tool itself.

### Controller-first

Owner priority clarification (2026-10-04): complete the basic editors and their
create/edit/save/reopen/use/Test workflows before expanding preset libraries or
genre templates. Reuse existing operations; do not keep adding recipe variants
to one tool while other core tools or connections remain absent. Design resource
dependencies now, populate reusable content later. See `docs/CORE_TOOLS.md` for
the current audit. Bounded G04.2 exists in lab 0.0.62; map-region copy/move/clear
with explicit shared-gfx review (G03.4) exists in 0.0.63. Animation management and
sprite-use conversion (N01.3/G04) exist in 0.0.64 for recognized flat draw blocks.
Camera entry/management (N02.3/G04) exists in 0.0.65 for those flat draw blocks,
with explicit world/screen order. Issue #2 now has a documented UX audit/proposal
in `docs/UX_AUDIT.md` and the shared contract in `docs/UX_DIRECTION.md` (owner
direction work approved; individual screens still need visual acceptance). Owner
clarification: repair the interface first and make the new interface English.
Lab 0.0.66 starts UX02 with shared English Play/project shelves, actions and safe
copy confirmation; remaining editors/settings/localization are not yet migrated.
Lab 0.0.67 adds the UX03 shared English animation/camera forms, reversible field
edits and isolated draft Test snapshots. Physical Test/return, runtime recovery and
owner acceptance remain open; see docs/showcase/0.0.67-en/README.md. Lab 0.0.68
connects existing background strips through the same workshop path (UX04, N03/G04),
including resource selection, parameters, duplication, safe ordering and removal.
See docs/showcase/0.0.68-en/README.md for remaining acceptance. Lab 0.0.69 adds
the first C02.4 Rules & state path: numeric initialization, input/conditions,
add/set/reset, readouts and ordered rules without a Lua cursor. This is a bounded
ordinary-callback workflow, not full ACC-01. Lab 0.0.72 connects recognized
numeric values to sprite/map destination coordinates through shared placement
forms, with field revert, draft Test, Undo and journal v7 recovery. A native
UI-authored Blank game ran movement, goal and reset in official PICO-8 and
exported exactly; see docs/showcase/0.0.72-en/README.md. Physical-controller and
independent exported-cart acceptance remain open. Next implement the general
sprite/map editors (package 3, G01–G03); state/event animation and audio follow.
Carry UX05 with remaining core tools rather than
blocking them on a cosmetic rewrite. Shared
sprite painting and map brushes now have explicit before/after review in 0.0.73.
Source-hashed recovery, isolated Test and one Apply/Undo are demonstrated; see
`docs/showcase/0.0.73-en/README.md`. Lab 0.0.74 connects full-sheet copy/library insertion, move/transforms/recolor
to that review, with operation-matched recovery, draft Test and one Apply/Undo.
See `docs/showcase/0.0.74-en/README.md`. Allocation, continuous strokes, richer
zoom/pan, cross-project buffers and remaining map operations are still unfinished
G01-G03 work. N03.3 is deferred from the
immediate queue. Preserve existing libraries, favorites and presets.

Lab 0.0.75 adds recoverable continuous sprite strokes (touch/controller) and a
persistent one-item sprite buffer across projects, reusing ordinary pixel data
and shared-memory review. Next finish richer zoom/pan and the remaining map editor
operations before presets. Full resource allocation, non-sprite buffers and owner
acceptance remain open. See the current G01-G03 backlog and evidence.

Owner creation requirement (2026-10-04): a simple original game must be creatable
from a blank cart, editable, testable and exportable without opening or editing Lua.
Resource placement, input, state, conditions/actions, basic animation/audio and
restart must connect through controller-first tools. Do not require users to find
callback lines or wire generated snippets manually. Code inspection, learning and
advanced edits remain optional and accessible; output stays ordinary PICO-8 Lua.
This is a completion criterion, not a claim that the current lab already meets it.

Owner clarification (2026-10-03): everyday play is a primary use case. The
default Play library must support attractive cartridge browsing, recent launches,
favorites and direct controller launch/return. Workshop is a separate entrance.
Playing must not require editor import, project creation, remixing or a tutorial.
Build this workflow early, alongside the runtime/storage foundations.

Important actions must be possible using handheld controls. Touch should make drawing, selection and editing better but should not become a hard architectural dependency.

Input must use abstract actions, not hard-coded Android key codes or one device layout.

### Keyboard is optional

The product exists partly because these handhelds often lack keyboards.

Code editing should therefore emphasize:

- autocomplete;
- known PICO-8 API symbols;
- existing project symbols;
- structural insertions (`if`, `for`, `function`, etc.);
- parameter editors;
- mechanics insertion;
- controller navigation;
- contextual touch keyboard only when free text is actually required.

External Bluetooth/USB keyboards may be supported, but never make them the required primary workflow.

## 5. Learning is part of creation

PikoNest should teach Lua/PICO-8 **through real work**, not by forcing a course before creation.

Pattern:

1. user wants to do something;
2. PikoNest helps them do it;
3. PikoNest reveals the real Lua/PICO-8 concept behind it;
4. user can inspect and edit the generated code;
5. a tiny optional challenge can reinforce the idea.

Example:

- user adds player health;
- PikoNest introduces `hp` as a variable;
- it briefly explains what a variable is;
- user changes the value and immediately sees the result.

Keep a lightweight skill/progress model based on concepts the user has genuinely encountered, not quiz scores.

See `docs/PRODUCT_VISION.md`.

## 6. Mechanics library

The mechanics library is a major product feature.

A mechanic is a compact reusable implementation of a game behavior, for example:

- 4/8-way movement;
- platformer movement;
- variable jump;
- coyote time;
- jump buffering;
- dash;
- wall jump;
- health/damage;
- melee/projectiles;
- patrol/chase enemies;
- camera follow;
- room transitions;
- dialogue;
- particles;
- screen shake.

Mechanics should be:

- our own concise implementations inspired by common/interesting PICO-8 patterns;
- parameterized through a friendly editor;
- previewable where practical;
- inserted as ordinary Lua/data;
- editable after insertion;
- understandable by a learner.

Do not create a closed visual language or opaque runtime component system.

## 7. Project model

### Genre-neutral core; no mandatory hero

Owner clarification (2026-10-03): games may contain enemies, items, environment
pieces, puzzle pieces, boards or UI elements, and may have no hero at all.
Creation, resource editing, library reuse and test/run must not require a hero,
player controller, movement/jump fields, collision body or sprite assignment.

A sprite is a graphics resource, not a game object or a mandatory character.
Its uses can be multiple and optional. Gameplay roles and behavior belong to
the particular game/template/mechanic; do not impose a universal entity/component
system, scene graph or fixed hero/enemy/environment taxonomy on ordinary carts.
Offer role-specific actions only for a known applicable binding. Generic tools
must also work for hero-free puzzles and falling-block games.

Android lab 0.0.9 keeps Moon Garden's speed/jump/hero data behind the optional
`MoonGardenBinding` adapter. Shared cart/resource workflows also accept carts
without it, including the blank and Lights samples. `HeroCode` and `HeroBinding`
remain platformer-specific; do not turn them into a universal object model.
Android lab 0.0.13 adds single text `.p8` import with byte-preserving copies.
That statement describes lab 0.0.13. Later bounded PNG/include paths exist; use
`docs/STATUS.md` and `docs/BACKLOG.md` for current import/editing gaps.

A normal project should conceptually look like:

```text
project/
  game.p8
  .pikoos/
    project.json
    notes/
    screenshots/
    tests/
    history/
```

`game.p8` is the source of truth for the PICO-8 game.

`.pikoos/` is optional editor/workshop metadata and must not be required by ordinary PICO-8.

When importing an existing cart, preserve data as safely as possible. Prefer lossless round-tripping over aggressive normalization.

Do not rewrite unrelated code/data merely because a file was opened and saved.

## 8. Runtime architecture

Do not couple UI/editor code directly to Android process-launch details.

Design around an interface conceptually similar to:

```text
PicoRuntimeBackend
  detect_runtime()
  import_runtime(...)
  validate_runtime()
  launch_cart(cart, options)
  stop()
  capabilities()
```

Likely first backend:

- Android;
- user imports official ARM64/Raspberry Pi PICO-8 build;
- a small Linux/proot-style compatibility layer launches it;
- Android-specific video/audio/input/interoperation belongs behind the backend/platform layer.

Future backend:

- Linux handheld;
- launch a compatible user-provided official PICO-8 build more directly.

Do not assume the first Android implementation is the permanent architecture.

## 9. Standard vs extended cartridges

PikoNest has two conceptual capability levels.

### Standard cartridge

- ordinary PICO-8;
- no PikoNest-specific runtime dependency;
- must verify in official PICO-8;
- preferred/default project type.

### PikoNest-enhanced cartridge

May optionally use PikoNest bridge features such as:

- network services;
- Link Play infrastructure;
- achievements/integration hooks;
- personalized online cartridge account data.

The file should still remain a valid `.p8`, but enhanced behavior may only function inside PikoNest.

Never make enhanced behavior an accidental dependency of standard projects.

## 10. Personalized online cartridges

The intended online-cart model is unusual and deliberate.

After account/character creation, the server returns a high-entropy **cartridge token**. PikoNest writes that token into a reserved data area of that user's personalized cart.

The exact encoding/location inside a standard `.p8` is **not decided yet**. Do not prematurely lock it to gfx/map/code comments until a round-trip-safe design has been tested.

Authentication concept:

```text
personal cart token + user PIN -> server authentication
```

The PIN is checked server-side and rate-limited. A copied token alone should not be sufficient to log in.

The user's account password remains for account creation/recovery/management rather than routine launches.

Required UX:

- bind a clean cart to an account;
- request PIN on launch;
- `Share Clean Cartridge` creates/exports a copy with account binding removed;
- `Factory Reset Cartridge` removes the token/binding and returns the cart to an unbound state;
- server-side token revocation must be possible.

See `docs/ONLINE_CARTRIDGES.md`.

## 11. Multicart

Use normal PICO-8 multicart mechanisms rather than inventing a different game packaging model.

PikoNest should hide unnecessary complexity for beginners. The UI may present multiple carts as:

- regions;
- chapters;
- dungeons;
- scenes;

while retaining standard underlying PICO-8 behavior.

## 12. Keep technical facts separate from experiments

Some ideas are confirmed product principles; others are research tasks.

Confirmed principles include:

- official runtime supplied by user;
- Android first / Linux later;
- `.p8` compatibility;
- playful learning;
- mechanics library;
- controller-first UI.

Research/experimental areas include:

- exact Android official-runtime wrapper implementation;
- native bridge between a running official PICO-8 process and PikoNest;
- transparent Link Play;
- online-cart transport;
- exact reserved token encoding inside `.p8`;
- debugging/state capture possibilities.

When implementing experiments, keep them isolated. Do not reshape the entire core around an unproven trick.

## 13. Architecture preference

Favor clear layers:

```text
UI / interaction
      ↓
Application workflows
      ↓
Portable domain/core
      ├─ P8 project model
      ├─ parser/writer
      ├─ mechanics
      ├─ learning model
      ├─ library/project metadata
      └─ compatibility/budget analysis
      ↓
Ports/interfaces
      ├─ runtime
      ├─ filesystem/storage
      ├─ input
      ├─ network/bridge
      └─ platform services
      ↓
Android adapters now / Linux adapters later
```

The exact framework/language for the app has not been frozen by this document. Do not make a major framework decision solely because it is convenient for a first proof of concept; document the tradeoff if/when such a decision is made.

## 14. Documentation discipline

Owner requirement (2026-10-11): maintain root `PROJECT_STATUS.md` and
`CHANGELOG.md` after every completed meaningful work batch. These are the
plain-language English sources for posts and website updates. PROJECT_STATUS
is a dated current snapshot: demonstrated capabilities, design-only work,
remaining limits, next steps and suitable screenshots. CHANGELOG records dated
user-visible changes, actual validation and material limitations, newest first.
Backfill only from verified records and state the covered period. Distinguish
implemented behavior, prototypes, plans and owner acceptance; lab versions are
not releases. Link evidence and image provenance, avoid private details, and
keep wording understandable without task IDs or implementation jargon.
Update both in the same change as the work they describe; meaningful docs/design
batches count, routine checks alone do not need filler entries. Detailed technical
status stays in `docs/STATUS.md`, sequence in `docs/ROADMAP.md`, task IDs in
`docs/BACKLOG.md`; the two public files summarize these without replacing them.

Owner decision (2026-10-06): GitHub Actions are disabled. Keep builds and tests
local; do not introduce CI workflows, bot updates, automated merges or automated
releases without a new owner decision. Static issue/PR templates are allowed.
Do not commit purchased runtime archives, signing material or local agent state.
Owner approval (2026-10-06): original code uses MIT; preserve separate third-party
terms. Legacy purchased runtime archives were removed from published Git history
after a private backup. Do not reintroduce pre-cleanup history or private backups.
Further history rewrites or license-scope changes need a separate owner decision.


Owner workflow clarification (2026-10-04): batch development into complete user
scenarios with several related operations. Do not end every tiny tool change with
a full build/install/screenshot cycle. Use focused core checks during implementation,
then build, install and capture evidence once for the completed batch. Repeat only
when a failure, new change or unresolved concern requires it. Preserve meaningful
verification and data safety without repetitive checks.

### Asset library, first-run setup and terminology

Owner requirements: reusable user-created and extracted cartridge assets belong
in a persistent cross-project library; first-run setup chooses existing games,
Splore downloads, own projects and library/data locations, then imports and
automatically prepares the user's correct official PICO-8 archive.
See `docs/ASSET_LIBRARY.md` and `docs/FIRST_RUN_SETUP.md` for scope, dependencies,
storage ownership, backend-specific archive guidance and acceptance gates.
These are required product workflows. Android lab 0.0.11 implements a bounded
sprite-only cross-project library with independent pixels and explicit insertion.
Lab 0.0.13 also imports single text `.p8` files for resource extraction.
Lab 0.0.14 exports a selected saved cart byte-for-byte to a new external `.p8`,
with readback verification. This is not folder setup, dependency/library backup,
or Share Clean Cartridge; raw export preserves any source bindings unchanged.
These are historical 0.0.14 limits. Later PNG/include/folder/runtime slices exist;
the current backlog owns their remaining scope. Complete multi-type reuse and
independent onboarding remain unfinished. App-private storage is not the final
user-folder model.

Use accurate user-facing names: sprite, animation frame, tile, map, background,
SFX and music. Do not call every visual resource a generic "drawing". Background
describes a role; retain its actual sprite/map/layer representation underneath.
Library insertion must materialize ordinary PICO-8 data/code in the target cart;
standard carts must not require the external PikoNest asset library at runtime.

When a major decision is made:

- update the relevant file in `docs/`;
- distinguish accepted direction from experiment/TBD;
- do not silently contradict these project invariants;
- if a requested implementation would break PICO-8 compatibility or platform portability, flag that explicitly before baking it in.

## 15. Near-term priority order

Current source/package (2026-11-02): lab 0.0.91 connects a portable typed
library repository and local/SAF adapters for sprites, parameter presets and the
shared sprite buffer. Asset library → Start offers verified activation/reconnect
and explicit internal originals. Project/library locations are independent;
onboarding and startup recovery report both. Raw migration bytes are preserved;
historical preset labels permit explicit metadata edits. Recover pending saves
before enumeration to avoid hiding a resource during an interrupted rename gap.
See docs/EXTERNAL_LIBRARY.md and docs/showcase/0.0.91-en/README.md. 89 local suites
and integrated packaging are recorded; native/provider/visual/physical/novice/owner
acceptance remains open. Owner reaffirmed on 2026-11-02: do not touch the handheld.
Keep all device actions paused until explicit reauthorization. Next complete a
bounded full backup/restore workflow, then Splore ownership/indexing. Keep private
recovery/state and proprietary runtime exclusions explicit; public APK release
still requires separate owner approval. New audio/animation library types are not
implemented by this storage work.

Previous source/package (2026-11-01): lab 0.0.90 connects external working
Projects through SAF, verified candidate activation and a checked atomic location record.
Project reads recover pending retained-version save journals; unknown modifications
or missing access block rather than silently using internal originals. Reconnect
requires the same tree; explicit internal selection opens older originals without
merging newer external changes. All versions are retained. Private journals remain
required for interruption recovery; complete reinstall backup/restore is unfinished.
See docs/EXTERNAL_PROJECTS.md and docs/showcase/0.0.90-en/README.md. 88 local core
suites and APK packaging are recorded; Android/provider/visual/physical/novice/owner
acceptance remains open. Console use stays paused and public APK release still
requires separate owner approval. Next connect library persistence and activation,
then complete full backup/restore and Splore ownership plus authorized device journeys.

Previous source/package (2026-11-01): lab 0.0.89 routes all project workflow
operations through portable ProjectRepository.Storage. MainActivity no longer
receives project File/AtomicFile objects. ProjectStore is the local adapter with
source recheck under a shared process lock, staged cart/title readback and existing
atomic writes/paths. See docs/STORAGE_COPY.md and docs/showcase/0.0.89-en/README.md.
40 new checks exercise real editor Save/Undo/Redo and failure/conflict paths; 87
local core suites passed. External working storage is not active. Next implement
the SAF project adapter and journaled activation/reopen/access-loss recovery, then
the library port and activation. Preserve IDs, cart bytes, originals and drafts.
Console use remains paused; native/provider/physical/owner acceptance and the
separate owner APK release gate remain open.

Previous source/package (2026-11-01): lab 0.0.88 adds explicit verified external
copies for projects and library via Folders → select Projects/Data → Start. Unique
candidate directories, SHA-256 readback/final recheck, durable destination and
explicit Resume preserve originals. Partial conflicting files require a new copy;
no automatic overwrite or cleanup. See docs/STORAGE_COPY.md and local evidence in
docs/showcase/0.0.88-en/README.md. Working storage remains private; this is not
external activation or full preference/draft/save backup. 86 local suites and APK
packaging passed. Device/provider/visual/physical/owner acceptance remains open.
Next introduce a shared persistence port and external project/library activation;
reuse verified transfer, preserve originals and journal the switch. Console use
remains paused; the separate owner public-APK release gate remains in force.

Previous source/package (2026-11-01): lab 0.0.87 adds a skippable English
first-entry guide with saved progress and Folders re-entry. Games connects to the
existing Play index after a durable grant/check; cancelled/stale results cannot
publish a replacement. Purchased Raspberry Pi ZIP import continues into preparation
without automatic launch; Test is explicit and failed preparation can retry the
saved verified candidate. Projects/library/Splore still use app-private storage;
external folder intentions remain reserved, not active. See FIRST_RUN_SETUP and
docs/showcase/0.0.87-en/README.md. Lab 0.0.86's two editable starters and contextual
help remain available through the same general tools, alongside Blank.

Console use remains paused: no device actions until the owner explicitly allows
it. Native/runtime, physical-controller, novice and owner acceptance remain open
for labs 0.0.78–87 and issue #17. Next independent block: verified, journaled
external project/library migration and activation with cancellation/recovery and
original-data preservation. Then finish Splore ownership/indexing and backup/update.
Do not claim ACC-06 or full onboarding from the local guide. Remaining core/library,
collision/door/parallax, broader audio and learning work stays open. Do not substitute
more starter variants for these gaps. Device journeys wait for authorization;
public APK publication needs separate owner approval.

Historical source/package record (2026-10-23): lab 0.0.78 implements Game view animation
sequences and movement/toggle-state bindings. Local suite/build and focused
recovery checks passed. Only an initial APK install/project-copy path was checked;
the owner requested no further console use during this batch. Final installation,
animation UI/runtime/export/screenshots and physical/novice/owner acceptance stay
open. Do not use the device again until the owner reauthorizes it. Continue code
and docs independently; next functional block is standard SFX creation/event
binding. See `docs/GAME_ANIMATION.md` and `docs/showcase/0.0.78-en/README.md`.

Current native baseline (2026-10-18): lab 0.0.77 adds partial UX08 to Game view:
movement, contact collect/win/loss, linked switches, goals and restart. Two Blank
UI-authored games reached official runtime and exact export; the collection
export also ran outside PikoNest. Behavior survives placement/appearance edits,
Undo/recovery and source checks. This is a bounded 16-sprite ordinary-Lua recipe,
not a universal object model or complete beta. Keep unknown Lua intact and All
tools reachable. Next connect N/S animation/audio workflows to the same creation
path; broader map/rules/storage/modern-target and acceptance work remains required.
See `docs/GAME_BEHAVIORS.md` and `docs/showcase/0.0.77-en/README.md`.
Physical-controller, novice and owner acceptance remain open.


The foundation-first list below is the original bootstrap order. The launch,
round-trip and bounded controller experiments now exist. Follow the current
completion path in `docs/ROADMAP.md` and the basic-editor audit in `docs/CORE_TOOLS.md`:
G04.2 connects sprite/map editing to game uses in 0.0.62; G03.4 adds map-region/shared
review in 0.0.63 and N01.3 connects recognized animations to those uses in 0.0.64.
N02.3 connects camera management in 0.0.65. UX02/UX03 add shared navigation and
editor-state pilots in 0.0.66–67; 0.0.68 connects existing background strips without
a Lua cursor (N03/G04, UX04). Next connect M1/M2 creation workflows, alongside remaining
runtime/storage work. See `docs/UX_AUDIT.md`; new visual/interaction decisions
still need owner review. Do not mistake time-since-run animations for state/event bindings.
Do not keep extending launcher polish or template-specific controls as a substitute
for missing general tools. Close tasks with explicit
scope/evidence, and keep owner acceptance separate from technical test results.

Until the foundations are proven, prioritize:

1. official PICO-8 runtime launch POC on Android;
2. robust `.p8` parse/write round-trip tests;
3. portable project/core model;
4. controller/touch input abstraction;
5. minimal library + launch shell;
6. minimal create/edit/test loop;
7. mechanics + contextual learning;
8. polish, online and advanced experiments later.

See `docs/ROADMAP.md` for more detail.
