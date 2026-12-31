package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.entity.custom.MandrakeEntity;
import com.skd.oddflora.entity.custom.PrimedSeedBomb;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OddFloraEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, OddFlora.MOD_ID);

    // Port notes:
    // - The EntityType constructor is internal now; the builder's build(ResourceKey) supplies
    //   the id and derives description id and loot table from it, matching the old defaults.
    // - Entity eye heights are set via the builder's eyeHeight (formerly EntityDimensions#withEyeHeight):
    //   0.4F for the mandrake and 0.15F for the primed seed bomb.
    // - serialize/summon/fireImmune/immuneTo/trackingRange/updateInterval match the old
    //   EntityType.Builder defaults; canSpawnFarFromPlayer is true, as the builder sets it
    //   for CREATURE/MISC.
    public static final DeferredHolder<EntityType<?>, EntityType<MandrakeEntity>> MANDRAKE_ENTITY = ENTITY_TYPES.register("mandrake_entity",
            key -> EntityType.Builder.of(MandrakeEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 0.6F)
                    .eyeHeight(0.4F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, key)));

    public static final DeferredHolder<EntityType<?>, EntityType<PrimedSeedBomb>> PRIMED_SEED_BOMB = ENTITY_TYPES.register("primed_seed_bomb",
            key -> EntityType.Builder.<PrimedSeedBomb>of(PrimedSeedBomb::new, MobCategory.MISC)
                    .sized(0.5F, 0.3F)
                    .eyeHeight(0.15F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, key)));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
