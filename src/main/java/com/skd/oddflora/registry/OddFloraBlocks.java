package com.skd.oddflora.registry;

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
import com.skd.oddflora.OddFlora;
import com.skd.oddflora.block.custom.Totem;
import com.skd.oddflora.worldgen.tree.SandboxTreeGrower;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OddFloraBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(OddFlora.MOD_ID);

    public static final DeferredBlock<MandrakeRoot> MANDRAKE_ROOT = BLOCKS.registerBlock("mandrake_root", MandrakeRoot::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<Flytrap> FLYTRAP = BLOCKS.registerBlock("flytrap", Flytrap::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<GiantLily> GIANT_LILY = BLOCKS.registerBlock("giant_lily", GiantLily::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<GiantLilyCorner> GIANT_LILY_CORNER = BLOCKS.registerBlock("giant_lily_corner", GiantLilyCorner::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<GiantLilyEdge> GIANT_LILY_EDGE = BLOCKS.registerBlock("giant_lily_edge", GiantLilyEdge::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<PitcherPlant> PITCHER_PLANT = BLOCKS.registerBlock("pitcher_plant", PitcherPlant::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<Sundew> SUNDEW = BLOCKS.registerBlock("sundew", Sundew::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .speedFactor(0.5F)
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<SeedBomb> SEED_BOMB = BLOCKS.registerBlock("seed_bomb", SeedBomb::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.LODESTONE)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<StinkyFlower> STINKY_FLOWER = BLOCKS.registerBlock("stinky_flower", StinkyFlower::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<Stem> STEM = BLOCKS.registerBlock("stem", Stem::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<Thorn> THORN = BLOCKS.registerBlock("thorn", Thorn::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .replaceable()
                    .sound(SoundType.LODESTONE)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final DeferredBlock<SaplingBlock> SANDBOX_SAPLING = BLOCKS.registerBlock("sandbox_sapling",
            properties -> new SaplingBlock(SandboxTreeGrower.GROWER, properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_SAPLING)
    );

    public static final DeferredBlock<SandboxLog> SANDBOX_LOG = BLOCKS.registerBlock("sandbox_log", SandboxLog::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
    );

    public static final DeferredBlock<SandboxLog> SANDBOX_WOOD = BLOCKS.registerBlock("sandbox_wood", SandboxLog::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
    );

    public static final DeferredBlock<UntintedParticleLeavesBlock> SANDBOX_LEAVES = BLOCKS.registerBlock("sandbox_leaves",
            properties -> new UntintedParticleLeavesBlock(0.0F, ParticleTypes.PALE_OAK_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(), properties),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
    );

    public static final DeferredBlock<Totem> TOTEM = BLOCKS.registerBlock("totem", Totem::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
    );

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
