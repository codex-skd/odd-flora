package com.skd.oddflora.block.entity.client;

import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import com.skd.oddflora.block.custom.PitcherPlant;
import com.skd.oddflora.block.entity.custom.PitcherPlantEntity;
import net.minecraft.resources.Identifier;

import static com.skd.oddflora.OddFlora.MOD_ID;

public class PitcherPlantModel extends GeoModel<PitcherPlantEntity> {
    public static final DataTicket<Boolean> HUNGRY = DataTicket.create("odd_flora:pitcher_plant_hungry", Boolean.class);

    @Override
    public void addAdditionalStateData(PitcherPlantEntity animatable, Object other, GeoRenderState renderState) {
        super.addAdditionalStateData(animatable, other, renderState);
        renderState.addGeckolibData(HUNGRY, animatable.getBlockState().getValue(PitcherPlant.HUNGRY));
    }

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "pitcher_plant");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return renderState.getGeckolibData(HUNGRY)
                ? Identifier.fromNamespaceAndPath(MOD_ID, "textures/block/pitcher_plant.png")
                : Identifier.fromNamespaceAndPath(MOD_ID, "textures/block/pitcher_plant_empty.png");
    }

    @Override
    public Identifier getAnimationResource(PitcherPlantEntity animatable) {
        return Identifier.fromNamespaceAndPath(MOD_ID, "pitcher_plant");
    }
}
