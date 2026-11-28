# Stage 2 — Original game concept selection

## Ten candidate concepts

| # | Concept | Core loop | Why it was kept/rejected |
|---:|---|---|---|
| 1 | Modular robot factory RTS | Salvage → assemble chassis/weapons → expand base → destroy rival factory | Strong source fit, but too close to Wasteland without a new strategic layer. |
| 2 | Relay Siege | Secure relay nodes → disrupt enemy reinforcement routes → push the front → destroy command core | **Selected.** Makes map control directly alter enemy pressure and creates a clear strategic objective. |
| 3 | Mobile convoy survival | Move a walking base between salvage sites while defending its convoy | Interesting logistics, but changes the whole game into escort/path planning. |
| 4 | Multi-base supply war | Build outposts, connect supply corridors and starve isolated bases | Strong RTS layer, but too broad for the first playable slice. |
| 5 | Squad extraction | Deploy a small robot squad, retrieve modules, extract before reinforcements arrive | Better as a separate tactical mode than the central game. |
| 6 | Wasteland campaign generator | Complete randomized missions and carry resources/units between maps | Good campaign extension, not a distinctive core combat loop. |
| 7 | Hero-led RTS | Directly control one elite commander while issuing orders to produced squads | **Kept as a core layer.** Gives the battle a readable personal risk and a strong player skill ceiling. |
| 8 | Modular robot roguelite | Build a robot from salvaged components and survive escalating arenas | Too focused on one unit; loses base/territory strategy. |
| 9 | Adaptive siege defense | Defend a base against enemy waves that adapt to defenses | Viable but generic without a map-control objective. |
| 10 | Power-grid warfare | Build generators and power links, then disable enemy energy infrastructure | Good secondary system; too abstract as the only objective. |

## Selected concept: IRONWAKE: BROKEN FRONT

A real-time tactical base-builder combining Wasteland's salvage/production/robot-unit vocabulary with Art of War 2's continuous battlefield simulation, multi-unit state and map control.

### Core loop

1. Workers recover scrap from field deposits.
2. The player spends scrap on infrastructure and unit production.
3. The player directly pilots the Vanguard hero while selecting and moving supporting squads.
4. Friendly units contest three relay positions.
5. Each secured relay increases the enemy's reinforcement interval; holding all three also weakens arriving hostiles and unlocks the enemy core.
6. The player advances and destroys the command core before the Vanguard or headquarters is lost.

### Win / loss

- **Win:** all three relays are held and the enemy command core is destroyed.
- **Loss:** the Vanguard is destroyed or the player's headquarters falls.
- **Pressure:** enemy waves intensify over time. Capturing relays pushes back the reinforcement schedule, making territorial control strategically meaningful rather than a score-only side objective.

### Player verbs

Move, select, issue move orders, salvage, build, produce, capture, repair, fire, and trigger an EMP pulse.

### What is new

- A directly controlled hero is embedded in a conventional RTS economy and squad layer.
- Relay capture changes the rate and strength of enemy reinforcement, so front-line geography changes the simulation itself.
- The hero is a hard defeat condition; the player cannot simply trade it away while the base survives.
- The first prototype uses readable procedural graphics and no external dependencies, keeping the code and mechanics accessible for future extension.

### Source lineage

- Wasteland: salvage/building/production, power, modular robot archetypes, capture and tactical orders.
- Art of War 2: continuous map simulation, unit movement/combat state, mission state and real-time battlefield control.
- The relay-reinforcement rule and Vanguard defeat rule are original design additions, not claims about either source game's exact implementation.
