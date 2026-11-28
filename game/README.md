# WRECKLINE: FIELD ASSEMBLY

Java 17 real-time tactics prototype. The game is built around component-level vehicle damage and recovering surviving modules from battlefield wrecks.

## Run

```sh
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes game/src/Wreckline.java
java -cp build/classes Wreckline
```

## Controls

- WASD: move selected unit.
- Left click: select a friendly unit.
- Right click: move selected unit.
- 1/2: select chassis (tracks / hover).
- 3/4/5: select weapon (machine gun / cannon / rocket).
- 6/7: select armor (light / heavy).
- B: assemble a vehicle from the selected modules (28 scrap).
- C, then left click: construct a repair cradle (45 scrap); nearby units recover armor, frame and weapon integrity using scrap.
- P: pause.
- R: restart after victory or defeat.

## Central loop

Assemble vehicles from finite chassis, weapon and armor stocks. Fight in real time. Armor absorbs damage; a damaged chassis slows down; a destroyed weapon cannot fire. Destroyed vehicles leave wrecks. The recovery unit physically travels to wrecks and dismantles surviving modules; those parts return to the assembly stock and shape the next force you can build.

Workers also recover metal from deposits. Destroy the enemy foundry to win; lose the command structure and the match is over.

## Tests

`java -Djava.awt.headless=true -cp build/classes Wreckline --test`

The GitHub Actions workflow additionally launches the actual Swing window under Xvfb, captures a screenshot, and stores test logs and screenshot evidence under `analysis/verification/`.
