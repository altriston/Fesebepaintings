package com.fesebepaintings;

import com.fesebepaintings.entity.ArtemFSBEntity;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = FesebepaintingsMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModEvents {
    @SubscribeEvent
    public static void onAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.ARTEM_FSB.get(), ArtemFSBEntity.createAttributes().build());
    }

    @SubscribeEvent
    public static void onCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ModItems.FESEBEARMOR_HELMET.get());
            event.accept(ModItems.FESEBEARMOR_CHESTPLATE.get());
            event.accept(ModItems.FESEBEARMOR_LEGGINGS.get());
            event.accept(ModItems.FESEBEARMOR_BOOTS.get());
        } else if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(ModItems.ARTEM_FSB_SPAWN_EGG.get());
        }
    }
}
