package com.legendsreborn.core;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/** Interactive roadside board that records the camp in the travel ledger. */
public final class WayfarerBoardBlock extends Block {
    public WayfarerBoardBlock(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos,
                              PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!world.isClient && player instanceof ServerPlayerEntity serverPlayer) {
            LegendsRebornMod.recordWayfarerCamp(serverPlayer, pos, world);
            LegendsRebornMod.openWayfarerLedger(serverPlayer);
        }
        return ActionResult.success(world.isClient);
    }
}
