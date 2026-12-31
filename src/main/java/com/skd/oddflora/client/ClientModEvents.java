package com.skd.oddflora.client;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.block.entity.client.FlytrapRenderer;
import com.skd.oddflora.block.entity.client.MandrakeRootRenderer;
import com.skd.oddflora.block.entity.client.PitcherPlantRenderer;
import com.skd.oddflora.block.entity.client.StinkyFlowerRenderer;
import com.skd.oddflora.block.entity.client.SundewRenderer;
import com.skd.oddflora.client.particle.StinkyFlowerParticle;
import com.skd.oddflora.client.particle.StinkyFlowerPuffParticle;
import com.skd.oddflora.entity.client.MandrakeRenderer;
import com.skd.oddflora.entity.client.PrimedSeedBombRenderer;
import com.skd.oddflora.registry.OddFloraBlockEntities;
import com.skd.oddflora.registry.OddFloraEntities;
import com.skd.oddflora.registry.OddFloraParticles;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = OddFlora.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
        });
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(OddFloraEntities.MANDRAKE_ENTITY.get(), MandrakeRenderer::new);
        event.registerEntityRenderer(OddFloraEntities.PRIMED_SEED_BOMB.get(), PrimedSeedBombRenderer::new);
        event.registerBlockEntityRenderer(OddFloraBlockEntities.MANDRAKE_ROOT_ENTITY.get(), MandrakeRootRenderer::new);
        event.registerBlockEntityRenderer(OddFloraBlockEntities.FLYTRAP_ENTITY.get(), FlytrapRenderer::new);
        event.registerBlockEntityRenderer(OddFloraBlockEntities.PITCHER_PLANT_ENTITY.get(), PitcherPlantRenderer::new);
        event.registerBlockEntityRenderer(OddFloraBlockEntities.SUNDEW_ENTITY.get(), SundewRenderer::new);
        event.registerBlockEntityRenderer(OddFloraBlockEntities.STINKY_FLOWER_ENTITY.get(), StinkyFlowerRenderer::new);
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(OddFloraParticles.STINKY_FLOWER_PARTICLES.get(), StinkyFlowerParticle.Provider::new);
        event.registerSpriteSet(OddFloraParticles.STINKY_FLOWER_PUFF_PARTICLES.get(), StinkyFlowerPuffParticle.Provider::new);
    }
}
