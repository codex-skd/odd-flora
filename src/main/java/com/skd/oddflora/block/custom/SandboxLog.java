package com.skd.oddflora.block.custom;

import com.skd.oddflora.registry.OddFloraBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.util.RandomSource;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.Nullable;

public class SandboxLog extends FlammableRotatedPillarBlock {
    public SandboxLog(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public void onPlace(BlockState pState, Level pLevel, BlockPos pPos, BlockState pOldState, boolean pMovedByPiston) {
        super.onPlace(pState, pLevel, pPos, pOldState, pMovedByPiston);
        if (pLevel.getBlockState(pPos.north(-1)).is(Blocks.AIR) || pLevel.getBlockState(pPos.north(-1)).canBeReplaced()) {
            pLevel.setBlock(pPos.north(-1), OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.SOUTH), 2);
        }

        if (pLevel.getBlockState(pPos.north(1)).is(Blocks.AIR) || pLevel.getBlockState(pPos.north(1)).canBeReplaced()) {
            pLevel.setBlock(pPos.north(1), OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.NORTH), 2);
        }

        if (pLevel.getBlockState(pPos.east(-1)).is(Blocks.AIR) || pLevel.getBlockState(pPos.east(-1)).canBeReplaced()) {
            pLevel.setBlock(pPos.east(-1), OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.WEST), 2);
        }

        if (pLevel.getBlockState(pPos.east(1)).is(Blocks.AIR) || pLevel.getBlockState(pPos.east(1)).canBeReplaced()) {
            pLevel.setBlock(pPos.east(1), OddFloraBlocks.THORN.get().defaultBlockState().setValue(Thorn.FACING, Direction.EAST), 2);
        }
    }

    @Nullable
    @Override
    public BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility, boolean simulate) {
        if (!(context.getItemInHand().getItem() instanceof AxeItem)
                || (!state.is(OddFloraBlocks.SANDBOX_LOG.get()) && !state.is(OddFloraBlocks.SANDBOX_WOOD.get()))) {
            return super.getToolModifiedState(state, context, itemAbility, simulate);
        }
        return OddFloraBlocks.TOTEM.get().defaultBlockState()
                .setValue(Totem.STYLE, RandomSource.create().nextInt(1, 4))
                .setValue(AXIS, state.getValue(AXIS));
    }
}
