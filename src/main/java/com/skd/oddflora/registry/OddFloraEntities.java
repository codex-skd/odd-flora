package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.entity.custom.MandrakeEntity;
import com.skd.oddflora.entity.custom.PrimedSeedBomb;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class OddFloraEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, OddFlora.MOD_ID);

    // Port notes:
    // - The EntityType constructor is internal now; the builder's build(ResourceKey) supplies
    //   the id and derives description id and loot table from it, matching the old defaults.
    // - Entity eye heights are set via the builder's eyeHeight (formerly EntityDimensions#withEyeHeight):
    //   0.4F for the mandrake and 0.15F for the primed seed bomb.
    // - serialize/summon/fireImmune/immuneTo/trackingRange/updateInterval match the old
    //   EntityType.Builder defaults; canSpawnFarFromPlayer is true, as the builder sets it
    //   for CREATURE/MISC.
    public static final RegistryObject<EntityType<MandrakeEntity>> MANDRAKE_ENTITY = ENTITY_TYPES.register("mandrake_entity",
            () -> EntityType.Builder.of(MandrakeEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 0.6F)
                    .eyeHeight(0.4F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "mandrake_entity"))));

    public static final RegistryObject<EntityType<PrimedSeedBomb>> PRIMED_SEED_BOMB = ENTITY_TYPES.register("primed_seed_bomb",
            () -> EntityType.Builder.<PrimedSeedBomb>of(PrimedSeedBomb::new, MobCategory.MISC)
                    .sized(0.5F, 0.3F)
                    .eyeHeight(0.15F)
                    .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "primed_seed_bomb"))));

    public static void register(BusGroup eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
