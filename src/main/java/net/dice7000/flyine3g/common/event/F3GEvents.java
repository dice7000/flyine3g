package net.dice7000.flyine3g.common.event;

import net.dice7000.flyine3g.Flyine3g;
import net.dice7000.flyine3g.common.entity.FlyingValine3gBossEntity;
import net.dice7000.flyine3g.common.entity.FlyingValine3gEntity;
import net.dice7000.flyine3g.common.registry.F3GRegistry;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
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
        @SubscribeEvent
        public static void registerSpawnPlacements(SpawnPlacementRegisterEvent event) {
            event.register(
                    F3GRegistry.FV3G.get(),
                    SpawnPlacements.Type.ON_GROUND,
                    Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                    FlyingValine3gEntity::checkSpawnRules,
                    SpawnPlacementRegisterEvent.Operation.REPLACE
            );
        }
    }

    @Mod.EventBusSubscriber(modid = Flyine3g.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class F3GForgeBusEvent {
        @SubscribeEvent public static void registerLivingDrop(LivingDropsEvent event) {
            LivingEntity mob = event.getEntity();
            if (mob.level().isClientSide()) return;
            if (mob.getType() == F3GRegistry.FV3G.get()) {
                ItemStack drop = new ItemStack(F3GRegistry.EXHAUSTED_GLOVE.get());
                ItemEntity itemEntity = new ItemEntity(mob.level(), mob.getX(), mob.getY(), mob.getZ(), drop);
                event.getDrops().add(itemEntity);
            }
        }
    }
}
