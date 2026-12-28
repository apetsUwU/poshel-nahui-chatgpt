package com.legendsreborn.core;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.text.Text;

import java.util.List;

/** Large branch-focused talent interface with animated, individual icons and hover details. */
public final class SkillTreeScreen extends Screen {
    private static final String[] BRANCHES = {"ЗАЩИТА", "ВЫНОСЛИВОСТЬ", "ПУТЬ"};
    private static final int[] BRANCH_COLORS = {0xFF6D9E91, 0xFFC17A5F, 0xFF9A82C8};
    private final String classId;
    private final int level;
    private final int points;
    private final int learnedMask;
    private final int primaryBranchValue;
    private int selectedBranch;
    private int hoveredNode = -1;

    public SkillTreeScreen(String classId, int level, int points, int learnedMask, int primaryBranch) {
        super(Text.literal("Древо талантов"));
        this.classId = classId == null ? "" : classId;
        this.level = level;
        this.points = points;
        this.learnedMask = learnedMask;
        this.primaryBranchValue = primaryBranch;
        int primary = primaryBranch();
        this.selectedBranch = primary >= 0 ? primary : 0;
    }

    @Override public boolean shouldPause() { return false; }

    private int panelWidth() { return Math.max(280, Math.min(820, width - 12)); }
    private int panelHeight() { return Math.max(170, Math.min(650, height - 12)); }
    private int left() { return (width - panelWidth()) / 2; }
    private int top() { return (height - panelHeight()) / 2; }

    private int primaryBranch() { return primaryBranchValue; }

    /** Uses vanilla item sprites so talent icons never point at missing custom PNGs. */
    private Item talentIcon(int branch, int row) {
        return switch (branch) {
            case 0 -> switch (row) {
                case 0 -> Items.SHIELD;
                case 1 -> Items.IRON_CHESTPLATE;
                case 2 -> Items.IRON_INGOT;
                default -> Items.GOLDEN_APPLE;
            };
            case 1 -> switch (row) {
                case 0 -> Items.BREAD;
                case 1 -> Items.COOKED_BEEF;
                case 2 -> Items.FEATHER;
                default -> Items.GOLDEN_CARROT;
            };
            default -> switch (row) {
                case 0 -> Items.COMPASS;
                case 1 -> Items.MAP;
                case 2 -> Items.ENDER_PEARL;
                default -> Items.CLOCK;
            };
        };
    }

    private int learnedInBranch(int branch) {
        int count = 0;
        for (int row = 0; row < 4; row++) if ((learnedMask & (1 << (branch * 4 + row))) != 0) count++;
        return count;
    }

    private boolean branchUnlocked(int branch) {
        int primary = primaryBranch();
        if (primary < 0 || branch == primary) return true;
        return branch == (primary + 1) % 3 && learnedInBranch(primary) >= 3;
    }

    private boolean learned(int index) { return (learnedMask & (1 << index)) != 0; }

    private boolean nodeAvailable(int branch, int row) {
        if (!branchUnlocked(branch)) return false;
        if (row == 0) return true;
        return learned(branch * 4 + row - 1);
    }

    private String className() {
        return switch (classId) {
            case "warrior" -> "ВОИН";
            case "archer" -> "ЛУЧНИК";
            case "mage" -> "МАГ";
            case "assassin" -> "АССАСИН";
            case "paladin" -> "ПАЛАДИН";
            case "druid" -> "ДРУИД";
            default -> "КЛАСС НЕ ВЫБРАН";
        };
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx);
        int px = left(), py = top(), pw = panelWidth(), ph = panelHeight();
        ctx.fill(px - 3, py - 3, px + pw + 3, py + ph + 3, 0xE0090711);
        ctx.fill(px, py, px + pw, py + ph, 0xFF241A31);
        ctx.fill(px + 2, py + 2, px + pw - 2, py + ph - 2, 0xFF9B7146);
        ctx.fill(px + 5, py + 5, px + pw - 5, py + ph - 5, 0xFF171420);
        ctx.fill(px + 9, py + 9, px + pw - 9, py + ph - 9, 0xFF211A2B);

        ctx.drawCenteredTextWithShadow(textRenderer, Text.literal("ДРЕВО ТАЛАНТОВ"),
                px + pw / 2, py + 9, 0xFFFFD98A);
        ctx.drawTextWithShadow(textRenderer, "ПУТЬ: " + className(), px + 13, py + 10, 0xFFE8DDF0);
        ctx.drawTextWithShadow(textRenderer, "УР. " + level + "  ·  ОЧКИ: " + points,
                px + pw - 105, py + 10, 0xFFFFD98A);

