# LEGENDS: Reborn Core 1.3.0

Prototype for **Minecraft Java 1.20.1 + Fabric**.

## Included

- Six playable classes with the first-join class selection screen.
- A larger, branch-focused talent interface with 72 talents in total (12 per class).
- **72 individual animated talent icons** generated as 12-frame rune badges with 20 FPS updates. Hovering a node displays its full description.
- Specialisation rules: choose one primary branch first. After learning three talents in it, only the adjacent branch opens; the third branch remains sealed. The primary branch is saved per player and reset by the one-time class change.
- Talent tiers unlock at RPG levels 1, 5, 10 and 15. Every node also requires its previous node in that branch.
- Defensive passive bonuses beyond vanilla potion effects: +20% armour value, +2 or +3 armour toughness and +35% knockback resistance, depending on the talents learned.
- RPG experience from defeating hostile mobs, with extra rewards from elite enemies and bosses.
- **B** opens the talent tree; **R** activates the class ability. Both keybinds can be changed in Controls.
- A parchment-style **Полевой журнал** with a closed illustrated **Бестиарий** cover shown first, then native-size text, clear pagination, discovery-gated entries and matching in-game item icons on relevant pages.
- Four alchemy items: Monster Essence, Healing Draught, Mana Tonic and Guardian Elixir.
- A starter runic gathering kit: **Руническая кирка** with a clearly double-ended pick head and **Руническая лопата** with a broad spade blade.
- A full four-piece **Руническая броня** set using the classic Minecraft humanoid 64×32 UV layout, recoloured with one coherent steel palette, soft directional shading and a single restrained rune accent without a repeated grid pattern.
- Original 256x256 inventory icons built from a crisp Minecraft-style pixel grid. The pickaxe has a centred straight handle and horizontal head; the shovel blade faces upward with its handle aligned to the socket. Item animations use 16 frames at 20 FPS with a subtle interpolated sheen.
- One-time class respecialisation through the expensive Class Reforging Sigil (4 Netherite Ingots, 4 Echo Shards, 1 Nether Star).

## Runic starter equipment

- **Руническая кирка** — early mining tool with iron-tier mining level and increased durability.
- **Руническая лопата** — early gathering tool with increased durability.
- **Руническая броня** — helmet, chestplate, leggings and boots. Its protection is close to iron armour, with 1.0 toughness and a small built-in knockback resistance.
- Tools and armour use Rune Shards and iron ingots in their recipes. See the in-game journal for the item notes.

## Alchemy

- **Лечебный настой** — right-click restores 6 health and grants Regeneration I for 5 seconds.
- **Тоник маны** — right-click grants Haste I for 30 seconds and Regeneration I for 10 seconds.
- **Эликсир хранителя** — right-click grants Resistance I for 20 seconds and Absorption I for 15 seconds.
- **Эссенция чудовища** — crafting ingredient dropped by hostile creatures.

## Controls and progression

1. On first entry to a world without a chosen class, select one in the class screen.
2. Press **B** to open the talent tree. Pick one root node to commit to a primary branch.
3. Learn three talents in that branch to unlock its neighbouring branch. Your third branch remains sealed.
4. Nodes require their RPG level, a free talent point and the previous node in that branch.
5. Defeat hostile mobs to earn RPG XP and points.
6. Right-click the **Полевой журнал** to read discovered entries. New pages unlock as you collect mod items or meet the Forest Wisp.
7. Right-click the **Печать перемены** to choose a new class. It is consumed and can be used once per player per world.

## Install

1. Install Fabric Loader for Minecraft 1.20.1 and Fabric API 0.92.2+1.20.1.
2. Remove older LEGENDS JAR files from the instance's `mods` folder.
3. Put `legends-reborn-core-1.1.0.jar` in the folder.
4. Launch the Fabric profile.

The Forest Wisp still uses the vanilla Allay model and behaviour. Custom creature models, dungeons, equipment progression, additional dimensions and more unique enemies are future development work.


## Ancient Grove content update (1.1.0)

- A separate **Ancient Grove** dimension with its own moss-green forest biome, vanilla forest vegetation and naturally spawning Forest Wisps.
- Two mineable ores in the new dimension: **Ancient Heart Ore** and **Moonstone Ore**, each with its own block texture, loot and item drop.
- Eight new items: Ancient Heart Fragment, Moonstone Fragment, Grove Fiber, Moonleaf, Grove Sigil, Wayfarer Contract, Smith Contract and Moonleaf Tonic.
- Two recruitable vanilla-model traders: **Lior the Cartographer** and **Brom the Runic Smith**, each with their own profession and trade offers.
- The Grove Sigil is crafted from vanilla materials, so access to the new dimension does not depend on resources found inside it.
- New crafting recipes and illustrated Field Journal entries for the dimension, ores, resources and traders.


## 1.2.0 — Overworld progression foundation

- Two new Overworld resources: Starsteel Ore and Verdant Crystal Ore, with biome generation, mining drops and processing.
- Shared rarity categories: Common, Uncommon, Rare, Epic, Legendary, Mythic and the separate Special category.
- Equipment upgrades from I to III using Tempering Runes.
- A dedicated Mythic Forge with station-only recipes for Epic and Mythic Runeblades and Tempering Runes.
- Primordial Heart: Special boss drop from the Ender Dragon, Wither and Elder Guardian. Initial odds: 1.0%, 1.5% and 0.75%; a pity counter adds 0.25 percentage points after each unsuccessful eligible boss kill, up to 8%.
- The Mythic Forging Pattern requires a Primordial Heart, diamonds and Echo Shards. The Mythic Forge itself is intentionally expensive.

More Overworld structures, NPCs, creatures, bosses and resource chains are the next development stage. Dimension-specific content remains deferred until the Overworld phase is complete. Temporary textures are deliberate and will be replaced by the user's final texture pack.


## 1.3.0 — Mythic Forge interface and equipment reforge stones

- The Mythic Forge now opens a dedicated inventory GUI with three ingredient slots and server-validated action buttons.
- The GUI can make two Tempering Runes from a Rune Shard, two Starsteel Ingots and a Verdant Crystal.
- The GUI can make one of twelve stackable Reforge Stones from a Rune Shard, Monster Essence and a specific catalyst:
  - Iron Ingot → Quarry Stone (Efficiency III for pickaxes, shovels and hoes).
  - Emerald → Prospector Stone (Fortune II for pickaxes).
  - String → Silk Stone (Silk Touch for pickaxes).
  - Diamond → Steadfast Stone (Unbreaking III for armor and tools).
  - Experience Bottle → Mending Stone (Mending for armor and tools).
  - Prismarine Shard → Diver Stone (Aqua Affinity for helmets).
  - Prismarine Crystals → Breath Stone (Respiration III for helmets).
  - Nautilus Shell → Tide Stone (Depth Strider III for boots).
  - Packed Ice → Frost Stone (Frost Walker II for boots).
  - Feather → Feather Stone (Feather Falling IV for boots).
  - Cactus → Briar Stone (Thorns II for armor).
  - Echo Shard → Swift Stone (Swift Sneak III for leggings).
- Reforge Stones stack to 64 and are consumed when applied to a matching armor piece or tool. They do not apply to swords.
- Each new stone has its own model reference and its own generated PNG. The Mythic Forge block also has a dedicated 16×16 pixel texture.

Right-click the Mythic Forge to open the GUI. Place the base Rune Shard in slot one, the material in slot two and the catalyst/crystal in slot three. Choose the corresponding action button. All checks and item consumption are performed server-side.
