# Stage 3 — Playable prototype: IRONWAKE

## Delivered

- `game/src/Ironwake.java`: complete standalone Java 17 Swing game, no third-party libraries or external assets.
- `game/README.md`: run instructions, controls, gameplay loop and implemented systems.
- `.github/workflows/game-build.yml`: Java compilation, headless gameplay smoke test, runnable JAR packaging and artifact upload.

## Prototype systems

- 25×17 procedural battlefield with obstacles, salvage deposits and three relay objectives.
- Headquarters, enemy command core, generator, extractor, barracks, turret and repair bay.
- Scrap economy and autonomous worker salvage.
- Direct WASD control of the Vanguard hero; hero EMP pulse consumes power and damages nearby hostiles.
- Friendly Scout, Gunner and Heavy production; hostile Raider and Brute waves.
- Unit selection, right-click movement orders, automatic target acquisition, projectiles and health.
- Relay capture changes the enemy reinforcement interval; holding all three weakens incoming units and exposes the enemy core.
- Victory when the core is destroyed after all relays are held; defeat if the Vanguard or headquarters is destroyed.
- Pause/restart and status HUD.

## Verification

**Verified in GitHub Actions:** [Build Ironwake run 46152101072](https://github.com/filuiss742-stack/Art-of-wasteland-/actions/runs/46152101072)

- Java 17 compilation: passed.
- Headless smoke test: passed; output `IRONWAKE_SMOKE_TEST_OK`.
- Runnable JAR packaging: passed.
- Artifact upload: passed.

The generated artifact is available on the Actions run page under **Artifacts → ironwake-java-build**.

## Not yet verified

- Full interactive playthrough with a human at the desktop.
- Balance, long-session performance, and edge cases from repeated combat/capture cycles.
- Visual polish, sound, campaign progression, persistent save/load and modular robot part customization.

This is a functioning first prototype, not a claim that the entire future game is complete. The legacy JARs and `main` branch were not modified.
