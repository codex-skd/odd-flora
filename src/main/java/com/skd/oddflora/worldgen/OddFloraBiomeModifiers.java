package com.skd.oddflora.worldgen;

import com.skd.oddflora.OddFlora;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;

public class OddFloraBiomeModifiers {
    public static void register() {
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP),
                Decoration.VEGETAL_DECORATION,
                OddFloraPlacedFeatures.FLYTRAP_PLACED_KEY
        );
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.DARK_FOREST),
                Decoration.VEGETAL_DECORATION,
                OddFloraPlacedFeatures.MANDRAKE_PLACED_KEY
        );
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP),
                Decoration.VEGETAL_DECORATION,
                OddFloraPlacedFeatures.PITCHER_PLANT_PLACED_KEY
        );
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE),
                Decoration.VEGETAL_DECORATION,
                OddFloraPlacedFeatures.STINKY_FLOWER_PLACED_KEY
        );
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP),
                Decoration.VEGETAL_DECORATION,
                OddFloraPlacedFeatures.SUNDEW_PLACED_KEY
        );
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE),
                Decoration.VEGETAL_DECORATION,
                OddFloraPlacedFeatures.SANDBOX_PLACED_KEY
        );
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE, Biomes.SWAMP, Biomes.MANGROVE_SWAMP),
                Decoration.VEGETAL_DECORATION,
                OddFloraPlacedFeatures.GIANT_LILY_PLACED_KEY
        );
        BiomeModifications.addFeature(
                BiomeSelectors.includeByKey(Biomes.JUNGLE, Biomes.SPARSE_JUNGLE),
                Decoration.VEGETAL_DECORATION,
                OddFloraPlacedFeatures.TOTEM_PLACED_KEY
        );
    }
}
