package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.block.entity.custom.FlytrapEntity;
import com.skd.oddflora.block.entity.custom.MandrakeRootEntity;
import com.skd.oddflora.block.entity.custom.PitcherPlantEntity;
import com.skd.oddflora.block.entity.custom.SeedBombEntity;
import com.skd.oddflora.block.entity.custom.StinkyFlowerEntity;
import com.skd.oddflora.block.entity.custom.SundewEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class OddFloraBlockEntities {
    public static final BlockEntityType<MandrakeRootEntity> MANDRAKE_ROOT_ENTITY = register("mandrake_root_entity",
            MandrakeRootEntity::new, OddFloraBlocks.MANDRAKE_ROOT);

    public static final BlockEntityType<FlytrapEntity> FLYTRAP_ENTITY = register("flytrap_entity",
            FlytrapEntity::new, OddFloraBlocks.FLYTRAP);

    public static final BlockEntityType<PitcherPlantEntity> PITCHER_PLANT_ENTITY = register("pitcher_plant_entity",
            PitcherPlantEntity::new, OddFloraBlocks.PITCHER_PLANT);

    public static final BlockEntityType<SundewEntity> SUNDEW_ENTITY = register("sundew_entity",
            SundewEntity::new, OddFloraBlocks.SUNDEW);

    public static final BlockEntityType<StinkyFlowerEntity> STINKY_FLOWER_ENTITY = register("stinky_flower_entity",
            StinkyFlowerEntity::new, OddFloraBlocks.STINKY_FLOWER);

    public static final BlockEntityType<SeedBombEntity> SEED_BOMB_ENTITY = register("seed_bomb_entity",
            SeedBombEntity::new, OddFloraBlocks.SEED_BOMB);

    private static <T extends BlockEntity> BlockEntityType<T> register(
            String name,
            FabricBlockEntityTypeBuilder.Factory<T> factory,
            Block... blocks
    ) {
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, name),
                FabricBlockEntityTypeBuilder.create(factory, blocks).build());
    }

    public static void register() {
    }
}
