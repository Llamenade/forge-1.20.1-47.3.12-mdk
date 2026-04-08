package com.llamenade.mobrelics.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;

public class CustomProjectileRenderer<T extends ThrowableItemProjectile> extends ThrownItemRenderer<T> {

    public CustomProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(T entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        // Apply scaling for the projectile
        poseStack.pushPose();
        float scale = 6f; // Change this to the desired scale
        poseStack.scale(scale, scale, scale);

        // Render the projectile with the adjusted scale
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
        poseStack.popPose();
    }
}

