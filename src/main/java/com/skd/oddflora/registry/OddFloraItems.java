package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.item.custom.FuelItem;
import net.minecraft.world.item.BlockItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OddFloraItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OddFlora.MOD_ID);

    public static final DeferredItem<BlockItem> MANDRAKE_ROOT_ITEM = ITEMS.registerSimpleBlockItem(
            "mandrake_root", OddFloraBlocks.MANDRAKE_ROOT);

    public static final DeferredItem<BlockItem> FLYTRAP_ITEM = ITEMS.registerSimpleBlockItem(
            "flytrap", OddFloraBlocks.FLYTRAP);

    public static final DeferredItem<BlockItem> GIANT_LILY_ITEM = ITEMS.registerSimpleBlockItem(
            "giant_lily", OddFloraBlocks.GIANT_LILY);

    public static final DeferredItem<BlockItem> PITCHER_PLANT_ITEM = ITEMS.registerSimpleBlockItem(
            "pitcher_plant", OddFloraBlocks.PITCHER_PLANT);

    public static final DeferredItem<BlockItem> SEED_BOMB_ITEM = ITEMS.registerSimpleBlockItem(
            "seed_bomb", OddFloraBlocks.SEED_BOMB);

    public static final DeferredItem<BlockItem> SUNDEW_ITEM = ITEMS.registerSimpleBlockItem(
            "sundew", OddFloraBlocks.SUNDEW);

    public static final DeferredItem<BlockItem> STINKY_FLOWER_ITEM = ITEMS.registerSimpleBlockItem(
            "stinky_flower", OddFloraBlocks.STINKY_FLOWER);

    public static final DeferredItem<FuelItem> SANDBOX_SAPLING_ITEM = ITEMS.registerItem("sandbox_sapling",
            properties -> new FuelItem(OddFloraBlocks.SANDBOX_SAPLING.get(), properties, 100),
            () -> new net.minecraft.world.item.Item.Properties().useBlockDescriptionPrefix());

    public static final DeferredItem<FuelItem> SANDBOX_LOG_ITEM = ITEMS.registerItem("sandbox_log",
            properties -> new FuelItem(OddFloraBlocks.SANDBOX_LOG.get(), properties, 300),
            () -> new net.minecraft.world.item.Item.Properties().useBlockDescriptionPrefix());

    public static final DeferredItem<FuelItem> SANDBOX_WOOD_ITEM = ITEMS.registerItem("sandbox_wood",
            properties -> new FuelItem(OddFloraBlocks.SANDBOX_WOOD.get(), properties, 300),
            () -> new net.minecraft.world.item.Item.Properties().useBlockDescriptionPrefix());

    public static final DeferredItem<BlockItem> SANDBOX_LEAVES_ITEM = ITEMS.registerSimpleBlockItem(
            "sandbox_leaves", OddFloraBlocks.SANDBOX_LEAVES);

    public static final DeferredItem<FuelItem> TOTEM_ITEM = ITEMS.registerItem("totem",
            properties -> new FuelItem(OddFloraBlocks.TOTEM.get(), properties, 300),
            () -> new net.minecraft.world.item.Item.Properties().useBlockDescriptionPrefix());

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
