package com.legendsreborn.core;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

public final class MythicForgeScreenHandler extends ScreenHandler {
    public static final int BUTTON_TEMPERING_RUNES = 0;
    public static final int BUTTON_REFORGE_STONE = 1;
    private final Inventory input;
    private final ScreenHandlerContext context;

    public MythicForgeScreenHandler(int syncId, PlayerInventory playerInventory) {
        this(syncId, playerInventory, new SimpleInventory(3), ScreenHandlerContext.EMPTY);
    }

    public MythicForgeScreenHandler(int syncId, PlayerInventory playerInventory, Inventory input, ScreenHandlerContext context) {
        super(LegendsScreenHandlers.MYTHIC_FORGE, syncId);
        checkSize(input, 3);
        this.input = input;
        this.context = context;
        input.onOpen(playerInventory.player);

        addSlot(new Slot(input, 0, 15, 57) {
            @Override public boolean canInsert(ItemStack stack) { return stack.isOf(LegendsItems.RUNE_SHARD); }
        });
        addSlot(new Slot(input, 1, 50, 57) {
            @Override public boolean canInsert(ItemStack stack) {
                return stack.isOf(LegendsItems.STARSTEEL_INGOT) || stack.isOf(LegendsItems.MONSTER_ESSENCE);
            }
        });
        addSlot(new Slot(input, 2, 85, 57) {
            @Override public boolean canInsert(ItemStack stack) {
                return stack.isOf(LegendsItems.VERDANT_CRYSTAL) || isCatalyst(stack.getItem());
            }
        });

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(playerInventory, col + row * 9 + 9, 57 + col * 18, 170 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(playerInventory, col, 57 + col * 18, 224));
        }
    }

    @Override
    public boolean onButtonClick(PlayerEntity player, int id) {
        if (id != BUTTON_TEMPERING_RUNES && id != BUTTON_REFORGE_STONE) return false;
        if (player.getWorld().isClient) return true;

        if (id == BUTTON_TEMPERING_RUNES) {
            if (!has(0, LegendsItems.RUNE_SHARD, 1) || !has(1, LegendsItems.STARSTEEL_INGOT, 2)
                    || !has(2, LegendsItems.VERDANT_CRYSTAL, 1)) {
                player.sendMessage(Text.literal("§cНужны: осколок руны, 2 слитка звёздной стали и изумрудный кристалл."), true);
                return true;
            }
            consume(0, 1);
            consume(1, 2);
            consume(2, 1);
            player.giveItemStack(new ItemStack(LegendsItems.TEMPERING_RUNE, 2));
            crafted(player, "Созданы две руны закалки.");
            return true;
        }

        Item stone = reforgeStoneFor(input.getStack(2).getItem());
        if (stone == null) {
            player.sendMessage(Text.literal("§cПоложи в третий слот материал-катализатор камня перековки."), true);
            return true;
        }
        if (!has(0, LegendsItems.RUNE_SHARD, 1) || !has(1, LegendsItems.MONSTER_ESSENCE, 1)) {
            player.sendMessage(Text.literal("§cНужны: осколок руны и эссенция чудовища."), true);
            return true;
        }
        consume(0, 1);
        consume(1, 1);
        consume(2, 1);
        player.giveItemStack(new ItemStack(stone));
        crafted(player, "Создан камень перековки. Он складывается в стопки до 64 штук.");
        return true;
    }

    private static Item reforgeStoneFor(Item catalyst) {
        if (catalyst == Items.IRON_INGOT) return LegendsItems.QUARRY_REFORGE_STONE;
        if (catalyst == Items.EMERALD) return LegendsItems.PROSPECTOR_REFORGE_STONE;
        if (catalyst == Items.STRING) return LegendsItems.SILK_REFORGE_STONE;
        if (catalyst == Items.DIAMOND) return LegendsItems.STEADFAST_REFORGE_STONE;
        if (catalyst == Items.EXPERIENCE_BOTTLE) return LegendsItems.MENDING_REFORGE_STONE;
        if (catalyst == Items.PRISMARINE_SHARD) return LegendsItems.DIVER_REFORGE_STONE;
        if (catalyst == Items.PRISMARINE_CRYSTALS) return LegendsItems.BREATH_REFORGE_STONE;
        if (catalyst == Items.NAUTILUS_SHELL) return LegendsItems.TIDE_REFORGE_STONE;
        if (catalyst == Items.PACKED_ICE) return LegendsItems.FROST_REFORGE_STONE;
        if (catalyst == Items.FEATHER) return LegendsItems.FEATHER_REFORGE_STONE;
        if (catalyst == Items.CACTUS) return LegendsItems.BRIAR_REFORGE_STONE;
        if (catalyst == Items.ECHO_SHARD) return LegendsItems.SWIFT_REFORGE_STONE;
        return null;
    }

    private static boolean isCatalyst(Item item) { return reforgeStoneFor(item) != null; }

    private boolean has(int slot, Item item, int count) {
        ItemStack stack = input.getStack(slot);
        return stack.isOf(item) && stack.getCount() >= count;
    }

    private void consume(int slot, int count) {
        input.getStack(slot).decrement(count);
        input.markDirty();
    }

    private static void crafted(PlayerEntity player, String message) {
        player.getWorld().playSound(null, player.getBlockPos(), SoundEvents.BLOCK_ANVIL_USE,
                SoundCategory.BLOCKS, 0.8F, 1.0F);
        player.sendMessage(Text.literal("§a" + message), false);
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int slotIndex) {
        ItemStack empty = ItemStack.EMPTY;
        Slot slot = slots.get(slotIndex);
        if (!slot.hasStack()) return empty;
        ItemStack original = slot.getStack();
        ItemStack moved = original.copy();
        if (slotIndex < 3) {
            if (!insertItem(original, 3, slots.size(), true)) return empty;
        } else if (!insertItem(original, 0, 3, false)) return empty;
        if (original.isEmpty()) slot.setStack(empty); else slot.markDirty();
        slot.onTakeItem(player, original);
        return moved;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return ScreenHandler.canUse(context, player, LegendsBlocks.MYTHIC_FORGE);
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        if (!player.getWorld().isClient) {
            for (int i = 0; i < input.size(); i++) {
                ItemStack stack = input.removeStack(i);
                if (!stack.isEmpty()) player.giveItemStack(stack);
            }
            input.onClose(player);
        }
    }
}
