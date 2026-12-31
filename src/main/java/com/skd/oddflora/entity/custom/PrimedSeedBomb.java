package com.skd.oddflora.entity.custom;

import com.skd.oddflora.registry.OddFloraEntities;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoveSimulationType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Entity.MovementEmission;
import net.minecraft.world.entity.TraceableEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Level.ExplosionInteraction;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;

public class PrimedSeedBomb extends Entity implements TraceableEntity {
    private static final EntityDataAccessor<Integer> DATA_FUSE_ID = SynchedEntityData.defineId(PrimedSeedBomb.class, EntityDataSerializers.INT);
    private static final int DEFAULT_FUSE_TIME = 80;
    @Nullable
    private LivingEntity owner;

    public PrimedSeedBomb(EntityType<? extends PrimedSeedBomb> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.blocksBuilding = true;
    }

    public PrimedSeedBomb(Level pLevel, double pX, double pY, double pZ, @Nullable LivingEntity pOwner) {
        this(OddFloraEntities.PRIMED_SEED_BOMB.get(), pLevel);
        this.setPos(pX, pY, pZ);
        double d0 = pLevel.getRandom().nextDouble() * (float) (Math.PI * 2);
        this.setDeltaMovement(-Math.sin(d0) * 0.02, 0.2F, -Math.cos(d0) * 0.02);
        this.setFuse(80);
        this.xo = pX;
        this.yo = pY;
        this.zo = pZ;
        this.owner = pOwner;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_FUSE_ID, 80);
    }

    @Override
    protected MovementEmission getMovementEmission() {
        return MovementEmission.NONE;
    }

    // Moved in tick() on both sides, like vanilla's PrimedTnt; the default only allows the server.
    @Override
    public MoveSimulationType getMoveSimulationType() {
        return MoveSimulationType.SERVER_AND_CLIENT;
    }

    @Override
    public final boolean hurtServer(ServerLevel pLevel, DamageSource pSource, float pAmount) {
        return false;
    }

    @Override
    public boolean isPickable() {
        return !this.isRemoved();
    }

    @Override
    public void tick() {
        if (!this.isNoGravity()) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.0, -0.04, 0.0));
        }

        this.move(MoverType.SELF, this.getDeltaMovement());
        this.setDeltaMovement(this.getDeltaMovement().scale(0.98));
        if (this.onGround()) {
            this.setDeltaMovement(this.getDeltaMovement().multiply(0.7, -0.5, 0.7));
        }

        int i = this.getFuse() - 1;
        this.setFuse(i);
        if (i > 0 && !this.onGround()) {
            this.updateFluidInteraction();
            if (this.level().isClientSide()) {
                this.level().addParticle(ParticleTypes.SMOKE, this.getX(), this.getY() + 0.5, this.getZ(), 0.0, 0.0, 0.0);
            }
        } else {
            this.discard();
            if (!this.level().isClientSide()) {
                this.explode();
            }
        }
    }

    protected void explode() {
        float f = 1.0F;
        this.level().explode(this, this.damageSources().cactus(), null, this.getX(), this.getY(), this.getZ(), 2.0F * f, false, ExplosionInteraction.NONE);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput pCompound) {
        pCompound.putShort("Fuse", (short) this.getFuse());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput pCompound) {
        this.setFuse(pCompound.getShortOr("Fuse", (short) 0));
    }

    @Nullable
    @Override
    public LivingEntity getOwner() {
        return this.owner;
    }

    // 1.21.1 port note: getEyeHeight(Pose, EntityDimensions) was removed in 1.20.5+;
    // the original 0.15F eye height is set via the entity type builder's
    // eyeHeight in OddFloraEntities.

    public void setFuse(int pLife) {
        this.entityData.set(DATA_FUSE_ID, pLife);
    }

    public int getFuse() {
        return this.entityData.get(DATA_FUSE_ID);
    }
}
