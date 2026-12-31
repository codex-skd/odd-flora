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
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * Unofficial port of Broglis Plants 1.1 (Forge 1.20.1, MIT, by Brogli) to Forge 26.1.2.
 */
@Mod(OddFlora.MOD_ID)
public class OddFlora {
    public static final String MOD_ID = "odd_flora";
    public static final Logger LOGGER = LogUtils.getLogger();

    public OddFlora(FMLJavaModLoadingContext context) {
        BusGroup modBus = context.getModBusGroup();
        OddFloraBlocks.BLOCKS.register(modBus);
        OddFloraBlockEntities.BLOCK_ENTITIES.register(modBus);
        OddFloraEntities.ENTITY_TYPES.register(modBus);
        OddFloraItems.ITEMS.register(modBus);
        OddFloraCreativeTabs.CREATIVE_TABS.register(modBus);
        OddFloraParticles.PARTICLE_TYPES.register(modBus);
        OddFloraSounds.SOUND_EVENTS.register(modBus);
        OddFloraFeatures.FEATURES.register(modBus);
        OddFloraFoliagePlacers.FOLIAGE_PLACERS.register(modBus);
        OddFloraPlacementModifiers.PLACEMENT_MODIFIER_TYPES.register(modBus);
        OddFloraTrunkPlacers.TRUNK_PLACERS.register(modBus);
        OddFloraLootModifiers.LOOT_MODIFIERS.register(modBus);

        context.registerConfig(ModConfig.Type.COMMON, OddFloraConfig.SPEC);

        LOGGER.info("Odd Flora is loading");
    }
}
