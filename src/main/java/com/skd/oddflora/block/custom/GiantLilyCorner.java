package com.skd.oddflora.block.custom;

import com.mojang.serialization.MapCodec;
import com.skd.oddflora.registry.OddFloraBlocks;
import com.skd.oddflora.registry.OddFloraItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class GiantLilyCorner extends HorizontalDirectionalBlock implements LiquidBlockContainer {
    public static final MapCodec<GiantLilyCorner> CODEC = simpleCodec(GiantLilyCorner::new);
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    protected static final VoxelShape NORTH_SHAPE = Block.box(2.0, 14.0, 2.0, 16.0, 16.0, 16.0);
    protected static final VoxelShape EAST_SHAPE = Block.box(0.0, 14.0, 2.0, 14.0, 16.0, 16.0);
    protected static final VoxelShape SOUTH_SHAPE = Block.box(0.0, 14.0, 0.0, 14.0, 16.0, 14.0);
    protected static final VoxelShape WEST_SHAPE = Block.box(2.0, 14.0, 0.0, 16.0, 16.0, 14.0);
    protected static final VoxelShape NORTH_SUPPORT_SHAPE = Block.box(2.0, 14.0, 2.0, 16.0, 15.0, 16.0);
    protected static final VoxelShape EAST_SUPPORT_SHAPE = Block.box(0.0, 14.0, 2.0, 14.0, 15.0, 16.0);
    protected static final VoxelShape SOUTH_SUPPORT_SHAPE = Block.box(0.0, 14.0, 0.0, 14.0, 15.0, 14.0);
    protected static final VoxelShape WEST_SUPPORT_SHAPE = Block.box(2.0, 14.0, 0.0, 16.0, 15.0, 14.0);

    public GiantLilyCorner(Properties pProperties) {
        super(pProperties);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        Direction direction = pState.getValue(FACING);
        return switch (direction) {
            case NORTH -> NORTH_SUPPORT_SHAPE;
            case SOUTH -> SOUTH_SUPPORT_SHAPE;
            case WEST -> WEST_SUPPORT_SHAPE;
            default -> EAST_SUPPORT_SHAPE;
        };
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        Direction direction = pState.getValue(FACING);
        return switch (direction) {
            case NORTH -> NORTH_SHAPE;
            case SOUTH -> SOUTH_SHAPE;
            case WEST -> WEST_SHAPE;
            default -> EAST_SHAPE;
        };
    }

    @Override
    public BlockState updateShape(BlockState pState, LevelReader pLevel, ScheduledTickAccess pTicks, BlockPos pPos,
                                  Direction pDirection, BlockPos pNeighborPos, BlockState pNeighborState, RandomSource pRandom) {
        return pDirection == pState.getValue(FACING).getOpposite() && !pState.canSurvive(pLevel, pPos)
                ? Blocks.AIR.defaultBlockState()
                : super.updateShape(pState, pLevel, pTicks, pPos, pDirection, pNeighborPos, pNeighborState, pRandom);
    }

    @Override
    public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
        if (pState.getValue(FACING) == Direction.SOUTH) {
            return pLevel.getBlockState(pPos.offset(-1, 0, -1)).is(OddFloraBlocks.GIANT_LILY.get());
        } else if (pState.getValue(FACING) == Direction.EAST) {
            return pLevel.getBlockState(pPos.offset(-1, 0, 1)).is(OddFloraBlocks.GIANT_LILY.get());
        } else {
            return pState.getValue(FACING) == Direction.NORTH
                    ? pLevel.getBlockState(pPos.offset(1, 0, 1)).is(OddFloraBlocks.GIANT_LILY.get())
                    : pLevel.getBlockState(pPos.offset(1, 0, -1)).is(OddFloraBlocks.GIANT_LILY.get());
        }
    }

    @Override
    public BlockState rotate(BlockState pState, Rotation pRotation) {
        return pState.setValue(FACING, pRotation.rotate(pState.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState pState, Mirror pMirror) {
        return pState.rotate(pMirror.getRotation(pState.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(new Property[]{FACING});
    }

    @Override
    public boolean canPlaceLiquid(@Nullable LivingEntity pPlayer, BlockGetter pLevel, BlockPos pPos, BlockState pState, Fluid pFluid) {
        return false;
    }

    @Override
    public boolean placeLiquid(LevelAccessor pLevel, BlockPos pPos, BlockState pState, FluidState pFluidState) {
        return false;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        FluidState fluidstate = pContext.getLevel().getFluidState(pContext.getClickedPos());
        return fluidstate.is(FluidTags.WATER) && fluidstate.getAmount() == 8 ? super.getStateForPlacement(pContext) : null;
    }

    @Override
    public void affectNeighborsAfterRemoval(BlockState pState, ServerLevel pLevel, BlockPos pPos, boolean pMovedByPiston) {
        if (pState.getValue(FACING) == Direction.NORTH && pLevel.getBlockState(pPos.offset(1, 0, 1)).is(OddFloraBlocks.GIANT_LILY.get())) {
            pLevel.destroyBlock(pPos.offset(1, 0, 1), true);
        }

        if (pState.getValue(FACING) == Direction.EAST && pLevel.getBlockState(pPos.offset(-1, 0, 1)).is(OddFloraBlocks.GIANT_LILY.get())) {
            pLevel.destroyBlock(pPos.offset(-1, 0, 1), true);
        }

        if (pState.getValue(FACING) == Direction.SOUTH && pLevel.getBlockState(pPos.offset(-1, 0, -1)).is(OddFloraBlocks.GIANT_LILY.get())) {
            pLevel.destroyBlock(pPos.offset(-1, 0, -1), true);
        }

        if (pState.getValue(FACING) == Direction.WEST && pLevel.getBlockState(pPos.offset(1, 0, -1)).is(OddFloraBlocks.GIANT_LILY.get())) {
            pLevel.destroyBlock(pPos.offset(1, 0, -1), true);
        }

        super.affectNeighborsAfterRemoval(pState, pLevel, pPos, pMovedByPiston);
    }

    @Override
    public FluidState getFluidState(BlockState pState) {
        return Fluids.WATER.getSource(false);
    }

    @Override
    public Item asItem() {
        return OddFloraItems.GIANT_LILY_ITEM.get();
    }
}
