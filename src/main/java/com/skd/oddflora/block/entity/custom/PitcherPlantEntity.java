package com.skd.oddflora.block.entity.custom;

import com.skd.oddflora.registry.OddFloraBlockEntities;
import com.skd.oddflora.registry.OddFloraSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.animation.Animation.LoopType;
import software.bernie.geckolib.util.GeckoLibUtil;

public class PitcherPlantEntity extends BlockEntity implements GeoBlockEntity {
    public int timer = 57;
    private static final RawAnimation EAT = RawAnimation.begin().thenPlay("eat");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public PitcherPlantEntity(BlockPos pPos, BlockState pBlockState) {
        super(OddFloraBlockEntities.PITCHER_PLANT_ENTITY.get(), pPos, pBlockState);
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    @Override
    public void registerControllers(ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "idle", 10, this::predicate));
        controllerRegistrar.add(new AnimationController<>(this, "eat_controller", 0, state -> PlayState.CONTINUE)
                .triggerableAnim("spit_bone", EAT)
                .setSoundKeyframeHandler(state -> {
                    if (state.getKeyframeData().getSound().matches("pitcher_plant_burps")) {
                        this.getLevel().playLocalSound(
                                this.getBlockPos().getX(),
                                this.getBlockPos().getY(),
                                this.getBlockPos().getZ(),
                                OddFloraSounds.PITCHER_PLANT_BURPS.get(),
                                SoundSource.BLOCKS,
                                0.8F,
                                1.0F,
                                false
                        );
                    }
                })
                .setCustomInstructionKeyframeHandler(state -> {})
        );
    }

    private <T extends software.bernie.geckolib.animatable.GeoAnimatable> PlayState predicate(AnimationState<T> tAnimationState) {
        tAnimationState.getController().setAnimation(RawAnimation.begin().then("idle", LoopType.LOOP));
        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    public void spitBone() {
        if (this.level instanceof ServerLevel) {
            this.triggerAnim("eat_controller", "spit_bone");
            this.timer = 0;
        }
    }

    public void tick(Level serverLevel, BlockPos pPos) {
        if (this.timer < 57) {
            this.timer++;
        }

        if (this.timer == 56) {
            Direction direction = Direction.UP;
            double d0 = pPos.getX() + 0.35 + 0.7 * direction.getStepX();
            double d1 = (pPos.getY() + 0.35) * direction.getStepY();
            double d2 = pPos.getZ() + 0.35 + 0.7 * direction.getStepZ();
            ItemEntity item = new ItemEntity(serverLevel, d0, d1, d2, new ItemStack(Items.BONE));
            serverLevel.addFreshEntity(item);
        }
    }
}
