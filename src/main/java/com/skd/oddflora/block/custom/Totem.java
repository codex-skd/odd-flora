package com.skd.oddflora.block.custom;

import com.skd.oddflora.registry.OddFloraBlocks;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import org.jetbrains.annotations.Nullable;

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

    @Nullable
    public static BlockState getCarvedState(BlockState state) {
        if (state.is(OddFloraBlocks.TOTEM)) {
            return OddFloraBlocks.TOTEM.defaultBlockState()
                    .setValue(STYLE, RandomSource.create().nextInt(1, 5))
                    .setValue(AXIS, state.getValue(AXIS));
        }
        return null;
    }
}
