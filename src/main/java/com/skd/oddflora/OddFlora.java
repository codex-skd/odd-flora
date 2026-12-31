package com.skd.oddflora;

import com.mojang.logging.LogUtils;
import com.skd.oddflora.config.OddFloraConfig;
import com.skd.oddflora.registry.OddFloraBlockEntities;
import com.skd.oddflora.registry.OddFloraBlocks;
import com.skd.oddflora.registry.OddFloraCreativeTabs;
import com.skd.oddflora.registry.OddFloraEntities;
import com.skd.oddflora.registry.OddFloraItems;
import com.skd.oddflora.registry.OddFloraLootModifiers;
import com.skd.oddflora.registry.OddFloraParticles;
import com.skd.oddflora.registry.OddFloraSounds;
import com.skd.oddflora.worldgen.OddFloraFeatures;
import com.skd.oddflora.worldgen.OddFloraPlacementModifiers;
import com.skd.oddflora.worldgen.tree.OddFloraFoliagePlacers;
import com.skd.oddflora.worldgen.tree.OddFloraTrunkPlacers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * Unofficial port of Broglis Plants 1.1 (Forge 1.20.1, MIT, by Brogli) to Forge 1.21.1.
 */
@Mod(OddFlora.MOD_ID)
public class OddFlora {
    public static final String MOD_ID = "odd_flora";
    public static final Logger LOGGER = LogUtils.getLogger();

    public OddFlora() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        OddFloraBlocks.BLOCKS.register(bus);
        OddFloraBlockEntities.BLOCK_ENTITIES.register(bus);
        OddFloraEntities.ENTITY_TYPES.register(bus);
        OddFloraItems.ITEMS.register(bus);
        OddFloraCreativeTabs.CREATIVE_TABS.register(bus);
        OddFloraParticles.PARTICLE_TYPES.register(bus);
        OddFloraSounds.SOUND_EVENTS.register(bus);
        OddFloraFeatures.FEATURES.register(bus);
        OddFloraFoliagePlacers.FOLIAGE_PLACERS.register(bus);
        OddFloraPlacementModifiers.PLACEMENT_MODIFIER_TYPES.register(bus);
        OddFloraTrunkPlacers.TRUNK_PLACERS.register(bus);
        OddFloraLootModifiers.LOOT_MODIFIERS.register(bus);

        FMLJavaModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, OddFloraConfig.SPEC);

        LOGGER.info("Odd Flora is loading");
    }
}
