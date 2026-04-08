package com.llamenade.mobrelics.item.client;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.item.custom.EnderCrook;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EnderCrookModel extends GeoModel<EnderCrook> {
    @Override
    public ResourceLocation getModelResource(EnderCrook enderCrook) {
        return new ResourceLocation(MobRelics.MODID, "geo/endercrook.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(EnderCrook enderCrook) {
        return new ResourceLocation(MobRelics.MODID, "textures/item/endercrook.png");
    }

    @Override
    public ResourceLocation getAnimationResource(EnderCrook enderCrook) {
        return new ResourceLocation(MobRelics.MODID, "animations/endercrook.animation.json");
    }
}
