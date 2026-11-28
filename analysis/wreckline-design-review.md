# Wreckline design review and mechanic traceability

## 1. Provenance: what the prototype actually took from the source games

The class names below are the original obfuscated J2ME class names from the checked-in CFR output. Obfuscated one-letter names are not semantic identifiers; only the visible inheritance, method signatures, fields, constants and control flow are attributed. The exact semantics of individual methods in Art of War 2's `g` are not claimed where CFR could not give a reliable name.

| New-game mechanic | Source | Original classes / methods / evidence | New implementation |
|---|---|---|---|
| Real-time battlefield update | Art of War 2 | `a` extends `Canvas`, implements `Runnable`; `run()`, `paint(Graphics)`; `g` owns the battlefield simulation state and update routines. | `Wreckline.updateWorld()`, `updateUnit()`, `updateShots()`; Swing timer. |
| Tactical unit movement, pathfinding and orders | Both, strongest direct evidence in Art of War 2 | Art of War 2 `a.keyPressed()`, `pointerPressed()`, `pointerDragged()`; `g` has large map/entity/path state arrays and movement/path-processing methods. Wasteland `c` extends `GameCanvas`, implements `Runnable`, and exposes `keyPressed()` / `keyReleased()`. | `issueMove()`, `move()`, `moveToward()`, `nextPathTile()`, `updateUnit()`; mouse and keyboard handlers. |
| Large map / terrain grid as tactical state | Art of War 2 | `a` owns `byte[128][128]` and `short[128][128]` map arrays plus rendering buffers; `g` owns multiple 400-entry entity/path arrays and 2D/3D state arrays. | `terrain[][]`, map drawing and movement blocking in `Wreckline`. Map size and data format are new, not copied. |
| Multi-unit combat simulation | Art of War 2 | `g` contains two-side arrays such as `byte[2][101][50]`, multiple 400-element arrays, and numerous routines called from the battlefield controller; `a.run()` drives the live canvas. | `Unit`, `nearestEnemy()`, `updateUnit()`, `applyDamage()`, `updateShots()`. |
| Continuous base/production/economy layer | Wasteland | `c` is the large `GameCanvas` + `Runnable` controller and contains the map/entity/state logic; its decompiled data and resource strings identify factories, metal/chemical plants, power stations, production and capture. | `scrap`, `Deposit`, `Structure`, `updateWorker()`, `assemble()`. |
| Modular vehicle identity | Wasteland | `c` contains the main simulation and unit state; `d` contains large static balance/geometry tables and the light/medium/heavy labels. Archive strings/resources explicitly reference robot bodies, tracks/wheels, armor, anti-gravity and weapon modules (machine gun, cannon, laser, rocket launcher). | `Chassis`, `Weapon`, `Armor`; each `Unit` has independent frame, weapon and armor durability. |
| Salvage from battlefield wrecks | New design synthesis grounded in Wasteland's modular robot vocabulary | Wasteland `c` owns the battlefield/entity simulation; `d` contains balance tables. Original strings/resources confirm robot bodies, armor and weapon modules, but not this exact recovery loop. | `Wreck`, `destroyUnit()`, `salvageWreck()`, `updateWorker()`, module stock arrays. |
| Constructed field repair cradle | New project design, informed by Wasteland's buildable production/utility structures | Wasteland `c` is the structure/economy simulation controller; the exact repair-cradle function is not attributed to the original. | `placeRepairCradle()`, `repairCradles()`, `Structure`, C + left-click placement. |
| Component-specific degradation | Original modular robot parts are the inspiration; the damage model is new | Wasteland `c` / `d` support modular units and balance data. No claim that the original has this exact component damage behavior. | `applyDamage()`: armor absorbs first; frame damage slows movement; weapon damage disables firing. |
| Mission end conditions / objective state | Both | Wasteland `c` has mission/objective state and completion/failure handling. Art of War 2 `e` owns session/mission data and persistence state. | `checkEnd()`, `damageStructure()`; destroy enemy foundry or lose command structure. |
| HUD, map and unit presentation | Art of War 2 | `a.paint(Graphics)` and `d` sprite/font/text drawing class. | `paintComponent()`, `drawHud()`, `drawUnit()`, `drawStructure()`. |

### Explicitly not inherited

- **Not copied from Art of War 2:** no specific faction, campaign, map, unit roster, mission script, network feature or save format.
- **Not copied from Wasteland:** no original robot designs, numeric balance tables, level data, weapon values, factory layout or exact production UI.
- **Generic RTS conventions:** selecting units, right-click movement, resource deposits, a headquarters, enemy base and victory/defeat states. These are genre conventions, not novel source-game discoveries.
- **New design:** salvageable wreck components, independent component durability, weapon disablement, mobility degradation, finite module inventory, production depending on recovered battlefield hardware, and a buildable repair cradle that consumes scrap to restore components.

## 2. Central mechanic: the battlefield is the parts supply chain

Working title: **WRECKLINE: FIELD ASSEMBLY**.

The defining loop is not "capture a point to get a bonus". It is:

1. Assemble a vehicle from three scarce physical modules: chassis, weapon and armor.
2. Commit it to a real-time battlefield where each module has its own durability.
3. Damage can strip armor, cripple the chassis (reducing speed), or destroy the weapon (removing its attack capability).
4. A destroyed machine becomes a wreck. Only modules that survived destruction can be recovered.
5. Recovery units must physically reach the wreck and spend time dismantling it.
6. The recovered modules return to the finite assembly inventory and determine which new vehicle can be built.

This links Wasteland's modular robot construction to Art of War 2's continuous multi-unit battlefield simulation: tactical engagements decide not only who controls space, but what equipment the player can afford and what force composition is possible next. A win can leave the player with a badly depleted parts pool; a costly retreat can preserve valuable modules. Every attack, retreat, repair/recovery decision and production choice changes the next battle.

**Counterfactual test:** remove module-specific damage and wreck recovery, and the game collapses into a conventional RTS with generic hit points and generic resource income. The distinctive production/economy/tactics loop disappears. The mechanic is therefore structural, not an optional upgrade.

**Novelty claim:** this is a design synthesis for this project, not a claim of being the first game ever to use modular vehicles, salvage or component damage. The specific combined rules are original to this prototype.

## 3. What changed in the prototype

- New entry point: `Wreckline` in `game/src/Wreckline.java`.
- Removed relay capture, wave pacing and EMP as the central loop.
- Replaced generic hit points with chassis / weapon / armor durability.
- Replaced passive unit production with finite component inventory.
- Added physical wrecks and timed recovery by the recovery unit.
- Added a buildable repair cradle (45 scrap) that restores armor, frame and weapon modules near the structure, consuming scrap.
- Added tactical movement with grid pathfinding around blocked tiles, auto-engagement, structure damage and clear victory/defeat.
- Kept the old `Ironwake.java` file as an archived technical reference; it is no longer the active game entry point.

## 4. Scope boundary

No campaign, save system, multiplayer, extra factions, large content roster, external art or internet images are added in this pass. The focus is the central loop and verifiable match scenarios.
