package com.skd.oddflora.block.entity.custom;

import com.geckolib.animatable.GeoAnimatable;
import com.geckolib.animatable.GeoBlockEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager.ControllerRegistrar;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.object.PlayState;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.LoopType;
import com.geckolib.animation.state.AnimationTest;
import com.geckolib.util.GeckoLibUtil;
import com.skd.oddflora.registry.OddFloraBlockEntities;
import com.skd.oddflora.registry.OddFloraParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class StinkyFlowerEntity extends BlockEntity implements GeoBlockEntity {
    private static final RawAnimation PUFF = RawAnimation.begin().thenPlay("puff");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public StinkyFlowerEntity(BlockPos pPos, BlockState pBlockState) {
        super(OddFloraBlockEntities.STINKY_FLOWER_ENTITY.get(), pPos, pBlockState);
    }

    @Override
    public void registerControllers(ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<StinkyFlowerEntity>("idle", 40, this::predicate));
        controllerRegistrar.add(new AnimationController<>("puff_controller", 0, state -> PlayState.CONTINUE)
                .triggerableAnim("puff", PUFF)
                .setParticleKeyframeHandler(state -> {
                    if (state.keyframeData().getEffect().matches("puff")) {
                        BlockPos pPos = this.getBlockPos();
                        RandomSource randomsource = this.getLevel().getRandom();
                        this.getLevel().addAlwaysVisibleParticle(
                                OddFloraParticles.STINKY_FLOWER_PUFF_PARTICLES.get(),
                                true,
                                pPos.getX() + 0.5 + randomsource.nextDouble() / 3.0 * (randomsource.nextBoolean() ? 0.2 : -0.2),
                                pPos.getY() + 0.5,
                                pPos.getZ() + 0.5 + randomsource.nextDouble() / 3.0 * (randomsource.nextBoolean() ? 0.2 : -0.2),
                                0.0,
                                0.03,
                                0.0
                        );
                    }
                })
        );
    }

    private <T extends GeoAnimatable> PlayState predicate(AnimationTest<T> tAnimationState) {
        tAnimationState.controller().setAnimation(RawAnimation.begin().then("idle", LoopType.LOOP));
        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    public void puff() {
        if (this.level instanceof ServerLevel) {
            this.triggerAnim("puff_controller", "puff");
        }
    }

    public void tick(Level serverLevel, BlockPos pPos) {
        AABB aabb = new AABB(pPos).inflate(2.0).expandTowards(0.0, 0.0, 0.0);
        List<Player> list = serverLevel.getEntitiesOfClass(Player.class, aabb);
        if (!list.isEmpty()) {
            this.puff();
        }

        for (Player player : list) {
            player.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 201, 1, true, true));
        }
    }
}
