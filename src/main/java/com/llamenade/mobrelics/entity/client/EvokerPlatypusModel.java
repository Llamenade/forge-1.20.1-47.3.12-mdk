package com.llamenade.mobrelics.entity.client;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.entity.custom.EvokerPlatypusEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EvokerPlatypusModel extends GeoModel<EvokerPlatypusEntity> {
    @Override
    public ResourceLocation getModelResource(EvokerPlatypusEntity evokerPlatypusEntity) {
        return new ResourceLocation(MobRelics.MODID, "geo/evokerplatypus.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(EvokerPlatypusEntity evokerPlatypusEntity) {
        return new ResourceLocation(MobRelics.MODID, "textures/entity/evokerplatypus.png");
    }

    @Override
    public ResourceLocation getAnimationResource(EvokerPlatypusEntity evokerPlatypusEntity) {
        return new ResourceLocation(MobRelics.MODID, "animations/model4.animation.json");
    }

}
