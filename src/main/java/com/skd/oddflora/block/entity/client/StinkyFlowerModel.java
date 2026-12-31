package com.skd.oddflora.block.entity.client;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import com.skd.oddflora.block.entity.custom.StinkyFlowerEntity;
import net.minecraft.resources.Identifier;

import static com.skd.oddflora.OddFlora.MOD_ID;

public class StinkyFlowerModel extends GeoModel<StinkyFlowerEntity> {
    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "stinky_flower");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "textures/block/stinky_flower.png");
    }

    @Override
    public Identifier getAnimationResource(StinkyFlowerEntity animatable) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "stinky_flower");
    }
}
