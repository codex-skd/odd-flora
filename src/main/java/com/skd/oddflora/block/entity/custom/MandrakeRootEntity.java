package com.skd.oddflora.block.entity.custom;

import com.skd.oddflora.block.custom.MandrakeRoot;
import com.skd.oddflora.registry.OddFloraBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.util.GeckoLibUtil;

public class MandrakeRootEntity extends BlockEntity implements GeoBlockEntity {
    public int timer = 47;
    private static final RawAnimation SNUGGLE = RawAnimation.begin().thenPlay("snuggle");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public MandrakeRootEntity(BlockPos pPos, BlockState pBlockState) {
        super(OddFloraBlockEntities.MANDRAKE_ROOT_ENTITY.get(), pPos, pBlockState);
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    @Override
    public void registerControllers(ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "snuggle_controller", 0, state -> PlayState.CONTINUE)
                .triggerableAnim("snuggle", SNUGGLE)
                .setSoundKeyframeHandler(state -> {
                    if (state.getKeyframeData().getSound().matches("sound")) {
                        this.getLevel().playLocalSound(
                                this.getBlockPos().getX(),
                                this.getBlockPos().getY(),
                                this.getBlockPos().getZ(),
                                SoundEvents.GRASS_HIT,
                                SoundSource.BLOCKS,
                                0.5F,
                                1.0F,
                                false
                        );
                    }
                })
        );
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    public void snuggle() {
        if (this.level instanceof ServerLevel) {
            BlockState pState = this.getBlockState();
            this.level.setBlock(this.getBlockPos(), pState.setValue(MandrakeRoot.SNUGGLING, Boolean.TRUE), 2);
            this.timer = 0;
            this.triggerAnim("snuggle_controller", "snuggle");
        }
    }

    public void tick(Level serverLevel, BlockPos pPos) {
        if (this.timer < 47) {
            this.timer++;
        }

        if (this.timer == 47) {
            BlockState pState = this.getBlockState();
            this.level.setBlock(this.getBlockPos(), pState.setValue(MandrakeRoot.SNUGGLING, Boolean.FALSE), 2);
        }
    }
}
