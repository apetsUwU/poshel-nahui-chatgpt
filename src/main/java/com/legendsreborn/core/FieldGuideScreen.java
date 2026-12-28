package com.legendsreborn.core;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

/** Parchment-style illustrated journal with discovery-gated entries. */
public final class FieldGuideScreen extends Screen {
    private static final int W=570,H=340;
    private static final String[] TABS={"ВСЁ","МАТЕРИАЛЫ","АРТЕФАКТЫ","БЕСТИАРИЙ","КЛАССЫ"};
    private static final List<Entry> ENTRIES=List.of(
        new Entry(0,0,"Путеводитель","ВСТУПЛЕНИЕ","Этот журнал собирает знания о мире LEGENDS: реликвиях, существах и путях развития.","Новые страницы открываются навсегда, когда ты находишь соответствующие предметы или встречаешь существ. Исследуй мир, собирай редкости и возвращайся к записям."),
        new Entry(1,1,"Осколок руны","МАТЕРИАЛ","Фрагмент древней руны с остаточной магической энергией.","В будущем будет использоваться в рецептах улучшения снаряжения. В этой версии пока служит редким материалом для коллекции."),
        new Entry(1,2,"Кристалл маны","МАТЕРИАЛ","Кристалл, в котором сосредоточена чистая магическая энергия.","Предназначен для магических рецептов и усиления экипировки. Рецепты будут добавлены в следующих версиях."),
        new Entry(2,4,"Талисман следопыта","АРТЕФАКТ","Амулет для безопасного исследования тёмных мест.","Нажми ПКМ, держа талисман: ночное зрение на 45 секунд и скорость на 12 секунд. После применения предмет расходуется."),
        new Entry(2,8,"Ягода огонька","РАСХОДНИК","Светящаяся ягода, которой питаются лесные духи.","Можно съесть как обычную еду. Восстанавливает 4 единицы голода."),
        new Entry(3,32,"Лесной огонёк","МИРНОЕ СУЩЕСТВО","Небольшой дух с мягким бирюзовым сиянием.","В текущей версии использует модель и поведение Аллея. Призывается яйцом из вкладки LEGENDS. Уникальные способности и естественное появление ещё разрабатываются."),
        new Entry(4,64,"Шесть путей","РАЗВИТИЕ","В LEGENDS доступны шесть направлений: воин, лучник, маг, ассасин, паладин и друид.","Первый выбор класса появляется при входе в новый мир. Класс открывает собственное древо из 12 пассивных талантов. Клавиша B открывает древо, R применяет активную способность."),
        new Entry(4,16,"Знаки классов","РЕЛИКВИИ","Знаки символизируют шесть путей, но сами по себе не меняют специализацию.","Начальный класс выбирается в стартовом меню. Для единственной смены класса за мир нужна Печать перемены."),
        new Entry(4,128,"Печать перемены","ЛЕГЕНДАРНЫЙ АРТЕФАКТ","Реликвия, способная переплести судьбу и изменить выбранный путь.","Рецепт крайне дорог: 4 незеритовых слитка, 4 эхо-осколка и звезда Незера. Использовать можно один раз на игрока в этом мире. ПКМ открывает меню смены класса.")
    );
    private final int discoveries;
    private int tab,selected;
    public FieldGuideScreen(int discoveries){super(Text.literal("Полевой журнал LEGENDS"));this.discoveries=discoveries;}
    @Override public boolean shouldPause(){return false;}
    private boolean open(Entry e){return e.bit()==0||(discoveries&e.bit())!=0;}
    private List<Integer> rows(){List<Integer> r=new ArrayList<>();for(int i=0;i<ENTRIES.size();i++){if(tab==0||ENTRIES.get(i).tab()==tab)r.add(i);}return r;}

