package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class OddFloraCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, OddFlora.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ODD_FLORA_TAB = CREATIVE_TABS.register("odd_flora",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + OddFlora.MOD_ID))
                    .icon(() -> new ItemStack(OddFloraItems.FLYTRAP_ITEM.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(OddFloraItems.FLYTRAP_ITEM.get());
                        output.accept(OddFloraItems.MANDRAKE_ROOT_ITEM.get());
                        output.accept(OddFloraItems.PITCHER_PLANT_ITEM.get());
                        output.accept(OddFloraItems.STINKY_FLOWER_ITEM.get());
                        output.accept(OddFloraItems.SUNDEW_ITEM.get());
                        output.accept(OddFloraItems.GIANT_LILY_ITEM.get());
                        output.accept(OddFloraItems.SEED_BOMB_ITEM.get());
                        output.accept(OddFloraItems.SANDBOX_SAPLING_ITEM.get());
                        output.accept(OddFloraItems.SANDBOX_LOG_ITEM.get());
                        output.accept(OddFloraItems.SANDBOX_WOOD_ITEM.get());
                        output.accept(OddFloraItems.SANDBOX_LEAVES_ITEM.get());
                        output.accept(OddFloraItems.TOTEM_ITEM.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
    }
}
