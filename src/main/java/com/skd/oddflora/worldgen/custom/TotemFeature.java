package com.skd.oddflora.worldgen.custom;

import com.mojang.serialization.Codec;
import com.skd.oddflora.block.custom.Thorn;
import com.skd.oddflora.block.custom.Totem;
import com.skd.oddflora.registry.OddFloraBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class TotemFeature extends Feature<NoneFeatureConfiguration> {
    public TotemFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        BlockPos blockpos = context.origin();
        BlockPos blockpos1 = blockpos.above();
        BlockState blockstate = context.level().getBlockState(blockpos1);
        RandomSource randomsource = context.random();
        WorldGenLevel worldgenlevel = context.level();

        while (worldgenlevel.isEmptyBlock(blockpos) && blockpos.getY() > worldgenlevel.getMinBuildHeight() + 2) {
            blockpos = blockpos.below();
        }

        if (!worldgenlevel.getBlockState(blockpos).is(Blocks.GRASS_BLOCK)) {
            return false;
        }

        int i = randomsource.nextInt(3, 4);

        for (int k = 0; k <= i; k++) {
            if (blockstate.isAir() || blockstate.canBeReplaced()) {
                if (k == i) {
                    worldgenlevel.setBlock(
                            blockpos, OddFloraBlocks.TOTEM.get().defaultBlockState().setValue(Totem.STYLE, randomsource.nextInt(1, 5)), 2
                    );
                } else {
                    worldgenlevel.setBlock(blockpos, OddFloraBlocks.SANDBOX_LOG.get().defaultBlockState(), 2);
                    if (worldgenlevel.isStateAtPosition(blockpos.relative(Direction.NORTH, 1), BlockStateBase::isAir)) {
                        worldgenlevel.setBlock(
                                blockpos.relative(Direction.NORTH, 1),
                                OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.NORTH),
                                2
                        );
                    }

                    if (worldgenlevel.isStateAtPosition(blockpos.relative(Direction.NORTH, -1), BlockStateBase::isAir)) {
                        worldgenlevel.setBlock(
                                blockpos.relative(Direction.NORTH, -1),
                                OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.SOUTH),
                                2
                        );
                    }

                    if (worldgenlevel.isStateAtPosition(blockpos.relative(Direction.EAST, 1), BlockStateBase::isAir)) {
                        worldgenlevel.setBlock(
                                blockpos.relative(Direction.EAST, 1),
                                OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.EAST),
                                2
                        );
                    }

                    if (worldgenlevel.isStateAtPosition(blockpos.relative(Direction.EAST, -1), BlockStateBase::isAir)) {
                        worldgenlevel.setBlock(
                                blockpos.relative(Direction.EAST, -1),
                                OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.WEST),
                                2
                        );
                    }
                }
            }

            blockpos = blockpos.above();
        }

        return true;
    }
}
