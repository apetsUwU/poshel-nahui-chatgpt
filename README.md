# LEGENDS: Reborn Core 0.6.0

Prototype for **Minecraft Java 1.20.1 + Fabric**.

## Included

- Six playable classes with first-join class selection.
- Responsive class selection, talent tree and field journal screens that scale to the available GUI resolution.
- **72 passive talents**: 12 per class, split into three branches; tiers open at RPG levels 1, 5, 10 and 15.
- RPG experience from defeating hostile mobs, with extra rewards from elite enemies and bosses.
- **B** opens the talent tree; **R** activates the class ability. Both keybinds can be changed in Controls.
- An illustrated discovery-based **Полевой журнал** with paged entries and separate sections.
- **Four new items**: Monster Essence, Healing Draught, Mana Tonic and Guardian Elixir.
- Monster Essence drops from hostile mobs (22% chance) and is guaranteed by elite enemies.
- Three new crafting recipes for the draught and tonics.
- Detailed original 32×32 pixel-art item textures generated during the Gradle build.
- One-time class respecialization through the expensive Class Reforging Sigil (4 Netherite Ingots, 4 Echo Shards, 1 Nether Star).

## New consumables

- **Лечебный настой** — right-click restores 6 health and grants Regeneration I for 5 seconds.
- **Тоник маны** — right-click grants Haste I for 30 seconds and Regeneration I for 10 seconds.
- **Эликсир хранителя** — right-click grants Resistance I for 20 seconds and Absorption I for 15 seconds.
- **Эссенция чудовища** — crafting ingredient dropped by hostile creatures.

## Controls and progression

- First time you enter a world without a chosen class, select one in the class screen.
- Press **B** to open the talent tree. There are 12 nodes in three branches for every class.
- Nodes require the matching RPG level, talent points and the previous node in that branch.
- Defeat hostile mobs to earn RPG XP and points.
- Right-click the **Полевой журнал** to read discovered entries. New pages unlock as you collect mod items or meet the Forest Wisp.
- Right-click the **Печать перемены** to choose a new class. It is consumed and can be used once per player per world.

## Install

1. Install Fabric Loader for Minecraft 1.20.1 and Fabric API 0.92.2+1.20.1.
2. Remove older LEGENDS JAR files from the instance's `mods` folder.
3. Put `legends-reborn-core-0.6.0.jar` in the folder.
4. Launch the Fabric profile.

The Forest Wisp still uses the vanilla Allay model and behaviour. Custom creature models, dungeons, equipment progression, additional dimensions and more unique enemies are future development work.
