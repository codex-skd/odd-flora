package com.skd.oddflora.worldgen.tree;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.worldgen.tree.custom.SandBoxTrunkPlacer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;

public class OddFloraTrunkPlacers {
    public static final TrunkPlacerType<SandBoxTrunkPlacer> SANDBOX_TRUNK_PLACER = Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sandbox_trunk_placer"),
            new TrunkPlacerType<>(SandBoxTrunkPlacer.CODEC));

    public static void register() {
    }
}
