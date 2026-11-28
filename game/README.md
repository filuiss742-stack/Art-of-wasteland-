# WRECKLINE RTS

Java 17 desktop real-time strategy prototype. The first playable queue is a large-map battle between Rift's network AI (player) and alien command (computer opponent). Combat vocabulary and original resources are based on the reverse-engineered Wasteland: Phase One archive; map-scale RTS structure is informed by Art of War 2. See [DESIGN.md](DESIGN.md) for the authoritative full brief and later expansion queue.

## Build and run

Requires JDK 17 or newer. From the repository root:

```sh
python3 tools/extract_original_assets.py
mkdir -p build/classes/assets/original
cp -R build/assets/original/. build/classes/assets/original/
javac -encoding UTF-8 -Xlint:all -d build/classes game/src/Wreckline.java game/src/WrecklineRTS.java
printf 'Main-Class: WrecklineRTS\n' > build/MANIFEST.MF
jar cfm build/wreckline.jar build/MANIFEST.MF -C build/classes .
java -jar build/wreckline.jar
```

If original resources cannot be extracted, terrain has a procedural fallback. The JAR contains the extracted resources used by the game and can be run directly with `java -jar wreckline.jar`.

## Match

- One large 56×40 map, player versus AI, fog of war and exploration.
- Each faction starts with one HQ. Two neutral abandoned bases and two neutral factories can be captured.
- Bases produce combat machines; factories produce credits and industrial materials.
- Base capture takes longer than ordinary factory capture. Capture can be interrupted by leaving the lane or by contesting forces.
- Losing the HQ does not end the match while another controlled base remains. Production continues from reserve bases. Research is paused while the owner's HQ is controlled by the enemy.
- Each side has one laboratory at its HQ. It unlocks the scavenger and an advanced cannon module. Destroyed labs require expensive repair; unlocked technology persists.
- Scavengers clear ruins for resources. Intact ruins block movement and provide cover to nearby machines; clearing removes the cover for both sides.
- Army cap applies to both factions. AI uses local vision and must scout to find targets; it receives no hidden resource or production bonuses.
- Victory/defeat occurs only when one side has lost all controlled bases. The introductory briefing is skippable; match events and both endings are shown in-game.

## Controls

- Any key / click: dismiss the skippable opening briefing.
- Left click: select a friendly unit.
- Right click: move selected unit; move a combat unit onto a building's marked capture lane.
- Arrow keys: pan the map.
- 1: queue tank at an available owned base.
- 2: queue scavenger (after research).
- 3: research scavenger.
- 4: research advanced cannon module.
- 5: repair a destroyed laboratory (requires the main HQ to be back under your control).
- 6: install the advanced cannon on the selected tank.
- B: enter expensive factory construction mode; left click a free area.
- P: pause.
- R: restart after victory or defeat.

## Automated tests

```sh
java -Djava.awt.headless=true -cp build/classes WrecklineRTS --test
```

The CI workflow compiles the legacy prototype and RTS, runs both test suites, starts the Swing game under Xvfb, captures a screenshot and publishes a runnable JAR with validation evidence. The RTS tests cover capture/interruption, factory income, base production, research, lab access and repair, scavenging, restart, and both factions' HQ-loss/reserve-base/last-base rules.

## Scope boundary

This is the first playable implementation, not a finished commercial release. Combat and AI remain simplified compared with the original Wasteland/Art of War titles. Full part-by-part chassis damage, broad original unit roster, polished tactical AI, balance playtesting and the later systems (battle scrapyards, roads, bridges, power plants, radio towers and neutral war machines) remain future work. No internet images are embedded.
