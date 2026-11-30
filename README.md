# Always Sprint — modern port matrix

Always keeps players in sprint mode while they move. The mod runs **server-side**
using only vanilla mechanics: it watches each server player's movement and, when
vanilla says sprinting is allowed, calls `setSprinting(true)`. No client mod, no
packets of our own, no hunger bypass, no chat messages — one init line and a
single CI marker file.

All building, testing, and launcher verification happens on **GitHub Actions**.
Nothing is compiled or tested locally.

## Variant matrix (14)

| Version | Fabric | Forge | NeoForge |
|---|---|---|---|
| 1.20.1 | ✓ | ✓ | — (loader did not exist) |
| 1.21.1 | ✓ | ✓ | ✓ |
| 1.21.4 | ✓ | — | ✓ |
| 1.21.8 | ✓ | — | ✓ |
| 1.21.11 | ✓ | — | ✓ |
| 26.3 | ✓ | ✓ | ✓ |

## Workflows

- `build.yml` — 14 matrix legs. Each compiles the variant, runs the JUnit
  `AlwaysSprintLogicTest` suite, verifies a non-empty mod JAR, and uploads the
  JAR plus test results.
- `runtime-test.yml` — 14 positive launcher legs plus 3 vanilla negative
  controls. Each positive leg boots the real Minecraft version/loader headlessly
  with the mod installed and asserts:
  - exactly one `ALWAYSSPRINT_TEST_RESULT: PASS ...` marker,
  - exactly one init line in the log (**no chat spam**),
  - the in-game sprint probe result: `AS_SPRINT_TEST_RESULT: PASS ...`.
  Negative legs assert the marker is absent without the mod.

## MANDATORY: in-game test before any change ships

**Rule:** no merge, release, or upload is allowed unless BOTH workflows are green
on GitHub AND the in-game probe passes on every variant. Compilation plus JUnit
alone is **not** sufficient. This applies to new variants, behavior changes,
loader upgrades, and "trivial" fixes.

### What the mandatory in-game test proves

The CI-only probe mod runs in the real game alongside the product mod:

1. It takes the joined test player and requests movement every server tick.
2. After 30 ticks it asserts the player **is sprinting** (`sprint=true`).
3. After another 30 ticks of continued movement it asserts sprint is **sustained**
   (`sustained=true`).
4. It writes a result file; the workflow fails on any `FAIL`, missing file, or
   extra init lines.

Required result on every positive leg:

```
AS_SPRINT_TEST_RESULT: PASS sprint=true sustained=true
PASS: single init line, no chat spam
```

### Checklist when adding a variant or another mod to this repo

- [ ] `src/main/java/itamio/alwayssprint/SprintRuntime.java` — server tick
      behavior registered on the loader's **server tick** event. Forge 26.3 must
      use `TickEvent.ServerTickEvent.Post.BUS.addListener(...)`; older Forge uses
      `@SubscribeEvent`; Fabric uses `ServerTickEvents.END_SERVER_TICK`;
      NeoForge uses `ServerTickEvent.Post`.
- [ ] Only call `setSprinting(true)` when the player is both moving **and**
      `canSprint()` is true (vanilla gate: sneaking, hunger, air, etc.). Never set
      it when already sprinting — one state change, no packet spam.
- [ ] `src/main/java/itamio/alwayssprint_test/` — `SprintProbe.java` plus the
      loader-specific probe entrypoint.
- [ ] `src/testmod/resources/` — probe metadata (`fabric.mod.json`,
      `mods.toml`, or `neoforge.mods.toml`).
- [ ] `build.gradle` — main `jar` excludes `itamio/alwayssprint_test/**`; add
      `testmodJar`. Fabric < 26.3 also needs `remapTestmodJar`; Forge 1.20.1 also
      needs `reobfTestmodJar`; **Fabric 26.3 and Forge 1.21.1 must not**.
- [ ] `runtime-test.yml` — add the variant to the matrix, stage both mod and
      probe JARs, and keep the in-game result + no-chat-spam assertions.
- [ ] Both workflows green on GitHub with the exact PASS strings above.

All verification is GitHub-only. Do not substitute a local build or a JUnit run
for the in-game test.

## Layout

One self-contained Gradle project per variant: `<version>-<loader>/`. Each has
its own wrapper, gradle.properties, source, resources, and JUnit test.

## Logic

`AlwaysSprintLogic` holds the pure movement/sprint rules (position and velocity
thresholds, vanilla sprint gate). It has no Minecraft dependencies and is
unit-tested on every variant. `SprintRuntime` applies it on server tick using a
`WeakHashMap` of last positions — no client-side code, no mixins.
