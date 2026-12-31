package com.skd.oddflora.worldgen.custom;

import com.mojang.serialization.MapCodec;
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
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

public class TotemFeature implements Feature {
    public static final MapCodec<TotemFeature> CODEC = MapCodec.unit(TotemFeature::new);

    @Override
    public MapCodec<TotemFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        BlockPos blockpos = origin;
        BlockPos blockpos1 = blockpos.above();
        BlockState blockstate = level.getBlockState(blockpos1);
        RandomSource randomsource = random;
        WorldGenLevel worldgenlevel = level;

        while (worldgenlevel.isEmptyBlock(blockpos) && blockpos.getY() > worldgenlevel.getMinY() + 2) {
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
