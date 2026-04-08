package com.llamenade.mobrelics.block.entity.client;

import com.llamenade.mobrelics.block.entity.HoveringBlockEntity;
import com.llamenade.mobrelics.entity.client.ModModelLayers;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;

import java.util.Random;

import static com.llamenade.mobrelics.entity.client.ModModelLayers.HOVERING_BLOCK_ENTITY_LAYER;


public class HoveringBlockRenderer implements BlockEntityRenderer<HoveringBlockEntity> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("mobrelics", "textures/entity/hovering_entity.png");
    private final HoveringBlockModel model;

    public HoveringBlockRenderer(BlockEntityRendererProvider.Context context) {
        // Use the baked model layer for rendering
        this.model = new HoveringBlockModel(context.bakeLayer(HOVERING_BLOCK_ENTITY_LAYER));
    }

    @Override
    public void render(HoveringBlockEntity blockEntity, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        poseStack.pushPose();
        poseStack.scale(1.2F, 1.2F,1.2F);
        // Position above the block
        poseStack.translate(0.42F, 1.0F, 0.42F);

        // Apply idle animation
        poseStack.translate(0.0, Math.sin(blockEntity.getIdleAnimation()) * 0.1, 0.0);
        model.hoverAndFacePlayer(blockEntity, poseStack, partialTicks);

        // Rotate to face the player

        // Render the hovering entity
        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entityCutout(TEXTURE));
        model.render(poseStack, vertexConsumer, packedLight, packedOverlay);

        poseStack.popPose();
        // Render the actual model of the hovering block

    }

}
