# LEGENDS: Reborn Core 0.5.0

Prototype for **Minecraft Java 1.20.1 + Fabric**.

## What's in this build

- Six playable classes: Warrior, Archer, Mage, Assassin, Paladin and Druid.
- A first-join class selection screen showing each class's starting talent branches and active ability.
- **72 passive talents**: 12 per class, arranged into three branches. Talent tiers unlock at RPG levels 1, 5, 10 and 15; each branch must be developed in order.
- Three starting talent points and one new point per RPG level.
- RPG experience from defeating hostile mobs; Wither and Ender Dragon award extra experience.
- **B** opens the talent tree. Click an available node to learn it. The server validates level, points and prerequisites.
- **R** activates the selected class ability. Both keybinds can be changed in Minecraft Controls.
- The **Полевой журнал** is an illustrated in-game book. Right-click it to read entries; new pages unlock as you collect mod items or encounter the Forest Wisp.
- Original, more detailed 32×32 pixel-art item textures generated during the Gradle build.
- The Forest Wisp is still a peaceful Allay-based prototype creature; its custom model and unique AI are future work.

## Changing class

Your first class is selected when you enter a world for the first time. To change it later, craft a **Печать перемены** using:

- 4 Netherite Ingots
- 4 Echo Shards
- 1 Nether Star

Right-click the sigil and choose a new class. The sigil is consumed and the change is allowed **once per player, per world**. The command /legends respec has been removed; class changes require the crafted item.

## Items in this build

- **Талисман следопыта** — right-click for 45 seconds of night vision and 12 seconds of speed; consumed on use.
- **Ягода огонька** — food that restores hunger.
- **Осколок руны** and **Кристалл маны** — reserved crafting materials; their future recipes are not implemented yet.
- **Знаки классов** — collectible symbols for the six paths; the class is chosen in the first-join menu.
- **Полевой журнал** — opens the discovery-based field guide.
- **Печать перемены** — the one-time class change item.

## Install and test

1. Install Fabric Loader for Minecraft 1.20.1 and Fabric API 0.92.2+1.20.1.
2. Put legends-reborn-core-0.5.0.jar in the instance's mods folder.
3. Launch the Fabric profile and enter a new or existing world without a chosen class.
4. Choose a class in the first-join menu.
5. Press **B** to open the talent tree; use the 3 starting points on available first-tier nodes.
6. Defeat hostile mobs to gain RPG experience and unlock higher talent tiers.
7. Right-click the **Полевой журнал** to read discovered entries.
8. Craft **Печать перемены** only when you are certain you want to change your class.

This is still an early RPG prototype, not the complete planned modpack. Dungeons, equipment progression, a custom Forest Wisp model/AI, more creatures and additional dimensions are still on the roadmap.
