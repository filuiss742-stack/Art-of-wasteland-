# WRECKLINE — Game Design

## Product definition

A Java desktop real-time strategy game. Its combat and modular war-machine vocabulary are derived from **Wasteland: Phase One**; its battlefield scale, real-time multi-unit control and map presentation are derived from **Art of War 2: Global Confederation**. This is a new game, not a port or a claim that the original games contained every system below.

## Source provenance

| System | Source | Evidence / boundary |
|---|---|---|
| Modular combat machines, chassis, weapons, armor, factories and production | Wasteland: Phase One, decompiled controller class `c` and data class `d`, plus original graphics resources | The archive contains modular machine/building/weapon data and production-related strings. The new simulation rules and balance values are our implementation. |
| Real-time battlefield, multi-unit movement, map, input and rendering loop | Art of War 2, class `a`, simulation/state class `g`, data/render class `d` | Decompiled structure confirms Canvas/Runnable input/render and map/unit state. Exact obfuscated method semantics are not assumed. |
| Original art | Both original JAR archives | Resource extraction is automated; only successfully decoded image resources are used. |
| Capture lanes, fog of war, HQ capture victory, lab research, scavenger, ruins-as-cover, AI strategy and economy rules | New implementation | These are requirements for WRECKLINE, not claimed features of the source games. |

## First release scope (implement now)

### Map and victory
- One large, explorable battlefield, player versus AI.
- Two main bases: one player HQ and one enemy HQ.
- Two neutral abandoned industrial buildings at match start.
- Fog of war: unexplored territory is hidden; explored but currently unseen territory is shown as remembered terrain and remembered structures. Enemy AI uses its own local vision and receives no hidden-state bonuses.
- Capture the enemy HQ through its dedicated, slower capture lane to win. Capturing the player's HQ causes defeat.
- Restart after victory or defeat.

### Buildings and capture
- Units capture buildings by occupying the visible capture lane.
- Ordinary buildings have a shorter capture timer; the main HQ capture timer is substantially longer.
- Capture progress is interrupted when the capturing unit leaves, is disabled, or is destroyed. Enemy units contest and can reset/contest progress.
- Owned factories produce credits and materials. Factories are strategically valuable and exposed when far from a main base.
- Building new structures is possible but intentionally much more expensive than capturing abandoned infrastructure.
- Main bases produce combat machines.

### Economy and laboratory
- Credits pay for production, construction, repair and research.
- Industrial materials from factories pay for advanced machine components.
- One laboratory per side, located at its main base.
- Laboratory research unlocks the scavenger robot and one advanced weapon/component path in release one.
- If the laboratory is destroyed, research pauses. Repairing it is expensive; completed research remains unlocked.
- Scavenger is a lab-unlocked robot that clears ruins and extracts resources.
- Ruins provide cover while intact. Clearing a ruin removes that cover for both factions and yields resources: the player chooses between tactical protection and immediate economy.

### Combat and army limits
- Real-time machine combat with chassis, weapon and armor modules, attack range, cooldown, projectile travel and component damage.
- Army cap prevents runaway snowballing. The AI obeys the same resource costs, production times, army cap, capture timers, fog and research rules.
- AI explores, captures neutral industry, produces, attacks and defends its HQ using only its own vision.

## Later expansion queue (preserve; not part of first release)

1. Battle scrapyards: destroyed machines leave wrecks; scavengers recover surviving parts.
2. Roads: increase vehicle movement speed.
3. Bridges: destructible and repairable crossings.
4. Power plants: visible power links; connected factories stop producing when power is unavailable.
5. Radio towers: reveal map sectors and show enemy movement within their coverage.
6. Neutral old war machines guarding valuable ruins and rare components.
7. Additional robots, chassis, weapons, armor and research branches.

## Architecture requirements

- Keep simulation rules separate from rendering, input and AI decision-making.
- Use data-driven balance constants in one configuration section.
- Represent buildings, capture lanes, production queues, research, ruins, vision and resource flows as explicit state, not hard-coded paint effects.
- Future map features (roads, bridges, power links, radio towers, scrapyards and neutral units) must be addable as entity/system extensions without rewriting the core tick loop.
- AI and player must call the same economy, capture, production, research and combat systems.

## Balance defaults

All initial numeric values live in `WrecklineRTS.Balance`. They are tuning defaults, not reverse-engineered original-game constants.
