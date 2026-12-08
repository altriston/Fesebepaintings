package com.fesebepaintings;

import com.fesebepaintings.entity.ArtemFSBEntity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    private ModEntities() {}

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, FesebepaintingsMod.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<ArtemFSBEntity>> ARTEM_FSB =
            ENTITIES.register("artem_fsb", () -> EntityType.Builder.<ArtemFSBEntity>of(ArtemFSBEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(64)
                    .build("artem_fsb"));
}
