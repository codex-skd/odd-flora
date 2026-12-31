package com.skd.oddflora.worldgen;

import com.skd.oddflora.OddFlora;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers.AddFeaturesBiomeModifier;
import net.neoforged.neoforge.registries.NeoForgeRegistries.Keys;

public class OddFloraBiomeModifiers {
    public static final ResourceKey<BiomeModifier> ADD_FLYTRAP = registerKey("add_flytrap");
    public static final ResourceKey<BiomeModifier> ADD_MANDRAKE = registerKey("add_mandrake");
    public static final ResourceKey<BiomeModifier> ADD_PITCHER_PLANT = registerKey("add_pitcher_plant");
    public static final ResourceKey<BiomeModifier> ADD_STINKY_PLANT = registerKey("add_stinky_plant");
    public static final ResourceKey<BiomeModifier> ADD_SUNDEW = registerKey("add_sundew");
    public static final ResourceKey<BiomeModifier> ADD_SANDBOX_TREE = registerKey("add_sandbox_tree");
    public static final ResourceKey<BiomeModifier> ADD_GIANT_LILY = registerKey("add_giant_lily");
    public static final ResourceKey<BiomeModifier> ADD_TOTEM = registerKey("add_totem");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        HolderGetter<PlacedFeature> placedFeature = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        context.register(
                ADD_FLYTRAP,
                new AddFeaturesBiomeModifier(
                        HolderSet.direct(biomes.getOrThrow(Biomes.SWAMP), biomes.getOrThrow(Biomes.MANGROVE_SWAMP)),
                        HolderSet.direct(placedFeature.getOrThrow(OddFloraPlacedFeatures.FLYTRAP_PLACED_KEY)),
                        Decoration.VEGETAL_DECORATION
                )
        );
        context.register(
                ADD_MANDRAKE,
                new AddFeaturesBiomeModifier(
                        HolderSet.direct(biomes.getOrThrow(Biomes.DARK_FOREST)),
                        HolderSet.direct(placedFeature.getOrThrow(OddFloraPlacedFeatures.MANDRAKE_PLACED_KEY)),
                        Decoration.VEGETAL_DECORATION
                )
        );
        context.register(
                ADD_PITCHER_PLANT,
                new AddFeaturesBiomeModifier(
                        HolderSet.direct(biomes.getOrThrow(Biomes.SWAMP), biomes.getOrThrow(Biomes.MANGROVE_SWAMP)),
                        HolderSet.direct(placedFeature.getOrThrow(OddFloraPlacedFeatures.PITCHER_PLANT_PLACED_KEY)),
                        Decoration.VEGETAL_DECORATION
                )
        );
        context.register(
                ADD_STINKY_PLANT,
                new AddFeaturesBiomeModifier(
                        HolderSet.direct(biomes.getOrThrow(Biomes.JUNGLE), biomes.getOrThrow(Biomes.SPARSE_JUNGLE)),
                        HolderSet.direct(placedFeature.getOrThrow(OddFloraPlacedFeatures.STINKY_FLOWER_PLACED_KEY)),
                        Decoration.VEGETAL_DECORATION
                )
        );
        context.register(
                ADD_SUNDEW,
                new AddFeaturesBiomeModifier(
                        HolderSet.direct(biomes.getOrThrow(Biomes.SWAMP), biomes.getOrThrow(Biomes.MANGROVE_SWAMP)),
                        HolderSet.direct(placedFeature.getOrThrow(OddFloraPlacedFeatures.SUNDEW_PLACED_KEY)),
                        Decoration.VEGETAL_DECORATION
                )
        );
        context.register(
                ADD_SANDBOX_TREE,
                new AddFeaturesBiomeModifier(
                        HolderSet.direct(biomes.getOrThrow(Biomes.JUNGLE), biomes.getOrThrow(Biomes.SPARSE_JUNGLE)),
                        HolderSet.direct(placedFeature.getOrThrow(OddFloraPlacedFeatures.SANDBOX_PLACED_KEY)),
                        Decoration.VEGETAL_DECORATION
                )
        );
        context.register(
                ADD_GIANT_LILY,
                new AddFeaturesBiomeModifier(
                        HolderSet.direct(
                                biomes.getOrThrow(Biomes.JUNGLE), biomes.getOrThrow(Biomes.SPARSE_JUNGLE), biomes.getOrThrow(Biomes.SWAMP), biomes.getOrThrow(Biomes.MANGROVE_SWAMP)
                        ),
                        HolderSet.direct(placedFeature.getOrThrow(OddFloraPlacedFeatures.GIANT_LILY_PLACED_KEY)),
                        Decoration.VEGETAL_DECORATION
                )
        );
        context.register(
                ADD_TOTEM,
                new AddFeaturesBiomeModifier(
                        HolderSet.direct(biomes.getOrThrow(Biomes.JUNGLE), biomes.getOrThrow(Biomes.SPARSE_JUNGLE)),
                        HolderSet.direct(placedFeature.getOrThrow(OddFloraPlacedFeatures.TOTEM_PLACED_KEY)),
                        Decoration.VEGETAL_DECORATION
                )
        );
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, name));
    }
}
