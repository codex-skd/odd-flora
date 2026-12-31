package com.skd.oddflora.worldgen;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.registry.OddFloraBlocks;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RandomOffsetPlacement;

public class OddFloraPlacedFeatures {
    public static final ResourceKey<PlacedFeature> FLYTRAP_PLACED_KEY = registerKey("flytrap_placed");
    public static final ResourceKey<PlacedFeature> MANDRAKE_PLACED_KEY = registerKey("mandrake_placed");
    public static final ResourceKey<PlacedFeature> PITCHER_PLANT_PLACED_KEY = registerKey("pitcher_plant_placed");
    public static final ResourceKey<PlacedFeature> STINKY_FLOWER_PLACED_KEY = registerKey("stinky_flower_placed");
    public static final ResourceKey<PlacedFeature> SUNDEW_PLACED_KEY = registerKey("sundew_placed");
    public static final ResourceKey<PlacedFeature> SANDBOX_PLACED_KEY = registerKey("sandbox_placed");
    public static final ResourceKey<PlacedFeature> GIANT_LILY_PLACED_KEY = registerKey("giant_lily_placed");
    public static final ResourceKey<PlacedFeature> TOTEM_PLACED_KEY = registerKey("totem_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        register(
                context,
                FLYTRAP_PLACED_KEY,
                configuredFeatures.getOrThrow(OddFloraConfiguredFeatures.FLYTRAP_KEY),
                List.of(
                        ConfiguredRarityFilter.of(ConfiguredRarityFilter.Plant.FLYTRAP),
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        BiomeFilter.biome(),
                        CountPlacement.of(96),
                        RandomOffsetPlacement.ofTriangle(7, 3),
                        BlockPredicateFilter.forPredicate(grassPatchPredicate())
                )
        );
        register(
                context,
                MANDRAKE_PLACED_KEY,
                configuredFeatures.getOrThrow(OddFloraConfiguredFeatures.MANDRAKE_KEY),
                List.of(
                        ConfiguredRarityFilter.of(ConfiguredRarityFilter.Plant.MANDRAKE),
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        BiomeFilter.biome(),
                        CountPlacement.of(96),
                        RandomOffsetPlacement.ofTriangle(7, 3),
                        BlockPredicateFilter.forPredicate(grassPatchPredicate())
                )
        );
        register(
                context,
                PITCHER_PLANT_PLACED_KEY,
                configuredFeatures.getOrThrow(OddFloraConfiguredFeatures.PITCHER_PLANT_KEY),
                List.of(
                        ConfiguredRarityFilter.of(ConfiguredRarityFilter.Plant.PITCHER_PLANT),
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        BiomeFilter.biome(),
                        CountPlacement.of(96),
                        RandomOffsetPlacement.ofTriangle(7, 3),
                        BlockPredicateFilter.forPredicate(grassPatchPredicate())
                )
        );
        register(
                context,
                STINKY_FLOWER_PLACED_KEY,
                configuredFeatures.getOrThrow(OddFloraConfiguredFeatures.STINKY_FLOWER_KEY),
                List.of(
                        ConfiguredRarityFilter.of(ConfiguredRarityFilter.Plant.STINKY_FLOWER),
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        BiomeFilter.biome(),
                        CountPlacement.of(96),
                        RandomOffsetPlacement.ofTriangle(7, 3),
                        BlockPredicateFilter.forPredicate(grassPatchPredicate())
                )
        );
        register(
                context,
                SUNDEW_PLACED_KEY,
                configuredFeatures.getOrThrow(OddFloraConfiguredFeatures.SUNDEW_KEY),
                List.of(
                        ConfiguredRarityFilter.of(ConfiguredRarityFilter.Plant.SUNDEW),
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                        BiomeFilter.biome(),
                        CountPlacement.of(96),
                        RandomOffsetPlacement.ofTriangle(7, 3),
                        BlockPredicateFilter.forPredicate(grassPatchPredicate())
                )
        );
        register(
                context,
                SANDBOX_PLACED_KEY,
                configuredFeatures.getOrThrow(OddFloraConfiguredFeatures.SANDBOX_KEY),
                VegetationPlacements.treePlacement(ConfiguredRarityFilter.of(ConfiguredRarityFilter.Plant.SANDBOX_TREE), OddFloraBlocks.SANDBOX_SAPLING.get())
        );
        register(
                context,
                GIANT_LILY_PLACED_KEY,
                configuredFeatures.getOrThrow(OddFloraConfiguredFeatures.GIANT_LILY_KEY),
                List.of(
                        ConfiguredRarityFilter.of(ConfiguredRarityFilter.Plant.GIANT_LILY),
                        CountPlacement.of(1),
                        InSquarePlacement.spread(),
                        PlacementUtils.HEIGHTMAP_TOP_SOLID,
                        BiomeFilter.biome(),
                        CountPlacement.of(96),
                        RandomOffsetPlacement.ofTriangle(7, 3),
                        BlockPredicateFilter.forPredicate(BlockPredicate.matchesBlocks(Blocks.AIR))
                )
        );
        register(
                context,
                TOTEM_PLACED_KEY,
                configuredFeatures.getOrThrow(OddFloraConfiguredFeatures.TOTEM_KEY),
                List.of(ConfiguredRarityFilter.of(ConfiguredRarityFilter.Plant.TOTEM), CountPlacement.of(1), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, BiomeFilter.biome())
        );
    }

    private static BlockPredicate grassPatchPredicate() {
        return BlockPredicate.allOf(
                BlockPredicate.matchesBlocks(Blocks.AIR),
                BlockPredicate.matchesBlocks(new Vec3i(0, -1, 0), Blocks.GRASS_BLOCK)
        );
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, name));
    }

    private static void register(
            BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers
    ) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}
