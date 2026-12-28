# LEGENDS: Reborn Core 0.4.0

Prototype build for **Minecraft Java 1.20.1 + Fabric**.

## Included in this test build

- Six RPG classes: warrior, archer, mage, assassin, paladin, druid.
- Eighteen class passives, RPG levels (1–20), skill points and one active ability per class.
- Default active-ability key: **R** (rebindable in Controls).
- A dedicated creative inventory tab: **LEGENDS: Reborn**.
- New prototype items: Rune Shard, Mana Crystal, Wayfinder Charm, Wisp Berry and six class sigils.
- A separate peaceful entity type, **Forest Wisp**, with a creative spawn egg. For this first prototype it reuses the vanilla Allay model and behaviour.

## Quick in-game test

1. Install Fabric Loader for Minecraft 1.20.1 and Fabric API 0.92.2+1.20.1.
2. Put `legends-reborn-core-0.4.0.jar` in the instance's `mods` folder.
3. Launch the Fabric profile and open a test world.
4. Open Creative inventory and select the **LEGENDS: Reborn** tab.
5. Use the Forest Wisp spawn egg, or run `/summon legends_reborn_core:forest_wisp`.
6. Choose a class in chat, for example `/legends choose mage`.
7. Run `/legends skills`, then invest a skill such as `/legends invest mage_mana_flow`.
8. Check `/legends level` and `/legends ability`; press **R** to test the active ability.

This is an early playable prototype, not the complete planned RPG pack. The Forest Wisp currently reuses vanilla Allay visuals/AI; custom models, world spawning, additional creatures and more content are future work.
