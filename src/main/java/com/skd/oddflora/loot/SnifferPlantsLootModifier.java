package com.skd.oddflora.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.oddflora.config.OddFloraConfig;
import com.skd.oddflora.registry.OddFloraTags;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.common.loot.LootModifier;

public class SnifferPlantsLootModifier extends LootModifier {
    public static final MapCodec<SnifferPlantsLootModifier> CODEC = RecordCodecBuilder.mapCodec(
            instance -> codecStart(instance).apply(instance, SnifferPlantsLootModifier::new));

    public SnifferPlantsLootModifier(LootItemCondition[] conditions) {
        super(conditions);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(LootTable table, ObjectArrayList<ItemStack> generatedLoot,
            LootContext context) {
        if (!OddFloraConfig.SNIFFER_PLANTS_ENABLED.get() || generatedLoot.isEmpty()) {
            return generatedLoot;
        }
        if (context.getRandom().nextDouble() >= OddFloraConfig.SNIFFER_PLANT_CHANCE.get()) {
            return generatedLoot;
        }
        Optional<Holder<Item>> plant = BuiltInRegistries.ITEM.getRandomElementOf(
                OddFloraTags.Items.SNIFFER_PLANTS, context.getRandom());
        if (plant.isEmpty()) {
            return generatedLoot;
        }
        generatedLoot.set(0, new ItemStack(plant.get().value()));
        return generatedLoot;
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
