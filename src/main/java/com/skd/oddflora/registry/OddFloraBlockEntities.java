package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.block.entity.custom.FlytrapEntity;
import com.skd.oddflora.block.entity.custom.MandrakeRootEntity;
import com.skd.oddflora.block.entity.custom.PitcherPlantEntity;
import com.skd.oddflora.block.entity.custom.SeedBombEntity;
import com.skd.oddflora.block.entity.custom.StinkyFlowerEntity;
import com.skd.oddflora.block.entity.custom.SundewEntity;
import java.util.Set;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class OddFloraBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, OddFlora.MOD_ID);

    public static final RegistryObject<BlockEntityType<MandrakeRootEntity>> MANDRAKE_ROOT_ENTITY =
            BLOCK_ENTITIES.register("mandrake_root_entity", () -> new BlockEntityType<>(
                    MandrakeRootEntity::new, Set.of(OddFloraBlocks.MANDRAKE_ROOT.get())));

    public static final RegistryObject<BlockEntityType<FlytrapEntity>> FLYTRAP_ENTITY =
            BLOCK_ENTITIES.register("flytrap_entity", () -> new BlockEntityType<>(
                    FlytrapEntity::new, Set.of(OddFloraBlocks.FLYTRAP.get())));

    public static final RegistryObject<BlockEntityType<PitcherPlantEntity>> PITCHER_PLANT_ENTITY =
            BLOCK_ENTITIES.register("pitcher_plant_entity", () -> new BlockEntityType<>(
                    PitcherPlantEntity::new, Set.of(OddFloraBlocks.PITCHER_PLANT.get())));

    public static final RegistryObject<BlockEntityType<SundewEntity>> SUNDEW_ENTITY =
            BLOCK_ENTITIES.register("sundew_entity", () -> new BlockEntityType<>(
                    SundewEntity::new, Set.of(OddFloraBlocks.SUNDEW.get())));

    public static final RegistryObject<BlockEntityType<StinkyFlowerEntity>> STINKY_FLOWER_ENTITY =
            BLOCK_ENTITIES.register("stinky_flower_entity", () -> new BlockEntityType<>(
                    StinkyFlowerEntity::new, Set.of(OddFloraBlocks.STINKY_FLOWER.get())));

    public static final RegistryObject<BlockEntityType<SeedBombEntity>> SEED_BOMB_ENTITY =
            BLOCK_ENTITIES.register("seed_bomb_entity", () -> new BlockEntityType<>(
                    SeedBombEntity::new, Set.of(OddFloraBlocks.SEED_BOMB.get())));

    public static void register(BusGroup eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
