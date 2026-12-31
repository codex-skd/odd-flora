package com.skd.oddflora.block.entity.client;

import com.skd.oddflora.block.entity.custom.FlytrapEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

import static com.skd.oddflora.OddFlora.MOD_ID;

public class FlytrapModel extends GeoModel<FlytrapEntity> {
    @Override
    public ResourceLocation getModelResource(FlytrapEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "geo/flytrap.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(FlytrapEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/block/flytrap.png");
    }

    @Override
    public ResourceLocation getAnimationResource(FlytrapEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "animations/flytrap.animation.json");
    }
}
