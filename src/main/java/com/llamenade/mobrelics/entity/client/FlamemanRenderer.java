package com.llamenade.mobrelics.entity.client;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.entity.custom.FlamemanEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FlamemanRenderer extends MobRenderer<FlamemanEntity, FlamemanModel<FlamemanEntity>> {
    public FlamemanRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new FlamemanModel<>(pContext.bakeLayer(ModModelLayers.FLAMEMAN_LAYER)),1.4f);
    }

    @Override
    public ResourceLocation getTextureLocation(FlamemanEntity pEntity) {
        return new ResourceLocation(MobRelics.MODID, "textures/entity/flameman.png");
    }

    @Override
    public void render(FlamemanEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pMatrixStack, MultiBufferSource pBuffer, int pPackedLight) {
        if(pEntity.isBaby()) {
            pMatrixStack.scale(0.5f,0.5f,0.5f);
        }
        pMatrixStack.pushPose();
        float scale = 2f; // Change this to the desired scale
        pMatrixStack.scale(scale, scale, scale);

        // Render the projectile with the adjusted scale
        super.render(pEntity, pEntityYaw, pPartialTicks, pMatrixStack, pBuffer, pPackedLight);
        pMatrixStack.popPose();
    }
}
