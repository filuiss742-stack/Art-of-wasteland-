# WRECKLINE RTS

A Java 17 desktop real-time strategy prototype. The first release is a large-map player-versus-AI match built around Wasteland-style modular combat machines and Art of War 2-scale real-time map play.

## Build and run

Requires JDK 17 or newer.

```sh
mkdir -p build/classes
python3 tools/extract_original_assets.py
mkdir -p build/classes/assets/original
cp -R build/assets/original/. build/classes/assets/original/
javac -encoding UTF-8 -Xlint:all -d build/classes game/src/Wreckline.java game/src/WrecklineRTS.java
printf 'Main-Class: WrecklineRTS\n' > build/MANIFEST.MF
jar cfm build/wreckline-rts.jar build/MANIFEST.MF -C build/classes .
java -jar build/wreckline-rts.jar
```

If original resources are unavailable, the game has procedural fallback rendering; the asset extraction script expects the two original JAR files in the repository root.

## Controls

- Left click: select a friendly unit.
- Right click: move selected unit; move combat units to a building's yellow capture lane to capture it.
- Arrow keys: pan the large map.
- 1: queue tank at HQ.
- 2: queue scavenger (after research).
- 3: research scavenger.
- 4: research advanced cannon module.
- 5: repair a disabled laboratory.
- 6: install advanced cannon on the selected tank (after research).
- B: enter expensive factory construction mode; left click a free tile area.
- P: pause.
- R: restart after victory/defeat.

## Match rules

Capture both abandoned factories to establish the economy. Factories produce credits and industrial materials. HQ production spends both resources and is constrained by the army cap. The laboratory is the only research building per side; capturing/destroying it pauses research until expensive repair. Research unlocks scavengers and the heavy cannon module. Scavengers clear ruins: intact ruins block movement and provide cover; clearing them removes the cover for both factions and grants resources. Capture the enemy HQ's dedicated lane to win; losing your own HQ lane means defeat.

## Tests

```sh
java -Djava.awt.headless=true -cp build/classes WrecklineRTS --test
```

The GitHub Actions workflow compiles both the preserved earlier prototype and the RTS, runs both test suites, launches the actual RTS window under Xvfb, captures a screenshot, and uploads the runnable JAR plus evidence.

 
