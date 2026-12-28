package com.legendsreborn.core;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.text.Text;

import java.util.List;

/** Expanded 12-node talent tree; server remains authoritative for requirements. */
public final class SkillTreeScreen extends Screen {
    private static final int W = 620;
    private static final int H = 410;
    private final String classId;
    private final int level;
    private final int points;
    private final int learnedMask;

    public SkillTreeScreen(String classId, int level, int points, int learnedMask) {
        super(Text.literal("Древо талантов"));
        this.classId = classId == null ? "" : classId;
        this.level = level;
        this.points = points;
        this.learnedMask = learnedMask;
    }
    @Override public boolean shouldPause() { return false; }

    private float uiScale() {
        float byWidth = (width - 20.0F) / (W + 10.0F);
        float byHeight = (height - 20.0F) / (H + 10.0F);
        return Math.max(0.25F, Math.min(1.0F, Math.min(byWidth, byHeight)));
    }

    private String className() {
        return switch(classId) {
            case "warrior" -> "ВОИН"; case "archer" -> "ЛУЧНИК"; case "mage" -> "МАГ";
            case "assassin" -> "АССАСИН"; case "paladin" -> "ПАЛАДИН"; case "druid" -> "ДРУИД";
            default -> "КЛАСС НЕ ВЫБРАН";
        };
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        renderBackground(ctx);
        float scale=uiScale();
        float left=(width-W*scale)/2.0F, top=(height-H*scale)/2.0F;
        int mx=(int)((mouseX-left)/scale), my=(int)((mouseY-top)/scale);
        ctx.getMatrices().push();
        ctx.getMatrices().translate(left,top,0.0F);
        ctx.getMatrices().scale(scale,scale,1.0F);
        int x=0, y=0;
        ctx.fill(x-5,y-5,x+W+5,y+H+5,0xE00A0810);
        ctx.fill(x,y,x+W,y+H,0xFF241A31);
        ctx.fill(x+3,y+3,x+W-3,y+H-3,0xFF9B7146);
        ctx.fill(x+6,y+6,x+W-6,y+H-6,0xFF171420);
        ctx.drawCenteredTextWithShadow(textRenderer,Text.literal("ДРЕВО ТАЛАНТОВ"),x+W/2,y+12,0xFFFFD98A);
        ctx.drawTextWithShadow(textRenderer,"ПУТЬ: "+className(),x+18,y+34,0xFFE8DDF0);
        ctx.drawTextWithShadow(textRenderer,"УРОВЕНЬ "+level+"   ·   СВОБОДНЫЕ ОЧКИ: "+points,x+W-220,y+34,0xFFFFD98A);
        ctx.drawTextWithShadow(textRenderer,"Три ветви специализации · каждый следующий узел требует предыдущий",x+18,y+52,0xFFBFAFCD);
        ctx.fill(x+16,y+70,x+W-16,y+71,0xFF75583B);

        String[] branches={"ЗАЩИТА","АТАКА","ПУТЬ"};
        List<SkillTreeData.Node> nodes=SkillTreeData.nodes(classId);
        if(nodes.isEmpty()){
            ctx.drawCenteredTextWithShadow(textRenderer,Text.literal("Выбери класс, чтобы увидеть его специализации."),x+W/2,y+180,0xFFFFD98A);
        } else {
            for(int col=0;col<3;col++){
                int bx=x+17+col*198;
                ctx.drawCenteredTextWithShadow(textRenderer,Text.literal(branches[col]),bx+91,y+78,0xFFCBA66A);
                for(int row=0;row<4;row++){
                    int idx=col*4+row;
                    SkillTreeData.Node node=nodes.get(idx);
                    int nx=bx, ny=y+97+row*69;
                    boolean learned=(learnedMask&(1<<idx))!=0;
                    boolean prereq=row==0||(learnedMask&(1<<(idx-1)))!=0;
                    boolean levelOk=level>=node.requiredLevel();
                    boolean canBuy=!learned&&prereq&&levelOk&&points>0;
                    int bg=learned?0xFF304B36:(canBuy?0xFF49374F:0xFF292432);
                    ctx.fill(nx,ny,nx+184,ny+62,0xFF66513F);
                    ctx.fill(nx+2,ny+2,nx+182,ny+60,bg);
                    ctx.fill(nx+2,ny+2,nx+182,ny+5,learned?0xFF9FC66D:(canBuy?0xFFC69B55:0xFF625568));
                    ctx.drawTextWithShadow(textRenderer,(row+1)+". "+node.name(),nx+8,ny+9,learned?0xFFBFF0A2:0xFFFFE4B0);
                    ctx.drawTextWithShadow(textRenderer,node.effect(),nx+8,ny+25,0xFFD7CDE1);
                    String status=learned?"ИЗУЧЕНО":(!prereq?"ЗАКРЫТО · ПРЕД. УЗЕЛ":(!levelOk?"ОТКРОЕТСЯ НА "+node.requiredLevel()+" УР.":(points>0?"ИЗУЧИТЬ · 1 ОЧКО":"НЕТ ОЧКОВ")));
                    ctx.drawTextWithShadow(textRenderer,status,nx+8,ny+43,learned?0xFFBFF0A2:(canBuy?0xFFFFD98A:0xFFAAA0B0));
                    if(row<3) ctx.fill(nx+90,ny+62,nx+94,ny+69,0xFF9D805C);
                }
            }
        }
        ctx.drawTextWithShadow(textRenderer,"Открывает новые пассивные усиления на уровнях 1 / 5 / 10 / 15.",
                x+18,y+H-24,0xFFBFAFCD);
        ctx.drawTextWithShadow(textRenderer,"ESC — закрыть",x+W-95,y+H-24,0xFFFFD98A);
        super.render(ctx,mx,my,delta);
        ctx.getMatrices().pop();
    }

    @Override
    public boolean mouseClicked(double mouseX,double mouseY,int button){
        if(button==0&&!classId.isEmpty()){
            float scale=uiScale();
            double left=(width-W*scale)/2.0, top=(height-H*scale)/2.0;
            double mx=(mouseX-left)/scale, my=(mouseY-top)/scale;
            int x=0,y=0;
            List<SkillTreeData.Node> nodes=SkillTreeData.nodes(classId);
            for(int col=0;col<3;col++) for(int row=0;row<4;row++){
                int idx=col*4+row,nx=x+17+col*198,ny=y+97+row*69;
                if(mx>=nx&&mx<=nx+184&&my>=ny&&my<=ny+62){
                    boolean learned=(learnedMask&(1<<idx))!=0;
                    boolean prereq=row==0||(learnedMask&(1<<(idx-1)))!=0;
                    SkillTreeData.Node node=nodes.get(idx);
                    if(!learned&&prereq&&level>=node.requiredLevel()&&points>0){
                        PacketByteBuf data = PacketByteBufs.create();
                        data.writeString(node.id());
                        ClientPlayNetworking.send(LegendsRebornMod.INVEST_SKILL_PACKET, data);
                    }
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX,mouseY,button);
    }
}
