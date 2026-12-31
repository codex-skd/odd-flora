package com.skd.oddflora.registry;

import com.google.common.collect.ImmutableSet;
import com.skd.oddflora.OddFlora;
import com.skd.oddflora.entity.custom.MandrakeEntity;
import com.skd.oddflora.entity.custom.PrimedSeedBomb;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class OddFloraEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, OddFlora.MOD_ID);

    // 1.21.1 port notes:
    // - EntityType.Builder.of cannot infer T from PrimedSeedBomb::new (direct Entity subclass with a
    //   wildcard constructor), so the entity types are constructed directly with explicit type arguments.
    // - Entity eye heights (removed getStandingEyeHeight/getEyeHeight overrides) are set via
    //   EntityDimensions#withEyeHeight: 0.4F for the mandrake and 0.15F for the primed seed bomb.
    // - serialize/summon/fireImmune/immuneTo/trackingRange/updateInterval match the old
    //   EntityType.Builder defaults; canSpawnFarFromPlayer is true, as Builder.of did for CREATURE/MISC.
    public static final RegistryObject<EntityType<MandrakeEntity>> MANDRAKE_ENTITY = ENTITY_TYPES.register("mandrake_entity",
            () -> new EntityType<MandrakeEntity>(MandrakeEntity::new, MobCategory.CREATURE, true, true, false, true,
                    ImmutableSet.of(), EntityDimensions.scalable(0.6F, 0.6F).withEyeHeight(0.4F), 1.0F, 5, 3,
                    FeatureFlags.VANILLA_SET));

    public static final RegistryObject<EntityType<PrimedSeedBomb>> PRIMED_SEED_BOMB = ENTITY_TYPES.register("primed_seed_bomb",
            () -> new EntityType<PrimedSeedBomb>(PrimedSeedBomb::new, MobCategory.MISC, true, true, false, true,
                    ImmutableSet.of(), EntityDimensions.scalable(0.5F, 0.3F).withEyeHeight(0.15F), 1.0F, 5, 3,
                    FeatureFlags.VANILLA_SET));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
