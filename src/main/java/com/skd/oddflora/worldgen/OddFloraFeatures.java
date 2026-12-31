package com.skd.oddflora.worldgen;

import com.mojang.serialization.MapCodec;
import com.skd.oddflora.OddFlora;
import com.skd.oddflora.worldgen.custom.GiantLilyFeature;
import com.skd.oddflora.worldgen.custom.TotemFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class OddFloraFeatures {
    public static final DeferredRegister<MapCodec<? extends Feature>> FEATURES = DeferredRegister.create(Registries.FEATURE_TYPE, OddFlora.MOD_ID);

    public static final RegistryObject<MapCodec<GiantLilyFeature>> GIANT_LILY_FEATURE =
            FEATURES.register("giant_lily_feature", () -> GiantLilyFeature.CODEC);
    public static final RegistryObject<MapCodec<TotemFeature>> TOTEM_FEATURE =
            FEATURES.register("totem_feature", () -> TotemFeature.CODEC);
}