        int tabsY = py + 29;
        int tabGap = 5;
        int tabWidth = (pw - 34 - tabGap * 2) / 3;
        for (int branch = 0; branch < 3; branch++) {
            int tx = px + 12 + branch * (tabWidth + tabGap);
            boolean unlocked = branchUnlocked(branch);
            boolean active = branch == selectedBranch;
            int base = unlocked ? BRANCH_COLORS[branch] : 0xFF514B59;
            ctx.fill(tx, tabsY, tx + tabWidth, tabsY + 22, active ? 0xFFFFD98A : 0xFF6B594D);
            ctx.fill(tx + 2, tabsY + 2, tx + tabWidth - 2, tabsY + 20,
                    active ? base : (unlocked ? 0xFF332B3D : 0xFF25212D));
            String label = unlocked ? BRANCHES[branch] : "ЗАПЕРТО";
            ctx.drawCenteredTextWithShadow(textRenderer, Text.literal(label),
                    tx + tabWidth / 2, tabsY + 7, unlocked ? 0xFFF5EAD6 : 0xFF8C8491);
        }

        int primary = primaryBranch();
        String routeText = primary < 0
                ? "Выбери первую специализацию: она определит твой основной путь."
                : (learnedInBranch(primary) < 3
                    ? "Освой ещё " + (3 - learnedInBranch(primary)) + " талант(а) основной ветки, чтобы открыть соседнюю."
                    : "Соседняя ветка открыта. Третья специализация останется запечатанной.");
        ctx.drawTextWithShadow(textRenderer, routeText, px + 14, py + 56, 0xFFD4C4DE);

        List<SkillTreeData.Node> nodes = SkillTreeData.nodes(classId);
        hoveredNode = -1;
        int nodeTop = py + 76;
        int detailTop = py + ph - 47;
        int gap = ph < 260 ? 3 : 6;
        int available = Math.max(78, detailTop - nodeTop - 7);
        int cardHeight = Math.max(18, Math.min(75, (available - gap * 3) / 4));
        int cardWidth = pw - 26;
        int iconSize = ph < 260 ? 16 : 24;
        int localMouseX = mouseX - px;
        int localMouseY = mouseY - py;

        for (int row = 0; row < 4 && nodes.size() >= 12; row++) {
            int index = selectedBranch * 4 + row;
            SkillTreeData.Node node = nodes.get(index);
            int ny = nodeTop + row * (cardHeight + gap);
            boolean isLearned = learned(index);
            boolean availableByPath = nodeAvailable(selectedBranch, row);
            boolean levelOk = level >= node.requiredLevel();
            boolean canBuy = availableByPath && !isLearned && levelOk && points > 0;
            int nx = px + 13;
            boolean hover = localMouseX >= 0 && mouseX >= nx && mouseX <= nx + cardWidth
                    && mouseY >= ny && mouseY <= ny + cardHeight;
            if (hover) hoveredNode = index;

            int border = isLearned ? 0xFF8DBB77 : (canBuy ? 0xFFD7AE63 : 0xFF554B5E);
            ctx.fill(nx, ny, nx + cardWidth, ny + cardHeight, border);
            ctx.fill(nx + 2, ny + 2, nx + cardWidth - 2, ny + cardHeight - 2,
                    isLearned ? 0xFF263E32 : (hover ? 0xFF40334F : 0xFF292432));
            ctx.fill(nx + 2, ny + 2, nx + 5, ny + cardHeight - 2,
                    isLearned ? 0xFF9FC66D : (canBuy ? 0xFFFFD17C : 0xFF625568));

            int ix = nx + 8;
            int iy = ny + (cardHeight - iconSize) / 2;
            ctx.drawItem(new ItemStack(talentIcon(selectedBranch, row)), ix, iy);

            int tx = ix + iconSize + 9;
            int nameY = ny + (cardHeight < 28 ? 2 : 7);
            ctx.drawTextWithShadow(textRenderer, (row + 1) + ". " + node.name(), tx, nameY,
                    isLearned ? 0xFFBFF0A2 : 0xFFFFE4B0);
            String state = isLearned ? "ИЗУЧЕНО"
                    : (!availableByPath ? (primary < 0 ? "ВЫБЕРИ ПУТЬ" : "НУЖНО 3 ТАЛАНТА ОСНОВНОЙ ВЕТКИ")
                    : (!levelOk ? "ОТКРОЕТСЯ НА " + node.requiredLevel() + " УР."
                    : (row > 0 && !learned(index - 1) ? "СНАЧАЛА ПРЕДЫДУЩИЙ УЗЕЛ"
                    : (points > 0 ? "ДОСТУПНО · 1 ОЧКО" : "НЕТ ОЧКОВ"))));
            if (cardHeight >= 31) {
                ctx.drawTextWithShadow(textRenderer, node.effect(), tx, nameY + 12, 0xFFD7CDE1);
                ctx.drawTextWithShadow(textRenderer, state, tx, nameY + 25,
                        isLearned ? 0xFFBFF0A2 : (canBuy ? 0xFFFFD98A : 0xFFAAA0B0));
            } else {
                ctx.drawTextWithShadow(textRenderer, state, tx, ny + cardHeight - 10,
                        isLearned ? 0xFFBFF0A2 : (canBuy ? 0xFFFFD98A : 0xFFAAA0B0));
            }
            if (hover) {
                ctx.fill(nx + 2, ny + 2, nx + cardWidth - 2, ny + 4, 0xFFFFD98A);
            }
        }

