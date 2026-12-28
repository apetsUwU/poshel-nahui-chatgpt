package com.legendsreborn.core;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;

/** A single-use per-player class respecialization relic. */
public final class ClassReforgingSigilItem extends Item {
    public ClassReforgingSigilItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient && user instanceof ServerPlayerEntity player) {
            LegendsRebornMod.beginRespec(player);
        }
        return TypedActionResult.success(stack, world.isClient);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("§7Позволяет выбрать другой класс."));
        tooltip.add(Text.literal("§cМожно применить только один раз за мир."));
        tooltip.add(Text.literal("§7Рецепт: 4 незеритовых слитка, 4 эхо-осколка"));
        tooltip.add(Text.literal("§7и звезда Незера."));
    }
}
