package com.skd.oddflora.loot;

import com.mojang.serialization.MapCodec;
import com.skd.oddflora.config.OddFloraConfig;
import com.skd.oddflora.registry.OddFloraTags;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;

import java.util.Optional;

public class SnifferPlantsFunction implements LootItemFunction {
    public static final SnifferPlantsFunction INSTANCE = new SnifferPlantsFunction();
    public static final MapCodec<SnifferPlantsFunction> CODEC = MapCodec.unit(INSTANCE);
    public static final LootItemFunctionType<SnifferPlantsFunction> TYPE = new LootItemFunctionType<>(CODEC);

    private SnifferPlantsFunction() {
    }

    @Override
    public ItemStack apply(ItemStack stack, LootContext context) {
        if (stack.isEmpty() || !OddFloraConfig.snifferPlantsEnabled) {
            return stack;
        }
        if (context.getRandom().nextDouble() >= OddFloraConfig.snifferPlantChance) {
            return stack;
        }
        Optional<Holder<Item>> holder = BuiltInRegistries.ITEM.getRandomElementOf(OddFloraTags.Items.SNIFFER_PLANTS, context.getRandom());
        if (holder.isEmpty()) {
            return stack;
        }
        return new ItemStack(holder.get().value());
    }

    @Override
    public LootItemFunctionType<SnifferPlantsFunction> getType() {
        return TYPE;
    }
}
