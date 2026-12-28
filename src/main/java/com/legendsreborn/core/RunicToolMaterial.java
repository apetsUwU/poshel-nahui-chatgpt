package com.legendsreborn.core;

import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.item.Items;

/** Early-game runic alloy: close to iron, with better durability and rune repair. */
public enum RunicToolMaterial implements ToolMaterial {
    INSTANCE;

    @Override public int getDurability() { return 420; }
    @Override public float getMiningSpeedMultiplier() { return 7.0F; }
    @Override public float getAttackDamage() { return 2.5F; }
    @Override public int getMiningLevel() { return 2; }
    @Override public int getEnchantability() { return 16; }
    @Override public Ingredient getRepairIngredient() {
        return Ingredient.ofItems(Items.IRON_INGOT, Items.AMETHYST_SHARD);
    }
}
