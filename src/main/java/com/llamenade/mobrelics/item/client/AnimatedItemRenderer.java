package com.llamenade.mobrelics.item.client;

import com.llamenade.mobrelics.item.custom.AnimatedItem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;

import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.util.RenderUtils;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.core.animation.AnimationController;


public class AnimatedItemRenderer extends GeoItemRenderer<AnimatedItem> {

    public AnimatedItemRenderer() {
        super(new AnimatedItemModel()); // Set your custom model here
    }

}
