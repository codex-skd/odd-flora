package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class OddFloraCreativeTabs {
    public static final CreativeModeTab ODD_FLORA_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "odd_flora"), FabricCreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + OddFlora.MOD_ID))
                    .icon(() -> new ItemStack(OddFloraItems.FLYTRAP_ITEM))
                    .displayItems((parameters, output) -> {
                        output.accept(OddFloraItems.FLYTRAP_ITEM);
                        output.accept(OddFloraItems.MANDRAKE_ROOT_ITEM);
                        output.accept(OddFloraItems.PITCHER_PLANT_ITEM);
                        output.accept(OddFloraItems.STINKY_FLOWER_ITEM);
                        output.accept(OddFloraItems.SUNDEW_ITEM);
                        output.accept(OddFloraItems.GIANT_LILY_ITEM);
                        output.accept(OddFloraItems.SEED_BOMB_ITEM);
                        output.accept(OddFloraItems.SANDBOX_SAPLING_ITEM);
                        output.accept(OddFloraItems.SANDBOX_LOG_ITEM);
                        output.accept(OddFloraItems.SANDBOX_WOOD_ITEM);
                        output.accept(OddFloraItems.SANDBOX_LEAVES_ITEM);
                        output.accept(OddFloraItems.TOTEM_ITEM);
                    })
                    .build());

    public static void register() {
    }
}
