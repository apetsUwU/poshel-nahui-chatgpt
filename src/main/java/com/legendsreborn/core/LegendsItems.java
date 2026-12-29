package com.legendsreborn.core;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.BlockItem;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ArmorItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

/** All visible LEGENDS items and their creative tab. */
public final class LegendsItems {
    public static final RegistryKey<ItemGroup> GROUP_KEY = RegistryKey.of(
            RegistryKeys.ITEM_GROUP, new Identifier(LegendsRebornMod.MOD_ID, "adventurers"));

    public static final Item CLASS_REFORGING_SIGIL = register("class_reforming_sigil",
            new ClassReforgingSigilItem(new Item.Settings().maxCount(1)));
    public static final Item FIELD_GUIDE = register("field_guide",
            new FieldGuideItem(new Item.Settings().maxCount(1)));
    public static final Item RUNE_SHARD = register("rune_shard", new LoreItem(new Item.Settings(),
            "Редкий фрагмент древней руны.", "Материал для будущих рецептов улучшения снаряжения."));
    public static final Item MANA_CRYSTAL = register("mana_crystal", new LoreItem(new Item.Settings(),
            "Кристалл, наполненный магической энергией.", "В этой версии пока не имеет рецепта применения."));
    public static final Item WAYFINDER_CHARM = register("wayfinder_charm",
            new WayfinderCharmItem(new Item.Settings().maxCount(16)));
    public static final Item WISP_BERRY = register("wisp_berry",
            new LoreItem(new Item.Settings().food(new FoodComponent.Builder()
                    .hunger(4).saturationModifier(0.5F).build()),
                    "Ягода, которой питаются лесные огоньки.", "ПКМ по Лесному огоньку: благословение чащи на 45 сек. (перезарядка 60 сек.)."));
    public static final Item MONSTER_ESSENCE = register("monster_essence",
            new LoreItem(new Item.Settings(), "Сгусток энергии побеждённого чудовища.",
                    "Выпадает с враждебных существ и используется в рецептах настоев."));
    public static final Item HEALING_DRAUGHT = register("healing_draught",
            new AdventurerConsumableItem(new Item.Settings().maxCount(8), 6.0F,
                    new String[]{"Алхимический настой из ягод огонька.", "ПКМ: мгновенно лечит и ускоряет восстановление."},
                    new AdventurerConsumableItem.Boost(StatusEffects.REGENERATION, 5, 0, "Регенерация I")));
    public static final Item MANA_TONIC = register("mana_tonic",
            new AdventurerConsumableItem(new Item.Settings().maxCount(8), 0.0F,
                    new String[]{"Напиток для восстановления магического ритма.", "ПКМ: ускоряет действия и восстановление."},
                    new AdventurerConsumableItem.Boost(StatusEffects.HASTE, 30, 0, "Спешка I"),
                    new AdventurerConsumableItem.Boost(StatusEffects.REGENERATION, 10, 0, "Регенерация I")));
    public static final Item GUARDIAN_ELIXIR = register("guardian_elixir",
            new AdventurerConsumableItem(new Item.Settings().maxCount(8), 0.0F,
                    new String[]{"Крепкий настой защитной алхимии.", "ПКМ: временная защита и дополнительные сердца."},
                    new AdventurerConsumableItem.Boost(StatusEffects.RESISTANCE, 20, 0, "Сопротивление I"),
                    new AdventurerConsumableItem.Boost(StatusEffects.ABSORPTION, 15, 0, "Поглощение I")));

