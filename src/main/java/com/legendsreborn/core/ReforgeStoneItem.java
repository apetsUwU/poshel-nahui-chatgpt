package com.legendsreborn.core;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import java.util.List;

public final class ReforgeStoneItem extends Item {
    public enum Target { TOOL, PICKAXE, EQUIPMENT, HELMET, BOOTS, ARMOR, LEGGINGS }
    private final Enchantment enchantment;
    private final int level;
    private final Target target;
    private final String displayName;

    public ReforgeStoneItem(Settings settings, Enchantment enchantment, int level, Target target, String displayName) {
        super(settings);
        this.enchantment = enchantment;
        this.level = level;
        this.target = target;
        this.displayName = displayName;
    }

    @Override @Environment(EnvType.CLIENT)
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip, net.minecraft.client.item.TooltipContext context) {
        tooltip.add(Text.literal(displayName + " — уровень " + level));
        tooltip.add(Text.literal("Держи подходящую броню или инструмент во второй руке и нажми ПКМ."));
        tooltip.add(Text.literal("Стопка: до 64 штук."));
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stone = user.getStackInHand(hand);
        ItemStack equipment = user.getStackInHand(hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND);
        if (world.isClient) return TypedActionResult.success(stone, true);
        if (!(user instanceof ServerPlayerEntity player)) return TypedActionResult.fail(stone);
        if (!isValidTarget(equipment)) {
            player.sendMessage(Text.literal("§cЭтот камень подходит только для указанного типа брони или инструмента."), true);
            return TypedActionResult.fail(stone);
        }
        if ((enchantment == Enchantments.FORTUNE && EnchantmentHelper.getLevel(Enchantments.SILK_TOUCH, equipment) > 0)
                || (enchantment == Enchantments.SILK_TOUCH && EnchantmentHelper.getLevel(Enchantments.FORTUNE, equipment) > 0)) {
            player.sendMessage(Text.literal("§cУдача и Шёлковое касание несовместимы."), true);
            return TypedActionResult.fail(stone);
        }
        if (EnchantmentHelper.getLevel(enchantment, equipment) >= level) {
            player.sendMessage(Text.literal("§eНа предмете уже есть это зачарование не ниже нужного уровня."), true);
            return TypedActionResult.fail(stone);
        }
        equipment.addEnchantment(enchantment, level);
        if (!player.getAbilities().creativeMode) stone.decrement(1);
        player.sendMessage(Text.literal("§aПерековка завершена: " + displayName + " " + level + "."), false);
        return TypedActionResult.success(stone, false);
    }

    private boolean isValidTarget(ItemStack stack) {
        if (stack.isEmpty() || !stack.isDamageable()) return false;
        Item item = stack.getItem();
        switch (target) {
            case TOOL: return item instanceof PickaxeItem || item instanceof ShovelItem || item instanceof HoeItem;
            case PICKAXE: return item instanceof PickaxeItem;
            case EQUIPMENT: return item instanceof ArmorItem || item instanceof PickaxeItem || item instanceof ShovelItem || item instanceof HoeItem;
            case HELMET: return item instanceof ArmorItem armor && armor.getSlotType() == EquipmentSlot.HEAD;
            case BOOTS: return item instanceof ArmorItem armor && armor.getSlotType() == EquipmentSlot.FEET;
            case ARMOR: return item instanceof ArmorItem;
            case LEGGINGS: return item instanceof ArmorItem armor && armor.getSlotType() == EquipmentSlot.LEGS;
            default: return false;
        }
    }
}