    @Override public void render(DrawContext ctx,int mouseX,int mouseY,float delta){
        renderBackground(ctx);
        int x=(width-W)/2,y=(height-H)/2;
        ctx.fill(x-5,y-5,x+W+5,y+H+5,0xE0090706);
        ctx.fill(x,y,x+W,y+H,0xFF4A2D1A);
        ctx.fill(x+4,y+4,x+W-4,y+H-4,0xFFC39A61);
        ctx.fill(x+8,y+8,x+W-8,y+H-8,0xFFF0DDB7);
        ctx.fill(x+12,y+12,x+W/2-3,y+H-12,0xFFE5D0A7);
        ctx.fill(x+W/2+3,y+12,x+W-12,y+H-12,0xFFF4E7C8);
        ctx.fill(x+W/2-3,y+12,x+W/2+3,y+H-12,0xFF9B764B);
        ctx.drawCenteredTextWithShadow(textRenderer,Text.literal("ПОЛЕВОЙ ЖУРНАЛ"),x+W/2,y+13,0xFF52351D);
        ctx.drawTextWithShadow(textRenderer,"АРХИВ ПУТЕШЕСТВЕННИКА",x+18,y+33,0xFF795B37);
        for(int i=0;i<TABS.length;i++){
            int tx=x+14+i*109;
            ctx.fill(tx,y+51,tx+103,y+73,i==tab?0xFF89643C:0xFFC5A477);
            ctx.drawCenteredTextWithShadow(textRenderer,Text.literal(TABS[i]),tx+51,y+58,i==tab?0xFFFFFFFF:0xFF533B27);
        }
        List<Integer> rowList=rows();
        if(!rowList.contains(selected))selected=rowList.isEmpty()?0:rowList.get(0);
        int found=0;for(Entry e:ENTRIES)if(open(e))found++;
        ctx.drawTextWithShadow(textRenderer,"ОТКРЫТО: "+found+"/"+ENTRIES.size(),x+18,y+83,0xFF80613B);
        for(int i=0;i<rowList.size();i++){
            int index=rowList.get(i),ry=y+104+i*25;
            Entry e=ENTRIES.get(index);
            if(index==selected)ctx.fill(x+14,ry-3,x+270,ry+18,0xFFCDB78E);
            ctx.drawTextWithShadow(textRenderer,open(e)?e.title():"??? · Запись запечатана",x+21,ry+3,open(e)?0xFF523922:0xFF96866D);
        }
        Entry e=ENTRIES.get(selected);
        int px=x+290;
        ctx.drawTextWithShadow(textRenderer,open(e)?e.type():"НЕИЗВЕСТНАЯ ЗАПИСЬ",px,y+84,0xFF97703E);
        ctx.drawCenteredTextWithShadow(textRenderer,Text.literal(open(e)?e.title():"Запечатанная страница"),px+122,y+105,0xFF49321D);
        ctx.fill(px,y+124,x+W-22,y+126,0xFFB49A70);
        wrap(ctx,open(e)?e.description():"Эта страница пока закрыта. Продолжай исследовать мир и находить новые предметы.",px,y+142,250,0xFF4F3A25,5);
        if(open(e))wrap(ctx,e.details(),px,y+216,250,0xFF70502D,6);
        ctx.drawCenteredTextWithShadow(textRenderer,Text.literal("‹"),x+W/2-20,y+H-27,0xFF8A6A42);
        ctx.drawCenteredTextWithShadow(textRenderer,Text.literal("›"),x+W/2+20,y+H-27,0xFF8A6A42);
        ctx.drawTextWithShadow(textRenderer,"LEGENDS · "+(selected+1)+"/"+ENTRIES.size(),x+W-145,y+H-27,0xFF8A6A42);
        ctx.drawTextWithShadow(textRenderer,"✕",x+W-24,y+13,0xFF54361D);
        super.render(ctx,mouseX,mouseY,delta);
    }
    private void wrap(DrawContext ctx,String value,int x,int y,int maxWidth,int color,int maxLines){
        String line="";int n=0;
        for(String word:value.split(" ")){String next=line.isEmpty()?word:line+" "+word;
            if(textRenderer.getWidth(next)>maxWidth&&!line.isEmpty()){ctx.drawTextWithShadow(textRenderer,line,x,y+n*12,color);n++;line=word;if(n>=maxLines)return;}else line=next;}
        if(!line.isEmpty()&&n<maxLines)ctx.drawTextWithShadow(textRenderer,line,x,y+n*12,color);
    }
    @Override public boolean mouseClicked(double mx,double my,int button){
        if(button!=0)return super.mouseClicked(mx,my,button);
        int x=(width-W)/2,y=(height-H)/2;
        if(mx>=x+W-34&&my>=y+7&&my<=y+31){close();return true;}
        for(int i=0;i<TABS.length;i++){int tx=x+14+i*109;if(mx>=tx&&mx<=tx+103&&my>=y+51&&my<=y+74){tab=i;List<Integer> r=rows();if(!r.isEmpty())selected=r.get(0);return true;}}
        List<Integer> r=rows();
        for(int i=0;i<r.size();i++){int ry=y+101+i*25;if(mx>=x+12&&mx<=x+272&&my>=ry&&my<=ry+22){selected=r.get(i);return true;}}
        return super.mouseClicked(mx,my,button);
    }
    private record Entry(int tab,int bit,String title,String type,String description,String details){}
}
