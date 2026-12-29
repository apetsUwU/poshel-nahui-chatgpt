package com.legendsreborn.core;

import net.minecraft.util.Formatting;

/** Rarity is a progression label, not a direct power multiplier. */
public enum ItemRarity {
    COMMON("Обычный", Formatting.GRAY),
    UNCOMMON("Необычный", Formatting.GREEN),
    RARE("Редкий", Formatting.BLUE),
    EPIC("Эпический", Formatting.DARK_PURPLE),
    LEGENDARY("Легендарный", Formatting.GOLD),
    MYTHIC("Мифический", Formatting.RED),
    SPECIAL("Особый", Formatting.AQUA);

    private final String displayName;
    private final Formatting color;

    ItemRarity(String displayName, Formatting color) {
        this.displayName = displayName;
        this.color = color;
    }
    public String getDisplayName() { return displayName; }
    public Formatting getColor() { return color; }
}
