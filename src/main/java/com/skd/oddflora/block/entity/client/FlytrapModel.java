package com.skd.oddflora.block.entity.client;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import com.skd.oddflora.block.entity.custom.FlytrapEntity;
import net.minecraft.resources.Identifier;

import static com.skd.oddflora.OddFlora.MOD_ID;

public class FlytrapModel extends GeoModel<FlytrapEntity> {
    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "flytrap");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "textures/block/flytrap.png");
    }

    @Override
    public Identifier getAnimationResource(FlytrapEntity animatable) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "flytrap");
    }
}
