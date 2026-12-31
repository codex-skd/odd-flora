package com.skd.oddflora.registry;

import com.mojang.serialization.MapCodec;
import com.skd.oddflora.OddFlora;
import com.skd.oddflora.loot.SnifferPlantsLootModifier;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class OddFloraLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, OddFlora.MOD_ID);

    public static final RegistryObject<MapCodec<SnifferPlantsLootModifier>> SNIFFER_PLANTS = LOOT_MODIFIERS.register(
            "sniffer_plants", () -> SnifferPlantsLootModifier.CODEC);

    public static void register(BusGroup eventBus) {
        LOOT_MODIFIERS.register(eventBus);
    }
}
