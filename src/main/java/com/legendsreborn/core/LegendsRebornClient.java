package com.legendsreborn.core;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.VillagerEntityRenderer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class LegendsRebornClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(LegendsEntities.HERBALIST, VillagerEntityRenderer::new);
        EntityRendererRegistry.register(LegendsEntities.CARTOGRAPHER, VillagerEntityRenderer::new);
        EntityRendererRegistry.register(LegendsEntities.ARCHIVIST, VillagerEntityRenderer::new);
        EntityRendererRegistry.register(LegendsEntities.FOREST_WISP, ForestWispEntityRenderer::new);
        HandledScreens.register(LegendsScreenHandlers.MYTHIC_FORGE, MythicForgeScreen::new);
        ItemTooltipCallback.EVENT.register((stack, context, tooltip) -> {
            if (stack.isEmpty()) return;
            if (!LegendsRebornMod.MOD_ID.equals(net.minecraft.registry.Registries.ITEM.getId(stack.getItem()).getNamespace())) return;
            ItemRarityRegistry.appendTooltip(stack, tooltip);
        });

        ClientPlayNetworking.registerGlobalReceiver(LegendsRebornMod.CLASS_SELECT_OPEN_PACKET,
                (client, handler, buf, responseSender) -> {
                    boolean respec=buf.readBoolean();
                    client.execute(() -> client.setScreen(new ClassSelectionScreen(respec)));
                });
        ClientPlayNetworking.registerGlobalReceiver(LegendsRebornMod.CLASS_SELECTION_DONE_PACKET,
                (client, handler, buf, responseSender) -> client.execute(() -> {
                    if(client.currentScreen instanceof ClassSelectionScreen)client.setScreen(null);
                }));
        ClientPlayNetworking.registerGlobalReceiver(LegendsRebornMod.GUIDE_DATA_PACKET,
                (client, handler, buf, responseSender) -> {
                    int discoveries=buf.readVarInt();
                    client.execute(() -> client.setScreen(new FieldGuideScreen(discoveries)));
                });
        ClientPlayNetworking.registerGlobalReceiver(LegendsRebornMod.LEDGER_DATA_PACKET,
                (client, handler, buf, responseSender) -> {
                    int flags = buf.readVarInt();
                    int discoveries = buf.readVarInt();
                    String dimension = buf.readString(128);
                    int x = buf.readInt(), y = buf.readInt(), z = buf.readInt();
                    boolean campKnown = buf.readBoolean();
                    int campX = 0, campY = 0, campZ = 0;
                    String campDimension = "";
                    if (campKnown) {
                        campX = buf.readInt();
                        campY = buf.readInt();
                        campZ = buf.readInt();
                        campDimension = buf.readString(128);
                    }
                    final int savedX = campX, savedY = campY, savedZ = campZ;
                    final String savedDimension = campDimension;
                    client.execute(() -> client.setScreen(new WayfarerLedgerScreen(
                            flags, discoveries, dimension, x, y, z,
                            campKnown, savedX, savedY, savedZ, savedDimension)));
                });
        ClientPlayNetworking.registerGlobalReceiver(LegendsRebornMod.SKILL_TREE_DATA_PACKET,
                (client, handler, buf, responseSender) -> {
                    String classId=buf.readString(32);
                    int level=buf.readVarInt(),points=buf.readVarInt(),learned=buf.readVarInt(),primary=buf.readVarInt();
                    client.execute(() -> client.setScreen(new SkillTreeScreen(classId,level,points,learned,primary)));
                });

        KeyBinding cast=KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.legends_reborn_core.cast",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_R,"category.legends_reborn_core"));
        KeyBinding skillTree=KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.legends_reborn_core.skill_tree",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_B,"category.legends_reborn_core"));
        KeyBinding guide=KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.legends_reborn_core.guide",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_G,"category.legends_reborn_core"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while(cast.wasPressed()){
                if(client.player!=null&&client.world!=null&&client.currentScreen==null
                        &&ClientPlayNetworking.canSend(LegendsRebornMod.CAST_PACKET)){
                    ClientPlayNetworking.send(LegendsRebornMod.CAST_PACKET,PacketByteBufs.create());
                }
            }
            while(skillTree.wasPressed()){
                if(client.player!=null&&client.world!=null&&client.currentScreen==null
                        &&ClientPlayNetworking.canSend(LegendsRebornMod.SKILL_TREE_REQUEST_PACKET)){
                    ClientPlayNetworking.send(LegendsRebornMod.SKILL_TREE_REQUEST_PACKET,PacketByteBufs.create());
                }
            }
            while(guide.wasPressed()){
                if(client.player!=null&&client.world!=null&&client.currentScreen==null
                        &&ClientPlayNetworking.canSend(LegendsRebornMod.GUIDE_REQUEST_PACKET)){
                    ClientPlayNetworking.send(LegendsRebornMod.GUIDE_REQUEST_PACKET,PacketByteBufs.create());
                }
            }
        });
    }
}
