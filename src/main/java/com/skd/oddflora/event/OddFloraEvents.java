package com.skd.oddflora.event;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.entity.custom.MandrakeEntity;
import com.skd.oddflora.registry.OddFloraBlocks;
import com.skd.oddflora.registry.OddFloraEntities;
import com.skd.oddflora.registry.OddFloraItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

public class OddFloraEvents {
    @EventBusSubscriber(modid = OddFlora.MOD_ID)
    public static class ModBusEvents {
        @SubscribeEvent
        public static void entityAttributeEvent(EntityAttributeCreationEvent event) {
            event.put(OddFloraEntities.MANDRAKE_ENTITY.get(), MandrakeEntity.setAttributes());
        }

        @SubscribeEvent
        public static void buildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
            if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
                event.accept(OddFloraItems.FLYTRAP_ITEM.get());
                event.accept(OddFloraItems.MANDRAKE_ROOT_ITEM.get());
                event.accept(OddFloraItems.PITCHER_PLANT_ITEM.get());
                event.accept(OddFloraItems.STINKY_FLOWER_ITEM.get());
                event.accept(OddFloraItems.SUNDEW_ITEM.get());
                event.accept(OddFloraItems.GIANT_LILY_ITEM.get());
                event.accept(OddFloraItems.SEED_BOMB_ITEM.get());
                event.accept(OddFloraItems.SANDBOX_SAPLING_ITEM.get());
                event.accept(OddFloraItems.SANDBOX_LOG_ITEM.get());
                event.accept(OddFloraItems.SANDBOX_WOOD_ITEM.get());
                event.accept(OddFloraItems.SANDBOX_LEAVES_ITEM.get());
                event.accept(OddFloraItems.TOTEM_ITEM.get());
            }

            if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
                event.accept(OddFloraItems.SANDBOX_LOG_ITEM.get());
                event.accept(OddFloraItems.SANDBOX_WOOD_ITEM.get());
                event.accept(OddFloraItems.TOTEM_ITEM.get());
            }
        }
    }

    @EventBusSubscriber(modid = OddFlora.MOD_ID)
    public static class GameBusEvents {
        @SubscribeEvent
        public static boolean rightClickBlock(PlayerInteractEvent.RightClickBlock event) {
            InteractionResult result = AxeCarving.carve(event.getEntity(), event.getLevel(), event.getHand(), event.getHitVec());
            if (!result.consumesAction()) {
                return false;
            }
            event.setCancellationResult(result);
            return true;
        }

        @SubscribeEvent
        public static void blockBreakEvent(BlockEvent.BreakEvent event) {
            var pPos = event.getPos();
            if (!(event.getLevel() instanceof ServerLevel pLevel)) {
                return;
            }
            BlockState pState = pLevel.getBlockState(pPos);
            if (pState.is(OddFloraBlocks.MANDRAKE_ROOT.get())) {
                MandrakeEntity mandrakeEntity = OddFloraEntities.MANDRAKE_ENTITY.get().create(pLevel, EntitySpawnReason.TRIGGERED);
                if (mandrakeEntity != null) {
                    mandrakeEntity.snapTo(pPos.getX() + 0.5, pPos.getY(), pPos.getZ() + 0.5, 0.0F, 0.0F);
                    pLevel.addFreshEntity(mandrakeEntity);
                }
            }
        }
    }
}
