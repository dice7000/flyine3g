package net.dice7000.flyine3g.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.dice7000.flyine3g.Flyine3g;
import net.dice7000.flyine3g.client.model.FlyingValine3gBossModel;
import net.dice7000.flyine3g.client.model.FlyingValine3gModel;
import net.dice7000.flyine3g.common.entity.FlyingValine3gBossEntity;
import net.dice7000.flyine3g.common.entity.FlyingValine3gEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FV3GBRenderer extends MobRenderer<FlyingValine3gBossEntity, FlyingValine3gBossModel<FlyingValine3gBossEntity>> {
    public FV3GBRenderer(EntityRendererProvider.Context context) {
        super(context, new FlyingValine3gBossModel<>(context.bakeLayer(FlyingValine3gBossModel.LAYER_LOCATION)), 1.0F);
    }

    @Override public ResourceLocation getTextureLocation(FlyingValine3gBossEntity p_114482_) {
        return ResourceLocation.fromNamespaceAndPath(Flyine3g.MOD_ID, "textures/entity/valine3gboss.png");
    }

    @Override
    public void render(FlyingValine3gBossEntity p_115455_, float p_115456_, float p_115457_, PoseStack p_115458_, MultiBufferSource p_115459_, int p_115460_) {
        super.render(p_115455_, p_115456_, p_115457_, p_115458_, p_115459_, p_115460_);
    }
}
