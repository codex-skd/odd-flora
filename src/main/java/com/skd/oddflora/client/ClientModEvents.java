package com.skd.oddflora.client;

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
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class ClientModEvents implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(OddFloraEntities.MANDRAKE_ENTITY, MandrakeRenderer::new);
        EntityRendererRegistry.register(OddFloraEntities.PRIMED_SEED_BOMB, PrimedSeedBombRenderer::new);

        BlockEntityRenderers.register(OddFloraBlockEntities.MANDRAKE_ROOT_ENTITY, MandrakeRootRenderer::new);
        BlockEntityRenderers.register(OddFloraBlockEntities.FLYTRAP_ENTITY, FlytrapRenderer::new);
        BlockEntityRenderers.register(OddFloraBlockEntities.PITCHER_PLANT_ENTITY, PitcherPlantRenderer::new);
        BlockEntityRenderers.register(OddFloraBlockEntities.SUNDEW_ENTITY, SundewRenderer::new);
        BlockEntityRenderers.register(OddFloraBlockEntities.STINKY_FLOWER_ENTITY, StinkyFlowerRenderer::new);

        ParticleProviderRegistry particleProviderRegistry = ParticleProviderRegistry.getInstance();
        particleProviderRegistry.register(OddFloraParticles.STINKY_FLOWER_PARTICLES, StinkyFlowerParticle.Provider::new);
        particleProviderRegistry.register(OddFloraParticles.STINKY_FLOWER_PUFF_PARTICLES, StinkyFlowerPuffParticle.Provider::new);
    }
}
