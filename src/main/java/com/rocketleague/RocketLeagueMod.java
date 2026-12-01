package com.rocketleague;

import com.rocketleague.entities.RocketCarEntity;
import com.rocketleague.input.ModKeys;
import com.rocketleague.render.OctaneRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(RocketLeagueMod.MOD_ID)
public class RocketLeagueMod {
    public static final String MOD_ID = "rocketleague";

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MOD_ID);

    public static final RegistryObject<EntityType<RocketCarEntity>> ROCKET_CAR =
            ENTITIES.register("rocket_car", () ->
                    EntityType.Builder.<RocketCarEntity>of(RocketCarEntity::new, MobCategory.MISC)
                            .sized(1.6f, 0.8f)
                            .build("rocket_car"));

    public RocketLeagueMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTITIES.register(modBus);
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onKeyMappings(RegisterKeyMappingsEvent event) {
            event.register(ModKeys.ACCELERATE);
            event.register(ModKeys.STEER_LEFT);
            event.register(ModKeys.STEER_RIGHT);
            event.register(ModKeys.BOOST);
            event.register(ModKeys.ROLL);
        }

        @SubscribeEvent
        public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(ROCKET_CAR.get(), OctaneRenderer::new);
        }
    }
}
