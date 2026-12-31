package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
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
import com.skd.oddflora.block.custom.Totem;
import com.skd.oddflora.worldgen.tree.SandboxTreeGrower;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class OddFloraBlocks {
    public static final MandrakeRoot MANDRAKE_ROOT = register("mandrake_root", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED),
            MandrakeRoot::new
    );

    public static final Flytrap FLYTRAP = register("flytrap", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED),
            Flytrap::new
    );

    public static final GiantLily GIANT_LILY = register("giant_lily", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED),
            GiantLily::new
    );

    public static final GiantLilyCorner GIANT_LILY_CORNER = register("giant_lily_corner", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED),
            GiantLilyCorner::new
    );

    public static final GiantLilyEdge GIANT_LILY_EDGE = register("giant_lily_edge", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED),
            GiantLilyEdge::new
    );

    public static final PitcherPlant PITCHER_PLANT = register("pitcher_plant", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED),
            PitcherPlant::new
    );

    public static final Sundew SUNDEW = register("sundew", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .speedFactor(0.5F)
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED),
            Sundew::new
    );

    public static final SeedBomb SEED_BOMB = register("seed_bomb", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.LODESTONE)
                    .pushReaction(PushReaction.POPPED),
            SeedBomb::new
    );

    public static final StinkyFlower STINKY_FLOWER = register("stinky_flower", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.POPPED),
            StinkyFlower::new
    );

    public static final Stem STEM = register("stem", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.MUDDY_MANGROVE_ROOTS)
                    .pushReaction(PushReaction.POPPED),
            Stem::new
    );

    public static final Thorn THORN = register("thorn", BlockBehaviour.Properties.of(), properties -> properties
                    .mapColor(MapColor.PLANT)
                    .noCollision()
                    .instabreak()
                    .replaceable()
                    .sound(SoundType.LODESTONE)
                    .pushReaction(PushReaction.POPPED),
            Thorn::new
    );

    public static final SaplingBlock SANDBOX_SAPLING = register("sandbox_sapling",
            BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_SAPLING),
            properties -> properties,
            properties -> new SaplingBlock(SandboxTreeGrower.GROWER, properties)
    );

    public static final SandboxLog SANDBOX_LOG = register("sandbox_log",
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG),
            properties -> properties,
            SandboxLog::new
    );

    public static final SandboxLog SANDBOX_WOOD = register("sandbox_wood",
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG),
            properties -> properties,
            SandboxLog::new
    );

    public static final UntintedParticleLeavesBlock SANDBOX_LEAVES = register("sandbox_leaves",
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES),
            properties -> properties,
            properties -> new UntintedParticleLeavesBlock(0.0F, ParticleTypes.PALE_OAK_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(), properties)
    );

    public static final Totem TOTEM = register("totem",
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG),
            properties -> properties,
            Totem::new
    );

    private static <T extends Block> T register(
            String name,
            BlockBehaviour.Properties baseProperties,
            UnaryOperator<BlockBehaviour.Properties> configure,
            Function<BlockBehaviour.Properties, T> factory
    ) {
        Identifier id = Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, name);
        BlockBehaviour.Properties properties = baseProperties.setId(ResourceKey.create(Registries.BLOCK, id));
        return Registry.register(BuiltInRegistries.BLOCK, id, factory.apply(configure.apply(properties)));
    }

    public static void register() {
    }
}
