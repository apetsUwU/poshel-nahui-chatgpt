package com.legendsreborn.core;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;

/** Overworld resources, wild plants, rare camps, and travelling specialists. */
public final class LegendsWorldgen {
    public static final Feature<DefaultFeatureConfig> WAYFARER_CAMP = Registry.register(
            Registries.FEATURE,
            new Identifier(LegendsRebornMod.MOD_ID, "wayfarer_camp"),
            new WayfarerCampFeature());

    private LegendsWorldgen() { }

    public static void register() {
        addFeature("starsteel_ore", GenerationStep.Feature.UNDERGROUND_ORES);
        addFeature("verdant_crystal_ore", GenerationStep.Feature.UNDERGROUND_ORES);
        addFeature("moonleaf_patch", GenerationStep.Feature.VEGETAL_DECORATION);
        addFeature("starbloom_patch", GenerationStep.Feature.VEGETAL_DECORATION);
        // Place camps after vegetation so the feature can avoid existing trees and flowers.
        addFeature("wayfarer_camp", GenerationStep.Feature.TOP_LAYER_MODIFICATION);

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.CREATURE, LegendsEntities.HERBALIST, 1, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.CREATURE, LegendsEntities.CARTOGRAPHER, 1, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(),
                SpawnGroup.CREATURE, LegendsEntities.ARCHIVIST, 1, 1, 1);
    }

    private static void addFeature(String path, GenerationStep.Feature step) {
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(), step,
                RegistryKey.of(RegistryKeys.PLACED_FEATURE,
                        new Identifier(LegendsRebornMod.MOD_ID, path)));
    }
}
