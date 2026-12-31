package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.block.entity.custom.FlytrapEntity;
import com.skd.oddflora.block.entity.custom.MandrakeRootEntity;
import com.skd.oddflora.block.entity.custom.PitcherPlantEntity;
import com.skd.oddflora.block.entity.custom.SeedBombEntity;
import com.skd.oddflora.block.entity.custom.StinkyFlowerEntity;
import com.skd.oddflora.block.entity.custom.SundewEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class OddFloraBlockEntities {
    public static final BlockEntityType<MandrakeRootEntity> MANDRAKE_ROOT_ENTITY = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "mandrake_root_entity"), BlockEntityType.Builder
                    .of(MandrakeRootEntity::new, OddFloraBlocks.MANDRAKE_ROOT).build(null));

    public static final BlockEntityType<FlytrapEntity> FLYTRAP_ENTITY = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "flytrap_entity"), BlockEntityType.Builder
                    .of(FlytrapEntity::new, OddFloraBlocks.FLYTRAP).build(null));

    public static final BlockEntityType<PitcherPlantEntity> PITCHER_PLANT_ENTITY = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "pitcher_plant_entity"), BlockEntityType.Builder
                    .of(PitcherPlantEntity::new, OddFloraBlocks.PITCHER_PLANT).build(null));

    public static final BlockEntityType<SundewEntity> SUNDEW_ENTITY = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sundew_entity"), BlockEntityType.Builder
                    .of(SundewEntity::new, OddFloraBlocks.SUNDEW).build(null));

    public static final BlockEntityType<StinkyFlowerEntity> STINKY_FLOWER_ENTITY = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "stinky_flower_entity"), BlockEntityType.Builder
                    .of(StinkyFlowerEntity::new, OddFloraBlocks.STINKY_FLOWER).build(null));

    public static final BlockEntityType<SeedBombEntity> SEED_BOMB_ENTITY = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "seed_bomb_entity"), BlockEntityType.Builder
                    .of(SeedBombEntity::new, OddFloraBlocks.SEED_BOMB).build(null));

    public static void register() {
    }
}
