package com.fesebepaintings;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(FesebepaintingsMod.MODID)
public class FesebepaintingsMod {
    public static final String MODID = "fesebepaintings";

    public FesebepaintingsMod(IEventBus modEventBus) {
        ModEntities.ENTITIES.register(modEventBus);
        ModArmorMaterials.MATERIALS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
    }
}
