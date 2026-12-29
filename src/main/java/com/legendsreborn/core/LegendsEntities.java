package com.legendsreborn.core;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;
import net.minecraft.util.math.BlockPos;

public final class LegendsEntities {
    public static final EntityType<AllayEntity> FOREST_WISP = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(LegendsRebornMod.MOD_ID, "forest_wisp"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, AllayEntity::new)
                    .dimensions(EntityDimensions.fixed(0.35F, 0.6F))
                    .trackRangeBlocks(10)
                    .build()
    );

    public static final EntityType<VillageSpecialistEntity> HERBALIST = createSpecialist("herbalist");
    public static final EntityType<VillageSpecialistEntity> CARTOGRAPHER = createSpecialist("cartographer");
    public static final EntityType<VillageSpecialistEntity> ARCHIVIST = createSpecialist("archivist");

    private static EntityType<VillageSpecialistEntity> createSpecialist(String path) {
        return Registry.register(Registries.ENTITY_TYPE,
                new Identifier(LegendsRebornMod.MOD_ID, path),
                FabricEntityTypeBuilder.<VillageSpecialistEntity>createMob()
                        .spawnGroup(SpawnGroup.CREATURE)
                        .entityFactory(VillageSpecialistEntity::new)
                        .dimensions(EntityDimensions.fixed(0.6F, 1.95F))
                        .trackRangeBlocks(12)
                        .specificSpawnBlocks(Blocks.GRASS_BLOCK, Blocks.DIRT, Blocks.COARSE_DIRT, Blocks.PODZOL)
                        .spawnRestriction(SpawnRestriction.Location.ON_GROUND,
                                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                                (entityType, world, reason, pos, random) -> {
                                    BlockPos ground = pos.down();
                                    return world.getBlockState(ground).isSolidBlock(world, ground)
                                            && world.getBlockState(pos).isAir()
                                            && world.getBlockState(pos.up()).isAir();
                                })
                        .build());
    }

    private LegendsEntities() { }

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(FOREST_WISP, AllayEntity.createAllayAttributes());
        FabricDefaultAttributeRegistry.register(HERBALIST, VillagerEntity.createVillagerAttributes());
        FabricDefaultAttributeRegistry.register(CARTOGRAPHER, VillagerEntity.createVillagerAttributes());
        FabricDefaultAttributeRegistry.register(ARCHIVIST, VillagerEntity.createVillagerAttributes());
    }

    public static String specialistRole(EntityType<?> type) {
        if (type == HERBALIST) return "herbalist";
        if (type == CARTOGRAPHER) return "cartographer";
        if (type == ARCHIVIST) return "archivist";
        return null;
    }
}