        ctx.fill(px + 11, detailTop, px + pw - 11, py + ph - 10, 0xFF33283D);
        if (hoveredNode >= 0 && nodes.size() >= 12) {
            SkillTreeData.Node node = nodes.get(hoveredNode);
            ctx.drawTextWithShadow(textRenderer, node.name(), px + 19, detailTop + 6, 0xFFFFD98A);
            String description = node.description();
            drawWrapped(ctx, description, px + 19, detailTop + 19, pw - 40,
                    0xFFE0D7E8, ph < 260 ? 2 : 3);
        } else {
            ctx.drawTextWithShadow(textRenderer, "НАВЕДИ НА ТАЛАНТ, ЧТОБЫ УЗНАТЬ ПОДРОБНОСТИ",
                    px + 19, detailTop + 11, 0xFFBFAFCD);
        }
        ctx.drawTextWithShadow(textRenderer, "B / ESC — закрыть", px + pw - 110, py + ph - 20, 0xFFFFD98A);
        super.render(ctx, mouseX, mouseY, delta);
    }

    private void drawWrapped(DrawContext ctx, String value, int x, int y, int maxWidth, int color, int maxLines) {
        String line = "";
        int lines = 0;
        for (String word : value.split(" ")) {
            String candidate = line.isEmpty() ? word : line + " " + word;
            if (textRenderer.getWidth(candidate) > maxWidth && !line.isEmpty()) {
                ctx.drawTextWithShadow(textRenderer, line, x, y + lines * 10, color);
                lines++;
                line = word;
                if (lines >= maxLines) return;
            } else {
                line = candidate;
            }
        }
        if (!line.isEmpty() && lines < maxLines) {
            ctx.drawTextWithShadow(textRenderer, line, x, y + lines * 10, color);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);
        int px = left(), py = top(), pw = panelWidth(), ph = panelHeight();
        int tabGap = 5;
        int tabWidth = (pw - 34 - tabGap * 2) / 3;
        int tabsY = py + 29;
        for (int branch = 0; branch < 3; branch++) {
            int tx = px + 12 + branch * (tabWidth + tabGap);
            if (mouseX >= tx && mouseX <= tx + tabWidth && mouseY >= tabsY && mouseY <= tabsY + 22) {
                if (branchUnlocked(branch)) selectedBranch = branch;
                return true;
            }
        }

        List<SkillTreeData.Node> nodes = SkillTreeData.nodes(classId);
        int nodeTop = py + 76;
        int detailTop = py + ph - 47;
        int gap = ph < 260 ? 3 : 6;
        int available = Math.max(78, detailTop - nodeTop - 7);
        int cardHeight = Math.max(18, Math.min(75, (available - gap * 3) / 4));
        int cardWidth = pw - 26;
        for (int row = 0; row < 4 && nodes.size() >= 12; row++) {
            int index = selectedBranch * 4 + row;
            int ny = nodeTop + row * (cardHeight + gap);
            int nx = px + 13;
            if (mouseX >= nx && mouseX <= nx + cardWidth && mouseY >= ny && mouseY <= ny + cardHeight) {
                SkillTreeData.Node node = nodes.get(index);
                if (nodeAvailable(selectedBranch, row) && !learned(index)
                        && level >= node.requiredLevel() && points > 0) {
                    PacketByteBuf data = PacketByteBufs.create();
                    data.writeString(node.id());
                    ClientPlayNetworking.send(LegendsRebornMod.INVEST_SKILL_PACKET, data);
                }
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
