package com.llamenade.mobrelics.entity.client;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.entity.custom.EvokerPlatypusEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class EvokerPlatypusRenderer extends MobRenderer<EvokerPlatypusEntity, EvokerpModel<EvokerPlatypusEntity>> {
    public EvokerPlatypusRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new EvokerpModel<>(pContext.bakeLayer(ModModelLayers.EVOKERPLATYPUS_LAYER)),2f);
    }

    @Override
    public ResourceLocation getTextureLocation(EvokerPlatypusEntity pEntity) {
        return new ResourceLocation(MobRelics.MODID, "textures/entity/evokerplatypus.png");
    }

    @Override
    public void render(EvokerPlatypusEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack, MultiBufferSource pBuffer, int pPackedLight) {
        if(pEntity.isBaby()) {
            pMatrixStack.scale(0.5f,0.5f,0.5f);
        }

        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
    }
}
