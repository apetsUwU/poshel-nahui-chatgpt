package com.legendsreborn.core;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

/** Blocks naturally generated in the Ancient Grove dimension. */
public final class LegendsBlocks {
    public static final Block ANCIENT_HEART_ORE = Registry.register(
            Registries.BLOCK,
            new Identifier(LegendsRebornMod.MOD_ID, "ancient_heart_ore"),
            new Block(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_IRON_ORE)
                    .strength(4.2F, 3.0F).requiresTool())
    );

    public static final Block MOONSTONE_ORE = Registry.register(
            Registries.BLOCK,
            new Identifier(LegendsRebornMod.MOD_ID, "moonstone_ore"),
            new Block(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_DIAMOND_ORE)
                    .strength(4.8F, 3.0F).requiresTool())
    );

    private LegendsBlocks() { }

    public static void register() {
        // Calling this method ensures the static block registry entries are initialized.
    }
}
