# Frontier Relay RTS

A clean, original real-time strategy prototype built with Godot 4.3 and GDScript. This repository replaces the previous Wasteland port project in the current `main` tree.

## Run
1. Install Godot 4.3 or a compatible Godot 4.x release.
2. Open `project.godot` in Godot Project Manager.
3. Run the main scene (F6) or the project (F5).

## Controls
- Left mouse: select a friendly unit.
- Right mouse: issue a move/attack order.
- 1: produce Ranger (80 energy).
- 2: produce Bulwark (180 energy).
- WASD / arrow keys: move camera.
- Esc: clear selection.
- R: restart after victory/defeat.

## Current prototype
- Two teams and neutral capture points.
- Ranger and Bulwark unit classes.
- Basic movement, automatic nearby combat, health bars and selection.
- Capture progress, resource income and unit production.
- Simple AI pressure and HQ capture victory/defeat.
- Procedural map and unit visuals; no third-party game assets.

## Limitations
This is a desktop-input prototype. Touch controls, responsive mobile HUD, pathfinding, audio, save/load and advanced formations are not implemented yet. The CI workflow checks Godot import and headless scene startup; passing CI is not a substitute for manual gameplay testing.
