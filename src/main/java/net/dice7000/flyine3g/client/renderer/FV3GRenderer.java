package net.dice7000.flyine3g.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.dice7000.flyine3g.Flyine3g;
import net.dice7000.flyine3g.client.model.FlyingValine3gModel;
import net.dice7000.flyine3g.common.entity.FlyingValine3gEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FV3GRenderer extends MobRenderer<FlyingValine3gEntity, FlyingValine3gModel<FlyingValine3gEntity>> {
    public FV3GRenderer(EntityRendererProvider.Context context) {
        super(context, new FlyingValine3gModel<>(context.bakeLayer(FlyingValine3gModel.LAYER_LOCATION)), 1.0F);
    }

    @Override public ResourceLocation getTextureLocation(FlyingValine3gEntity p_114482_) {
        return ResourceLocation.fromNamespaceAndPath(Flyine3g.MOD_ID, "textures/entity/valine3g.png");
    }

    @Override
    public void render(FlyingValine3gEntity p_115455_, float p_115456_, float p_115457_, PoseStack p_115458_, MultiBufferSource p_115459_, int p_115460_) {
        super.render(p_115455_, p_115456_, p_115457_, p_115458_, p_115459_, p_115460_);
    }
}