    public static final Item ANCIENT_HEART_FRAGMENT = register("ancient_heart_fragment",
            new LoreItem(new Item.Settings(), "Осколок ядра Древней чащи.", "Добывается из Древней руды сердца в новом измерении."));
    public static final Item MOONSTONE_FRAGMENT = register("moonstone_fragment",
            new LoreItem(new Item.Settings(), "Холодный лунный минерал.", "Редкая руда глубин Древней чащи."));
    public static final Item GROVE_FIBER = register("grove_fiber",
            new LoreItem(new Item.Settings(), "Прочная волокнистая нить.", "Материал для алхимии и снаряжения; его продаёт картограф Лиор."));
    public static final Item MOONLEAF = register("moonleaf",
            new LoreItem(new Item.Settings(), "Лист ночного растения.", "Алхимический ингредиент, который можно купить у Лиора."));
    public static final Item GROVE_SIGIL = register("grove_sigil",
            new GroveSigilItem(new Item.Settings().maxCount(1)));
    public static final Item ASHEN_SIGIL = register("ashen_sigil", new AshenSigilItem(new Item.Settings().maxCount(1)));
    public static final Item EMBER_SHARD = register("ember_shard", new LoreItem(new Item.Settings(), "Осколок угольного ядра.", "Минерал Пепельных пустошей."));
    public static final Item CINDER_TONIC = register("cinder_tonic", new AdventurerConsumableItem(new Item.Settings().maxCount(8), 0.0F, new String[]{"Горький настой пепельных трав.", "ПКМ: огнестойкость и сила."}, new AdventurerConsumableItem.Boost(StatusEffects.FIRE_RESISTANCE, 45, 0, "Огнестойкость"), new AdventurerConsumableItem.Boost(StatusEffects.STRENGTH, 30, 0, "Сила I")));
    public static final Item WAYFARER_CONTRACT = register("wayfarer_contract",
            new MerchantContractItem(new Item.Settings().maxCount(1), false));
    public static final Item SMITH_CONTRACT = register("smith_contract",
            new MerchantContractItem(new Item.Settings().maxCount(1), true));
    public static final Item MOONLEAF_TONIC = register("moonleaf_tonic",
            new AdventurerConsumableItem(new Item.Settings().maxCount(8), 0.0F,
                    new String[]{"Настой из листа лунника и волокна чащи.", "ПКМ: ночное зрение и восстановление."},
                    new AdventurerConsumableItem.Boost(StatusEffects.NIGHT_VISION, 90, 0, "Ночное зрение"),
                    new AdventurerConsumableItem.Boost(StatusEffects.REGENERATION, 12, 0, "Регенерация I")));

    public static final Item ANCIENT_HEART_ORE_ITEM = register("ancient_heart_ore",
            new BlockItem(LegendsBlocks.ANCIENT_HEART_ORE, new Item.Settings()));
    public static final Item MOONSTONE_ORE_ITEM = register("moonstone_ore",
            new BlockItem(LegendsBlocks.MOONSTONE_ORE, new Item.Settings()));
    public static final Item STARSTEEL_ORE_ITEM = register("starsteel_ore",
            new BlockItem(LegendsBlocks.STARSTEEL_ORE, new Item.Settings()));
    public static final Item VERDANT_CRYSTAL_ORE_ITEM = register("verdant_crystal_ore",
            new BlockItem(LegendsBlocks.VERDANT_CRYSTAL_ORE, new Item.Settings()));

    public static final Item RAW_STARSTEEL = register("raw_starsteel",
            new LoreItem(new Item.Settings(), "Необработанный металл из глубин Верхнего мира.", "Переплавляется в слиток звёздной стали."));
    public static final Item STARSTEEL_INGOT = register("starsteel_ingot",
            new LoreItem(new Item.Settings(), "Прочный металл с холодным звёздным блеском.", "Материал для рунической ковки."));
    public static final Item VERDANT_CRYSTAL = register("verdant_crystal",
            new LoreItem(new Item.Settings(), "Кристалл, выросший в глубинах камня.", "Используется для создания рун закалки."));
    public static final Item PRIMORDIAL_HEART = register("primordial_heart",
            new LoreItem(new Item.Settings().maxCount(1), "Особая реликвия, оставшаяся после древнего владыки.", "Крайне редкая добыча с некоторых боссов."));
    public static final Item RUNIC_FORGING_TEMPLATE = register("runic_forging_template",
            new LoreItem(new Item.Settings().maxCount(1), "Чертёж для первой ступени рунической ковки.", "Используется в Мифической кузнице для создания эпического клинка."));
    public static final Item MYTHIC_SMITHING_TEMPLATE = register("mythic_smithing_template",
            new LoreItem(new Item.Settings().maxCount(1), "Чертёж, усиленный Ядром первородного.", "Позволяет объединить два эпических клинка в один мифический."));
    public static final Item TEMPERING_RUNE = register("tempering_rune",
            new TemperingRuneItem(new Item.Settings().maxCount(16)));

