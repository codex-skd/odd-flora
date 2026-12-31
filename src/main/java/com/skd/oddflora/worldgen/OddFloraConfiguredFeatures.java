package com.skd.oddflora.worldgen;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.block.custom.SeedBomb;
import com.skd.oddflora.registry.OddFloraBlocks;
import com.skd.oddflora.worldgen.custom.GiantLilyFeature;
import com.skd.oddflora.worldgen.custom.TotemFeature;
import com.skd.oddflora.worldgen.tree.custom.SandBoxTrunkPlacer;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.ThreeLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.DarkOakFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RandomizedIntStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLeavesDecorator;

public class OddFloraConfiguredFeatures {
    public static final ResourceKey<Feature> FLYTRAP_KEY = registerKey("flytrap");
    public static final ResourceKey<Feature> MANDRAKE_KEY = registerKey("mandrake");
    public static final ResourceKey<Feature> PITCHER_PLANT_KEY = registerKey("pitcher_plant");
    public static final ResourceKey<Feature> STINKY_FLOWER_KEY = registerKey("stinky_flower");
    public static final ResourceKey<Feature> SUNDEW_KEY = registerKey("sundew");
    public static final ResourceKey<Feature> SANDBOX_KEY = registerKey("sandbox");
    public static final ResourceKey<Feature> GIANT_LILY_KEY = registerKey("giant_lily");
    public static final ResourceKey<Feature> TOTEM_KEY = registerKey("totem");

    public static void bootstrap(BootstrapContext<Feature> context) {
        register(
                context,
                FLYTRAP_KEY,
                new SimpleBlockFeature(BlockStateProvider.of(OddFloraBlocks.FLYTRAP.get().defaultBlockState()))
        );
        register(
                context,
                MANDRAKE_KEY,
                new SimpleBlockFeature(BlockStateProvider.of(OddFloraBlocks.MANDRAKE_ROOT.get().defaultBlockState()))
        );
        register(
                context,
                PITCHER_PLANT_KEY,
                new SimpleBlockFeature(BlockStateProvider.of(OddFloraBlocks.PITCHER_PLANT.get().defaultBlockState()))
        );
        register(
                context,
                STINKY_FLOWER_KEY,
                new SimpleBlockFeature(BlockStateProvider.of(OddFloraBlocks.STINKY_FLOWER.get().defaultBlockState()))
        );
        register(
                context,
                SUNDEW_KEY,
                new SimpleBlockFeature(BlockStateProvider.of(OddFloraBlocks.SUNDEW.get().defaultBlockState()))
        );
        register(
                context,
                SANDBOX_KEY,
                new TreeFeature.Builder(
                        BlockStateProvider.of(OddFloraBlocks.SANDBOX_LOG.get()),
                        new SandBoxTrunkPlacer(6, 2, 1),
                        BlockStateProvider.of(OddFloraBlocks.SANDBOX_LEAVES.get()),
                        new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)),
                        new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty()),
                        Holder.direct(RuleBasedStateProvider.ifTrueThenProvide(
                                BlockPredicate.not(BlockPredicate.matchesTag(BlockTags.CANNOT_REPLACE_BELOW_TREE_TRUNK)),
                                Blocks.DIRT
                        ))
                )
                .decorators(
                        List.of(
                                new AttachedToLeavesDecorator(
                                        0.14F,
                                        1,
                                        0,
                                        Holder.direct(new RandomizedIntStateProvider(
                                                BlockStateProvider.of(OddFloraBlocks.SEED_BOMB.get().defaultBlockState()), SeedBomb.AGE, UniformInt.of(0, 3)
                                        )),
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
                new GiantLilyFeature(10)
        );
        register(context, TOTEM_KEY, new TotemFeature());
    }

    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, name));
    }

    public static void register(BootstrapContext<Feature> context, ResourceKey<Feature> key, Feature feature) {
        context.register(key, feature);
    }
}
