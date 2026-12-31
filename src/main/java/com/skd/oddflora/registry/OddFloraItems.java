package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.item.custom.FuelItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

public class OddFloraItems {
    public static final BlockItem MANDRAKE_ROOT_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "mandrake_root"),
            new BlockItem(OddFloraBlocks.MANDRAKE_ROOT, new Item.Properties()));

    public static final BlockItem FLYTRAP_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "flytrap"),
            new BlockItem(OddFloraBlocks.FLYTRAP, new Item.Properties()));

    public static final BlockItem GIANT_LILY_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "giant_lily"),
            new BlockItem(OddFloraBlocks.GIANT_LILY, new Item.Properties()));

    public static final BlockItem PITCHER_PLANT_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "pitcher_plant"),
            new BlockItem(OddFloraBlocks.PITCHER_PLANT, new Item.Properties()));

    public static final BlockItem SEED_BOMB_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "seed_bomb"),
            new BlockItem(OddFloraBlocks.SEED_BOMB, new Item.Properties()));

    public static final BlockItem SUNDEW_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sundew"),
            new BlockItem(OddFloraBlocks.SUNDEW, new Item.Properties()));

    public static final BlockItem STINKY_FLOWER_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "stinky_flower"),
            new BlockItem(OddFloraBlocks.STINKY_FLOWER, new Item.Properties()));

    public static final FuelItem SANDBOX_SAPLING_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sandbox_sapling"),
            new FuelItem(OddFloraBlocks.SANDBOX_SAPLING, new Item.Properties(), 100));

    public static final FuelItem SANDBOX_LOG_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sandbox_log"),
            new FuelItem(OddFloraBlocks.SANDBOX_LOG, new Item.Properties(), 300));

    public static final FuelItem SANDBOX_WOOD_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sandbox_wood"),
            new FuelItem(OddFloraBlocks.SANDBOX_WOOD, new Item.Properties(), 300));

    public static final BlockItem SANDBOX_LEAVES_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sandbox_leaves"),
            new BlockItem(OddFloraBlocks.SANDBOX_LEAVES, new Item.Properties()));

    public static final FuelItem TOTEM_ITEM = Registry.register(BuiltInRegistries.ITEM,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "totem"),
            new FuelItem(OddFloraBlocks.TOTEM, new Item.Properties(), 300));

    public static void register() {
    }
}
