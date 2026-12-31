package com.skd.oddflora.entity.client;

import com.skd.oddflora.OddFlora;
import com.skd.oddflora.entity.custom.MandrakeEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MandrakeModel extends GeoModel<MandrakeEntity> {
    @Override
    public ResourceLocation getModelResource(MandrakeEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "geo/mandrake.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(MandrakeEntity animatable) {
        return animatable.getEntityData().get(MandrakeEntity.CRYING)
                ? ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "textures/block/mandrake_root_sleeping.png")
                : ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "textures/block/mandrake_root.png");
    }

    @Override
    public ResourceLocation getAnimationResource(MandrakeEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(OddFlora.MOD_ID, "animations/mandrake.animation.json");
    }
}
