package com.legendsreborn.core;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import net.minecraft.text.Text;

/** Opens the in-game field guide in chat. */
public final class FieldGuideItem extends Item {
    public FieldGuideItem(Settings settings) { super(settings); }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (!world.isClient) {
            user.sendMessage(Text.literal("§6§lПОЛЕВОЙ СПРАВОЧНИК LEGENDS"), false);
            user.sendMessage(Text.literal("§eПРЕДМЕТЫ"), false);
            user.sendMessage(Text.literal("§bТалисман следопыта§f — ПКМ: ночное зрение на 45 сек. и скорость на 12 сек. Расходуется."), false);
            user.sendMessage(Text.literal("§aЯгода огонька§f — еда, восстанавливает голод."), false);
            user.sendMessage(Text.literal("§dОсколок руны§f — редкий материал для будущих рецептов улучшения снаряжения; пока рецептов нет."), false);
            user.sendMessage(Text.literal("§bКристалл маны§f — магический материал; в этой версии пока не используется в рецептах."), false);
            user.sendMessage(Text.literal("§6Знаки классов§f — символы шести путей. Выбор класса сейчас выполняется командой /legends choose."), false);
            user.sendMessage(Text.literal("§eСУЩЕСТВА"), false);
            user.sendMessage(Text.literal("§aЛесной огонёк§f — мирный дух-компаньон. Яйцо призыва находится во вкладке LEGENDS."), false);
            user.sendMessage(Text.literal("§eПРОКАЧКА"), false);
            user.sendMessage(Text.literal("§f/legends help — команды; /legends choose <класс> — выбрать класс; /legends skills — навыки; /legends level — уровень; R — активная способность."), false);
            user.sendMessage(Text.literal("§7Справочник будет пополняться по мере появления новых механик."), false);
        }
        return TypedActionResult.success(user.getStackInHand(hand), world.isClient);
    }
}
