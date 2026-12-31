package com.skd.oddflora.block.custom;

import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class Totem extends FlammableRotatedPillarBlock {
    public static final IntegerProperty STYLE = IntegerProperty.create("style", 1, 4);

    public Totem(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(
                this.stateDefinition.any().setValue(STYLE, RandomSource.create().nextInt(1, 5)).setValue(AXIS, Direction.Axis.Y)
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(new Property[]{STYLE, AXIS});
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return this.defaultBlockState()
                .setValue(STYLE, RandomSource.create().nextInt(1, 5))
                .setValue(AXIS, pContext.getClickedFace().getAxis());
    }
}
