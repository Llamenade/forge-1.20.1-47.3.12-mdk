package com.llamenade.mobrelics.item.client;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.item.custom.AnimatedItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class AnimatedItemModel extends GeoModel<AnimatedItem> {

    @Override
    public ResourceLocation getModelResource(AnimatedItem animatedItem) {
        return new ResourceLocation(MobRelics.MODID,"geo/staffofe1.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(AnimatedItem animatedItem) {
        return new ResourceLocation(MobRelics.MODID,"textures/item/staffofetexture.png");
    }

    @Override
    public ResourceLocation getAnimationResource(AnimatedItem animatedItem) {
        return new ResourceLocation(MobRelics.MODID,"animations/spinny1.animation.json");


    }
}
