package net.dice7000.flyine3g.client.event;

import net.dice7000.flyine3g.Flyine3g;
import net.dice7000.flyine3g.client.model.FlyingValine3gBossModel;
import net.dice7000.flyine3g.client.model.FlyingValine3gModel;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Flyine3g.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class F3GClientEvents {
    @SubscribeEvent public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(FlyingValine3gModel.LAYER_LOCATION, FlyingValine3gModel::createBodyLayer);
        event.registerLayerDefinition(FlyingValine3gBossModel.LAYER_LOCATION, FlyingValine3gBossModel::createBodyLayer);
    }
}