package com.legendsreborn.core;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;
import net.minecraft.village.VillagerProfession;
import net.minecraft.world.World;

import java.util.List;

/** A one-use contract that summons a persistent vanilla villager with a curated LEGENDS trade list. */
public final class MerchantContractItem extends Item {
    private final boolean smith;

    public MerchantContractItem(Settings settings, boolean smith) {
        super(settings);
        this.smith = smith;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public void appendTooltip(ItemStack stack, World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal(smith
                ? "§7ПКМ: призвать Брома, рунного кузнеца."
                : "§7ПКМ: призвать Лиора, картографа чащи."));
        tooltip.add(Text.literal("§8Торговец останется в мире."));
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient && world instanceof ServerWorld serverWorld && user instanceof ServerPlayerEntity player) {
            VillagerEntity villager = EntityType.VILLAGER.create(serverWorld);
            if (villager == null) return TypedActionResult.fail(stack);

            double x = player.getX() - Math.sin(Math.toRadians(player.getYaw())) * 2.2D;
            double z = player.getZ() + Math.cos(Math.toRadians(player.getYaw())) * 2.2D;
            villager.refreshPositionAndAngles(x, player.getY(), z, player.getYaw(), 0.0F);
            villager.setVillagerData(villager.getVillagerData()
                    .withProfession(smith ? VillagerProfession.ARMORER : VillagerProfession.CARTOGRAPHER)
                    .withLevel(5));
            villager.setCustomName(Text.literal(smith ? "Бром — рунный кузнец" : "Лиор — картограф чащи"));
            villager.setCustomNameVisible(true);
            villager.setPersistent();
            villager.setOffers(createOffers());

            if (serverWorld.spawnEntity(villager)) {
                if (!player.getAbilities().creativeMode) stack.decrement(1);
                player.sendMessage(Text.literal(smith
                        ? "§6Бром прибыл. Он торгует редкими руническими материалами."
                        : "§6Лиор прибыл. У него есть ресурсы Древней чащи."), false);
            } else {
                player.sendMessage(Text.literal("§cНе удалось призвать торговца здесь."), true);
            }
        }
        return TypedActionResult.success(stack, world.isClient);
    }

    private TradeOfferList createOffers() {
        TradeOfferList offers = new TradeOfferList();
        if (!smith) {
            offers.add(new TradeOffer(new ItemStack(Items.EMERALD, 4),
                    new ItemStack(LegendsItems.GROVE_FIBER, 3), 16, 5, 0.05F));
            offers.add(new TradeOffer(new ItemStack(Items.EMERALD, 6),
                    new ItemStack(LegendsItems.MOONLEAF, 2), 12, 8, 0.05F));
            offers.add(new TradeOffer(new ItemStack(LegendsItems.MOONSTONE_FRAGMENT, 2),
                    new ItemStack(Items.EMERALD, 5), new ItemStack(LegendsItems.MOONLEAF_TONIC),
                    8, 15, 0.05F));
        } else {
            offers.add(new TradeOffer(new ItemStack(Items.EMERALD, 7),
                    new ItemStack(Items.IRON_INGOT, 8), new ItemStack(LegendsItems.MOONSTONE_FRAGMENT, 2),
                    12, 8, 0.05F));
            offers.add(new TradeOffer(new ItemStack(Items.EMERALD, 10),
                    new ItemStack(LegendsItems.ANCIENT_HEART_FRAGMENT, 1),
                    new ItemStack(LegendsItems.RUNE_SHARD, 4), 10, 12, 0.05F));
            offers.add(new TradeOffer(new ItemStack(LegendsItems.ANCIENT_HEART_FRAGMENT, 2),
                    new ItemStack(LegendsItems.MOONSTONE_FRAGMENT, 3),
                    new ItemStack(LegendsItems.RUNIC_CHESTPLATE), 4, 25, 0.05F));
        }
        return offers;
    }
}
