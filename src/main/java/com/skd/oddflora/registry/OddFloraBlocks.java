package com.skd.oddflora.registry;

import com.skd.oddflora.block.custom.Flytrap;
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
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class OddFloraBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, OddFlora.MOD_ID);

    public static final RegistryObject<MandrakeRoot> MANDRAKE_ROOT = BLOCKS.register("mandrake_root",
            () -> new MandrakeRoot(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("mandrake_root"))
            ));

    public static final RegistryObject<Flytrap> FLYTRAP = BLOCKS.register("flytrap",
            () -> new Flytrap(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("flytrap"))
            ));

    public static final RegistryObject<GiantLily> GIANT_LILY = BLOCKS.register("giant_lily",
            () -> new GiantLily(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("giant_lily"))
            ));

    public static final RegistryObject<GiantLilyCorner> GIANT_LILY_CORNER = BLOCKS.register("giant_lily_corner",
            () -> new GiantLilyCorner(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("giant_lily_corner"))
            ));

    public static final RegistryObject<GiantLilyEdge> GIANT_LILY_EDGE = BLOCKS.register("giant_lily_edge",
            () -> new GiantLilyEdge(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("giant_lily_edge"))
            ));

    public static final RegistryObject<PitcherPlant> PITCHER_PLANT = BLOCKS.register("pitcher_plant",
            () -> new PitcherPlant(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("pitcher_plant"))
            ));

    public static final RegistryObject<Sundew> SUNDEW = BLOCKS.register("sundew",
            () -> new Sundew(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .speedFactor(0.5F)
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("sundew"))
            ));

    public static final RegistryObject<SeedBomb> SEED_BOMB = BLOCKS.register("seed_bomb",
            () -> new SeedBomb(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.LODESTONE)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("seed_bomb"))
            ));

    public static final RegistryObject<StinkyFlower> STINKY_FLOWER = BLOCKS.register("stinky_flower",
            () -> new StinkyFlower(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("stinky_flower"))
            ));

    public static final RegistryObject<Stem> STEM = BLOCKS.register("stem",
            () -> new Stem(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("stem"))
            ));

    public static final RegistryObject<Thorn> THORN = BLOCKS.register("thorn",
            () -> new Thorn(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .replaceable()
                    .sound(SoundType.LODESTONE)
                    .pushReaction(PushReaction.POPPED)
                    .setId(BLOCKS.key("thorn"))
            ));

    public static final RegistryObject<SaplingBlock> SANDBOX_SAPLING = BLOCKS.register("sandbox_sapling",
            () -> new SaplingBlock(SandboxTreeGrower.GROWER, BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_SAPLING)
                    .setId(BLOCKS.key("sandbox_sapling"))
            ));

    public static final RegistryObject<SandboxLog> SANDBOX_LOG = BLOCKS.register("sandbox_log",
            () -> new SandboxLog(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    .setId(BLOCKS.key("sandbox_log"))
            ));

    public static final RegistryObject<SandboxLog> SANDBOX_WOOD = BLOCKS.register("sandbox_wood",
            () -> new SandboxLog(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    .setId(BLOCKS.key("sandbox_wood"))
            ));

    public static final RegistryObject<UntintedParticleLeavesBlock> SANDBOX_LEAVES = BLOCKS.register("sandbox_leaves",
            () -> new UntintedParticleLeavesBlock(0.0F, ParticleTypes.PALE_OAK_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(), BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
                    .setId(BLOCKS.key("sandbox_leaves"))
            ));

    public static final RegistryObject<Totem> TOTEM = BLOCKS.register("totem",
            () -> new Totem(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)
                    .setId(BLOCKS.key("totem"))
            ));

    public static void register(BusGroup eventBus) {
        BLOCKS.register(eventBus);
    }
}
