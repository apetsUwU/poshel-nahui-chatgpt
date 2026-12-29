package com.legendsreborn.core;

import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;

import java.util.ArrayList;

/** Barter dialogues and small reputation discounts for the three peaceful travellers. */
public final class VillageTradeSystem {
    private VillageTradeSystem() { }

    public static void register() {
        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            String role = LegendsEntities.specialistRole(entity.getType());
            if (role == null) return ActionResult.PASS;
            if (world.isClient) return ActionResult.SUCCESS;
            if (!(player instanceof ServerPlayerEntity serverPlayer)) return ActionResult.SUCCESS;

            int reputation = getReputation(serverPlayer, role);
            boolean traded = false;
            boolean discount = reputation >= 5;

            if ("herbalist".equals(role)) {
                traded = trade(serverPlayer, role, Items.WHEAT, discount ? 4 : 6,
                        null, 0, LegendsItems.WISP_BERRY, 3);
                if (!traded) {
                    traded = trade(serverPlayer, role, Items.EMERALD, discount ? 2 : 3,
                            null, 0, LegendsItems.MOONLEAF, 2);
                }
            } else if ("cartographer".equals(role)) {
                traded = trade(serverPlayer, role, Items.PAPER, discount ? 6 : 8,
                        null, 0, LegendsItems.GROVE_FIBER, 2);
                if (!traded) {
                    traded = trade(serverPlayer, role, Items.COMPASS, 1,
                            Items.EMERALD, discount ? 3 : 4, LegendsItems.WAYFINDER_CHARM, 1);
                }
            } else if ("archivist".equals(role)) {
                traded = trade(serverPlayer, role, Items.BOOK, 1,
                        Items.PAPER, discount ? 4 : 6, LegendsItems.VILLAGE_LEDGER, 1);
                if (!traded) {
                    traded = trade(serverPlayer, role, Items.BOOK, 1,
                            Items.EMERALD, discount ? 2 : 3, LegendsItems.FIELD_GUIDE, 1);
                }
            }

            if (!traded) {
                serverPlayer.sendMessage(Text.literal(dialogue(role, reputation)), false);
            }
            return ActionResult.SUCCESS;
        });
    }

    private static boolean trade(ServerPlayerEntity player, String role,
                                 Item first, int firstCount, Item second, int secondCount,
                                 Item reward, int rewardCount) {
        if (!hasItems(player, first, firstCount)
                || (second != null && !hasItems(player, second, secondCount))) {
            return false;
        }
        consume(player, first, firstCount);
        if (second != null) consume(player, second, secondCount);
        player.giveItemStack(new ItemStack(reward, rewardCount));

        int nextReputation = getReputation(player, role) + 1;
        setReputation(player, role, nextReputation);
        player.sendMessage(Text.literal("§aОбмен завершён. Доверие: " + nextReputation
                + (nextReputation == 5 ? " — теперь доступны скидки!" : "")), true);
        return true;
    }

    private static boolean hasItems(PlayerEntity player, Item item, int amount) {
        if (player.getAbilities().creativeMode) return true;
        int count = 0;
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (stack.isOf(item)) count += stack.getCount();
            if (count >= amount) return true;
        }
        return false;
    }

    private static void consume(PlayerEntity player, Item item, int amount) {
        if (player.getAbilities().creativeMode) return;
        int remaining = amount;
        for (int i = 0; i < player.getInventory().size() && remaining > 0; i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (!stack.isOf(item)) continue;
            int removed = Math.min(remaining, stack.getCount());
            stack.decrement(removed);
            remaining -= removed;
        }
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

    private static String dialogue(String role, int reputation) {
        String standing = reputation >= 5
                ? "§aТы уже заслужил доверие — для тебя действуют скидки."
                : "§7Совершай обмены, чтобы заслужить доверие и получить скидку.";
        return switch (role) {
            case "herbalist" -> "§6Травница: §f" + (reputation >= 5 ? "4 пшеницы" : "6 пшеницы")
                    + " → 3 ягоды огонька; " + (reputation >= 5 ? "2" : "3")
                    + " изумруда → 2 листа лунника. " + standing;
            case "cartographer" -> "§6Картограф: §f" + (reputation >= 5 ? "6" : "8")
                    + " бумаги → 2 волокна чащи; компас + " + (reputation >= 5 ? "3" : "4")
                    + " изумруда → талисман следопыта. " + standing;
            default -> "§6Летописец: §fкнига + " + (reputation >= 5 ? "4" : "6")
                    + " бумаги → дорожный журнал; книга + " + (reputation >= 5 ? "2" : "3")
                    + " изумруда → полевой журнал. " + standing;
        };
    }
}
