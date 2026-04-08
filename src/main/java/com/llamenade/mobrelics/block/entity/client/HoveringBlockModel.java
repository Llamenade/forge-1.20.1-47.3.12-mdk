package com.llamenade.mobrelics.block.entity.client;// Made with Blockbench 4.11.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.llamenade.mobrelics.block.entity.HoveringBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import net.minecraft.core.Rotations;
import org.joml.Vector3d;
import org.joml.Vector3f;



public class HoveringBlockModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor

	private final ModelPart staffofe;
	private final ModelPart bone;

	public HoveringBlockModel(ModelPart root) {
		this.staffofe = root.getChild("staffofe");
		this.bone = this.staffofe.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition staffofe = partdefinition.addOrReplaceChild("staffofe", CubeListBuilder.create(), PartPose.offset(0.0F, 0F, 0.0F));

		PartDefinition bone = staffofe.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 30).addBox(-2.0F, -24F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}


	public void render(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay);
	}

	public void hoverAndFacePlayer(HoveringBlockEntity blockEntity, PoseStack poseStack, float partialTicks) {
		// Hover effect: smoother oscillation
		float hoverOffset = (float) Math.sin((blockEntity.getLevel().getGameTime() + partialTicks) * 0.1) * 0.1F;
		poseStack.translate(0.0, hoverOffset, 0.0);  // Hover effect on the Y-axis

		// Make the entity face the nearest player
		if (blockEntity.getLevel() != null) {
			Player nearestPlayer = blockEntity.getLevel().getNearestPlayer(blockEntity.getBlockPos().getX(), blockEntity.getBlockPos().getY(), blockEntity.getBlockPos().getZ(), 10, false);
			if (nearestPlayer != null) {
				double playerX = nearestPlayer.getX();
				double playerY = nearestPlayer.getY();
				double playerZ = nearestPlayer.getZ();
				double deltaX = playerX - blockEntity.getBlockPos().getX();
				double deltaY = playerY - blockEntity.getBlockPos().getY();
				double deltaZ = playerZ - blockEntity.getBlockPos().getZ();

				// Calculate the horizontal distance
				double horizontalDistance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);

				// Calculate the yaw (horizontal rotation)
				float yaw = (float) Math.atan2(deltaX, deltaZ);

				// Calculate the pitch (vertical rotation)
				float pitch = (float) Math.atan2(deltaY, horizontalDistance);

				// Invert the yaw and pitch to make the entity face the opposite direction
				yaw += Math.PI;  // Add pi to the yaw for a 180-degree offset
				// Invert the pitch

				// Apply the rotation to the poseStack to rotate the entity
				Quaternionf rotationX = new Quaternionf().rotationY(yaw);
				Quaternionf rotationY = new Quaternionf().rotationX(pitch);
				poseStack.mulPose(rotationX);
				poseStack.mulPose(rotationY);
			} else {
				// Continuous rotation effect when no player is nearby
				float rotationSpeed = 0.05F; // Adjust the speed as needed
				float rotationAngle = (blockEntity.getLevel().getGameTime() + partialTicks) * rotationSpeed;
				Quaternionf rotation = new Quaternionf().rotationY(rotationAngle);
				poseStack.mulPose(rotation);
			}
		}
	}



}





