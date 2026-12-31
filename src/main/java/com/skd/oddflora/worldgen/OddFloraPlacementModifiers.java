package com.skd.oddflora.worldgen;

import com.mojang.serialization.MapCodec;
import com.skd.oddflora.OddFlora;
import net.minecraft.core.registries.Registries;
import java.util.function.Supplier;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OddFloraPlacementModifiers {
    public static final DeferredRegister<MapCodec<? extends PlacementModifier>> PLACEMENT_MODIFIER_TYPES =
            DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, OddFlora.MOD_ID);

    public static final Supplier<MapCodec<InSmallSquarePlacement>> IN_SMALL_SQUARE =
            PLACEMENT_MODIFIER_TYPES.register("in_small_square", () -> InSmallSquarePlacement.CODEC);
    public static final Supplier<MapCodec<ConfiguredRarityFilter>> CONFIGURED_RARITY =
            PLACEMENT_MODIFIER_TYPES.register("configured_rarity", () -> ConfiguredRarityFilter.CODEC);
}
