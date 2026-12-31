package com.skd.oddflora.worldgen.tree;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.worldgen.tree.custom.SandBoxTrunkPlacer;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OddFloraTrunkPlacers {
    public static final DeferredRegister<TrunkPlacerType<?>> TRUNK_PLACERS =
            DeferredRegister.create(Registries.TRUNK_PLACER_TYPE, OddFlora.MOD_ID);

    public static final DeferredHolder<TrunkPlacerType<?>, TrunkPlacerType<SandBoxTrunkPlacer>> SANDBOX_TRUNK_PLACER =
            TRUNK_PLACERS.register("sandbox_trunk_placer", () -> new TrunkPlacerType<>(SandBoxTrunkPlacer.CODEC));
}
