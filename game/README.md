# IRONWAKE: BROKEN FRONT

An original, self-contained Java 17 real-time tactical base-builder created in a separate `game/` directory. The legacy J2ME JARs remain untouched.

## Run

Requirements: JDK 17 or newer.

```sh
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes game/src/Ironwake.java
java -cp build/classes Ironwake
```

Headless logic smoke test:

```sh
java -Djava.awt.headless=true -cp build/classes Ironwake --smoke-test
```

## Controls

- **WASD** — move the Vanguard hero.
- **Left click** — select a friendly unit.
- **Right click** — issue a move order to the selected squad.
- **1–5** — choose a building, then click an empty battlefield tile.
- **Q / G / E** — produce Scout / Gunner / Heavy units (requires a Barracks).
- **Space** — Vanguard EMP pulse (25 power).
- **P** — pause; **R** — restart after defeat or victory.

## Core loop

Recover scrap with worker units, build power and production infrastructure, assemble squads, and push through three relay positions. Each captured relay reduces enemy reinforcement pressure. With all three secured, destroy the enemy command core. The Vanguard is a unique frontline unit: if it falls, or the headquarters is destroyed, the operation is lost.

## Implemented systems

- Real-time simulation and enemy reinforcement waves.
- Scrap economy, worker salvage, power, construction and unit production.
- Vanguard direct movement and EMP ability.
- Squad selection and move orders.
- Scout, Gunner, Heavy, Raider and Brute unit archetypes.
- Three contested capture relays that affect enemy reinforcement rates.
- Turret defense, repair bay, unit combat, projectiles and health.
- Victory/defeat conditions and procedural battlefield layout.

The presentation uses procedural vector graphics so the prototype is playable without external assets. No TODOs or external libraries are required.
