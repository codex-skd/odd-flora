package com.skd.oddflora.event;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.entity.custom.MandrakeEntity;
import com.skd.oddflora.registry.OddFloraBlocks;
import com.skd.oddflora.registry.OddFloraEntities;
import com.skd.oddflora.registry.OddFloraItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

public class OddFloraEvents {
    @Mod.EventBusSubscriber(modid = OddFlora.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModBusEvents {
        @SubscribeEvent
        public static void entityAttributeEvent(EntityAttributeCreationEvent event) {
            event.put(OddFloraEntities.MANDRAKE_ENTITY.get(), MandrakeEntity.setAttributes());
        }

        @SubscribeEvent
        public static void buildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
            if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
                event.accept(OddFloraItems.FLYTRAP_ITEM);
                event.accept(OddFloraItems.MANDRAKE_ROOT_ITEM);
                event.accept(OddFloraItems.PITCHER_PLANT_ITEM);
                event.accept(OddFloraItems.STINKY_FLOWER_ITEM);
                event.accept(OddFloraItems.SUNDEW_ITEM);
                event.accept(OddFloraItems.GIANT_LILY_ITEM);
                event.accept(OddFloraItems.SEED_BOMB_ITEM);
                event.accept(OddFloraItems.SANDBOX_SAPLING_ITEM);
                event.accept(OddFloraItems.SANDBOX_LOG_ITEM);
                event.accept(OddFloraItems.SANDBOX_WOOD_ITEM);
                event.accept(OddFloraItems.SANDBOX_LEAVES_ITEM);
                event.accept(OddFloraItems.TOTEM_ITEM);
            }

            if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
                event.accept(OddFloraItems.SANDBOX_LOG_ITEM);
                event.accept(OddFloraItems.SANDBOX_WOOD_ITEM);
                event.accept(OddFloraItems.TOTEM_ITEM);
            }
        }
    }

    @Mod.EventBusSubscriber(modid = OddFlora.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
    public static class ForgeBusEvents {
        @SubscribeEvent
        public static void blockBreakEvent(BlockEvent.BreakEvent event) {
            var pPos = event.getPos();
            if (!(event.getLevel() instanceof ServerLevel pLevel)) {
                return;
            }
            BlockState pState = pLevel.getBlockState(pPos);
            if (pState.is(OddFloraBlocks.MANDRAKE_ROOT.get())) {
                MandrakeEntity mandrakeEntity = OddFloraEntities.MANDRAKE_ENTITY.get().create(pLevel);
                if (mandrakeEntity != null) {
                    mandrakeEntity.moveTo(pPos.getX() + 0.5, pPos.getY(), pPos.getZ() + 0.5, 0.0F, 0.0F);
                    pLevel.addFreshEntity(mandrakeEntity);
                }
            }
        }
    }
}
