package com.legendsreborn.core;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;

public final class TemperingRuneItem extends Item {
    public TemperingRuneItem(Settings settings) { super(settings); }

    @Override
    @Environment(EnvType.CLIENT)
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip,
                              net.minecraft.client.item.TooltipContext context) {
        tooltip.add(Text.literal("Держи экипировку в другой руке и нажми ПКМ."));
        tooltip.add(Text.literal("Повышает Прочность на один ранг, максимум III."));
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack rune = user.getStackInHand(hand);
        ItemStack target = user.getStackInHand(hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND);
        if (world.isClient) return TypedActionResult.success(rune, true);
        if (!(user instanceof ServerPlayerEntity player)) return TypedActionResult.fail(rune);

        boolean safeEquipment = target.getItem() instanceof ArmorItem
                || target.getItem() instanceof PickaxeItem
                || target.getItem() instanceof ShovelItem
                || target.getItem() instanceof HoeItem;
        if (target.isEmpty() || !target.isDamageable() || !safeEquipment
                || !LegendsRebornMod.MOD_ID.equals(Registries.ITEM.getId(target.getItem()).getNamespace())) {
            player.sendMessage(Text.literal("§cВо второй руке должен быть инструмент или броня LEGENDS."), true);
            return TypedActionResult.fail(rune);
        }

        int current = ItemRarityRegistry.getUpgradeLevel(target);
        if (current >= ItemRarityRegistry.MAX_UPGRADE_LEVEL) {
            player.sendMessage(Text.literal("§eПредмет уже достиг максимального улучшения III."), true);
            return TypedActionResult.fail(rune);
        }

        int next = current + 1;
        int existing = EnchantmentHelper.getLevel(Enchantments.UNBREAKING, target);
        if (existing < next) target.addEnchantment(Enchantments.UNBREAKING, next);
        ItemRarityRegistry.setUpgradeLevel(target, next);
        if (!player.getAbilities().creativeMode) rune.decrement(1);
        player.sendMessage(Text.literal("§aПредмет улучшен: +" + next + ". Прочность повышена."), false);
        return TypedActionResult.success(rune, false);
    }
}
