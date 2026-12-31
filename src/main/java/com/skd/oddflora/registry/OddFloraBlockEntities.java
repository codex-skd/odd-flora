package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.block.entity.custom.FlytrapEntity;
import com.skd.oddflora.block.entity.custom.MandrakeRootEntity;
import com.skd.oddflora.block.entity.custom.PitcherPlantEntity;
import com.skd.oddflora.block.entity.custom.SeedBombEntity;
import com.skd.oddflora.block.entity.custom.StinkyFlowerEntity;
import com.skd.oddflora.block.entity.custom.SundewEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OddFloraBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, OddFlora.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MandrakeRootEntity>> MANDRAKE_ROOT_ENTITY =
            BLOCK_ENTITIES.register("mandrake_root_entity", () -> new BlockEntityType<>(
                    MandrakeRootEntity::new, OddFloraBlocks.MANDRAKE_ROOT.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FlytrapEntity>> FLYTRAP_ENTITY =
            BLOCK_ENTITIES.register("flytrap_entity", () -> new BlockEntityType<>(
                    FlytrapEntity::new, OddFloraBlocks.FLYTRAP.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PitcherPlantEntity>> PITCHER_PLANT_ENTITY =
            BLOCK_ENTITIES.register("pitcher_plant_entity", () -> new BlockEntityType<>(
                    PitcherPlantEntity::new, OddFloraBlocks.PITCHER_PLANT.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SundewEntity>> SUNDEW_ENTITY =
            BLOCK_ENTITIES.register("sundew_entity", () -> new BlockEntityType<>(
                    SundewEntity::new, OddFloraBlocks.SUNDEW.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<StinkyFlowerEntity>> STINKY_FLOWER_ENTITY =
            BLOCK_ENTITIES.register("stinky_flower_entity", () -> new BlockEntityType<>(
                    StinkyFlowerEntity::new, OddFloraBlocks.STINKY_FLOWER.get()));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SeedBombEntity>> SEED_BOMB_ENTITY =
            BLOCK_ENTITIES.register("seed_bomb_entity", () -> new BlockEntityType<>(
                    SeedBombEntity::new, OddFloraBlocks.SEED_BOMB.get()));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
