package com.fesebepaintings;

import java.util.EnumMap;
import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModArmorMaterials {
    private ModArmorMaterials() {}

    public static final DeferredRegister<ArmorMaterial> MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, FesebepaintingsMod.MODID);

    /** Текстуры одежды: textures/models/armor/fesebys_layer_1.png и fesebys_layer_2.png. */
    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> FESEBE = MATERIALS.register("fesebys", () -> {
        EnumMap<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
        defense.put(ArmorItem.Type.BOOTS, 2);
        defense.put(ArmorItem.Type.LEGGINGS, 3);
        defense.put(ArmorItem.Type.CHESTPLATE, 3);
        defense.put(ArmorItem.Type.HELMET, 2);
        defense.put(ArmorItem.Type.BODY, 3);
        return new ArmorMaterial(
                defense,
                15,
                BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.AZALEA_PLACE),
                () -> Ingredient.of(Items.COBBLESTONE),
                List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(FesebepaintingsMod.MODID, "fesebys"))),
                0.3F,
                0.0F);
    });
}
