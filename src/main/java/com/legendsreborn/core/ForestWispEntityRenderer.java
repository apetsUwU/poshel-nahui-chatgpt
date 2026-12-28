package com.legendsreborn.core;

import net.minecraft.client.render.entity.AllayEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.util.Identifier;

/** Gives the grove's wisp its own forest-themed texture while retaining the vanilla flight animation. */
public final class ForestWispEntityRenderer extends AllayEntityRenderer {
    private static final Identifier TEXTURE =
            new Identifier(LegendsRebornMod.MOD_ID, "textures/entity/forest_wisp.png");

    public ForestWispEntityRenderer(EntityRendererFactory.Context context) {
        super(context);
    }

    @Override
    public Identifier getTexture(AllayEntity entity) {
        return TEXTURE;
    }
}
