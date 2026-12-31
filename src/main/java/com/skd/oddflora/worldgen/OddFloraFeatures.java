package com.skd.oddflora.worldgen;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.worldgen.custom.GiantLilyFeature;
import com.skd.oddflora.worldgen.custom.TotemFeature;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class OddFloraFeatures {
    public static final GiantLilyFeature GIANT_LILY_FEATURE = Registry.register(BuiltInRegistries.FEATURE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "giant_lily_feature"),
            new GiantLilyFeature(CountConfiguration.CODEC));

    public static final TotemFeature TOTEM_FEATURE = Registry.register(BuiltInRegistries.FEATURE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "totem_feature"),
            new TotemFeature(NoneFeatureConfiguration.CODEC));

    public static void register() {
    }
}
