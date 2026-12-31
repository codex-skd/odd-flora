package com.skd.oddflora.block.custom;

import com.skd.oddflora.registry.OddFloraBlocks;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.Nullable;

public class Totem extends FlammableRotatedPillarBlock {
    public static final IntegerProperty STYLE = IntegerProperty.create("style", 1, 4);

    public Totem(Properties pProperties) {
        super(pProperties);
        this.registerDefaultState(
                this.stateDefinition.any().setValue(STYLE, RandomSource.create().nextInt(1, 5)).setValue(AXIS, Direction.Axis.Y)
        );
    }

    @Nullable
    @Override
    public BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility, boolean simulate) {
        if (context.getItemInHand().getItem() instanceof AxeItem && state.is(OddFloraBlocks.TOTEM.get())) {
            return OddFloraBlocks.TOTEM.get().defaultBlockState()
                    .setValue(STYLE, RandomSource.create().nextInt(1, 5))
                    .setValue(AXIS, state.getValue(AXIS));
        }
        return super.getToolModifiedState(state, context, itemAbility, simulate);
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
