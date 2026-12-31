package com.skd.oddflora;

import com.mojang.logging.LogUtils;
import com.skd.oddflora.config.OddFloraConfig;
import com.skd.oddflora.loot.SnifferPlantsLoot;
import com.skd.oddflora.registry.OddFloraBlockEntities;
import com.skd.oddflora.registry.OddFloraBlocks;
import com.skd.oddflora.registry.OddFloraCreativeTabs;
import com.skd.oddflora.registry.OddFloraEntities;
import com.skd.oddflora.registry.OddFloraItems;
import com.skd.oddflora.registry.OddFloraParticles;
import com.skd.oddflora.registry.OddFloraSounds;
import com.skd.oddflora.event.OddFloraEvents;
import com.skd.oddflora.worldgen.OddFloraBiomeModifiers;
import com.skd.oddflora.worldgen.OddFloraFeatures;
import com.skd.oddflora.worldgen.OddFloraPlacementModifiers;
import com.skd.oddflora.worldgen.tree.OddFloraFoliagePlacers;
import com.skd.oddflora.worldgen.tree.OddFloraTrunkPlacers;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.FuelValueEvents;
import org.slf4j.Logger;

/**
 * Unofficial port of Broglis Plants 1.1 (Forge 1.20.1, MIT, by Brogli) to Fabric 26.1.2.
 */
public class OddFlora implements ModInitializer {
    public static final String MOD_ID = "odd_flora";
    public static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        OddFloraBlocks.register();
        OddFloraBlockEntities.register();
        OddFloraEntities.register();
        OddFloraItems.register();
        OddFloraCreativeTabs.register();
        OddFloraParticles.register();
        OddFloraSounds.register();
        OddFloraFeatures.register();
        OddFloraFoliagePlacers.register();
        OddFloraPlacementModifiers.register();
        OddFloraTrunkPlacers.register();

        OddFloraEvents.register();
        OddFloraBiomeModifiers.register();

        FlammableBlockRegistry flammableRegistry = FlammableBlockRegistry.getDefaultInstance();
        flammableRegistry.add(OddFloraBlocks.SANDBOX_LOG, 5, 5);
        flammableRegistry.add(OddFloraBlocks.SANDBOX_WOOD, 5, 5);
        flammableRegistry.add(OddFloraBlocks.TOTEM, 5, 5);

        FuelValueEvents.BUILD.register((builder, context) -> {
            builder.add(OddFloraItems.SANDBOX_SAPLING_ITEM, OddFloraItems.SANDBOX_SAPLING_ITEM.getBurnTime());
            builder.add(OddFloraItems.SANDBOX_LOG_ITEM, OddFloraItems.SANDBOX_LOG_ITEM.getBurnTime());
            builder.add(OddFloraItems.SANDBOX_WOOD_ITEM, OddFloraItems.SANDBOX_WOOD_ITEM.getBurnTime());
            builder.add(OddFloraItems.TOTEM_ITEM, OddFloraItems.TOTEM_ITEM.getBurnTime());
        });

        OddFloraConfig.load();
        SnifferPlantsLoot.register();

        LOGGER.info("Odd Flora is loading");
    }
}