    public static final Item QUARRY_REFORGE_STONE = register("quarry_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.EFFICIENCY, 3,
                    ReforgeStoneItem.Target.TOOL, "Камень карьера"));
    public static final Item PROSPECTOR_REFORGE_STONE = register("prospector_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.FORTUNE, 2,
                    ReforgeStoneItem.Target.PICKAXE, "Камень старателя"));
    public static final Item SILK_REFORGE_STONE = register("silk_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.SILK_TOUCH, 1,
                    ReforgeStoneItem.Target.PICKAXE, "Камень шёлка"));
    public static final Item STEADFAST_REFORGE_STONE = register("steadfast_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.UNBREAKING, 3,
                    ReforgeStoneItem.Target.EQUIPMENT, "Камень стойкости"));
    public static final Item MENDING_REFORGE_STONE = register("mending_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.MENDING, 1,
                    ReforgeStoneItem.Target.EQUIPMENT, "Камень починки"));
    public static final Item DIVER_REFORGE_STONE = register("diver_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.AQUA_AFFINITY, 1,
                    ReforgeStoneItem.Target.HELMET, "Камень ныряльщика"));
    public static final Item BREATH_REFORGE_STONE = register("breath_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.RESPIRATION, 3,
                    ReforgeStoneItem.Target.HELMET, "Камень глубин"));
    public static final Item TIDE_REFORGE_STONE = register("tide_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.DEPTH_STRIDER, 3,
                    ReforgeStoneItem.Target.BOOTS, "Камень прилива"));
    public static final Item FROST_REFORGE_STONE = register("frost_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.FROST_WALKER, 2,
                    ReforgeStoneItem.Target.BOOTS, "Камень инея"));
    public static final Item FEATHER_REFORGE_STONE = register("feather_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.FEATHER_FALLING, 4,
                    ReforgeStoneItem.Target.BOOTS, "Камень пера"));
    public static final Item BRIAR_REFORGE_STONE = register("briar_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.THORNS, 2,
                    ReforgeStoneItem.Target.ARMOR, "Камень шипов"));
    public static final Item SWIFT_REFORGE_STONE = register("swift_reforge_stone",
            new ReforgeStoneItem(new Item.Settings().maxCount(64), Enchantments.SWIFT_SNEAK, 3,
                    ReforgeStoneItem.Target.LEGGINGS, "Камень тени"));
    public static final Item EPIC_RUNEBLADE = register("epic_runeblade",
            new SwordItem(ToolMaterials.IRON, 3, -2.4F, new Item.Settings().maxCount(1)));
    public static final Item MYTHIC_RUNEBLADE = register("mythic_runeblade",
            new SwordItem(ToolMaterials.DIAMOND, 3, -2.4F, new Item.Settings().maxCount(1)));
    public static final Item MYTHIC_FORGE_ITEM = register("mythic_forge",
            new BlockItem(LegendsBlocks.MYTHIC_FORGE, new Item.Settings()));

    public static final Item RUNIC_PICKAXE = register("runic_pickaxe",
            new PickaxeItem(RunicToolMaterial.INSTANCE, 1, -2.8F, new Item.Settings()));
    public static final Item RUNIC_SHOVEL = register("runic_shovel",
            new ShovelItem(RunicToolMaterial.INSTANCE, 1.5F, -3.0F, new Item.Settings()));
    public static final Item RUNIC_HELMET = register("runic_helmet",
            new ArmorItem(RunicArmorMaterial.INSTANCE, ArmorItem.Type.HELMET, new Item.Settings()));
    public static final Item RUNIC_CHESTPLATE = register("runic_chestplate",
            new ArmorItem(RunicArmorMaterial.INSTANCE, ArmorItem.Type.CHESTPLATE, new Item.Settings()));
    public static final Item RUNIC_LEGGINGS = register("runic_leggings",
            new ArmorItem(RunicArmorMaterial.INSTANCE, ArmorItem.Type.LEGGINGS, new Item.Settings()));
    public static final Item RUNIC_BOOTS = register("runic_boots",
            new ArmorItem(RunicArmorMaterial.INSTANCE, ArmorItem.Type.BOOTS, new Item.Settings()));

    public static final Item WARRIOR_SIGIL = register("warrior_sigil", new LoreItem(new Item.Settings(),
            "Знак пути воина.", "Класс выбирается командой /legends choose warrior."));
    public static final Item ARCHER_SIGIL = register("archer_sigil", new LoreItem(new Item.Settings(),
            "Знак пути лучника.", "Класс выбирается командой /legends choose archer."));
    public static final Item MAGE_SIGIL = register("mage_sigil", new LoreItem(new Item.Settings(),
            "Знак пути мага.", "Класс выбирается командой /legends choose mage."));
    public static final Item ASSASSIN_SIGIL = register("assassin_sigil", new LoreItem(new Item.Settings(),
            "Знак пути ассасина.", "Класс выбирается командой /legends choose assassin."));
    public static final Item PALADIN_SIGIL = register("paladin_sigil", new LoreItem(new Item.Settings(),
            "Знак пути паладина.", "Класс выбирается командой /legends choose paladin."));
    public static final Item DRUID_SIGIL = register("druid_sigil", new LoreItem(new Item.Settings(),
            "Знак пути друида.", "Класс выбирается командой /legends choose druid."));

    public static final Item MOONLEAF_PLANT_ITEM = register("moonleaf_plant",
            new BlockItem(LegendsBlocks.MOONLEAF_PLANT, new Item.Settings()));
    public static final Item STARBLOOM_PLANT_ITEM = register("starbloom_plant",
            new BlockItem(LegendsBlocks.STARBLOOM_PLANT, new Item.Settings()));
    public static final Item WAYFARER_BOARD_ITEM = register("wayfarer_board",
            new BlockItem(LegendsBlocks.WAYFARER_BOARD, new Item.Settings()));
    public static final Item TRAIL_RATIONS = register("trail_rations",
            new Item(new Item.Settings().food(new FoodComponent.Builder()
                    .hunger(8).saturationModifier(0.8F).build())));
    public static final Item GROVE_TEA = register("grove_tea",
            new AdventurerConsumableItem(new Item.Settings().maxCount(8), 0.0F,
                    new String[]{"Тёплый чай из трав Верхнего мира.", "ПКМ: ночное зрение и плавное падение."},
                    new AdventurerConsumableItem.Boost(StatusEffects.NIGHT_VISION, 60, 0, "Ночное зрение"),
                    new AdventurerConsumableItem.Boost(StatusEffects.SLOW_FALLING, 20, 0, "Плавное падение")));
    public static final Item VILLAGE_LEDGER = register("village_ledger",
            new LoreItem(new Item.Settings().maxCount(1),
                    "Записи странствующих летописцев.",
                    "Путевые заметки о лагерях, растениях и торговых маршрутах."));
    public static final Item HERBALIST_SPAWN_EGG = register("herbalist_spawn_egg",
            new SpawnEggItem(LegendsEntities.HERBALIST, 0x789C58, 0xE7D6A5, new Item.Settings()));
    public static final Item CARTOGRAPHER_SPAWN_EGG = register("cartographer_spawn_egg",
            new SpawnEggItem(LegendsEntities.CARTOGRAPHER, 0x5D7EAD, 0xD6C39C, new Item.Settings()));
    public static final Item ARCHIVIST_SPAWN_EGG = register("archivist_spawn_egg",
            new SpawnEggItem(LegendsEntities.ARCHIVIST, 0x8B6EA8, 0xE8D9B6, new Item.Settings()));

    public static final Item FOREST_WISP_SPAWN_EGG = register("forest_wisp_spawn_egg",
            new SpawnEggItem(LegendsEntities.FOREST_WISP, 0x62CDB8, 0xD6FFF1, new Item.Settings()));

    private LegendsItems() { }

    private static Item register(String path, Item item) {
        return Registry.register(Registries.ITEM,
                new Identifier(LegendsRebornMod.MOD_ID, path), item);
    }

    public static void register() {
        Registry.register(Registries.ITEM_GROUP, GROUP_KEY,
                FabricItemGroup.builder()
                        .icon(() -> new ItemStack(WAYFINDER_CHARM))
                        .displayName(Text.translatable("itemGroup.legends_reborn_core.adventurers"))
                        .entries((context, entries) -> {
                            entries.add(FIELD_GUIDE);
                            entries.add(CLASS_REFORGING_SIGIL);
                            entries.add(WAYFINDER_CHARM);
                            entries.add(RUNE_SHARD);
                            entries.add(MANA_CRYSTAL);
                            entries.add(WISP_BERRY);
                            entries.add(MONSTER_ESSENCE);
                            entries.add(HEALING_DRAUGHT);
                            entries.add(MANA_TONIC);
                            entries.add(GUARDIAN_ELIXIR);
                            entries.add(ANCIENT_HEART_FRAGMENT);
                            entries.add(MOONSTONE_FRAGMENT);
                            entries.add(GROVE_FIBER);
                            entries.add(MOONLEAF);
                            entries.add(GROVE_SIGIL);
                            entries.add(ASHEN_SIGIL);
                            entries.add(EMBER_SHARD);
                            entries.add(CINDER_TONIC);
                            entries.add(WAYFARER_CONTRACT);
                            entries.add(SMITH_CONTRACT);
                            entries.add(MOONLEAF_TONIC);
                            entries.add(ANCIENT_HEART_ORE_ITEM);
                            entries.add(MOONSTONE_ORE_ITEM);
                            entries.add(STARSTEEL_ORE_ITEM);
                            entries.add(VERDANT_CRYSTAL_ORE_ITEM);
                            entries.add(RAW_STARSTEEL);
                            entries.add(STARSTEEL_INGOT);
                            entries.add(VERDANT_CRYSTAL);
                            entries.add(PRIMORDIAL_HEART);
                            entries.add(RUNIC_FORGING_TEMPLATE);
                            entries.add(MYTHIC_SMITHING_TEMPLATE);
                            entries.add(TEMPERING_RUNE);
                            entries.add(QUARRY_REFORGE_STONE);
                            entries.add(PROSPECTOR_REFORGE_STONE);
                            entries.add(SILK_REFORGE_STONE);
                            entries.add(STEADFAST_REFORGE_STONE);
                            entries.add(MENDING_REFORGE_STONE);
                            entries.add(DIVER_REFORGE_STONE);
                            entries.add(BREATH_REFORGE_STONE);
                            entries.add(TIDE_REFORGE_STONE);
                            entries.add(FROST_REFORGE_STONE);
                            entries.add(FEATHER_REFORGE_STONE);
                            entries.add(BRIAR_REFORGE_STONE);
                            entries.add(SWIFT_REFORGE_STONE);
                            entries.add(EPIC_RUNEBLADE);
                            entries.add(MYTHIC_RUNEBLADE);
                            entries.add(MYTHIC_FORGE_ITEM);
                            entries.add(RUNIC_PICKAXE);
                            entries.add(RUNIC_SHOVEL);
                            entries.add(RUNIC_HELMET);
                            entries.add(RUNIC_CHESTPLATE);
                            entries.add(RUNIC_LEGGINGS);
                            entries.add(RUNIC_BOOTS);
                            entries.add(WARRIOR_SIGIL);
                            entries.add(ARCHER_SIGIL);
                            entries.add(MAGE_SIGIL);
                            entries.add(ASSASSIN_SIGIL);
                            entries.add(PALADIN_SIGIL);
                            entries.add(DRUID_SIGIL);
                            entries.add(MOONLEAF_PLANT_ITEM);
                            entries.add(STARBLOOM_PLANT_ITEM);
                            entries.add(WAYFARER_BOARD_ITEM);
                            entries.add(TRAIL_RATIONS);
                            entries.add(GROVE_TEA);
                            entries.add(VILLAGE_LEDGER);
                            entries.add(HERBALIST_SPAWN_EGG);
                            entries.add(CARTOGRAPHER_SPAWN_EGG);
                            entries.add(ARCHIVIST_SPAWN_EGG);
                            entries.add(FOREST_WISP_SPAWN_EGG);
                        })
                        .build());
    }
}
