package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.entity.custom.MandrakeEntity;
import com.skd.oddflora.entity.custom.PrimedSeedBomb;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class OddFloraEntities {
    // Port notes:
    // - The EntityType constructor is internal now; the builder's build(ResourceKey) supplies
    //   the id and derives description id and loot table from it, matching the old defaults.
    // - Entity eye heights are set via the builder's eyeHeight (formerly EntityDimensions#withEyeHeight):
    //   0.4F for the mandrake and 0.15F for the primed seed bomb.
    // - serialize/summon/fireImmune/immuneTo/trackingRange/updateInterval match the old
    //   EntityType.Builder defaults; canSpawnFarFromPlayer is true, as the builder sets it
    //   for CREATURE/MISC.
    public static final EntityType<MandrakeEntity> MANDRAKE_ENTITY = register("mandrake_entity",
            EntityType.Builder.of(MandrakeEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 0.6F)
                    .eyeHeight(0.4F));

    public static final EntityType<PrimedSeedBomb> PRIMED_SEED_BOMB = register("primed_seed_bomb",
            EntityType.Builder.<PrimedSeedBomb>of(PrimedSeedBomb::new, MobCategory.MISC)
                    .sized(0.5F, 0.3F)
                    .eyeHeight(0.15F));

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        Identifier id = Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, name);
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, id,
                builder.build(ResourceKey.create(Registries.ENTITY_TYPE, id)));
    }

    public static void register() {
    }
}
