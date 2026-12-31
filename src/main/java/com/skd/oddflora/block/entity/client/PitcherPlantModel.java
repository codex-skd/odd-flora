package com.skd.oddflora.block.entity.client;

import com.skd.oddflora.block.custom.PitcherPlant;
import com.skd.oddflora.block.entity.custom.PitcherPlantEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

import static com.skd.oddflora.OddFlora.MOD_ID;

public class PitcherPlantModel extends GeoModel<PitcherPlantEntity> {
    @Override
    public ResourceLocation getModelResource(PitcherPlantEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "geo/pitcher_plant.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(PitcherPlantEntity animatable) {
        return animatable.getBlockState().getValue(PitcherPlant.HUNGRY)
                ? ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/block/pitcher_plant.png")
                : ResourceLocation.fromNamespaceAndPath(MOD_ID, "textures/block/pitcher_plant_empty.png");
    }

    @Override
    public ResourceLocation getAnimationResource(PitcherPlantEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, "animations/pitcher_plant.animation.json");
    }
}
