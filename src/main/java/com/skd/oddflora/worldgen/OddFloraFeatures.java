package com.skd.oddflora.worldgen;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.worldgen.custom.GiantLilyFeature;
import com.skd.oddflora.worldgen.custom.TotemFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OddFloraFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, OddFlora.MOD_ID);

    public static final DeferredHolder<Feature<?>, GiantLilyFeature> GIANT_LILY_FEATURE = FEATURES.register(
            "giant_lily_feature", () -> new GiantLilyFeature(CountConfiguration.CODEC)
    );
    public static final DeferredHolder<Feature<?>, TotemFeature> TOTEM_FEATURE = FEATURES.register(
            "totem_feature", () -> new TotemFeature(NoneFeatureConfiguration.CODEC)
    );
}
