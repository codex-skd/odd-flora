package com.skd.oddflora.loot;

import com.skd.oddflora.OddFlora;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;

public class SnifferPlantsLoot {
    public static void register() {
        Registry.register(BuiltInRegistries.LOOT_FUNCTION_TYPE,
                ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sniffer_plants"),
                SnifferPlantsFunction.TYPE);
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (key.equals(BuiltInLootTables.SNIFFER_DIGGING)) {
                tableBuilder.apply(() -> SnifferPlantsFunction.INSTANCE);
            }
        });
    }
}
