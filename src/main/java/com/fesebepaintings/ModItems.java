package com.fesebepaintings;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    private ModItems() {}

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FesebepaintingsMod.MODID);

    /** Множитель прочности 9, как в оригинале. */
    private static Item.Properties armorProps(ArmorItem.Type type) {
        return new Item.Properties().durability(type.getDurability(9));
    }

    public static final DeferredItem<Item> FESEBEARMOR_HELMET = ITEMS.register("fesebearmor_helmet",
            () -> new ArmorItem(ModArmorMaterials.FESEBE, ArmorItem.Type.HELMET, armorProps(ArmorItem.Type.HELMET)));
    public static final DeferredItem<Item> FESEBEARMOR_CHESTPLATE = ITEMS.register("fesebearmor_chestplate",
            () -> new ArmorItem(ModArmorMaterials.FESEBE, ArmorItem.Type.CHESTPLATE, armorProps(ArmorItem.Type.CHESTPLATE)));
    public static final DeferredItem<Item> FESEBEARMOR_LEGGINGS = ITEMS.register("fesebearmor_leggings",
            () -> new ArmorItem(ModArmorMaterials.FESEBE, ArmorItem.Type.LEGGINGS, armorProps(ArmorItem.Type.LEGGINGS)));
    public static final DeferredItem<Item> FESEBEARMOR_BOOTS = ITEMS.register("fesebearmor_boots",
            () -> new ArmorItem(ModArmorMaterials.FESEBE, ArmorItem.Type.BOOTS, armorProps(ArmorItem.Type.BOOTS)));

    public static final DeferredItem<Item> ARTEM_FSB_SPAWN_EGG = ITEMS.register("artem_fsb_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.ARTEM_FSB, -1, -1, new Item.Properties()));
}
