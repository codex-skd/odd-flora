package com.skd.oddflora.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public class InSmallSquarePlacement extends PlacementModifier {
    private static final InSmallSquarePlacement INSTANCE = new InSmallSquarePlacement();
    public static final MapCodec<InSmallSquarePlacement> CODEC = MapCodec.unit(INSTANCE);

    public static InSmallSquarePlacement spread() {
        return INSTANCE;
    }

    @Override
    public Stream<BlockPos> getPositions(PlacementContext context, RandomSource random, BlockPos pos) {
        int i = random.nextInt(4) + pos.getX();
        int j = random.nextInt(4) + pos.getZ();
        return Stream.of(new BlockPos(i, pos.getY(), j));
    }

    @Override
    public PlacementModifierType<?> type() {
        return OddFloraPlacementModifiers.IN_SMALL_SQUARE.get();
    }
}
