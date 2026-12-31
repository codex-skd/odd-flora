package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.block.entity.custom.FlytrapEntity;
import com.skd.oddflora.block.entity.custom.MandrakeRootEntity;
import com.skd.oddflora.block.entity.custom.PitcherPlantEntity;
import com.skd.oddflora.block.entity.custom.SeedBombEntity;
import com.skd.oddflora.block.entity.custom.StinkyFlowerEntity;
import com.skd.oddflora.block.entity.custom.SundewEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class OddFloraBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, OddFlora.MOD_ID);

    public static final RegistryObject<BlockEntityType<MandrakeRootEntity>> MANDRAKE_ROOT_ENTITY =
            BLOCK_ENTITIES.register("mandrake_root_entity", () -> BlockEntityType.Builder
                    .of(MandrakeRootEntity::new, OddFloraBlocks.MANDRAKE_ROOT.get()).build(null));

    public static final RegistryObject<BlockEntityType<FlytrapEntity>> FLYTRAP_ENTITY =
            BLOCK_ENTITIES.register("flytrap_entity", () -> BlockEntityType.Builder
                    .of(FlytrapEntity::new, OddFloraBlocks.FLYTRAP.get()).build(null));

    public static final RegistryObject<BlockEntityType<PitcherPlantEntity>> PITCHER_PLANT_ENTITY =
            BLOCK_ENTITIES.register("pitcher_plant_entity", () -> BlockEntityType.Builder
                    .of(PitcherPlantEntity::new, OddFloraBlocks.PITCHER_PLANT.get()).build(null));

    public static final RegistryObject<BlockEntityType<SundewEntity>> SUNDEW_ENTITY =
            BLOCK_ENTITIES.register("sundew_entity", () -> BlockEntityType.Builder
                    .of(SundewEntity::new, OddFloraBlocks.SUNDEW.get()).build(null));

    public static final RegistryObject<BlockEntityType<StinkyFlowerEntity>> STINKY_FLOWER_ENTITY =
            BLOCK_ENTITIES.register("stinky_flower_entity", () -> BlockEntityType.Builder
                    .of(StinkyFlowerEntity::new, OddFloraBlocks.STINKY_FLOWER.get()).build(null));

    public static final RegistryObject<BlockEntityType<SeedBombEntity>> SEED_BOMB_ENTITY =
            BLOCK_ENTITIES.register("seed_bomb_entity", () -> BlockEntityType.Builder
                    .of(SeedBombEntity::new, OddFloraBlocks.SEED_BOMB.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
