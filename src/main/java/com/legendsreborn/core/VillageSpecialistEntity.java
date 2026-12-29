package com.legendsreborn.core;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.text.Text;
import net.minecraft.village.VillagerProfession;
import net.minecraft.world.World;

/** Peaceful specialist villagers with persistent identities and a profession that matches their role. */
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
}
