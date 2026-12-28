package com.legendsreborn.core;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.text.Text;

import java.util.List;

/** Responsive first-world class selection and the one-time respecialization menu. */
public final class ClassSelectionScreen extends Screen {
    private static final int W = 560;
    private static final int H = 340;
    private static final List<ClassInfo> CLASSES = List.of(
            new ClassInfo("warrior", "ВОИН", "Боец передовой линии.",
                    "Сопротивление I · Регенерация I · Скорость I",
                    "Железная стойка — Сопротивление I на 8 сек."),
            new ClassInfo("archer", "ЛУЧНИК", "Мобильный боец дальнего боя.",
                    "Скорость I · Прыгучесть I · Удача I",
                    "Орлиная реакция — Скорость II на 10 сек."),
            new ClassInfo("mage", "МАГ", "Мастер тайной энергии.",
                    "Сопротивление I · Огнестойкость · Удача II",
                    "Чародейский барьер — Сопротивление II на 8 сек."),
            new ClassInfo("assassin", "АССАСИН", "Скрытный и стремительный охотник.",
                    "Скорость II · Скорость I · Удача I",
                    "Теневой рывок — Скорость III на 6 сек."),
            new ClassInfo("paladin", "ПАЛАДИН", "Защитник и опора отряда.",
                    "Сопротивление I · Регенерация I · Доп. здоровье I",
                    "Священный оплот — Сопротивление I на 10 сек."),
            new ClassInfo("druid", "ДРУИД", "Хранитель природы и жизни.",
                    "Регенерация I · Прыгучесть II · Ночное зрение",
                    "Дар природы — Регенерация I на 10 сек.")
    );
    private final boolean respec;
    private int selected;

    public ClassSelectionScreen(boolean respec) {
        super(Text.literal(respec ? "Печать перемены" : "Выбор класса"));
        this.respec = respec;
    }

    private float uiScale() {
        float byWidth = (width - 20.0F) / (W + 10.0F);
        float byHeight = (height - 20.0F) / (H + 10.0F);
        return Math.max(0.25F, Math.min(1.0F, Math.min(byWidth, byHeight)));
    }

    @Override public boolean shouldPause() { return false; }
    @Override public boolean shouldCloseOnEsc() { return respec; }

    @Override
    public void close() {
        if (respec) ClientPlayNetworking.send(LegendsRebornMod.CANCEL_SELECTION_PACKET, PacketByteBufs.create());
        super.close();
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx);
        float scale = uiScale();
        float left = (width - W * scale) / 2.0F;
        float top = (height - H * scale) / 2.0F;
        int mx = (int) ((mouseX - left) / scale);
        int my = (int) ((mouseY - top) / scale);

        ctx.getMatrices().push();
        ctx.getMatrices().translate(left, top, 0.0F);
        ctx.getMatrices().scale(scale, scale, 1.0F);

        int x = 0;
        int y = 0;
        ctx.fill(x - 5, y - 5, x + W + 5, y + H + 5, 0xE00B0812);
        ctx.fill(x, y, x + W, y + H, 0xFF21182D);
        ctx.fill(x + 3, y + 3, x + W - 3, y + H - 3, 0xFF987044);
        ctx.fill(x + 6, y + 6, x + W - 6, y + H - 6, 0xFF171421);
        ctx.drawCenteredTextWithShadow(textRenderer,
                Text.literal(respec ? "ПЕРЕПЛЕТЕНИЕ СУДЬБЫ" : "ВЫБЕРИ СВОЙ ПУТЬ"),
                x + W / 2, y + 13, 0xFFFFD98A);
        ctx.drawCenteredTextWithShadow(textRenderer,
                Text.literal(respec ? "Печать перемены позволяет изменить путь только один раз." :
                        "Класс открывает три ветви талантов. Для начала ты получишь 3 очка."),
                x + W / 2, y + 30, 0xFFD8C9E8);

