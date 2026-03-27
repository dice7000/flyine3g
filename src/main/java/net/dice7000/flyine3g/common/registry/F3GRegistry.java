package net.dice7000.flyine3g.common.registry;

import net.dice7000.flyine3g.Flyine3g;
import net.dice7000.flyine3g.common.entity.FlyingValine3gBossEntity;
import net.dice7000.flyine3g.common.entity.FlyingValine3gEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class F3GRegistry {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Flyine3g.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Flyine3g.MOD_ID);

    public static final RegistryObject<Item> EXAMPLE_ITEM = ITEMS.register("exhausted_glove", () -> new Item(new Item.Properties()));

    public static final RegistryObject<CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> EXAMPLE_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
        output.accept(EXAMPLE_ITEM.get());
    }).build());

    public static final DeferredRegister<EntityType<?>> ENTITY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Flyine3g.MOD_ID);

    public static final RegistryObject<EntityType<FlyingValine3gEntity>> FV3G = ENTITY.register("flying_valine3g", () -> EntityType.Builder
            .of(FlyingValine3gEntity::new, MobCategory.MONSTER)
            .sized(0.5F, 9.0F / 16.0F)
            .build("flying_valine3g")
    );
    public static final RegistryObject<EntityType<FlyingValine3gBossEntity>> FV3GB = ENTITY.register("flying_valine3g_boss", () -> EntityType.Builder
            .of(FlyingValine3gBossEntity::new, MobCategory.MONSTER)
            .sized(1.0F, 1.0F)
            .build("flying_valine3g_boss")
    );

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        ENTITY.register(modEventBus);
    }
}
