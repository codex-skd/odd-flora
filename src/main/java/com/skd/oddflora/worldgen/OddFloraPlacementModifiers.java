package com.skd.oddflora.worldgen;

import com.mojang.serialization.MapCodec;
import com.skd.oddflora.OddFlora;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public class OddFloraPlacementModifiers {
    public static final PlacementModifierType<InSmallSquarePlacement> IN_SMALL_SQUARE = Registry.register(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "in_small_square"),
            new PlacementModifierType<InSmallSquarePlacement>() {
                @Override
                public MapCodec<InSmallSquarePlacement> codec() {
                    return InSmallSquarePlacement.CODEC;
                }
            });

    public static final PlacementModifierType<ConfiguredRarityFilter> CONFIGURED_RARITY = Registry.register(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "configured_rarity"),
            new PlacementModifierType<ConfiguredRarityFilter>() {
                @Override
                public MapCodec<ConfiguredRarityFilter> codec() {
                    return ConfiguredRarityFilter.CODEC;
                }
            });

    public static void register() {
    }
}
