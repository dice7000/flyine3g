package net.dice7000.flyine3g.common.event;

import net.dice7000.flyine3g.Flyine3g;
import net.dice7000.flyine3g.common.entity.FlyingValine3gBossEntity;
import net.dice7000.flyine3g.common.entity.FlyingValine3gEntity;
import net.dice7000.flyine3g.common.registry.F3GRegistry;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class F3GEvents {
    @Mod.EventBusSubscriber(modid = Flyine3g.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class F3GModBusEvent {
        @SubscribeEvent public static void registerAttributes(EntityAttributeCreationEvent event) {
            event.put(F3GRegistry.FV3G.get(), FlyingValine3gEntity.createAttributes().build());
            event.put(F3GRegistry.FV3GB.get(), FlyingValine3gBossEntity.createAttributes().build());
        }
    }

    @Mod.EventBusSubscriber(modid = Flyine3g.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class F3GForgeBusEvent {
        @SubscribeEvent public static void registerLivingDrop(LivingDropsEvent event) {
        }
    }
}
