package com.skd.oddflora.worldgen;

import com.mojang.serialization.MapCodec;
import com.skd.oddflora.OddFlora;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OddFloraPlacementModifiers {
    public static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIER_TYPES =
            DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, OddFlora.MOD_ID);

    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<InSmallSquarePlacement>> IN_SMALL_SQUARE =
            PLACEMENT_MODIFIER_TYPES.register("in_small_square", () -> new PlacementModifierType<InSmallSquarePlacement>() {
                @Override
                public MapCodec<InSmallSquarePlacement> codec() {
                    return InSmallSquarePlacement.CODEC;
                }
            });

    public static final DeferredHolder<PlacementModifierType<?>, PlacementModifierType<ConfiguredRarityFilter>> CONFIGURED_RARITY =
            PLACEMENT_MODIFIER_TYPES.register("configured_rarity", () -> new PlacementModifierType<ConfiguredRarityFilter>() {
                @Override
                public MapCodec<ConfiguredRarityFilter> codec() {
                    return ConfiguredRarityFilter.CODEC;
                }
            });
}
