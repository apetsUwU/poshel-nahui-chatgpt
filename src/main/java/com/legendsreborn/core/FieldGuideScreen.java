package com.legendsreborn.core;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

/** Parchment journal laid out at native GUI scale so glyphs stay crisp and readable. */
public final class FieldGuideScreen extends Screen {
    private static final String[] TABS = {"ВСЁ", "МАТЕРИАЛЫ", "АРТЕФАКТЫ", "БЕСТИАРИЙ", "КЛАССЫ"};
    private static final List<Entry> ENTRIES = List.of(
        new Entry(0,0,"Путеводитель","ВСТУПЛЕНИЕ","Этот журнал собирает знания о мире LEGENDS: реликвиях, существах и путях развития.","Новые страницы открываются навсегда, когда ты находишь соответствующие предметы или встречаешь существ. Исследуй мир, собирай редкости и возвращайся к записям."),
        new Entry(1,1,"Осколок руны","МАТЕРИАЛ","Фрагмент древней руны с остаточной магической энергией.","Используется в рецептах сильных настоев и редких артефактов."),
        new Entry(1,2,"Кристалл маны","МАТЕРИАЛ","Кристалл, в котором сосредоточена чистая магическая энергия.","Основной ингредиент магических тоников и алхимических смесей."),
        new Entry(1,256,"Эссенция чудовища","МАТЕРИАЛ","Сгусток энергии, оставшийся после победы над враждебным существом.","Обычные чудовища роняют эссенцию с шансом 22%. Древние и особо сильные противники всегда оставляют её. Используется в рецептах настоев."),
        new Entry(2,4,"Талисман следопыта","АРТЕФАКТ","Амулет для безопасного исследования тёмных мест.","Нажми ПКМ, держа талисман: ночное зрение на 45 секунд и скорость на 12 секунд. После применения предмет расходуется."),
        new Entry(2,8,"Ягода огонька","РАСХОДНИК","Светящаяся ягода, которой питаются лесные духи.","Можно съесть как обычную еду. Восстанавливает 4 единицы голода."),
        new Entry(2,512,"Лечебный настой","РАСХОДНИК","Алхимическая смесь из ягод огонька и эссенции чудовища.","ПКМ восстанавливает 6 единиц здоровья и даёт Регенерацию I на 5 секунд. Расходуется при использовании."),
        new Entry(2,1024,"Тоник маны","РАСХОДНИК","Напиток для восстановления магического ритма.","ПКМ даёт Спешку I на 30 секунд и Регенерацию I на 10 секунд."),
        new Entry(2,2048,"Эликсир хранителя","РАСХОДНИК","Крепкий настой защитной алхимии.","ПКМ даёт Сопротивление I на 20 секунд и Поглощение I на 15 секунд."),
        new Entry(3,32,"Лесной огонёк","МИРНОЕ СУЩЕСТВО","Небольшой дух с мягким бирюзовым сиянием.","В текущей версии использует модель и поведение Аллея. Призывается яйцом из вкладки LEGENDS. Уникальные способности и естественное появление ещё разрабатываются."),
        new Entry(4,64,"Шесть путей","РАЗВИТИЕ","В LEGENDS доступны шесть направлений: воин, лучник, маг, ассасин, паладин и друид.","Первый выбор класса появляется при входе в мир. Класс открывает собственное древо из 12 талантов в трёх ветвях. B открывает древо, R применяет активную способность."),
        new Entry(4,16,"Знаки классов","РЕЛИКВИИ","Знаки символизируют шесть путей, но сами по себе не меняют специализацию.","Начальный класс выбирается в стартовом меню. Для единственной смены класса за мир нужна Печать перемены."),
        new Entry(4,128,"Печать перемены","ЛЕГЕНДАРНЫЙ АРТЕФАКТ","Реликвия, способная переплести судьбу и изменить выбранный путь.","Рецепт: 4 незеритовых слитка, 4 эхо-осколка и звезда Незера. Использовать можно один раз на игрока в этом мире."),
        new Entry(1,4096,"Рунические инструменты","СНАРЯЖЕНИЕ","Первый набор инструментов, выкованный из железа и рунических осколков.","Руническая кирка добывает руды уровня железной кирки, а лопата ускоряет работу с землёй, песком и гравием. Оба инструмента прочнее обычного железного снаряжения."),
        new Entry(1,8192,"Руническая броня","СНАРЯЖЕНИЕ","Комплект лёгкой брони с металлическими пластинами и рунической инкрустацией.","Комплект даёт защиту, близкую к железной броне, а материал немного повышает стойкость.")
    );
    private final int discoveries;
    private int tab, selected, page;

