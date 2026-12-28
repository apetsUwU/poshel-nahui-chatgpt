package com.legendsreborn.core;

import net.minecraft.client.item.TooltipContext;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.Identifier;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

import java.util.List;
import java.util.Set;

/** Reusable travel token between the Overworld and the Ancient Grove. */
public final class GroveSigilItem extends Item {
    private static final RegistryKey<World> ANCIENT_GROVE = RegistryKey.of(
            RegistryKeys.WORLD, new Identifier(LegendsRebornMod.MOD_ID, "ancient_grove"));

    public GroveSigilItem(Settings settings) {
        super(settings);
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("§7ПКМ: перейти в Древнюю чащу"));
        tooltip.add(Text.literal("§7или вернуться в Верхний мир."));
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient && user instanceof ServerPlayerEntity player) {
            ServerWorld destination = player.getWorld().getRegistryKey().equals(ANCIENT_GROVE)
                    ? player.getServer().getOverworld()
                    : player.getServer().getWorld(ANCIENT_GROVE);

            if (destination == null) {
                player.sendMessage(Text.literal("§cДревняя чаща не загружена. Проверь файлы измерения мода."), true);
            } else {
                BlockPos origin = destination.getSpawnPos();
                BlockPos safe = destination.getTopPosition(Heightmap.Type.MOTION_BLOCKING, origin);
                player.teleport(destination, safe.getX() + 0.5D, safe.getY() + 0.1D,
                        safe.getZ() + 0.5D, Set.of(), player.getYaw(), player.getPitch());
                player.getItemCooldownManager().set(this, 40);
                player.sendMessage(Text.literal(destination.getRegistryKey().equals(ANCIENT_GROVE)
                        ? "§aТы вошёл в Древнюю чащу." : "§aТы вернулся в Верхний мир."), false);
            }
        }
        return TypedActionResult.success(stack, world.isClient);
    }
}
