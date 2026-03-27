package net.dice7000.flyine3g.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.dice7000.flyine3g.Flyine3g;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class FlyingValine3gBossModel<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation
			(ResourceLocation.fromNamespaceAndPath(Flyine3g.MOD_ID, "flyingvaline3gbossmodel"), "main");
	private final ModelPart all;
	private final ModelPart hand;
	private final ModelPart finger;

	public FlyingValine3gBossModel(ModelPart root) {
		this.all = root.getChild("all");
		this.hand = this.all.getChild("hand");
		this.finger = this.all.getChild("finger");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition all = partdefinition.addOrReplaceChild("all", CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

		PartDefinition hand = all.addOrReplaceChild("hand", CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F, -11.0F, -4.0F, 20.0F, 13.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 21).addBox(-8.0F, 2.0F, -4.0F, 16.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.0F, 0.0F));

		PartDefinition finger = all.addOrReplaceChild("finger", CubeListBuilder.create().texOffs(0, 32).addBox(-13.0F, -17.0F, -4.0F, 3.0F, 12.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(22, 32).addBox(-7.0F, -23.0F, -4.0F, 3.0F, 12.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(44, 32).addBox(-1.0F, -23.0F, -4.0F, 3.0F, 12.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(0, 52).addBox(4.0F, -23.0F, -4.0F, 3.0F, 12.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(22, 52).addBox(10.0F, -19.0F, -4.0F, 3.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		all.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}