package com.legendsreborn.core;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

/** Opens the player's persistent travel journal. */
public final class WayfarerLedgerItem extends Item {
    public WayfarerLedgerItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient && user instanceof ServerPlayerEntity player) {
            LegendsRebornMod.openWayfarerLedger(player);
        }
        return TypedActionResult.success(user.getStackInHand(hand), world.isClient);
    }
}
