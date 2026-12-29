package com.legendsreborn.core;

import net.fabricmc.fabric.api.screenhandler.v1.ScreenHandlerRegistry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public final class LegendsScreenHandlers {
    public static ScreenHandlerType<MythicForgeScreenHandler> MYTHIC_FORGE;
    private LegendsScreenHandlers() { }
    public static void register() {
        if (MYTHIC_FORGE == null) {
            MYTHIC_FORGE = ScreenHandlerRegistry.registerSimple(
                    new Identifier(LegendsRebornMod.MOD_ID, "mythic_forge"),
                    MythicForgeScreenHandler::new);
        }
    }
}
