package com.legendsreborn.core;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.FlowerBlock;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

/** Blocks belonging to the current Overworld content phase. */
public final class LegendsBlocks {
    public static final Block ANCIENT_HEART_ORE = Registry.register(
            Registries.BLOCK, new Identifier(LegendsRebornMod.MOD_ID, "ancient_heart_ore"),
            new Block(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_IRON_ORE).strength(4.2F, 3.0F).requiresTool()));
    public static final Block MOONSTONE_ORE = Registry.register(
            Registries.BLOCK, new Identifier(LegendsRebornMod.MOD_ID, "moonstone_ore"),
            new Block(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_DIAMOND_ORE).strength(4.8F, 3.0F).requiresTool()));
    public static final Block STARSTEEL_ORE = Registry.register(
            Registries.BLOCK, new Identifier(LegendsRebornMod.MOD_ID, "starsteel_ore"),
            new Block(AbstractBlock.Settings.copy(Blocks.IRON_ORE).strength(3.4F, 3.0F).requiresTool()));
    public static final Block VERDANT_CRYSTAL_ORE = Registry.register(
            Registries.BLOCK, new Identifier(LegendsRebornMod.MOD_ID, "verdant_crystal_ore"),
            new Block(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_DIAMOND_ORE).strength(4.1F, 3.0F).requiresTool()));
    public static final Block MYTHIC_FORGE = Registry.register(
            Registries.BLOCK, new Identifier(LegendsRebornMod.MOD_ID, "mythic_forge"),
            new MythicForgeBlock(AbstractBlock.Settings.copy(Blocks.SMITHING_TABLE).strength(7.0F, 1200.0F).requiresTool()));

    public static final Block MOONLEAF_PLANT = Registry.register(
            Registries.BLOCK, new Identifier(LegendsRebornMod.MOD_ID, "moonleaf_plant"),
            new FlowerBlock(StatusEffects.NIGHT_VISION, 5,
                    AbstractBlock.Settings.copy(Blocks.LILY_OF_THE_VALLEY).noCollision().breakInstantly()));
    public static final Block STARBLOOM_PLANT = Registry.register(
            Registries.BLOCK, new Identifier(LegendsRebornMod.MOD_ID, "starbloom_plant"),
            new FlowerBlock(StatusEffects.LUCK, 5,
                    AbstractBlock.Settings.copy(Blocks.ALLIUM).noCollision().breakInstantly().luminance(state -> 3)));
    public static final Block WAYFARER_BOARD = Registry.register(
            Registries.BLOCK, new Identifier(LegendsRebornMod.MOD_ID, "wayfarer_board"),
            new WayfarerBoardBlock(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS).strength(2.0F)));

    private LegendsBlocks() { }

    public static void register() {
        // Calling this method ensures the static block registry entries are initialized.
    }
}
