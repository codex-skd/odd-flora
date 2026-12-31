package com.skd.oddflora.block.entity.client;

import com.skd.oddflora.block.entity.custom.StinkyFlowerEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

import static com.skd.oddflora.OddFlora.MOD_ID;

public class StinkyFlowerModel extends GeoModel<StinkyFlowerEntity> {
    @Override
    public ResourceLocation getModelResource(StinkyFlowerEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "geo/stinky_flower.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(StinkyFlowerEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/block/stinky_flower.png");
    }

    @Override
    public ResourceLocation getAnimationResource(StinkyFlowerEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "animations/stinky_flower.animation.json");
    }
}
