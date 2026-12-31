package com.skd.oddflora.block.custom;

import com.mojang.serialization.MapCodec;
import com.skd.oddflora.registry.OddFloraBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class Thorn extends HorizontalDirectionalBlock {
    public static final MapCodec<Thorn> CODEC = simpleCodec(Thorn::new);
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    protected static final VoxelShape SHAPE = Block.box(8.0, 8.0, 8.0, 8.0, 8.0, 8.0);

    public Thorn(Properties pProperties) {
        super(pProperties);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    protected boolean mayPlaceOn(BlockState pState, BlockGetter pLevel, BlockPos pPos) {
        return pState.is(OddFloraBlocks.SANDBOX_LOG.get()) || pState.is(OddFloraBlocks.SANDBOX_WOOD.get());
    }

    @Override
    public BlockState updateShape(BlockState pState, LevelReader pLevel, ScheduledTickAccess pTicks, BlockPos pCurrentPos,
                                  Direction pFacing, BlockPos pFacingPos, BlockState pFacingState, RandomSource pRandom) {
        return !pState.canSurvive(pLevel, pCurrentPos) ? Blocks.AIR.defaultBlockState()
                : super.updateShape(pState, pLevel, pTicks, pCurrentPos, pFacing, pFacingPos, pFacingState, pRandom);
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }

    @Override
    public boolean canSurvive(BlockState pState, LevelReader pLevel, BlockPos pPos) {
        BlockPos blockpos = pPos.relative(pState.getValue(FACING), -1);
        return pState.getBlock() != this
                ? this.mayPlaceOn(pLevel.getBlockState(blockpos), pLevel, blockpos)
                : pLevel.getBlockState(blockpos).is(OddFloraBlocks.SANDBOX_LOG.get())
                || pLevel.getBlockState(blockpos).is(OddFloraBlocks.SANDBOX_WOOD.get());
    }

    @Override
    public boolean propagatesSkylightDown(BlockState pState) {
        return pState.getFluidState().isEmpty();
    }

    @Override
    protected boolean isPathfindable(BlockState pState, PathComputationType pType) {
        return pType == PathComputationType.AIR && !this.hasCollision ? true : super.isPathfindable(pState, pType);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return this.defaultBlockState().setValue(FACING, pContext.getHorizontalDirection().getOpposite());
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
    protected void entityInside(BlockState pState, Level pLevel, BlockPos pPos, Entity pEntity, InsideBlockEffectApplier pEffectApplier, boolean pIsPrecise) {
        if (pEntity instanceof Player || pEntity instanceof Monster) {
            LivingEntity livingEntity = (LivingEntity) pEntity;
            livingEntity.addEffect(new MobEffectInstance(MobEffects.POISON, 101, 0, true, true));
            pEntity.hurtOrSimulate(pEntity.damageSources().cactus(), 0.5F);
            float f1 = Mth.clamp(livingEntity.getSpeed() * 1.65F, 0.2F, 2.0F);
            Vec3 vec3 = pEntity.position();
            Vec3 pokeDirection = new Vec3(pPos.getX() - vec3.x(), 0.0, pPos.getZ() - vec3.z()).normalize();
            livingEntity.knockback(f1, pokeDirection.x(), pokeDirection.z() * 2.0, pEntity.damageSources().cactus(), 0.5F);
        }

        super.entityInside(pState, pLevel, pPos, pEntity, pEffectApplier, pIsPrecise);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(new Property[]{FACING});
    }
}
