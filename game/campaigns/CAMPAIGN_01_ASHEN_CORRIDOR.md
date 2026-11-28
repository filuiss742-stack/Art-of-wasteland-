# Campaign I — Ashen Corridor

## Mission 01: The Broken Front

**Format:** single-player RTS, real-time, one authored scenario.  
**Map:** 56 × 40 tiles. The deployment uses the fixed scenario seed 4021 so terrain, ruins and opening positions remain reproducible between restarts.  
**Sides:** Human command network vs. alien command network.  
**Starting force:** 3 human tanks; 3 alien tanks.  
**Starting economy:** 260 credits, 35 materials for the player.  
**Strategic sites:** 2 neutral abandoned command bases, 2 neutral factories, one HQ and one laboratory per side.  
**Army limit:** 14 units per side.

## Briefing

The alien invasion has not ended. Rift's AI managed to seize part of the enemy command network and turn its own targeting logic against the invaders. The counterattack broke the network into isolated sectors. The enemy still holds the far side of the corridor and is rebuilding a signal strong enough to call reinforcements.

Your command HQ is the only stable anchor. Two abandoned bases and two factories lie between it and the alien uplink. They are not merely bonuses: the bases provide production footholds, while factories generate the credits and materials needed to sustain the campaign. Ruined infrastructure can conceal armour and slow an advance; scavengers can clear it and recover supplies.

## Mission objectives

1. **Hold the command HQ.** Losing every player-owned command base is an immediate defeat.
2. **Secure the industrial corridor.** Capture both neutral factories to establish a steady income.
3. **Reclaim the forward positions.** Capture the two abandoned command bases; use them to expand production and protect the supply route.
4. **Restore field support.** Keep the laboratory operational, research scavenger access, clear selected ruins, then research the heavy cannon upgrade or repair the laboratory if it is disabled.
5. **Stop the uplink.** Capture the alien command HQ to remove the last alien command base and win the mission.

## Scenario layout

Coordinates use the top-left tile as (0,0):

| Site | Coordinates | Initial owner |
|---|---:|---|
| Player HQ | (2,31) | Player |
| Player laboratory | (6,31) | Player |
| Western abandoned base | (16,11) | Neutral |
| Western factory | (10,17) | Neutral |
| Eastern factory | (43,17) | Neutral |
| Eastern abandoned base | (36,24) | Neutral |
| Alien laboratory | (48,4) | Alien |
| Alien HQ | (50,4) | Alien |

A broad central corridor (rows 18–21) keeps the map traversable. Ruins are distributed around the approach lanes and act as cover until cleared. The fog of war hides enemy forces outside allied vision.

## Mission flow

- **Opening:** defend the home HQ, select the starting tanks and scout the central corridor.
- **Expansion:** capture the nearer factory and forward base before committing to the far side. Keep capture lanes clear; enemy units can contest them.
- **Logistics:** use factory income to queue armour. Research scavenger technology, clear useful ruins and recover materials. Do not overbuild beyond the army cap.
- **Counterattack:** use cover, repaired support infrastructure and the heavy cannon upgrade to break the alien perimeter.
- **Resolution:** occupy the alien HQ capture lane long enough to take control. If the player loses all command bases first, the alien uplink succeeds.

## Controls

- Tap a friendly unit to select it; tap a tile or hostile/neutral site to issue a move, capture or attack order.
- Drag the battlefield to pan the camera.
- Use the lower-left virtual joystick for direct movement orders.
- The lower command strip queues tanks/scavengers, starts research, repairs the lab, pauses and restarts.

## Scope and honest status

This is the first playable campaign scenario built on the Wreckline RTS simulation. It is not a multi-mission campaign chapter system yet: there is one authored mission with a start briefing, strategic objectives, win/loss conditions and restart. Persistent campaign progression, cutscenes between missions, branching story choices, save slots and full desktop/Android parity remain future work.