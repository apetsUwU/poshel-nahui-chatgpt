package com.legendsreborn.core;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/** Central rarity and equipment-upgrade metadata for all LEGENDS items. */
public final class ItemRarityRegistry {
    private static final String RARITY_KEY = "legends_rarity";
    private static final String UPGRADE_KEY = "legends_upgrade_level";
    public static final int MAX_UPGRADE_LEVEL = 3;
    private static final Map<Item, ItemRarity> DEFAULTS = new IdentityHashMap<>();

    private ItemRarityRegistry() { }

    public static void registerDefaults() {
        DEFAULTS.clear();
        register(ItemRarity.COMMON, LegendsItems.FIELD_GUIDE, LegendsItems.WISP_BERRY,
                LegendsItems.HEALING_DRAUGHT, LegendsItems.MANA_TONIC, LegendsItems.GUARDIAN_ELIXIR,
                LegendsItems.GROVE_FIBER, LegendsItems.MOONLEAF, LegendsItems.WAYFARER_CONTRACT,
                LegendsItems.SMITH_CONTRACT, LegendsItems.WARRIOR_SIGIL, LegendsItems.ARCHER_SIGIL,
                LegendsItems.MAGE_SIGIL, LegendsItems.ASSASSIN_SIGIL, LegendsItems.PALADIN_SIGIL,
                LegendsItems.DRUID_SIGIL, LegendsItems.RAW_STARSTEEL);
        register(ItemRarity.UNCOMMON, LegendsItems.RUNE_SHARD, LegendsItems.MONSTER_ESSENCE,
                LegendsItems.WAYFINDER_CHARM, LegendsItems.STARSTEEL_INGOT, LegendsItems.MOONLEAF_TONIC,
                LegendsItems.CINDER_TONIC, LegendsItems.TEMPERING_RUNE,
                LegendsItems.QUARRY_REFORGE_STONE, LegendsItems.PROSPECTOR_REFORGE_STONE,
                LegendsItems.SILK_REFORGE_STONE, LegendsItems.STEADFAST_REFORGE_STONE,
                LegendsItems.MENDING_REFORGE_STONE, LegendsItems.DIVER_REFORGE_STONE,
                LegendsItems.BREATH_REFORGE_STONE, LegendsItems.TIDE_REFORGE_STONE,
                LegendsItems.FROST_REFORGE_STONE, LegendsItems.FEATHER_REFORGE_STONE,
                LegendsItems.BRIAR_REFORGE_STONE, LegendsItems.SWIFT_REFORGE_STONE);
        register(ItemRarity.RARE, LegendsItems.MANA_CRYSTAL, LegendsItems.ANCIENT_HEART_FRAGMENT,
                LegendsItems.MOONSTONE_FRAGMENT, LegendsItems.GROVE_SIGIL, LegendsItems.ASHEN_SIGIL,
                LegendsItems.EMBER_SHARD, LegendsItems.RUNIC_PICKAXE, LegendsItems.RUNIC_SHOVEL,
                LegendsItems.RUNIC_HELMET, LegendsItems.RUNIC_CHESTPLATE, LegendsItems.RUNIC_LEGGINGS,
                LegendsItems.RUNIC_BOOTS, LegendsItems.VERDANT_CRYSTAL, LegendsItems.RUNIC_FORGING_TEMPLATE);
        register(ItemRarity.LEGENDARY, LegendsItems.CLASS_REFORGING_SIGIL,
                LegendsItems.MYTHIC_SMITHING_TEMPLATE, LegendsItems.MYTHIC_FORGE_ITEM);
        register(ItemRarity.EPIC, LegendsItems.EPIC_RUNEBLADE);
        register(ItemRarity.MYTHIC, LegendsItems.MYTHIC_RUNEBLADE);
        register(ItemRarity.SPECIAL, LegendsItems.PRIMORDIAL_HEART);
    }

    private static void register(ItemRarity rarity, Item... items) {
        for (Item item : items) DEFAULTS.put(item, rarity);
    }

    public static ItemRarity getRarity(ItemStack stack) {
        if (stack.isEmpty()) return ItemRarity.COMMON;
        if (stack.hasNbt() && stack.getNbt().contains(RARITY_KEY)) {
            try {
                return ItemRarity.valueOf(stack.getNbt().getString(RARITY_KEY));
            } catch (IllegalArgumentException ignored) {
                // Invalid user-edited metadata falls back to the registered default.
            }
        }
        return DEFAULTS.getOrDefault(stack.getItem(), ItemRarity.COMMON);
    }

    public static void setUpgradeLevel(ItemStack stack, int level) {
        if (!stack.isEmpty()) stack.getOrCreateNbt().putInt(UPGRADE_KEY,
                Math.max(0, Math.min(MAX_UPGRADE_LEVEL, level)));
    }

    public static int getUpgradeLevel(ItemStack stack) {
        if (stack.isEmpty() || !stack.hasNbt()) return 0;
        return Math.max(0, Math.min(MAX_UPGRADE_LEVEL, stack.getNbt().getInt(UPGRADE_KEY)));
    }

    public static void appendTooltip(ItemStack stack, List<Text> tooltip) {
        if (stack.isEmpty()) return;
        ItemRarity rarity = getRarity(stack);
        tooltip.add(Text.literal("Редкость: " + rarity.getDisplayName()).formatted(rarity.getColor()));
        int level = getUpgradeLevel(stack);
        if (level > 0) tooltip.add(Text.literal("Улучшение: +" + level + "/III").formatted(Formatting.GRAY));
    }
}
