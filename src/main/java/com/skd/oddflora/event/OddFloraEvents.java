package com.skd.oddflora.event;

import com.skd.oddflora.entity.custom.MandrakeEntity;
import com.skd.oddflora.registry.OddFloraBlocks;
import com.skd.oddflora.registry.OddFloraEntities;
import com.skd.oddflora.registry.OddFloraItems;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.state.BlockState;

public class OddFloraEvents {
    public static void register() {
        FabricDefaultAttributeRegistry.register(OddFloraEntities.MANDRAKE_ENTITY, MandrakeEntity.setAttributes());

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
            entries.accept(OddFloraItems.FLYTRAP_ITEM);
            entries.accept(OddFloraItems.MANDRAKE_ROOT_ITEM);
            entries.accept(OddFloraItems.PITCHER_PLANT_ITEM);
            entries.accept(OddFloraItems.STINKY_FLOWER_ITEM);
            entries.accept(OddFloraItems.SUNDEW_ITEM);
            entries.accept(OddFloraItems.GIANT_LILY_ITEM);
            entries.accept(OddFloraItems.SEED_BOMB_ITEM);
            entries.accept(OddFloraItems.SANDBOX_SAPLING_ITEM);
            entries.accept(OddFloraItems.SANDBOX_LOG_ITEM);
            entries.accept(OddFloraItems.SANDBOX_WOOD_ITEM);
            entries.accept(OddFloraItems.SANDBOX_LEAVES_ITEM);
            entries.accept(OddFloraItems.TOTEM_ITEM);
        });

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
            entries.accept(OddFloraItems.SANDBOX_LOG_ITEM);
            entries.accept(OddFloraItems.SANDBOX_WOOD_ITEM);
            entries.accept(OddFloraItems.TOTEM_ITEM);
        });

        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
            if (!(level instanceof ServerLevel serverLevel)) {
                return;
            }
            if (state.is(OddFloraBlocks.MANDRAKE_ROOT)) {
                MandrakeEntity mandrakeEntity = OddFloraEntities.MANDRAKE_ENTITY.create(serverLevel);
                if (mandrakeEntity != null) {
                    mandrakeEntity.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0.0F, 0.0F);
                    serverLevel.addFreshEntity(mandrakeEntity);
                }
            }
        });
    }
}
