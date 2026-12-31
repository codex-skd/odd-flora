package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.item.custom.FuelItem;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public class OddFloraItems {
    public static final BlockItem MANDRAKE_ROOT_ITEM = register("mandrake_root",
            properties -> new BlockItem(OddFloraBlocks.MANDRAKE_ROOT, properties));

    public static final BlockItem FLYTRAP_ITEM = register("flytrap",
            properties -> new BlockItem(OddFloraBlocks.FLYTRAP, properties));

    public static final BlockItem GIANT_LILY_ITEM = register("giant_lily",
            properties -> new BlockItem(OddFloraBlocks.GIANT_LILY, properties));

    public static final BlockItem PITCHER_PLANT_ITEM = register("pitcher_plant",
            properties -> new BlockItem(OddFloraBlocks.PITCHER_PLANT, properties));

    public static final BlockItem SEED_BOMB_ITEM = register("seed_bomb",
            properties -> new BlockItem(OddFloraBlocks.SEED_BOMB, properties));

    public static final BlockItem SUNDEW_ITEM = register("sundew",
            properties -> new BlockItem(OddFloraBlocks.SUNDEW, properties));

    public static final BlockItem STINKY_FLOWER_ITEM = register("stinky_flower",
            properties -> new BlockItem(OddFloraBlocks.STINKY_FLOWER, properties));

    public static final FuelItem SANDBOX_SAPLING_ITEM = register("sandbox_sapling",
            properties -> new FuelItem(OddFloraBlocks.SANDBOX_SAPLING, properties, 100));

    public static final FuelItem SANDBOX_LOG_ITEM = register("sandbox_log",
            properties -> new FuelItem(OddFloraBlocks.SANDBOX_LOG, properties, 300));

    public static final FuelItem SANDBOX_WOOD_ITEM = register("sandbox_wood",
            properties -> new FuelItem(OddFloraBlocks.SANDBOX_WOOD, properties, 300));

    public static final BlockItem SANDBOX_LEAVES_ITEM = register("sandbox_leaves",
            properties -> new BlockItem(OddFloraBlocks.SANDBOX_LEAVES, properties));

    public static final FuelItem TOTEM_ITEM = register("totem",
            properties -> new FuelItem(OddFloraBlocks.TOTEM, properties, 300));

    private static <T extends Item> T register(String name, Function<Item.Properties, T> factory) {
        Identifier id = Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, name);
        Item.Properties properties = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix();
        return Registry.register(BuiltInRegistries.ITEM, id, factory.apply(properties));
    }

    public static void register() {
    }
}
