package com.skd.oddflora.worldgen;

import com.mojang.serialization.MapCodec;
import com.skd.oddflora.OddFlora;
import com.skd.oddflora.worldgen.custom.GiantLilyFeature;
import com.skd.oddflora.worldgen.custom.TotemFeature;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public class OddFloraFeatures {
    public static final MapCodec<GiantLilyFeature> GIANT_LILY_FEATURE = Registry.register(BuiltInRegistries.FEATURE_TYPE,
            Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "giant_lily_feature"), GiantLilyFeature.CODEC);

    public static final MapCodec<TotemFeature> TOTEM_FEATURE = Registry.register(BuiltInRegistries.FEATURE_TYPE,
            Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "totem_feature"), TotemFeature.CODEC);

    public static void register() {
    }
}
