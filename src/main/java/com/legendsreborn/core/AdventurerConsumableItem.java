package com.legendsreborn.core;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;

/** Reusable base for LEGENDS consumable boosts and healing items. */
public final class AdventurerConsumableItem extends Item {
    private final float healing;
    private final String[] lore;
    private final Boost[] boosts;

    public AdventurerConsumableItem(Settings settings, float healing, String[] lore, Boost... boosts) {
        super(settings);
        this.healing = healing;
        this.lore = lore;
        this.boosts = boosts;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip, TooltipContext context) {
        for (String line : lore) tooltip.add(Text.literal("§7" + line));
        for (Boost boost : boosts) {
            tooltip.add(Text.literal("§b" + boost.label() + " · " + boost.seconds() + " сек."));
        }
        if (healing > 0) tooltip.add(Text.literal("§cВосстанавливает " + (int) healing + " ед. здоровья."));
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            if (healing > 0) user.heal(healing);
            for (Boost boost : boosts) {
                user.addStatusEffect(new StatusEffectInstance(
                        boost.effect(), boost.seconds() * 20, boost.amplifier(), false, true, true));
            }
            if (!user.getAbilities().creativeMode) stack.decrement(1);
        }
        return TypedActionResult.success(stack, world.isClient);
    }

    public record Boost(StatusEffect effect, int seconds, int amplifier, String label) { }
}
