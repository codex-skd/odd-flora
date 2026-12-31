package com.skd.oddflora.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.skd.oddflora.config.OddFloraConfig;
import com.skd.oddflora.registry.OddFloraTags;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Optional;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

public class SnifferPlantsLootModifier extends LootModifier {
    public static final MapCodec<SnifferPlantsLootModifier> CODEC = RecordCodecBuilder.mapCodec(instance ->
            codecStart(instance).apply(instance, SnifferPlantsLootModifier::new));

    public SnifferPlantsLootModifier(Optional<Holder<LootItemCondition>> condition, int priority) {
        super(condition, priority);
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (!OddFloraConfig.SNIFFER_PLANTS_ENABLED.get()) {
            return generatedLoot;
        }
        if (generatedLoot.isEmpty()) {
            return generatedLoot;
        }
        double chance = OddFloraConfig.SNIFFER_PLANT_CHANCE.get();
        if (context.getRandom().nextDouble() >= chance) {
            return generatedLoot;
        }
        return BuiltInRegistries.ITEM.getRandomElementOf(OddFloraTags.Items.SNIFFER_PLANTS, context.getRandom())
                .map(holder -> {
                    generatedLoot.set(0, new ItemStack(holder.value()));
                    return generatedLoot;
                })
                .orElse(generatedLoot);
    }

    @Override
    public MapCodec<? extends IGlobalLootModifier> codec() {
        return CODEC;
    }
}
