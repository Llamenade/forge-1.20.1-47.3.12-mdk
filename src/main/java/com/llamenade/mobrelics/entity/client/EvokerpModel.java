package com.llamenade.mobrelics.entity.client;


import com.llamenade.mobrelics.entity.animations.ModAnimationDefinitions;
import com.llamenade.mobrelics.entity.custom.EvokerPlatypusEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.Entity;

public class EvokerpModel<T extends Entity> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart evokerplatypus;

	public EvokerpModel(ModelPart root) {
		this.evokerplatypus = root.getChild("evokerplatypus");

	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition evokerplatypus = partdefinition.addOrReplaceChild("evokerplatypus", CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F, -7.0F, -5.5F, 22.0F, 11.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 14.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition bone = evokerplatypus.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(-14.0F, 15.0F, 0.0F));

		PartDefinition lower_jaw = bone.addOrReplaceChild("lower_jaw", CubeListBuilder.create().texOffs(40, 34).addBox(-1.0F, -1.0F, -4.0F, 4.0F, 14.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.5F, -14.0F, 0.0F, 3.1416F, 0.0F, -1.5708F));

		PartDefinition upper_jaw = bone.addOrReplaceChild("upper_jaw", CubeListBuilder.create().texOffs(0, 44).addBox(-1.0F, -2.0F, -4.0F, 4.0F, 14.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.5F, -15.0F, 0.0F, 0.0F, 0.0F, 1.5708F));

		PartDefinition base = bone.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 22).addBox(-1.0F, -21.0F, -5.0F, 10.0F, 12.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.0F, -12.0F, 0.0F, 0.0F, 0.0F, -1.5708F));

		PartDefinition leg = evokerplatypus.addOrReplaceChild("leg", CubeListBuilder.create().texOffs(24, 44).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(24, 56).addBox(-5.0F, 6.0F, -3.0F, 6.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 4.0F, 4.0F));

		PartDefinition leg2 = evokerplatypus.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(64, 34).addBox(-2.0F, -1.0F, -2.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(46, 56).addBox(-5.0F, 6.0F, -3.0F, 6.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 4.0F, -3.0F));

		PartDefinition leg3 = evokerplatypus.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(64, 44).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(24, 61).addBox(-4.0F, 6.0F, -3.0F, 6.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 4.0F, -3.0F));

		PartDefinition leg4 = evokerplatypus.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(0, 66).addBox(-1.0F, -1.0F, -2.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(46, 61).addBox(-4.0F, 6.0F, -3.0F, 6.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 4.0F, 4.0F));

		PartDefinition tail = evokerplatypus.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(40, 22).addBox(-1.0F, -1.0F, -5.0F, 15.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(13.0F, -2.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);

		// Play burrow animation if active, otherwise play idle or walk animations
			this.animate(((EvokerPlatypusEntity) entity).burrowAnimationState, ModAnimationDefinitions.burrow, ageInTicks, 1f);
			this.animate(((EvokerPlatypusEntity) entity).idleAnimationState, ModAnimationDefinitions.idle, ageInTicks, 1f);
			this.animateWalk(ModAnimationDefinitions.walk, limbSwing, limbSwingAmount, 2f, 2.5f);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		evokerplatypus.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return evokerplatypus;
	}
}