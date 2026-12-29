package com.legendsreborn.core;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/** A roadside information board with practical hints for exploring the Overworld. */
public final class WayfarerBoardBlock extends Block {
    public WayfarerBoardBlock(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos,
                              PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (!world.isClient) {
            player.sendMessage(Text.literal("§6ДОРОЖНАЯ ДОСКА"), false);
            player.sendMessage(Text.literal("§7Путевые лагеря встречаются на ровных полянах Верхнего мира."), false);
            player.sendMessage(Text.literal("§7Лунолист чаще попадается в тенистых местах, а звездоцвет заметен ночью."), false);
            player.sendMessage(Text.literal("§7Ищи путников трёх ремёсел: травницу, картографа и летописца."), false);
            player.sendMessage(Text.literal("§7Обмены повышают доверие и открывают более выгодные цены."), false);
        }
        return ActionResult.success(world.isClient);
    }
}
