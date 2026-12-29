package com.legendsreborn.core;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public final class MythicForgeScreen extends HandledScreen<MythicForgeScreenHandler> {
    public MythicForgeScreen(MythicForgeScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        backgroundWidth = 276;
        backgroundHeight = 270;
        playerInventoryTitleY = 153;
    }

    @Override
    protected void init() {
        super.init();
        addDrawableChild(ButtonWidget.builder(Text.literal("Создать 2 руны"),
                button -> clickButton(MythicForgeScreenHandler.BUTTON_TEMPERING_RUNES))
                .dimensions(x + 129, y + 72, 138, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Создать камень"),
                button -> clickButton(MythicForgeScreenHandler.BUTTON_REFORGE_STONE))
                .dimensions(x + 129, y + 142, 138, 20).build());
    }

    private void clickButton(int id) {
        if (client != null && client.interactionManager != null && client.player != null) {
            client.interactionManager.clickButton(handler.syncId, id);
        }
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int left = x;
        int top = y;
        context.fill(left, top, left + backgroundWidth, top + backgroundHeight, 0xFF100E18);
        context.fill(left + 2, top + 2, left + backgroundWidth - 2, top + backgroundHeight - 2, 0xFF42354B);
        context.fill(left + 5, top + 5, left + backgroundWidth - 5, top + backgroundHeight - 5, 0xFF211B2A);

        // Independent panels keep the inputs, recipe buttons and inventory from overlapping.
        context.fill(left + 8, top + 28, left + 112, top + 94, 0xFF171521);
        context.fill(left + 118, top + 28, left + 268, top + 97, 0xFF171521);
        context.fill(left + 118, top + 102, left + 268, top + 168, 0xFF171521);
        context.fill(left + 7, top + 168, left + 269, top + 264, 0xFF171521);

        context.fill(left + 8, top + 28, left + 112, top + 29, 0xFFB88C4B);
        context.fill(left + 118, top + 28, left + 268, top + 29, 0xFFB88C4B);
        context.fill(left + 118, top + 102, left + 268, top + 103, 0xFFB88C4B);
        context.fill(left + 7, top + 168, left + 269, top + 169, 0xFFB88C4B);
    }

    private void drawCentered(DrawContext context, String value, int centerX, int y, int color) {
        Text text = Text.literal(value);
        context.drawText(textRenderer, text, centerX - textRenderer.getWidth(text) / 2, y, color, false);
    }

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
        drawCentered(context, "МИФИЧЕСКАЯ КУЗНИЦА", backgroundWidth / 2, 10, 0xFFE9D5A5);
        drawCentered(context, "РУНА", 24, 36, 0xFFB8A7C9);
        drawCentered(context, "МЕТАЛЛ", 59, 36, 0xFFB8A7C9);
        drawCentered(context, "КАТАЛ.", 94, 36, 0xFFB8A7C9);

        context.drawText(textRenderer, Text.literal("ЗАКАЛКА"), 128, 35, 0xFFE9D5A5, false);
        context.drawText(textRenderer, Text.literal("Осколок + 2 слитка"), 128, 47, 0xFFD4C8DC, false);
        context.drawText(textRenderer, Text.literal("звёздной стали + кристалл"), 128, 58, 0xFFD4C8DC, false);

        context.drawText(textRenderer, Text.literal("ПЕРЕКОВКА"), 128, 109, 0xFFE9D5A5, false);
        context.drawText(textRenderer, Text.literal("Осколок + эссенция"), 128, 121, 0xFFD4C8DC, false);
        context.drawText(textRenderer, Text.literal("катализатор определяет камень"), 128, 132, 0xFFD4C8DC, false);

        drawCentered(context, "ИНВЕНТАРЬ", backgroundWidth / 2, 153, 0xFFE9D5A5);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context);
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }
}
