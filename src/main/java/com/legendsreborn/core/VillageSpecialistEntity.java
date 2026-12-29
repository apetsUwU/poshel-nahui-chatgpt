package com.legendsreborn.core;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;
import net.minecraft.village.VillagerProfession;
import net.minecraft.world.World;

/**
 * Peaceful specialist villagers with persistent identities and native Minecraft trading.
 * Their offers are displayed by the standard villager screen, not chat interactions.
 */
public final class VillageSpecialistEntity extends VillagerEntity {
    public VillageSpecialistEntity(EntityType<? extends VillagerEntity> entityType, World world) {
        super(entityType, world);
        setPersistent();
        setCustomNameVisible(true);

        if (entityType == LegendsEntities.HERBALIST) {
            setVillagerData(getVillagerData().withProfession(VillagerProfession.FARMER).withLevel(2));
            setCustomName(Text.translatable("entity.legends_reborn_core.herbalist"));
        } else if (entityType == LegendsEntities.CARTOGRAPHER) {
            setVillagerData(getVillagerData().withProfession(VillagerProfession.CARTOGRAPHER).withLevel(2));
            setCustomName(Text.translatable("entity.legends_reborn_core.cartographer"));
        } else if (entityType == LegendsEntities.ARCHIVIST) {
            setVillagerData(getVillagerData().withProfession(VillagerProfession.LIBRARIAN).withLevel(2));
            setCustomName(Text.translatable("entity.legends_reborn_core.archivist"));
        }
    }

    @Override
    protected void fillRecipes() {
        String role = LegendsEntities.specialistRole(getType());
        VillageTradeSystem.fillOffers(role, getOffers());
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (!getWorld().isClient && player instanceof ServerPlayerEntity serverPlayer) {
            String role = LegendsEntities.specialistRole(getType());
            VillageTradeSystem.applyReputationPrice(serverPlayer, role, getOffers());
        }
        // VillagerEntity performs the normal customer assignment and opens
        // MerchantScreenHandler with the offers prepared above.
        return super.interactMob(player, hand);
    }

    @Override
    public void trade(TradeOffer offer) {
        super.trade(offer);
        if (getCustomer() instanceof ServerPlayerEntity serverPlayer) {
            String role = LegendsEntities.specialistRole(getType());
            VillageTradeSystem.recordTrade(serverPlayer, role);
            int journalFlag = "herbalist".equals(role) ? 512
                    : "cartographer".equals(role) ? 1024 : 2048;
            LegendsRebornMod.discoverLedgerFlag(serverPlayer, journalFlag);
        }
    }
}
