package com.legendsreborn.core;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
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
                    "Съедобная ягода лесных огоньков.", "Восстанавливает голод."));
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
                            entries.add(FOREST_WISP_SPAWN_EGG);
                        })
                        .build());
    }
}
