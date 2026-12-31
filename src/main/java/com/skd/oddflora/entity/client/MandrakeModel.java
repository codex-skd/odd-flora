package com.skd.oddflora.entity.client;

import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import com.skd.oddflora.OddFlora;
import com.skd.oddflora.entity.custom.MandrakeEntity;
import net.minecraft.resources.Identifier;

public class MandrakeModel extends GeoModel<MandrakeEntity> {
    public static final DataTicket<Boolean> CRYING = DataTicket.create("odd_flora:mandrake_crying", Boolean.class);

    @Override
    public void addAdditionalStateData(MandrakeEntity animatable, Object other, GeoRenderState renderState) {
        super.addAdditionalStateData(animatable, other, renderState);
        renderState.addGeckolibData(CRYING, animatable.getEntityData().get(MandrakeEntity.CRYING));
    }

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "mandrake");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return renderState.getGeckolibData(CRYING)
                ? Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "textures/block/mandrake_root_sleeping.png")
                : Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "textures/block/mandrake_root.png");
    }

    @Override
    public Identifier getAnimationResource(MandrakeEntity animatable) {
        return Identifier.fromNamespaceAndPath(OddFlora.MOD_ID, "mandrake");
    }
}
