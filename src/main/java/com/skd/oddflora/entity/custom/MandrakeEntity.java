package com.skd.oddflora.entity.custom;

import com.skd.oddflora.registry.OddFloraItems;
import com.skd.oddflora.registry.OddFloraSounds;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.AnimatableManager.ControllerRegistrar;
import software.bernie.geckolib.animation.Animation.LoopType;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;

public class MandrakeEntity extends net.minecraft.world.entity.PathfinderMob implements GeoEntity {
    public int cooldown = 0;
    public static final EntityDataAccessor<Boolean> CRYING = SynchedEntityData.defineId(MandrakeEntity.class, EntityDataSerializers.BOOLEAN);
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public MandrakeEntity(EntityType<? extends net.minecraft.world.entity.PathfinderMob> entityType, Level level) {
        super(entityType, level);
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    public static AttributeSupplier setAttributes() {
        return Animal.createMobAttributes().add(Attributes.MAX_HEALTH, 2.0).add(Attributes.MOVEMENT_SPEED, 0.25).build();
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Player.class, 6.0F, 0.75, 1.28));
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean removeWhenFarAway(double pDistanceToClosestPlayer) {
        return false;
    }

    // 1.21.1 port note: getStandingEyeHeight(Pose, EntityDimensions) was removed in 1.20.5+;
    // the original 0.4F standing eye height is now set via EntityDimensions#withEyeHeight
    // when the entity type is built in OddFloraEntities.

    @Override
    public boolean isAlwaysTicking() {
        return true;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        AABB aabb = new AABB(this.blockPosition()).inflate(3.0).expandTowards(0.0, 0.0, 0.0);
        List<Player> playerList = this.level().getEntitiesOfClass(Player.class, aabb);
        List<Monster> monsterList = this.level().getEntitiesOfClass(Monster.class, aabb);
        if (!playerList.isEmpty() || !monsterList.isEmpty()) {
            this.entityData.set(CRYING, Boolean.TRUE);

            for (Player player : playerList) {
                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 101, 0, true, true));
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 101, 1, true, true));
            }

            this.cooldown = 0;
        } else if (this.cooldown < 60 && this.entityData.get(CRYING)) {
            this.cooldown++;
        }

        if (this.cooldown > 59) {
            this.entityData.set(CRYING, Boolean.FALSE);
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(CRYING, false);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        if (this.entityData.get(CRYING)) {
            pCompound.putBoolean("crying", true);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        this.entityData.set(CRYING, pCompound.getBoolean("crying"));
    }

    @Nullable
    @Override
    public ItemStack getPickResult() {
        return OddFloraItems.MANDRAKE_ROOT_ITEM.get().getDefaultInstance();
    }

    @Override
    public void registerControllers(ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController<>(this, "move_and_idle", 0, this::movePredicate));
        controllerRegistrar.add(new AnimationController<>(this, "cry", 0, this::predicate)
                .setParticleKeyframeHandler(state -> {
                    if (state.getKeyframeData().getEffect().matches("tears")) {
                        this.level().addParticle(
                                new BlockParticleOption(ParticleTypes.BLOCK, Blocks.WATER.defaultBlockState()),
                                this.getX(),
                                this.getY() + 0.4,
                                this.getZ(),
                                0.0,
                                0.0,
                                0.0
                        );
                    }
                })
                .setSoundKeyframeHandler(state -> {
                    MandrakeEntity mandrakeEntity = (MandrakeEntity) state.getAnimatable();
                    if (this.level().getRandom().nextFloat() < 0.2) {
                        mandrakeEntity.level().playLocalSound(
                                mandrakeEntity.getX(),
                                mandrakeEntity.getY(),
                                mandrakeEntity.getZ(),
                                (SoundEvent) OddFloraSounds.MANDRAKE_CRY_1.get(),
                                mandrakeEntity.getSoundSource(),
                                0.1F,
                                1.0F,
                                false
                        );
                    } else if (this.level().getRandom().nextFloat() < 0.4) {
                        mandrakeEntity.level().playLocalSound(
                                mandrakeEntity.getX(),
                                mandrakeEntity.getY(),
                                mandrakeEntity.getZ(),
                                (SoundEvent) OddFloraSounds.MANDRAKE_CRY_2.get(),
                                mandrakeEntity.getSoundSource(),
                                0.1F,
                                1.0F,
                                false
                        );
                    } else if (this.level().getRandom().nextFloat() < 0.6) {
                        mandrakeEntity.level().playLocalSound(
                                mandrakeEntity.getX(),
                                mandrakeEntity.getY(),
                                mandrakeEntity.getZ(),
                                (SoundEvent) OddFloraSounds.MANDRAKE_CRY_3.get(),
                                mandrakeEntity.getSoundSource(),
                                0.1F,
                                1.0F,
                                false
                        );
                    } else if (this.level().getRandom().nextFloat() < 0.8) {
                        mandrakeEntity.level().playLocalSound(
                                mandrakeEntity.getX(),
                                mandrakeEntity.getY(),
                                mandrakeEntity.getZ(),
                                (SoundEvent) OddFloraSounds.MANDRAKE_CRY_4.get(),
                                mandrakeEntity.getSoundSource(),
                                0.1F,
                                1.0F,
                                false
                        );
                    } else if (this.level().getRandom().nextFloat() < 1.0) {
                        mandrakeEntity.level().playLocalSound(
                                mandrakeEntity.getX(),
                                mandrakeEntity.getY(),
                                mandrakeEntity.getZ(),
                                (SoundEvent) OddFloraSounds.MANDRAKE_CRY_5.get(),
                                mandrakeEntity.getSoundSource(),
                                0.1F,
                                1.0F,
                                false
                        );
                    }
                })
        );
    }

    private <T extends software.bernie.geckolib.animatable.GeoAnimatable> PlayState movePredicate(AnimationState<T> tAnimationState) {
        if (tAnimationState.isMoving()) {
            tAnimationState.getController().setAnimation(RawAnimation.begin().then("walking", LoopType.LOOP));
            return PlayState.CONTINUE;
        } else {
            tAnimationState.getController().setAnimation(RawAnimation.begin().then("idle", LoopType.LOOP));
            return PlayState.CONTINUE;
        }
    }

    private <T extends software.bernie.geckolib.animatable.GeoAnimatable> PlayState predicate(AnimationState<T> tAnimationState) {
        if (this.getEntityData().get(CRYING)) {
            tAnimationState.getController().setAnimation(RawAnimation.begin().then("crying", LoopType.LOOP));
            return PlayState.CONTINUE;
        } else {
            tAnimationState.getController().setAnimation(RawAnimation.begin().then("idle", LoopType.LOOP));
            return PlayState.CONTINUE;
        }
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}
