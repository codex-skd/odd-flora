package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

public class OddFloraParticles {
    public static final SimpleParticleType STINKY_FLOWER_PARTICLES = Registry.register(BuiltInRegistries.PARTICLE_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "stinky_flower_particles"), FabricParticleTypes.simple(true));

    public static final SimpleParticleType STINKY_FLOWER_PUFF_PARTICLES = Registry.register(BuiltInRegistries.PARTICLE_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "stinky_flower_puff_particles"), FabricParticleTypes.simple(true));

    public static void register() {
    }
}
