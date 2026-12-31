package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class OddFloraParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, OddFlora.MOD_ID);

    public static final RegistryObject<SimpleParticleType> STINKY_FLOWER_PARTICLES = PARTICLE_TYPES.register(
            "stinky_flower_particles", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> STINKY_FLOWER_PUFF_PARTICLES = PARTICLE_TYPES.register(
            "stinky_flower_puff_particles", () -> new SimpleParticleType(true));

    public static void register(BusGroup eventBus) {
        PARTICLE_TYPES.register(eventBus);
    }
}
