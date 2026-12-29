package com.legendsreborn.core;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

/** A parchment-style travel log showing discoveries, contacts and saved camp coordinates. */
public final class WayfarerLedgerScreen extends Screen {
    private static final String[] TABS = {"МЕСТА", "ПУТНИКИ", "НАХОДКИ"};
    private final int flags;
    private final int discoveries;
    private final String currentDimension;
    private final int currentX, currentY, currentZ;
    private final boolean campKnown;
    private final int campX, campY, campZ;
    private final String campDimension;
    private int tab;
    private int selected;

    public WayfarerLedgerScreen(int flags, int discoveries, String currentDimension,
                                int currentX, int currentY, int currentZ,
                                boolean campKnown, int campX, int campY, int campZ,
                                String campDimension) {
        super(Text.literal("Дорожный журнал"));
        this.flags = flags;
        this.discoveries = discoveries;
        this.currentDimension = currentDimension;
        this.currentX = currentX;
        this.currentY = currentY;
        this.currentZ = currentZ;
        this.campKnown = campKnown;
        this.campX = campX;
        this.campY = campY;
        this.campZ = campZ;
        this.campDimension = campDimension;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    private List<Entry> entries() {
        return switch (tab) {
            case 0 -> List.of(
                    new Entry("Лагерь путника", "МЕСТО", campKnown
                            ? "Доска лагеря отмечена в твоём журнале. Последняя запись: "
                                + campDimension + " [" + campX + ", " + campY + ", " + campZ + "]."
                            : "Найди небольшую стоянку в Верхнем мире и прочитай дорожную доску, чтобы сохранить её координаты.", 64, 0),
                    new Entry("Древняя чаща", "ИЗМЕРЕНИЕ",
                            "Лесное измерение с лунным камнем, рудой древнего сердца и лесными огоньками.", 8, 0),
                    new Entry("Пепельные пустоши", "ИЗМЕРЕНИЕ",
                            "Суровые земли, открывающиеся Знаком Пепельных пустошей.", 16, 0)
            );
            case 1 -> List.of(
                    new Entry("Травница", "ТОРГОВЕЦ",
                            "Мирная торговка природными припасами. Соверши с ней хотя бы один обмен, чтобы отметить знакомство.", 1, 0),
                    new Entry("Странствующий картограф", "ТОРГОВЕЦ",
                            "Путешественник, предлагающий материалы и снаряжение для дальних походов.", 2, 0),
                    new Entry("Летописец", "ТОРГОВЕЦ",
                            "Хранитель записей о поселениях и путешествиях. У него можно получить Дорожный журнал.", 4, 0),
                    new Entry("Лесной огонёк", "СУЩЕСТВО",
                            "Небольшой дух Древней чащи. Найди его поблизости, чтобы добавить заметку о встрече.", 32, 0)
            );
            default -> List.of(
                    new Entry("Лунолист и звездоцвет", "РАСТЕНИЯ",
                            "Редкие растения Верхнего мира. Запись открывается после нахождения одного из них.", 0, 2097152),
                    new Entry("Звёздная сталь и зелёный кристалл", "РУДЫ",
                            "Необычные минералы Верхнего мира. Запись открывается после нахождения материала.", 0, 4194304),
                    new Entry("Дорожный паёк и чай чащи", "ПРИПАСЫ",
                            "Пища и напитки для путешествий. Найди один из этих припасов, чтобы сохранить заметку.", 0, 8388608),
                    new Entry("Дорожный журнал", "РЕЛИКВИЯ",
                            "Собственные записи о дороге, встречах и найденных местах. Эту заметку открывает сам предмет.", 0, 16777216)
            );
        };
    }

    private boolean unlocked(Entry entry) {
        return entry.flag() != 0 ? (flags & entry.flag()) != 0
                : entry.discoveryBit() == 0 || (discoveries & entry.discoveryBit()) != 0;
    }

    private int left() { return Math.max(8, (width - Math.min(760, width - 16)) / 2); }
    private int top() { return Math.max(8, (height - Math.min(520, height - 16)) / 2); }
    private int panelWidth() { return Math.min(760, width - 16); }
    private int panelHeight() { return Math.min(520, height - 16); }

    private void drawWrapped(DrawContext ctx, String value, int x, int y, int maxWidth, int color, int maxLines) {
        String line = "";
        int lines = 0;
        for (String word : value.split(" ")) {
            String next = line.isEmpty() ? word : line + " " + word;
            if (textRenderer.getWidth(next) > maxWidth && !line.isEmpty()) {
                ctx.drawText(textRenderer, line, x, y + lines * 12, color, false);
                lines++;
                line = word;
                if (lines >= maxLines) return;
            } else {
                line = next;
            }
        }
        if (!line.isEmpty() && lines < maxLines) {
            ctx.drawText(textRenderer, line, x, y + lines * 12, color, false);
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx);
        int px = left(), py = top(), pw = panelWidth(), ph = panelHeight();
        int split = Math.max(170, Math.min(260, pw * 36 / 100));
        ctx.fill(px - 4, py - 4, px + pw + 4, py + ph + 4, 0xD8000000);
        ctx.fill(px, py, px + pw, py + ph, 0xFF49301C);
        ctx.fill(px + 4, py + 4, px + pw - 4, py + ph - 4, 0xFFEAD7B2);
        ctx.fill(px + 8, py + 8, px + split, py + ph - 8, 0xFFD8BC8D);
        ctx.fill(px + split + 4, py + 8, px + pw - 8, py + ph - 8, 0xFFF2E5C8);

        ctx.drawText(textRenderer, "ДОРОЖНЫЙ ЖУРНАЛ", px + 18, py + 16, 0xFF4E321C, false);
        ctx.drawText(textRenderer, "Текущая область: " + currentDimension, px + 18, py + 34, 0xFF765333, false);
        ctx.drawText(textRenderer, "Координаты: " + currentX + "  " + currentY + "  " + currentZ,
                px + 18, py + 48, 0xFF765333, false);
        ctx.drawText(textRenderer, "Отметки исследователя", px + 18, py + 72, 0xFF5C4026, false);

        int tabY = py + 91;
        int tabH = 22;
        int tabW = split - 28;
        for (int i = 0; i < TABS.length; i++) {
            int ty = tabY + i * (tabH + 4);
            ctx.fill(px + 14, ty, px + 14 + tabW, ty + tabH,
                    i == tab ? 0xFF82603B : 0xFFB99A6A);
            ctx.drawText(textRenderer, TABS[i], px + 22, ty + 7,
                    i == tab ? 0xFFFFFFFF : 0xFF563B24, false);
        }

        if (campKnown) {
            drawWrapped(ctx, "Последний отмеченный лагерь: "
                    + campX + ", " + campY + ", " + campZ + " (" + campDimension + ").",
                    px + 16, py + ph - 72, split - 32, 0xFF624A30, 4);
        } else {
            drawWrapped(ctx, "Посети дорожную доску, чтобы сохранить первую стоянку.",
                    px + 16, py + ph - 72, split - 32, 0xFF624A30, 4);
        }

        List<Entry> list = entries();
        if (selected >= list.size()) selected = 0;
        int rowY = py + 20;
        int rowH = Math.max(34, Math.min(58, (ph - 48) / Math.max(1, list.size())));
        for (int i = 0; i < list.size(); i++) {
            Entry entry = list.get(i);
            int y = rowY + i * rowH;
            if (i == selected) ctx.fill(px + split + 12, y - 4, px + pw - 18, y + rowH - 4, 0xFFDCC69F);
            String title = unlocked(entry) ? entry.title() : "??? · Неизвестная запись";
            ctx.drawText(textRenderer, title, px + split + 20, y + 3,
                    unlocked(entry) ? 0xFF4F351E : 0xFF91816B, false);
            ctx.drawText(textRenderer, unlocked(entry) ? entry.type() : "НЕ ИССЛЕДОВАНО",
                    px + split + 20, y + 17, 0xFF977246, false);
        }

        Entry entry = list.get(selected);
        int detailX = px + split + 22;
        int detailY = py + ph - 112;
        ctx.fill(detailX, detailY - 12, px + pw - 18, detailY - 10, 0xFFB79A6C);
        ctx.drawText(textRenderer, unlocked(entry) ? entry.title() : "Страница ещё не найдена",
                detailX, detailY, 0xFF51371F, false);
        drawWrapped(ctx, unlocked(entry) ? entry.description()
                : "Продолжай исследовать мир. Новые записи появятся здесь после встреч и находок.",
                detailX, detailY + 18, pw - split - 48, 0xFF6D5235, 6);
        ctx.drawText(textRenderer, "ESC · ЗАКРЫТЬ", px + pw - 100, py + ph - 22,
                0xFF765333, false);
        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        int px = left(), py = top(), split = Math.max(170, Math.min(260, panelWidth() * 36 / 100));
        int tabY = py + 91, tabH = 22, tabW = split - 28;
        for (int i = 0; i < TABS.length; i++) {
            int y = tabY + i * (tabH + 4);
            if (mouseX >= px + 14 && mouseX <= px + 14 + tabW
                    && mouseY >= y && mouseY <= y + tabH) {
                tab = i;
                selected = 0;
                return true;
            }
        }
        List<Entry> list = entries();
        int rowY = py + 20;
        int rowH = Math.max(34, Math.min(58, (panelHeight() - 48) / Math.max(1, list.size())));
        for (int i = 0; i < list.size(); i++) {
            int y = rowY + i * rowH;
            if (mouseX >= px + split + 12 && mouseX <= px + panelWidth() - 18
                    && mouseY >= y - 4 && mouseY <= y + rowH - 4) {
                selected = i;
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private record Entry(String title, String type, String description, int flag, int discoveryBit) { }
}
