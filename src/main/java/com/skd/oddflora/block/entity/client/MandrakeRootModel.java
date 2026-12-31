package com.skd.oddflora.block.entity.client;

import com.skd.oddflora.block.entity.custom.MandrakeRootEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

import static com.skd.oddflora.OddFlora.MOD_ID;

public class MandrakeRootModel extends GeoModel<MandrakeRootEntity> {
    @Override
    public ResourceLocation getModelResource(MandrakeRootEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "geo/mandrake_root.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(MandrakeRootEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/block/mandrake_root_sleeping.png");
    }

    @Override
    public ResourceLocation getAnimationResource(MandrakeRootEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "animations/mandrake_root.animation.json");
    }
}
