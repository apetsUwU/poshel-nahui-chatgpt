package com.legendsreborn.core;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;

import java.util.ArrayList;

/**
 * Native villager-style offers and per-player reputation for LEGENDS specialists.
 * The entities use Minecraft's MerchantScreenHandler; this class never consumes
 * items directly and never turns a right-click into a chat barter.
 */
public final class VillageTradeSystem {
    private static final int MAX_USES = 16;
    private VillageTradeSystem() { }

    /** Kept as an initialization hook; trading is now driven by VillagerEntity itself. */
    public static void register() { }

    public static void fillOffers(String role, TradeOfferList offers) {
        offers.clear();
        if ("herbalist".equals(role)) {
            add(offers, new ItemStack(Items.WHEAT, 6), new ItemStack(LegendsItems.WISP_BERRY, 3));
            add(offers, new ItemStack(Items.EMERALD, 3), new ItemStack(LegendsItems.MOONLEAF, 2));
        } else if ("cartographer".equals(role)) {
            add(offers, new ItemStack(Items.PAPER, 8), new ItemStack(LegendsItems.GROVE_FIBER, 2));
            add(offers, new ItemStack(Items.EMERALD, 4), new ItemStack(Items.COMPASS, 1),
                    new ItemStack(LegendsItems.WAYFINDER_CHARM, 1));
        } else if ("archivist".equals(role)) {
            add(offers, new ItemStack(Items.PAPER, 6), new ItemStack(Items.BOOK, 1),
                    new ItemStack(LegendsItems.VILLAGE_LEDGER, 1));
            add(offers, new ItemStack(Items.EMERALD, 3), new ItemStack(Items.BOOK, 1),
                    new ItemStack(LegendsItems.FIELD_GUIDE, 1));
        }
    }

    private static void add(TradeOfferList offers, ItemStack payment, ItemStack result) {
        offers.add(new TradeOffer(payment, result, MAX_USES, 2, 0.05F));
    }

    private static void add(TradeOfferList offers, ItemStack firstPayment,
                            ItemStack secondPayment, ItemStack result) {
        offers.add(new TradeOffer(firstPayment, secondPayment, result, MAX_USES, 3, 0.05F));
    }

    /** Refreshes only the player's temporary quote; uses and demand remain intact. */
    public static void applyReputationPrice(ServerPlayerEntity player, String role,
                                            TradeOfferList offers) {
        for (TradeOffer offer : offers) {
            offer.clearSpecialPrice();
            if (getReputation(player, role) >= 5) {
                offer.increaseSpecialPrice(-1);
            }
        }
    }

    /** Called by the merchant after a completed native trade. */
    public static void recordTrade(ServerPlayerEntity player, String role) {
        setReputation(player, role, getReputation(player, role) + 1);
    }

    private static int getReputation(ServerPlayerEntity player, String role) {
        String prefix = "legends_village_rep_" + role + "_";
        for (String tag : player.getCommandTags()) {
            if (tag.startsWith(prefix)) {
                try { return Integer.parseInt(tag.substring(prefix.length())); }
                catch (NumberFormatException ignored) { return 0; }
            }
        }
        return 0;
    }

    private static void setReputation(ServerPlayerEntity player, String role, int value) {
        String prefix = "legends_village_rep_" + role + "_";
        for (String tag : new ArrayList<>(player.getCommandTags())) {
            if (tag.startsWith(prefix)) player.removeScoreboardTag(tag);
        }
        player.addCommandTag(prefix + value);
    }
}
