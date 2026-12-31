package com.skd.oddflora.registry;

import com.skd.oddflora.OddFlora;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class OddFloraTags {
    public static class Items {
        public static final TagKey<Item> PITCHER_PLANT_FOOD = tag("pitcher_plant_food");
        public static final TagKey<Item> SNIFFER_PLANTS = tag("sniffer_plants");

        private static TagKey<Item> tag(String name) {
            return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, name));
        }
    }
}
