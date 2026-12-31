package com.skd.oddflora.loot;

import com.skd.oddflora.config.OddFloraConfig;
import com.skd.oddflora.registry.OddFloraTags;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;

import java.util.Optional;

public class SnifferPlantsLoot {
    public static void register() {
        LootTableEvents.MODIFY_DROPS.register((table, context, drops) -> {
            if (!table.is(BuiltInLootTables.SNIFFER_DIGGING)) {
                return;
            }
            if (!OddFloraConfig.snifferPlantsEnabled) {
                return;
            }
            if (drops.isEmpty()) {
                return;
            }
            if (context.getRandom().nextDouble() >= OddFloraConfig.snifferPlantChance) {
                return;
            }
            Optional<Holder<Item>> holder = BuiltInRegistries.ITEM.getRandomElementOf(OddFloraTags.Items.SNIFFER_PLANTS, context.getRandom());
            if (holder.isEmpty()) {
                return;
            }
            drops.set(0, new ItemStack(holder.get().value()));
        });
    }
}
