package com.skd.oddflora.worldgen;

import com.mojang.serialization.MapCodec;
import com.skd.oddflora.OddFlora;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public class OddFloraPlacementModifiers {
    public static final MapCodec<InSmallSquarePlacement> IN_SMALL_SQUARE = Registry.register(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE,
            Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "in_small_square"), InSmallSquarePlacement.CODEC);
    public static final MapCodec<ConfiguredRarityFilter> CONFIGURED_RARITY = Registry.register(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE,
            Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "configured_rarity"), ConfiguredRarityFilter.CODEC);

    public static void register() {
    }
}