    public FieldGuideScreen(int discoveries) {
        super(Text.literal("Полевой журнал LEGENDS"));
        this.discoveries = discoveries;
    }

    @Override public boolean shouldPause() { return false; }

    private boolean open(Entry e) { return e.bit() == 0 || (discoveries & e.bit()) != 0; }

    private int panelWidth() { return Math.max(280, Math.min(900, width - 12)); }
    private int panelHeight() { return Math.max(170, Math.min(650, height - 12)); }
    private int left() { return (width - panelWidth()) / 2; }
    private int top() { return (height - panelHeight()) / 2; }
    private int listWidth() { return Math.max(112, (panelWidth() - 34) * 42 / 100); }

    private List<Integer> filteredRows() {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < ENTRIES.size(); i++) {
            if (tab == 0 || ENTRIES.get(i).tab() == tab) result.add(i);
        }
        return result;
    }

    private List<Integer> rows() {
        List<Integer> all = filteredRows();
        int from = Math.min(page * 8, all.size());
        return new ArrayList<>(all.subList(from, Math.min(from + 8, all.size())));
    }

    private int pageCount() { return Math.max(1, (filteredRows().size() + 7) / 8); }

    private void drawPlain(DrawContext ctx, String value, int x, int y, int color) {
        ctx.drawText(textRenderer, Text.literal(value), x, y, color, false);
    }

    /** The journal uses the real registered item models so every page shows the exact item it describes. */
    private List<ItemStack> iconStacks(Entry entry) {
        return switch (entry.title()) {
            case "Путеводитель" -> List.of(new ItemStack(LegendsItems.FIELD_GUIDE));
            case "Осколок руны" -> List.of(new ItemStack(LegendsItems.RUNE_SHARD));
            case "Кристалл маны" -> List.of(new ItemStack(LegendsItems.MANA_CRYSTAL));
            case "Эссенция чудовища" -> List.of(new ItemStack(LegendsItems.MONSTER_ESSENCE));
            case "Талисман следопыта" -> List.of(new ItemStack(LegendsItems.WAYFINDER_CHARM));
            case "Ягода огонька" -> List.of(new ItemStack(LegendsItems.WISP_BERRY));
            case "Лечебный настой" -> List.of(new ItemStack(LegendsItems.HEALING_DRAUGHT));
            case "Тоник маны" -> List.of(new ItemStack(LegendsItems.MANA_TONIC));
            case "Эликсир хранителя" -> List.of(new ItemStack(LegendsItems.GUARDIAN_ELIXIR));
            case "Лесной огонёк" -> List.of(new ItemStack(LegendsItems.FOREST_WISP_SPAWN_EGG));
            case "Шесть путей", "Знаки классов" -> List.of(
                    new ItemStack(LegendsItems.WARRIOR_SIGIL), new ItemStack(LegendsItems.ARCHER_SIGIL),
                    new ItemStack(LegendsItems.MAGE_SIGIL), new ItemStack(LegendsItems.ASSASSIN_SIGIL),
                    new ItemStack(LegendsItems.PALADIN_SIGIL), new ItemStack(LegendsItems.DRUID_SIGIL));
            case "Печать перемены" -> List.of(new ItemStack(LegendsItems.CLASS_REFORGING_SIGIL));
            case "Рунические инструменты" -> List.of(
                    new ItemStack(LegendsItems.RUNIC_PICKAXE), new ItemStack(LegendsItems.RUNIC_SHOVEL));
            case "Руническая броня" -> List.of(
                    new ItemStack(LegendsItems.RUNIC_HELMET), new ItemStack(LegendsItems.RUNIC_CHESTPLATE),
                    new ItemStack(LegendsItems.RUNIC_LEGGINGS), new ItemStack(LegendsItems.RUNIC_BOOTS));
            default -> List.of();
        };
    }

    private void drawItemScaled(DrawContext ctx, ItemStack stack, int x, int y, float scale) {
        ctx.getMatrices().push();
        ctx.getMatrices().translate(x, y, 0.0F);
        ctx.getMatrices().scale(scale, scale, 1.0F);
        ctx.drawItem(stack, 0, 0);
        ctx.getMatrices().pop();
    }

    private void drawEntryItems(DrawContext ctx, List<ItemStack> items, int x, int y, int size) {
        if (items.isEmpty()) return;
        if (items.size() == 1) {
            drawItemScaled(ctx, items.get(0), x + (size - 48) / 2, y + (size - 48) / 2, 3.0F);
            return;
        }
        int columns = items.size() > 4 ? 3 : 2;
        float scale = items.size() > 4 ? 1.55F : 2.0F;
        int cell = Math.round(16 * scale);
        int gap = items.size() > 4 ? 4 : 7;
        int rows = (items.size() + columns - 1) / columns;
        int totalW = columns * cell + (columns - 1) * gap;
        int totalH = rows * cell + (rows - 1) * gap;
        int startX = x + (size - totalW) / 2;
        int startY = y + (size - totalH) / 2;
        for (int i = 0; i < items.size(); i++) {
            int ix = startX + (i % columns) * (cell + gap);
            int iy = startY + (i / columns) * (cell + gap);
            drawItemScaled(ctx, items.get(i), ix, iy, scale);
        }
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx);
        int px = left(), py = top(), pw = panelWidth(), ph = panelHeight();
        int lw = listWidth();
        ctx.fill(px - 3, py - 3, px + pw + 3, py + ph + 3, 0xE0090706);
        ctx.fill(px, py, px + pw, py + ph, 0xFF4A2D1A);
        ctx.fill(px + 3, py + 3, px + pw - 3, py + ph - 3, 0xFFC39A61);
        ctx.fill(px + 6, py + 6, px + pw - 6, py + ph - 6, 0xFFF0DDB7);
        ctx.fill(px + 10, py + 10, px + lw, py + ph - 10, 0xFFE5D0A7);
        ctx.fill(px + lw + 4, py + 10, px + pw - 10, py + ph - 10, 0xFFF4E7C8);
        ctx.fill(px + lw, py + 10, px + lw + 4, py + ph - 10, 0xFF9B764B);

        drawPlain(ctx, "ПОЛЕВОЙ ЖУРНАЛ", px + 16, py + 12, 0xFF52351D);
        drawPlain(ctx, "АРХИВ ПУТЕШЕСТВЕННИКА", px + 16, py + 27, 0xFF795B37);

        int tabGap = 3;
        int tabW = (pw - 34 - tabGap * (TABS.length - 1)) / TABS.length;
        for (int i = 0; i < TABS.length; i++) {
            int tx = px + 16 + i * (tabW + tabGap);
            ctx.fill(tx, py + 45, tx + tabW, py + 65, i == tab ? 0xFF89643C : 0xFFC5A477);
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal(TABS[i]), tx + tabW / 2, py + 51,
                    i == tab ? 0xFFFFFFFF : 0xFF533B27);
        }

        List<Integer> rowList = rows();
        if (!rowList.contains(selected)) selected = rowList.isEmpty() ? 0 : rowList.get(0);
        int found = 0;
        for (Entry entry : ENTRIES) if (open(entry)) found++;
        drawPlain(ctx, "ОТКРЫТО: " + found + "/" + ENTRIES.size(), px + 16, py + 73, 0xFF80613B);

        int rowTop = py + 91;
        int rowH = Math.max(14, Math.min(29, (ph - 122) / 8));
        for (int i = 0; i < rowList.size(); i++) {
            int index = rowList.get(i);
            Entry entry = ENTRIES.get(index);
            int ry = rowTop + i * rowH;
            if (index == selected) ctx.fill(px + 12, ry - 2, px + lw - 6, ry + rowH - 2, 0xFFCDB78E);
            drawPlain(ctx, open(entry) ? entry.title() : "??? · Запись запечатана",
                    px + 19, ry + 3, open(entry) ? 0xFF523922 : 0xFF96866D);
        }

        Entry entry = ENTRIES.get(selected);
        int dx = px + lw + 17;
        int textWidth = pw - lw - 42;
        List<ItemStack> pageItems = open(entry) ? iconStacks(entry) : List.of();
        boolean showItemArt = !pageItems.isEmpty();
        int artSize = 88;
        int artX = px + pw - 19 - artSize;
        int artY = py + 119;

        drawPlain(ctx, open(entry) ? entry.type() : "НЕИЗВЕСТНАЯ ЗАПИСЬ", dx, py + 76, 0xFF97703E);
        drawPlain(ctx, open(entry) ? entry.title() : "Запечатанная страница", dx, py + 94, 0xFF49321D);
        ctx.fill(dx, py + 111, px + pw - 18, py + 113, 0xFFB49A70);

        if (showItemArt) {
            ctx.fill(artX - 2, artY - 2, artX + artSize + 2, artY + artSize + 2, 0xFFB49A70);
            ctx.fill(artX, artY, artX + artSize, artY + artSize, 0xFFE7D5B1);
            ctx.fill(artX + 3, artY + 3, artX + artSize - 3, artY + artSize - 3, 0xFFF0E2C5);
            drawEntryItems(ctx, pageItems, artX + 4, artY + 4, artSize - 8);
        }

        String description = open(entry) ? entry.description()
                : "Эта страница пока закрыта. Продолжай исследовать мир и находить новые предметы.";
        int descriptionWidth = showItemArt ? Math.max(90, textWidth - artSize - 12) : textWidth;
        drawWrapped(ctx, description, dx, py + 127, descriptionWidth, 0xFF4F3A25,
                Math.max(2, showItemArt ? Math.min(5, (ph - 205) / 13) : (ph - 165) / 13));
        if (open(entry)) {
            drawPlain(ctx, "ПОДРОБНОСТИ", dx, py + 221, 0xFF97703E);
            drawWrapped(ctx, entry.details(), dx, py + 238, textWidth, 0xFF70502D,
                    Math.max(2, (ph - 275) / 13));
        }

        int footerY = py + ph - 23;
        if (page > 0) drawPlain(ctx, "‹ НАЗАД", px + pw / 2 - 66, footerY, 0xFF75502F);
        drawPlain(ctx, "СТРАНИЦА " + (page + 1) + "/" + pageCount(), px + pw / 2 - 12, footerY, 0xFF8A6A42);
        if (page + 1 < pageCount()) drawPlain(ctx, "ВПЕРЁД ›", px + pw / 2 + 72, footerY, 0xFF75502F);
        drawPlain(ctx, "ESC · ЗАКРЫТЬ", px + pw - 100, footerY, 0xFF8A6A42);
        super.render(ctx, mouseX, mouseY, delta);
    }

    private void drawWrapped(DrawContext ctx, String value, int x, int y, int maxWidth, int color, int maxLines) {
        String line = "";
        int lines = 0;
        for (String word : value.split(" ")) {
            String next = line.isEmpty() ? word : line + " " + word;
            if (textRenderer.getWidth(next) > maxWidth && !line.isEmpty()) {
                drawPlain(ctx, line, x, y + lines * 12, color);
                lines++;
                line = word;
                if (lines >= maxLines) return;
            } else {
                line = next;
            }
        }
        if (!line.isEmpty() && lines < maxLines) drawPlain(ctx, line, x, y + lines * 12, color);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        int px = left(), py = top(), pw = panelWidth(), lw = listWidth();
        int tabGap = 3;
        int tabW = (pw - 34 - tabGap * (TABS.length - 1)) / TABS.length;
        for (int i = 0; i < TABS.length; i++) {
            int tx = px + 16 + i * (tabW + tabGap);
            if (mouseX >= tx && mouseX <= tx + tabW && mouseY >= py + 45 && mouseY <= py + 66) {
                tab = i;
                page = 0;
                List<Integer> list = rows();
                if (!list.isEmpty()) selected = list.get(0);
                return true;
            }
        }
        int rowTop = py + 91;
        int rowH = Math.max(18, Math.min(29, (panelHeight() - 128) / 8));
        List<Integer> list = rows();
        for (int i = 0; i < list.size(); i++) {
            int ry = rowTop + i * rowH;
            if (mouseX >= px + 12 && mouseX <= px + lw - 6 && mouseY >= ry - 2 && mouseY <= ry + rowH - 2) {
                selected = list.get(i);
                return true;
            }
        }
        int footerY = py + panelHeight() - 23;
        if (mouseY >= footerY - 5 && mouseY <= footerY + 10) {
            if (mouseX >= px + pw / 2 - 78 && mouseX <= px + pw / 2 - 20 && page > 0) {
                page--;
                List<Integer> next = rows();
                if (!next.isEmpty()) selected = next.get(0);
                return true;
            }
            if (mouseX >= px + pw / 2 + 64 && mouseX <= px + pw / 2 + 125 && page + 1 < pageCount()) {
                page++;
                List<Integer> next = rows();
                if (!next.isEmpty()) selected = next.get(0);
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    private record Entry(int tab, int bit, String title, String type, String description, String details) { }
}
