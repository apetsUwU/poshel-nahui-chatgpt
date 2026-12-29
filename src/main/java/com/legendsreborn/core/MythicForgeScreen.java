package com.legendsreborn.core;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;

public final class MythicForgeScreen extends HandledScreen<MythicForgeScreenHandler> {
    public MythicForgeScreen(MythicForgeScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        backgroundWidth = 256;
        backgroundHeight = 246;
        playerInventoryTitleY = 134;
    }
    @Override protected void init() {
        super.init();
        addDrawableChild(ButtonWidget.builder(Text.literal("2 руны закалки"),
                button -> clickButton(MythicForgeScreenHandler.BUTTON_TEMPERING_RUNES))
                .dimensions(x + 132, y + 61, 112, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Камень перековки"),
                button -> clickButton(MythicForgeScreenHandler.BUTTON_REFORGE_STONE))
                .dimensions(x + 132, y + 109, 112, 20).build());
    }
    private void clickButton(int id) {
        if (client != null && client.interactionManager != null && client.player != null)
            client.interactionManager.clickButton(handler.syncId, id);
    }
    @Override protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int left=x, top=y;
        context.fill(left,top,left+backgroundWidth,top+backgroundHeight,0xFF15131D);
        context.fill(left+2,top+2,left+backgroundWidth-2,top+backgroundHeight-2,0xFF332B3D);
        context.fill(left+5,top+5,left+backgroundWidth-5,top+26,0xFF201B2A);
        context.fill(left+8,top+32,left+116,top+83,0xFF252031);
        context.fill(left+122,top+32,left+248,top+119,0xFF252031);
        context.fill(left+8,top+119,left+248,top+218,0xFF1E1A27);
        context.fill(left+7,top+5,left+backgroundWidth-7,top+6,0xFFB88C4B);
    }
    @Override protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
        context.drawText(textRenderer,Text.literal("МИФИЧЕСКАЯ КУЗНИЦА"),12,12,0xFFE9D5A5,false);
        context.drawText(textRenderer,Text.literal("ОСКОЛОК"),20,34,0xFFB8A7C9,false);
        context.drawText(textRenderer,Text.literal("МАТЕРИАЛ"),47,34,0xFFB8A7C9,false);
        context.drawText(textRenderer,Text.literal("КАТАЛИЗАТОР"),72,34,0xFFB8A7C9,false);
        context.drawText(textRenderer,Text.literal("ЗАКАЛКА"),132,43,0xFFE9D5A5,false);
        context.drawText(textRenderer,Text.literal("Осколок руны + 2 слитка"),132,55,0xFFD4C8DC,false);
        context.drawText(textRenderer,Text.literal("звёздной стали + кристалл"),132,65,0xFFD4C8DC,false);
        context.drawText(textRenderer,Text.literal("ПЕРЕКОВКА"),132,82,0xFFE9D5A5,false);
        context.drawText(textRenderer,Text.literal("Осколок руны + эссенция"),132,109,0xFFD4C8DC,false);
    }
    @Override public void render(DrawContext context,int mouseX,int mouseY,float delta) {
        renderBackground(context);
        super.render(context,mouseX,mouseY,delta);
        drawMouseoverTooltip(context,mouseX,mouseY);
    }
}
