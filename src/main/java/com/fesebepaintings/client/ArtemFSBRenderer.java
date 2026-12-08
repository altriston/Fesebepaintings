package com.fesebepaintings.client;

import com.fesebepaintings.FesebepaintingsMod;
import com.fesebepaintings.entity.ArtemFSBEntity;

import net.minecraft.client.model.PiglinModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ArtemFSBRenderer extends MobRenderer<ArtemFSBEntity, PiglinModel<ArtemFSBEntity>> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(FesebepaintingsMod.MODID, "textures/entities/4816717646135296.png");

    public ArtemFSBRenderer(EntityRendererProvider.Context context) {
        super(context, new PiglinModel<>(context.bakeLayer(ModelLayers.PIGLIN)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(ArtemFSBEntity entity) {
        return TEXTURE;
    }
}
