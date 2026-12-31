package com.skd.oddflora.block.entity.client;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import com.skd.oddflora.block.entity.custom.SundewEntity;
import net.minecraft.resources.Identifier;

import static com.skd.oddflora.OddFlora.MOD_ID;

public class SundewModel extends GeoModel<SundewEntity> {
    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "sundew");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "textures/block/sundew.png");
    }

    @Override
    public Identifier getAnimationResource(SundewEntity animatable) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "sundew");
    }
}
