package com.llamenade.mobrelics.entity.client;// Made with Blockbench 4.11.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.llamenade.mobrelics.entity.animations.ModAnimationDefinitions;
import com.llamenade.mobrelics.entity.custom.FlamemanEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class FlamemanModel<T extends Entity> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	private final ModelPart flame;
	private final ModelPart head;
	private final ModelPart body;
	private final ModelPart lleg;
	private final ModelPart rleg;
	private final ModelPart larm;
	private final ModelPart staffofe;
	private final ModelPart Blade;
	private final ModelPart larm2;

	public FlamemanModel(ModelPart root) {
		this.flame = root.getChild("flame");
		this.head = this.flame.getChild("head");
		this.body = this.flame.getChild("body");
		this.lleg = this.flame.getChild("lleg");
		this.rleg = this.flame.getChild("rleg");
		this.larm = this.flame.getChild("larm");
		this.staffofe = this.larm.getChild("staffofe");
		this.Blade = this.staffofe.getChild("Blade");
		this.larm2 = this.flame.getChild("larm2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition flame = partdefinition.addOrReplaceChild("flame", CubeListBuilder.create(), PartPose.offset(0.0F, 27.0F, -3.0F));

		PartDefinition head = flame.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 2.0F));

		PartDefinition head_r1 = head.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(48, 0).addBox(-2.0F, -4.0F, -3.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(64, 58).addBox(0.5F, -8.5F, 0.0F, 5.0F, 4.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(70, 62).addBox(0.0F, -5.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition head_r2 = head.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(56, 35).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, -2.0F, 0.0F, -2.3562F, 0.0F));

		PartDefinition body = flame.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body_r1 = body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(42, 62).addBox(-1.0F, -4.0F, -2.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(42, 43).addBox(-4.0F, 0.0F, -5.0F, 1.0F, 9.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(0, 43).addBox(-3.0F, -3.0F, -6.0F, 9.0F, 13.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -17.0F, 2.0F, 0.0F, -1.5708F, 0.0F));

		PartDefinition lleg = flame.addOrReplaceChild("lleg", CubeListBuilder.create(), PartPose.offset(3.0F, -6.0F, 3.5F));

		PartDefinition lleg_r1 = lleg.addOrReplaceChild("lleg_r1", CubeListBuilder.create().texOffs(24, 68).addBox(-0.75F, -4.0F, 0.25F, 2.5F, 2.0F, 2.5F, new CubeDeformation(0.0F))
		.texOffs(0, 68).addBox(-1.0F, -6.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 5.0F, -0.5F, 0.0F, -1.5708F, 0.0F));

		PartDefinition rleg = flame.addOrReplaceChild("rleg", CubeListBuilder.create(), PartPose.offset(-3.0F, -6.0F, 3.5F));

		PartDefinition rleg_r1 = rleg.addOrReplaceChild("rleg_r1", CubeListBuilder.create().texOffs(54, 70).addBox(-0.75F, -4.0F, 0.25F, 2.5F, 2.0F, 2.5F, new CubeDeformation(0.0F))
		.texOffs(12, 68).addBox(-1.0F, -6.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 5.0F, -0.5F, 0.0F, -1.5708F, 0.0F));

		PartDefinition larm = flame.addOrReplaceChild("larm", CubeListBuilder.create().texOffs(56, 11).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(58, 62).addBox(-1.5F, 7.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(64, 42).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, -19.0F, 3.5F));

		PartDefinition staffofe = larm.addOrReplaceChild("staffofe", CubeListBuilder.create().texOffs(48, 11).addBox(-1.25F, -5.5F, -3.75F, 1.5F, 27.5F, 1.5F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 7.0F, -15.5F, 1.5708F, -0.0436F, 0.0019F));

		PartDefinition Blade = staffofe.addOrReplaceChild("Blade", CubeListBuilder.create().texOffs(56, 27).addBox(-2.25F, -8.0F, -5.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-0.25F, -16.0F, -15.0F, 0.0F, 19.0F, 24.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition larm2 = flame.addOrReplaceChild("larm2", CubeListBuilder.create().texOffs(56, 19).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(64, 50).addBox(-1.5F, 7.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(42, 67).addBox(-1.5F, 2.0F, -1.5F, 3.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, -19.0F, 3.5F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);
		this.applyHeadRotation(netHeadYaw, headPitch, ageInTicks);

		this.animateWalk(ModAnimationDefinitions.flamemanwalk, limbSwing, limbSwingAmount, 2f, 2.5f);
		this.animate(((FlamemanEntity) entity).idleAnimationState, ModAnimationDefinitions.flamemanidle, ageInTicks, 1f);
		this.animate(((FlamemanEntity) entity).attackAnimationState, ModAnimationDefinitions.flamemanattack, ageInTicks, 1f);
	}
	private void applyHeadRotation(float pNetHeadYaw, float pHeadPitch, float pAgeInTicks) {
		pNetHeadYaw = Mth.clamp(pNetHeadYaw, -30.0F, 30.0F);
		pHeadPitch = Mth.clamp(pHeadPitch, -25.0F, 45.0F);

		this.head.yRot = pNetHeadYaw * ((float)Math.PI / 180F);
		this.head.xRot = pHeadPitch * ((float)Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		flame.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return flame;
	}

}