package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.block.custom.Flytrap;
import com.skd.oddflora.block.custom.FlammableRotatedPillarBlock;
import com.skd.oddflora.block.custom.GiantLily;
import com.skd.oddflora.block.custom.GiantLilyCorner;
import com.skd.oddflora.block.custom.GiantLilyEdge;
import com.skd.oddflora.block.custom.MandrakeRoot;
import com.skd.oddflora.block.custom.PitcherPlant;
import com.skd.oddflora.block.custom.SandboxLog;
import com.skd.oddflora.block.custom.SeedBomb;
import com.skd.oddflora.block.custom.Stem;
import com.skd.oddflora.block.custom.StinkyFlower;
import com.skd.oddflora.block.custom.Sundew;
import com.skd.oddflora.block.custom.Thorn;
import com.skd.oddflora.block.custom.Totem;
import com.skd.oddflora.worldgen.tree.SandboxTreeGrower;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class OddFloraBlocks {
    public static final MandrakeRoot MANDRAKE_ROOT = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "mandrake_root"), new MandrakeRoot(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final Flytrap FLYTRAP = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "flytrap"), new Flytrap(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final GiantLily GIANT_LILY = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "giant_lily"), new GiantLily(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final GiantLilyCorner GIANT_LILY_CORNER = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "giant_lily_corner"), new GiantLilyCorner(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final GiantLilyEdge GIANT_LILY_EDGE = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "giant_lily_edge"), new GiantLilyEdge(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final PitcherPlant PITCHER_PLANT = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "pitcher_plant"), new PitcherPlant(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final Sundew SUNDEW = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sundew"), new Sundew(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .speedFactor(0.5F)
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final SeedBomb SEED_BOMB = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "seed_bomb"), new SeedBomb(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.LODESTONE)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final StinkyFlower STINKY_FLOWER = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "stinky_flower"), new StinkyFlower(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final Stem STEM = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "stem"), new Stem(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final Thorn THORN = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "thorn"), new Thorn(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollission()
                    .instabreak()
                    .replaceable()
                    .sound(SoundType.LODESTONE)
                    .pushReaction(PushReaction.DESTROY)
    ));

    public static final SaplingBlock SANDBOX_SAPLING = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sandbox_sapling"), new SaplingBlock(
            SandboxTreeGrower.GROWER, BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_SAPLING)
    ));

    public static final SandboxLog SANDBOX_LOG = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sandbox_log"), new SandboxLog(
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
    ));

    public static final SandboxLog SANDBOX_WOOD = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sandbox_wood"), new SandboxLog(
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
    ));

    public static final LeavesBlock SANDBOX_LEAVES = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "sandbox_leaves"), new LeavesBlock(
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
    ));

    public static final Totem TOTEM = Registry.register(BuiltInRegistries.BLOCK,
            ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "totem"), new Totem(
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
    ));

    public static void register() {
    }
}
