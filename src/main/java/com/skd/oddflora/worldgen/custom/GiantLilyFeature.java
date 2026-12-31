package com.skd.oddflora.worldgen.custom;

import com.mojang.serialization.Codec;
import com.skd.oddflora.block.custom.GiantLily;
import com.skd.oddflora.registry.OddFloraBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.CountConfiguration;

public class GiantLilyFeature extends Feature<CountConfiguration> {
    public GiantLilyFeature(Codec<CountConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<CountConfiguration> context) {
        int i = 0;
        WorldGenLevel worldgenlevel = context.level();
        BlockPos blockpos = context.origin();
        RandomSource randomsource = context.random();
        int j = worldgenlevel.getHeight(Heightmap.Types.OCEAN_FLOOR, blockpos.getX(), blockpos.getZ());
        int k = 62;
        BlockPos blockpos1 = new BlockPos(blockpos.getX(), j, blockpos.getZ());
        if (worldgenlevel.getBlockState(blockpos1).is(Blocks.WATER) && j > 52) {
            BlockState blockstate = OddFloraBlocks.GIANT_LILY.get().defaultBlockState();
            BlockState blockstate1 = OddFloraBlocks.STEM.get().defaultBlockState();

            for (int l = 0; l <= k; l++) {
                if (worldgenlevel.getBlockState(blockpos1).is(Blocks.WATER) && blockstate1.canSurvive(worldgenlevel, blockpos1)) {
                    if (l == k) {
                        worldgenlevel.setBlock(blockpos1, blockstate.setValue(GiantLily.AGE, randomsource.nextInt(4) + 20), 2);
                        worldgenlevel.scheduleTick(blockpos1, blockstate.getBlock(), 0);
                        i++;
                    } else {
                        worldgenlevel.setBlock(blockpos1, blockstate1, 2);
                    }
                } else if (l > 0) {
                    BlockPos blockpos2 = blockpos1.below();
                    if (blockstate.canSurvive(worldgenlevel, blockpos2)
                            && !worldgenlevel.getBlockState(blockpos2.below()).is(OddFloraBlocks.GIANT_LILY.get())) {
                        worldgenlevel.setBlock(blockpos2, blockstate.setValue(GiantLily.AGE, randomsource.nextInt(4) + 20), 2);
                        worldgenlevel.scheduleTick(blockpos2, blockstate.getBlock(), 0);
                        i++;
                    }
                    break;
                }

                blockpos1 = blockpos1.above();
            }
        }

        return i > 0;
    }
}
