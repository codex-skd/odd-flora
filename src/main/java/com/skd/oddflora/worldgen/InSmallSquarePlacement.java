package com.skd.oddflora.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

public class InSmallSquarePlacement implements PlacementModifier {
    private static final InSmallSquarePlacement INSTANCE = new InSmallSquarePlacement();
    public static final MapCodec<InSmallSquarePlacement> CODEC = MapCodec.unit(INSTANCE);

    public static InSmallSquarePlacement spread() {
        return INSTANCE;
    }

    @Override
    public void modify(PlacementContext context, RandomSource random, BlockPos pos, Consumer<BlockPos> output) {
        int i = random.nextInt(4) + pos.getX();
        int j = random.nextInt(4) + pos.getZ();
        output.accept(new BlockPos(i, pos.getY(), j));
    }

    @Override
    public MapCodec<InSmallSquarePlacement> codec() {
        return CODEC;
    }
}
