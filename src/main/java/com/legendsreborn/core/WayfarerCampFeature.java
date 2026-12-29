package com.legendsreborn.core;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/** A rare roadside shelter assembled from ordinary Overworld blocks. */
public final class WayfarerCampFeature extends Feature<DefaultFeatureConfig> {
    public WayfarerCampFeature() {
        super(DefaultFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        BlockPos ground = world.getTopPosition(Heightmap.Type.WORLD_SURFACE_WG, origin).down();
        int y = ground.getY();
        if (y < 62 || y > 118) return false;

        // Only use a small level clearing; do not cut into hills, trees, water or existing builds.
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                BlockPos check = new BlockPos(origin.getX() + dx, y, origin.getZ() + dz);
                BlockState support = world.getBlockState(check);
                if (!(support.isOf(Blocks.GRASS_BLOCK) || support.isOf(Blocks.DIRT)
                        || support.isOf(Blocks.COARSE_DIRT) || support.isOf(Blocks.PODZOL))) {
                    return false;
                }
                for (int dy = 1; dy <= 4; dy++) {
                    if (!world.getBlockState(check.up(dy)).isAir()) return false;
                }
            }
        }

        BlockPos floor = ground.up();
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                place(world, floor.add(dx, 0, dz), Blocks.SPRUCE_PLANKS.getDefaultState());
            }
        }

        for (int height = 1; height <= 2; height++) {
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    if (Math.abs(dx) != 2 && Math.abs(dz) != 2) continue;
                    if (dz == 2 && dx == 0) continue;
                    BlockState wall = (Math.abs(dx) == 2 && Math.abs(dz) == 2)
                            ? Blocks.SPRUCE_LOG.getDefaultState()
                            : Blocks.SPRUCE_PLANKS.getDefaultState();
                    if (height == 2 && Math.abs(dx) == 2 && dz == 0) {
                        wall = Blocks.GLASS_PANE.getDefaultState();
                    }
                    place(world, floor.add(dx, height, dz), wall);
                }
            }
        }

        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                place(world, floor.add(dx, 3, dz), Blocks.SPRUCE_SLAB.getDefaultState());
            }
        }

        BlockState lowerDoor = Blocks.SPRUCE_DOOR.getDefaultState()
                .with(DoorBlock.FACING, Direction.SOUTH)
                .with(DoorBlock.HALF, DoubleBlockHalf.LOWER);
        BlockState upperDoor = Blocks.SPRUCE_DOOR.getDefaultState()
                .with(DoorBlock.FACING, Direction.SOUTH)
                .with(DoorBlock.HALF, DoubleBlockHalf.UPPER);
        place(world, floor.add(0, 1, 2), lowerDoor);
        place(world, floor.add(0, 2, 2), upperDoor);

        place(world, floor.add(-1, 1, 0), Blocks.BARREL.getDefaultState());
        place(world, floor.add(1, 1, 0), Blocks.CRAFTING_TABLE.getDefaultState());
        place(world, floor.add(0, 1, -1), Blocks.TORCH.getDefaultState());

        // Small resting place and the notice board outside the entrance.
        place(world, floor.add(0, 0, 3), Blocks.CAMPFIRE.getDefaultState());
        place(world, floor.add(0, 0, 4), Blocks.COBBLESTONE.getDefaultState());
        place(world, floor.add(0, 1, 4), LegendsBlocks.WAYFARER_BOARD.getDefaultState());
        return true;
    }

    private static void place(StructureWorldAccess world, BlockPos pos, BlockState state) {
        world.setBlockState(pos, state, Block.NOTIFY_LISTENERS);
    }
}
