package com.skd.oddflora.worldgen;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.block.custom.SeedBomb;
import com.skd.oddflora.registry.OddFloraBlocks;
import com.skd.oddflora.worldgen.custom.GiantLilyFeature;
import com.skd.oddflora.worldgen.tree.custom.SandBoxTrunkPlacer;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration.TreeConfigurationBuilder;
import net.minecraft.world.level.levelgen.feature.featuresize.ThreeLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.DarkOakFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RandomizedIntStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLeavesDecorator;

public class OddFloraConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLYTRAP_KEY = registerKey("flytrap");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MANDRAKE_KEY = registerKey("mandrake");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PITCHER_PLANT_KEY = registerKey("pitcher_plant");
    public static final ResourceKey<ConfiguredFeature<?, ?>> STINKY_FLOWER_KEY = registerKey("stinky_flower");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SUNDEW_KEY = registerKey("sundew");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SANDBOX_KEY = registerKey("sandbox");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GIANT_LILY_KEY = registerKey("giant_lily");
    public static final ResourceKey<ConfiguredFeature<?, ?>> TOTEM_KEY = registerKey("totem");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        register(
                context,
                FLYTRAP_KEY,
                Feature.RANDOM_PATCH,
                FeatureUtils.simplePatchConfiguration(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(BlockStateProvider.simple(OddFloraBlocks.FLYTRAP.get().defaultBlockState())),
                        List.of(Blocks.GRASS_BLOCK)
                )
        );
        register(
                context,
                MANDRAKE_KEY,
                Feature.RANDOM_PATCH,
                FeatureUtils.simplePatchConfiguration(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(BlockStateProvider.simple(OddFloraBlocks.MANDRAKE_ROOT.get().defaultBlockState())),
                        List.of(Blocks.GRASS_BLOCK)
                )
        );
        register(
                context,
                PITCHER_PLANT_KEY,
                Feature.RANDOM_PATCH,
                FeatureUtils.simplePatchConfiguration(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(BlockStateProvider.simple(OddFloraBlocks.PITCHER_PLANT.get().defaultBlockState())),
                        List.of(Blocks.GRASS_BLOCK)
                )
        );
        register(
                context,
                STINKY_FLOWER_KEY,
                Feature.RANDOM_PATCH,
                FeatureUtils.simplePatchConfiguration(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(BlockStateProvider.simple(OddFloraBlocks.STINKY_FLOWER.get().defaultBlockState())),
                        List.of(Blocks.GRASS_BLOCK)
                )
        );
        register(
                context,
                SUNDEW_KEY,
                Feature.RANDOM_PATCH,
                FeatureUtils.simplePatchConfiguration(
                        Feature.SIMPLE_BLOCK,
                        new SimpleBlockConfiguration(BlockStateProvider.simple(OddFloraBlocks.SUNDEW.get().defaultBlockState())),
                        List.of(Blocks.GRASS_BLOCK)
                )
        );
        register(
                context,
                SANDBOX_KEY,
                Feature.TREE,
                new TreeConfigurationBuilder(
                        BlockStateProvider.simple(OddFloraBlocks.SANDBOX_LOG.get()),
                        new SandBoxTrunkPlacer(6, 2, 1),
                        BlockStateProvider.simple(OddFloraBlocks.SANDBOX_LEAVES.get()),
                        new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)),
                        new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty())
                )
                .decorators(
                        List.of(
                                new AttachedToLeavesDecorator(
                                        0.14F,
                                        1,
                                        0,
                                        new RandomizedIntStateProvider(
                                                BlockStateProvider.simple(OddFloraBlocks.SEED_BOMB.get().defaultBlockState()), SeedBomb.AGE, UniformInt.of(0, 3)
                                        ),
                                        2,
                                        List.of(Direction.DOWN)
                                )
                        )
                )
                .ignoreVines()
                .build()
        );
        register(
                context,
                GIANT_LILY_KEY,
                Feature.RANDOM_PATCH,
                FeatureUtils.simplePatchConfiguration(OddFloraFeatures.GIANT_LILY_FEATURE.get(), new CountConfiguration(10))
        );
        register(context, TOTEM_KEY, OddFloraFeatures.TOTEM_FEATURE.get());
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, name));
    }

    public static void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, Feature<NoneFeatureConfiguration> feature) {
        register(context, key, feature, FeatureConfiguration.NONE);
    }

    public static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(
            BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC config
    ) {
        context.register(key, new ConfiguredFeature<>(feature, config));
    }
}
