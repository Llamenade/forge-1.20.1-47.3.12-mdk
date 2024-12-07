package com.llamenade.mobrelics.entity.client;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.entity.custom.EvokerPlatypusEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class EvokerPlatypusRenderer extends GeoEntityRenderer<EvokerPlatypusEntity> {
    public EvokerPlatypusRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new EvokerPlatypusModel());
    }

    @Override
    public ResourceLocation getTextureLocation(EvokerPlatypusEntity animatable) {
        return new ResourceLocation(MobRelics.MODID, "textures/entity/evokerplatypus.png");
    }

    @Override
    public void render(EvokerPlatypusEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {

        if(entity.isBaby()) {
            poseStack.scale(0.4f, 0.4f, 0.4f);
        }
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}
