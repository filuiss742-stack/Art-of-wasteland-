# Stage 1 — Legacy J2ME reverse engineering

Date: 2026-11-28. Sources are the two original JARs on `main`; no original file was changed.

## Toolchain and reproducibility

The isolated GitHub Actions workflow checks out `analysis/reverse-engineering`, installs Temurin 17, downloads CFR 0.152 from Maven Central, inventories and extracts both JARs with the standard `jar` / `unzip` tools, runs `javap -c -p -constants` on extracted classes, and runs CFR against each original JAR. Reports, per-class bytecode, decompiled Java, and diagnostics are committed under `analysis/results/` and `analysis/logs/`.

- Successful reverse-engineering run: [run 3](https://github.com/filuiss742-stack/Art-of-wasteland-/actions/runs/46151672675)
- Full bytecode/decompilation rerun with per-class logs: [run 4](https://github.com/filuiss742-stack/Art-of-wasteland-/actions/runs/46151778340)
- CFR: 0.152; Java: Temurin 17.
- The second JAR has overlapping ZIP components. `unzip` reports `invalid zip file with overlapped components (possible zip bomb)`; the standard JDK `jar xf` path succeeded in the successful run, so no custom archive parser was needed.
- CFR emitted partial-decompilation notes for a small number of complex methods (notably `e.j(...)` and `h.b()` in Art of War 2). Those methods are not treated as fully understood.
- The source code is heavily obfuscated: short class names and reused one-letter member names make some semantics inferential. Claims below are limited to behavior supported by bytecode, fields, constants, resources, and decompiled control flow.

## Game comparison

| Game | Main mechanics confirmed | Interesting implementation details | What to reuse |
|---|---|---|---|
| **Wasteland: Phase One** | Real-time base/robot strategy; resource and power infrastructure; production buildings; robot assembly from chassis/body, tracks/wheels, armor and weapon modules; unit orders and objective/mission states; capture of hostile/neutral structures. | `Wasteland` is the MIDlet lifecycle; `c` is the large `GameCanvas` + `Runnable` game controller/simulation; `a` is the sound-player wrapper; `b` maps two control keys (-6/-7); `d` contains large balance/geometry tables, including light/medium/heavy labels. Resources include `lev1.dat`–`lev3.dat`, `text.dat`, robot/building graphics, and weapon sounds. | Salvage economy, production infrastructure, modular unit identity, capture orders, and readable mission objectives. |
| **Art of War 2: Global Confederation** | Real-time map-based tactical combat with unit/faction state, movement/pathing, combat, mission progression and saved state. | `aow2` is the MIDlet; `a` is the main `Canvas` + `Runnable` controller and owns 128×128 map/state arrays and rendering buffers; `g` holds large battlefield/unit/path-state arrays and the simulation routines; `e` owns mission/session state and `RecordStore` persistence; `d` handles sprite/font/text drawing; `h` is network communication; `f` contains carrier/store/licensing configuration. Archive resources include `map1`–`map15`, tile/sprite data and UI assets. | Large tactical maps, multi-unit real-time simulation, mission state, map-specific scenarios, and compact HUD presentation. |

## Reverse-engineering evidence

### Wasteland

- The MIDlet starts a `GameCanvas` implementing `Runnable`, establishing a continuous real-time loop rather than a turn-based interface.
- The main controller `c` contains dense map, entity, state, movement and combat arrays. The decompiled logic includes unit-state transitions and movement/attack handling.
- Extracted class/resource strings explicitly include construction, production, robot bodies, tracks/wheels, machine gun, cannon, laser, rocket launcher, armor, anti-gravity modules, factories, metal/chemical plants, power stations, bases, capture, enemy/neutral structures, guard/breakthrough/march/capture orders, objectives and mission completion/failure.
- `d` includes balance arrays and the labels for light, medium and heavy categories. Exact meanings of every numeric table remain uncertain due to obfuscation.
- Audio wrapper `a` loads resources from `/sound/`, creates Java ME media players and exposes start/stop/loop/volume operations.

### Art of War 2

- `aow2.startApp()` creates the main `a` canvas and starts it on a new thread. `a` implements `Runnable` and contains the large map arrays; the bytecode and decompiled code show per-frame/resource loading and map-state processing.
- `g` is the battlefield logic class. Its state includes arrays dimensioned for two sides, multiple player slots, hundreds of map/entity entries, movement/path state and per-unit timers. The decompiled routines update movement, unit states, target selection and combat resolution.
- `e` contains mission/session data, score/records, saved state through `RecordStore`, and text/mission parsing. The exact high-level meaning of all obfuscated fields cannot be assigned safely.
- `d` manages glyph/sprite metrics and draws text/sprite segments using image buffers.
- `h` performs asynchronous HTTP communication. Its method `b()` is only partially decompiled by CFR; no gameplay feature is inferred from that failure.

## Confidence boundaries

**Confirmed:** the high-level systems above, class roles where visible from inheritance/field references, resource names, map dimensions/arrays, and the J2ME lifecycle.

**Not confirmed:** exact names/meaning of every unit type, complete balance values, complete AI strategy, every map's objectives, and the full implementation of the CFR-failed methods. No claim is made that every original mechanic has been reconstructed line-for-line.
