package com.legendsreborn.core;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

/** All visible LEGENDS prototype items and their creative tab. */
public final class LegendsItems {
    public static final RegistryKey<ItemGroup> GROUP_KEY = RegistryKey.of(
            RegistryKeys.ITEM_GROUP, new Identifier(LegendsRebornMod.MOD_ID, "adventurers"));

    public static final Item RUNE_SHARD = register("rune_shard", new Item(new Item.Settings()));
    public static final Item MANA_CRYSTAL = register("mana_crystal", new Item(new Item.Settings()));
    public static final Item WAYFINDER_CHARM = register("wayfinder_charm",
            new WayfinderCharmItem(new Item.Settings().maxCount(16)));
    public static final Item WISP_BERRY = register("wisp_berry",
            new Item(new Item.Settings().food(new FoodComponent.Builder()
                    .hunger(4).saturationModifier(0.5F).build())));

    public static final Item WARRIOR_SIGIL = register("warrior_sigil", new Item(new Item.Settings()));
    public static final Item ARCHER_SIGIL = register("archer_sigil", new Item(new Item.Settings()));
    public static final Item MAGE_SIGIL = register("mage_sigil", new Item(new Item.Settings()));
    public static final Item ASSASSIN_SIGIL = register("assassin_sigil", new Item(new Item.Settings()));
    public static final Item PALADIN_SIGIL = register("paladin_sigil", new Item(new Item.Settings()));
    public static final Item DRUID_SIGIL = register("druid_sigil", new Item(new Item.Settings()));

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
                            entries.add(WAYFINDER_CHARM);
                            entries.add(RUNE_SHARD);
                            entries.add(MANA_CRYSTAL);
                            entries.add(WISP_BERRY);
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
