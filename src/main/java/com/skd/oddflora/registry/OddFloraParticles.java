package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OddFloraParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, OddFlora.MOD_ID);

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> STINKY_FLOWER_PARTICLES = PARTICLE_TYPES.register(
            "stinky_flower_particles", () -> new SimpleParticleType(true));

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> STINKY_FLOWER_PUFF_PARTICLES = PARTICLE_TYPES.register(
            "stinky_flower_puff_particles", () -> new SimpleParticleType(true));

    public static void register(IEventBus eventBus) {
        PARTICLE_TYPES.register(eventBus);
    }
}
