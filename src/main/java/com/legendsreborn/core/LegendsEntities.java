package com.legendsreborn.core;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

/**
 * A separate, peaceful Allay-based companion with its own registry id and spawn egg.
 * It intentionally reuses the vanilla Allay model/AI in this first content prototype.
 */
public final class LegendsEntities {
    public static final EntityType<AllayEntity> FOREST_WISP = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(LegendsRebornMod.MOD_ID, "forest_wisp"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, AllayEntity::new)
                    .dimensions(EntityDimensions.fixed(0.35F, 0.6F))
                    .trackRangeBlocks(10)
                    .build()
    );

    private LegendsEntities() { }

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(FOREST_WISP, AllayEntity.createAllayAttributes());
    }
}
