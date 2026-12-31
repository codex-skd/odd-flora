package com.skd.oddflora.block.entity.client;

import com.skd.oddflora.block.entity.custom.SundewEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

import static com.skd.oddflora.OddFlora.MOD_ID;

public class SundewModel extends GeoModel<SundewEntity> {
    @Override
    public ResourceLocation getModelResource(SundewEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "geo/sundew.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(SundewEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/block/sundew.png");
    }

    @Override
    public ResourceLocation getAnimationResource(SundewEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "animations/sundew.animation.json");
    }
}
