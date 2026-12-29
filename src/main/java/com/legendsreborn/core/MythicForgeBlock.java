package com.legendsreborn.core;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/** Custom station: these recipes cannot be crafted in a vanilla crafting table. */
public final class MythicForgeBlock extends Block {
    public MythicForgeBlock(Settings settings) { super(settings); }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos,
                              PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (world.isClient) return ActionResult.SUCCESS;
        if (!(player instanceof ServerPlayerEntity serverPlayer)) return ActionResult.PASS;
        PlayerInventory inventory = player.getInventory();

        if (has(inventory, LegendsItems.MYTHIC_SMITHING_TEMPLATE, 1)
                && has(inventory, LegendsItems.EPIC_RUNEBLADE, 2)) {
            int inherited = averageEpicUpgrade(inventory);
            consume(inventory, LegendsItems.MYTHIC_SMITHING_TEMPLATE, 1);
            consume(inventory, LegendsItems.EPIC_RUNEBLADE, 2);
            ItemStack result = new ItemStack(LegendsItems.MYTHIC_RUNEBLADE);
            ItemRarityRegistry.setUpgradeLevel(result, inherited);
            if (inherited > 0) result.addEnchantment(Enchantments.UNBREAKING, inherited);
            serverPlayer.giveItemStack(result);
            crafted(world, pos, serverPlayer, "Два эпических клинка объединены в мифический!");
            return ActionResult.SUCCESS;
        }

        if (has(inventory, LegendsItems.RUNIC_FORGING_TEMPLATE, 1)
                && has(inventory, Items.IRON_SWORD, 1)
                && has(inventory, LegendsItems.STARSTEEL_INGOT, 1)) {
            consume(inventory, LegendsItems.RUNIC_FORGING_TEMPLATE, 1);
            consume(inventory, Items.IRON_SWORD, 1);
            consume(inventory, LegendsItems.STARSTEEL_INGOT, 1);
            serverPlayer.giveItemStack(new ItemStack(LegendsItems.EPIC_RUNEBLADE));
            crafted(world, pos, serverPlayer, "Создан эпический рунический клинок.");
            return ActionResult.SUCCESS;
        }

        if (has(inventory, LegendsItems.RUNE_SHARD, 1)
                && has(inventory, LegendsItems.STARSTEEL_INGOT, 2)
                && has(inventory, LegendsItems.VERDANT_CRYSTAL, 1)) {
            consume(inventory, LegendsItems.RUNE_SHARD, 1);
            consume(inventory, LegendsItems.STARSTEEL_INGOT, 2);
            consume(inventory, LegendsItems.VERDANT_CRYSTAL, 1);
            serverPlayer.giveItemStack(new ItemStack(LegendsItems.TEMPERING_RUNE, 2));
            crafted(world, pos, serverPlayer, "Созданы две руны закалки.");
            return ActionResult.SUCCESS;
        }

        serverPlayer.sendMessage(Text.literal(
                "§6Мифическая кузница§7 — §fжелезный меч + звёздная сталь + рунический чертёж §7→ §5эпический клинок; "
                + "§f2 эпических клинка + мифический чертёж §7→ §cмифический клинок; "
                + "§fосколок руны + 2 слитка звёздной стали + изумрудный кристалл §7→ §a2 руны закалки."
        ), false);
        return ActionResult.SUCCESS;
    }

    private static void crafted(World world, BlockPos pos, ServerPlayerEntity player, String message) {
        world.playSound(null, pos, SoundEvents.BLOCK_ANVIL_USE, SoundCategory.BLOCKS, 0.85F, 0.9F);
        player.sendMessage(Text.literal("§a" + message), false);
    }

    private static boolean has(PlayerInventory inventory, Item item, int count) {
        int found = 0;
        for (int i = 0; i < inventory.size(); i++) {
            ItemStack stack = inventory.getStack(i);
            if (stack.isOf(item)) found += stack.getCount();
            if (found >= count) return true;
        }
        return false;
    }

    private static void consume(PlayerInventory inventory, Item item, int count) {
        for (int i = 0; i < inventory.size() && count > 0; i++) {
            ItemStack stack = inventory.getStack(i);
            if (!stack.isOf(item)) continue;
            int removed = Math.min(count, stack.getCount());
            stack.decrement(removed);
            count -= removed;
        }
        inventory.markDirty();
    }

    private static int averageEpicUpgrade(PlayerInventory inventory) {
        int remaining = 2;
        int total = 0;
        for (int i = 0; i < inventory.size() && remaining > 0; i++) {
            ItemStack stack = inventory.getStack(i);
            if (!stack.isOf(LegendsItems.EPIC_RUNEBLADE)) continue;
            int used = Math.min(remaining, stack.getCount());
            total += ItemRarityRegistry.getUpgradeLevel(stack) * used;
            remaining -= used;
        }
        return total / 2;
    }
}
