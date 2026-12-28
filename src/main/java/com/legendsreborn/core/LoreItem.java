package com.legendsreborn.core;

import net.minecraft.client.item.TooltipContext;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.world.World;

import java.util.List;

/** Adds short Russian lore to LEGENDS items. */
public final class LoreItem extends Item {
    private final String[] lore;
    public LoreItem(Settings settings, String... lore) {
        super(settings);
        this.lore = lore;
    }
    @Override
    @Environment(EnvType.CLIENT)
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip, TooltipContext context) {
        for (String line : lore) tooltip.add(Text.literal("§7" + line));
    }
}
