package com.skd.oddflora.entity.client;

import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.GeoEntityRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import com.skd.oddflora.entity.custom.MandrakeEntity;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class MandrakeRenderer extends GeoEntityRenderer<MandrakeEntity, MandrakeRenderer.MandrakeRenderState> {
    public MandrakeRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new MandrakeModel());
    }

    @Override
    public MandrakeRenderer.MandrakeRenderState createRenderState(MandrakeEntity animatable, Void other) {
        return new MandrakeRenderer.MandrakeRenderState();
    }

    public static class MandrakeRenderState extends LivingEntityRenderState implements GeoRenderState {
        private final Map<DataTicket<?>, Object> geckolibData = new HashMap<>();

        @Override
        public Map<DataTicket<?>, Object> getDataMap() {
            return this.geckolibData;
        }

        // GeckoLib's mixin on the vanilla render state writes to a map of its own, so writes and
        // lookups have to be redirected to the map that getDataMap() returns.
        @Override
        public <D> void addGeckolibData(DataTicket<D> dataTicket, D data) {
            this.geckolibData.put(dataTicket, data);
        }

        @Override
        public boolean hasGeckolibData(DataTicket<?> dataTicket) {
            return this.geckolibData.containsKey(dataTicket);
        }
    }
}
