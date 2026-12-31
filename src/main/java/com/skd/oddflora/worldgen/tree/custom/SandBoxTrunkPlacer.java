package com.skd.oddflora.worldgen.tree.custom;

import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.oddflora.block.custom.Thorn;
import com.skd.oddflora.registry.OddFloraBlocks;
import com.skd.oddflora.worldgen.tree.OddFloraTrunkPlacers;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.BiConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer.FoliageAttachment;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

public class SandBoxTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<SandBoxTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(
            instance -> trunkPlacerParts(instance).apply(instance, SandBoxTrunkPlacer::new)
    );

    public SandBoxTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) {
        super(baseHeight, heightRandA, heightRandB);
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return OddFloraTrunkPlacers.SANDBOX_TRUNK_PLACER.get();
    }

    @Override
    public List<FoliageAttachment> placeTrunk(
            LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> blockSetter, RandomSource random,
            int freeTreeHeight, BlockPos pos, TreeConfiguration config
    ) {
        setDirtAt(level, blockSetter, random, pos.below(), config);
        List<FoliageAttachment> list = Lists.newArrayList();
        Direction direction = Plane.HORIZONTAL.getRandomDirection(random);
        int i = freeTreeHeight - random.nextInt(4) - 1;
        int j = 3 - random.nextInt(3);
        MutableBlockPos mutableblockpos = new MutableBlockPos();
        int k = pos.getX();
        int l = pos.getZ();
        OptionalInt optionalint = OptionalInt.empty();

        for (int i1 = 0; i1 < freeTreeHeight; i1++) {
            int j1 = pos.getY() + i1;
            if (i1 >= i && j > 0) {
                k += direction.getStepX();
                l += direction.getStepZ();
                j--;
            }

            if (level.isStateAtPosition(mutableblockpos.set(k, j1, l), BlockStateBase::canBeReplaced)) {
                blockSetter.accept(mutableblockpos.set(k, j1, l), OddFloraBlocks.SANDBOX_LOG.get().defaultBlockState());
                if (i1 < freeTreeHeight - 1) {
                    if (level.isStateAtPosition(mutableblockpos.set(k, j1, l).relative(Direction.NORTH, 1), BlockStateBase::isAir)) {
                        blockSetter.accept(
                                mutableblockpos.set(k, j1, l).relative(Direction.NORTH, 1),
                                OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.NORTH)
                        );
                    }

                    if (level.isStateAtPosition(mutableblockpos.set(k, j1, l).relative(Direction.NORTH, -1), BlockStateBase::isAir)) {
                        blockSetter.accept(
                                mutableblockpos.set(k, j1, l).relative(Direction.NORTH, -1),
                                OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.SOUTH)
                        );
                    }

                    if (level.isStateAtPosition(mutableblockpos.set(k, j1, l).relative(Direction.EAST, 1), BlockStateBase::isAir)) {
                        blockSetter.accept(
                                mutableblockpos.set(k, j1, l).relative(Direction.EAST, 1),
                                OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.EAST)
                        );
                    }

                    if (level.isStateAtPosition(mutableblockpos.set(k, j1, l).relative(Direction.EAST, -1), BlockStateBase::isAir)) {
                        blockSetter.accept(
                                mutableblockpos.set(k, j1, l).relative(Direction.EAST, -1),
                                OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.WEST)
                        );
                    }
                }

                optionalint = OptionalInt.of(j1 + 1);
            }
        }

        if (optionalint.isPresent()) {
            list.add(new FoliageAttachment(new BlockPos(k, optionalint.getAsInt(), l), 1, false));
        }

        k = pos.getX();
        l = pos.getZ();
        Direction direction1 = Plane.HORIZONTAL.getRandomDirection(random);
        if (direction1 != direction) {
            int j2 = i - random.nextInt(2) - 1;
            int k1 = 1 + random.nextInt(3);
            optionalint = OptionalInt.empty();

            for (int l1 = j2; l1 < freeTreeHeight && k1 > 0; k1--) {
                if (l1 >= 1) {
                    int i2 = pos.getY() + l1;
                    k += direction1.getStepX();
                    l += direction1.getStepZ();
                    if (level.isStateAtPosition(mutableblockpos.set(k, i2, l), BlockStateBase::canBeReplaced)) {
                        blockSetter.accept(mutableblockpos.set(k, i2, l), OddFloraBlocks.SANDBOX_LOG.get().defaultBlockState());
                        if (l1 < freeTreeHeight - 1) {
                            if (level.isStateAtPosition(mutableblockpos.set(k, i2, l).relative(Direction.NORTH, 1), BlockStateBase::isAir)) {
                                blockSetter.accept(
                                        mutableblockpos.set(k, i2, l).relative(Direction.NORTH, 1),
                                        OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.NORTH)
                                );
                            }

                            if (level.isStateAtPosition(mutableblockpos.set(k, i2, l).relative(Direction.NORTH, -1), BlockStateBase::isAir)) {
                                blockSetter.accept(
                                        mutableblockpos.set(k, i2, l).relative(Direction.NORTH, -1),
                                        OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.SOUTH)
                                );
                            }

                            if (level.isStateAtPosition(mutableblockpos.set(k, i2, l).relative(Direction.EAST, 1), BlockStateBase::isAir)) {
                                blockSetter.accept(
                                        mutableblockpos.set(k, i2, l).relative(Direction.EAST, 1),
                                        OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.EAST)
                                );
                            }

                            if (level.isStateAtPosition(mutableblockpos.set(k, i2, l).relative(Direction.EAST, -1), BlockStateBase::isAir)) {
                                blockSetter.accept(
                                        mutableblockpos.set(k, i2, l).relative(Direction.EAST, -1),
                                        OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.WEST)
                                );
                            }
                        }

                        optionalint = OptionalInt.of(i2 + 1);
                    }
                }

                l1++;
            }

            if (optionalint.isPresent()) {
                list.add(new FoliageAttachment(new BlockPos(k, optionalint.getAsInt(), l), 0, false));
            }
        }

        return list;
    }
}
