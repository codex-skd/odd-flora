package com.skd.oddflora.worldgen.tree;

import com.skd.oddflora.OddFlora;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.Feature;

/**
 * 1.21.1 port note: AbstractTreeGrower was removed in 1.20.2+ and replaced by the
 * final TreeGrower class, so the grower is now a holder with a prebuilt instance.
 * The configured feature {@code odd_flora:sandbox} itself is added in the worldgen
 * batch (batch 2) via datapack JSON; the key only references it.
 */
public final class SandboxTreeGrower {
    public static final ResourceKey<Feature> SANDBOX_KEY = ResourceKey.create(
            Registries.FEATURE, Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "sandbox"));
    public static final TreeGrower GROWER = new TreeGrower(
            OddFlora.MOD_ID + ":sandbox",
            WeightedList.of(SANDBOX_KEY),
            WeightedList.of(),
            WeightedList.of(),
            SANDBOX_KEY
    );

    private SandboxTreeGrower() {
    }
}
