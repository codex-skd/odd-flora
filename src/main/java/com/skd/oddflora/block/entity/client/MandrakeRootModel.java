package com.skd.oddflora.block.entity.client;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import com.skd.oddflora.block.entity.custom.MandrakeRootEntity;
import net.minecraft.resources.Identifier;

import static com.skd.oddflora.OddFlora.MOD_ID;

public class MandrakeRootModel extends GeoModel<MandrakeRootEntity> {
    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "mandrake_root");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "textures/block/mandrake_root_sleeping.png");
    }

    @Override
    public Identifier getAnimationResource(MandrakeRootEntity animatable) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "mandrake_root");
    }
}
