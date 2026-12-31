package com.skd.oddflora.block.entity.client;

import com.geckolib.constant.dataticket.DataTicket;
import com.geckolib.renderer.GeoBlockRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import com.geckolib.renderer.base.RenderPassInfo;
import com.skd.oddflora.block.entity.custom.SundewEntity;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.phys.Vec3;

public class SundewRenderer extends GeoBlockRenderer<SundewEntity, SundewRenderer.State> {
    private static final DataTicket<Vec3> RENDER_OFFSET = DataTicket.create("odd_flora:block_render_offset", Vec3.class);

    public SundewRenderer(BlockEntityRendererProvider.Context context) {
        super(context, new SundewModel());
    }

    @Override
    public SundewRenderer.State createRenderState() {
        return new SundewRenderer.State();
    }

    @Override
    public void addRenderData(SundewEntity animatable, Void other, SundewRenderer.State renderState, float partialTick) {
        super.addRenderData(animatable, other, renderState, partialTick);
        if (animatable.getLevel() != null) {
            renderState.addGeckolibData(RENDER_OFFSET, animatable.getBlockState().getOffset(animatable.getBlockPos()));
        }
    }

    @Override
    public void adjustRenderPose(RenderPassInfo<SundewRenderer.State> renderPass) {
        Vec3 vec3 = renderPass.getGeckolibData(RENDER_OFFSET);
        if (vec3 != null) {
            renderPass.poseStack().translate(vec3.x, vec3.y, vec3.z);
        }
        super.adjustRenderPose(renderPass);
    }

    public static class State extends BlockEntityRenderState implements GeoRenderState {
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
