# LEGENDS: Reborn Core 0.4.1

Prototype build for **Minecraft Java 1.20.1 + Fabric**.

## Included in this test build

- Six RPG classes: warrior, archer, mage, assassin, paladin, druid.
- Eighteen class passives, RPG levels (1–20), skill points and one active ability per class.
- Default active-ability key: **R** (rebindable in Controls).
- A dedicated creative inventory tab: **LEGENDS: Reborn**.
- A Russian **Полевой справочник** item. Hold it and right-click to display the item guide and creature notes in chat.
- Original 16×16 pixel-art textures generated during the Gradle build for the guide, rune shard, mana crystal, wayfinder charm, wisp berry and six class sigils.
- Russian item names and tooltips explaining current uses.
- A separate peaceful entity type, **Лесной огонёк**, with a creative spawn egg. It still uses the vanilla Allay model and behaviour in this prototype.

## What the items do right now

- **Талисман следопыта** — right-click for 45 seconds of night vision and 12 seconds of speed; consumed on use.
- **Ягода огонька** — food that restores hunger.
- **Осколок руны** and **Кристалл маны** — crafting materials reserved for upcoming equipment and magic recipes; no recipes are implemented yet.
- **Знаки шести классов** — currently lore/collection items. Choose a class with `/legends choose warrior|archer|mage|assassin|paladin|druid`.
- **Полевой справочник** — right-click to read the current item guide and bestiary notes.
- **Яйцо лесного огонька** — spawns a peaceful Allay-based creature.

## Quick in-game test

1. Install Fabric Loader for Minecraft 1.20.1 and Fabric API 0.92.2+1.20.1.
2. Put `legends-reborn-core-0.4.1.jar` in the instance's `mods` folder.
3. Launch the Fabric profile and open a test world.
4. Open Creative inventory and select the **LEGENDS: Reborn** tab.
5. Take the **Полевой справочник** and right-click it.
6. Try the **Талисман следопыта** and **Ягоду огонька**.
7. Spawn the Forest Wisp with its egg, or run `/summon legends_reborn_core:forest_wisp`.
8. Choose a class, for example `/legends choose mage`; inspect `/legends skills`, `/legends level` and `/legends ability`; press **R** to test the active ability.

This is still an early playable prototype, not the complete planned RPG pack. The Forest Wisp currently reuses vanilla Allay visuals/AI; unique creature models, AI, world spawning, crafting recipes, dungeons and more content are future work.