        int cardW = 174;
        int cardH = 104;
        for (int i = 0; i < CLASSES.size(); i++) {
            ClassInfo c = CLASSES.get(i);
            int cx = x + 12 + (i % 3) * 178;
            int cy = y + 55 + (i / 3) * 110;
            boolean chosen = i == selected;
            boolean hover = mx >= cx && mx <= cx + cardW && my >= cy && my <= cy + cardH;
            ctx.fill(cx, cy, cx + cardW, cy + cardH, chosen ? 0xFFE9BA62 : (hover ? 0xFF9874C7 : 0xFF50465E));
            ctx.fill(cx + 2, cy + 2, cx + cardW - 2, cy + cardH - 2, chosen ? 0xFF3B2A4D : 0xFF282333);
            ctx.drawTextWithShadow(textRenderer, c.name(), cx + 9, cy + 8, chosen ? 0xFFFFE6A3 : 0xFFE4DDF0);
            ctx.drawTextWithShadow(textRenderer, c.summary(), cx + 9, cy + 26, 0xFFD2C8DC);
            ctx.drawTextWithShadow(textRenderer, "ПЕРВЫЕ ТАЛАНТЫ", cx + 9, cy + 43, 0xFFCFAB70);
            drawWrapped(ctx, c.buffs(), cx + 9, cy + 57, cardW - 18, 0xFFE0D4E9, 2);
        }

        ClassInfo current = CLASSES.get(selected);
        ctx.fill(x + 13, y + 280, x + W - 13, y + 304, 0xFF322743);
        ctx.drawTextWithShadow(textRenderer, "АКТИВНО: " + current.active(), x + 21, y + 288, 0xFFFFD98A);
        if (respec) {
            ctx.fill(x + 14, y + 308, x + 125, y + 334, 0xFF594E68);
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("ОТМЕНА"),
                    x + 69, y + 317, 0xFFFFFFFF);
        } else {
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("После выбора откроется древо талантов · B"),
                    x + W / 2 - 42, y + 318, 0xFFCFC2DD);
        }
        ctx.fill(x + W - 190, y + 308, x + W - 14, y + 334, 0xFF8761B0);
        ctx.drawCenteredTextWithShadow(textRenderer,
                Text.literal(respec ? "ПОДТВЕРДИТЬ СМЕНУ" : "ВЫБРАТЬ КЛАСС"),
                x + W - 102, y + 317, 0xFFFFE6A3);

        super.render(ctx, mx, my, delta);
        ctx.getMatrices().pop();
    }

    private void drawWrapped(DrawContext ctx, String value, int x, int y, int maxWidth, int color, int maxLines) {
        String line = "";
        int lines = 0;
        for (String word : value.split(" ")) {
            String candidate = line.isEmpty() ? word : line + " " + word;
            if (textRenderer.getWidth(candidate) > maxWidth && !line.isEmpty()) {
                ctx.drawTextWithShadow(textRenderer, line, x, y + lines * 11, color);
                lines++;
                line = word;
                if (lines >= maxLines) return;
            } else line = candidate;
        }
        if (!line.isEmpty() && lines < maxLines) ctx.drawTextWithShadow(textRenderer, line, x, y + lines * 11, color);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        float scale = uiScale();
        float left = (width - W * scale) / 2.0F;
        float top = (height - H * scale) / 2.0F;
        double mx = (mouseX - left) / scale;
        double my = (mouseY - top) / scale;
        for (int i = 0; i < CLASSES.size(); i++) {
            int cx = 12 + (i % 3) * 178;
            int cy = 55 + (i / 3) * 110;
            if (mx >= cx && mx <= cx + 174 && my >= cy && my <= cy + 104) {
                selected = i;
                return true;
            }
        }
        if (respec && mx >= 14 && mx <= 125 && my >= 308 && my <= 334) {
            close();
            return true;
        }
        if (mx >= W - 190 && mx <= W - 14 && my >= 308 && my <= 334) {
            PacketByteBuf data = PacketByteBufs.create();
            data.writeString(CLASSES.get(selected).id());
            ClientPlayNetworking.send(LegendsRebornMod.SELECT_CLASS_PACKET, data);
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private record ClassInfo(String id, String name, String summary, String buffs, String active) { }
}
