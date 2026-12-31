package com.skd.oddflora.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.skd.oddflora.block.custom.SeedBomb;
import com.skd.oddflora.entity.custom.PrimedSeedBomb;
import com.skd.oddflora.registry.OddFloraBlocks;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;

public class PrimedSeedBombRenderer extends EntityRenderer<PrimedSeedBomb, PrimedSeedBombRenderer.PrimedSeedBombRenderState> {
    public static final BlockDisplayContext BLOCK_DISPLAY_CONTEXT = BlockDisplayContext.create();
    private final BlockModelResolver blockModelResolver;

    public PrimedSeedBombRenderer(EntityRendererProvider.Context pContext) {
        super(pContext);
        this.shadowRadius = 0.5F;
        this.blockModelResolver = pContext.getBlockModelResolver();
    }

    public void submit(PrimedSeedBombRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.translate(0.0F, 0.5F, 0.0F);
        float fuse = state.fuseRemainingInTicks;
        if (state.fuseRemainingInTicks < 10.0F) {
            float f = 1.0F - state.fuseRemainingInTicks / 10.0F;
            f = Mth.clamp(f, 0.0F, 1.0F);
            f *= f;
            f *= f;
            float f1 = 1.0F + f * 0.3F;
            poseStack.scale(f1, f1, f1);
        }

        poseStack.mulPose(Axis.YP.rotationDegrees(-90.0F));
        poseStack.translate(-0.5F, -0.5F, 0.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
        if (!state.blockState.isEmpty()) {
            submitWhiteSolidBlock(
                    state.blockState, poseStack, submitNodeCollector, state.lightCoords, (int) fuse / 5 % 2 == 0, state.outlineColor
            );
        }

        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    public static void submitWhiteSolidBlock(
            BlockModelRenderState blockModel, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, boolean whiteOverlay, int outlineColor
    ) {
        int i;
        if (whiteOverlay) {
            i = OverlayTexture.pack(OverlayTexture.u(0.1F), 10);
        } else {
            i = OverlayTexture.NO_OVERLAY;
        }

        blockModel.submit(poseStack, submitNodeCollector, lightCoords, i, outlineColor);
    }

    public PrimedSeedBombRenderState createRenderState() {
        return new PrimedSeedBombRenderState();
    }

    public void extractRenderState(PrimedSeedBomb entity, PrimedSeedBombRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.fuseRemainingInTicks = entity.getFuse() - partialTicks + 1.0F;
        this.blockModelResolver.update(
                state.blockState,
                OddFloraBlocks.SEED_BOMB.get().defaultBlockState().setValue(SeedBomb.AGE, 3),
                BLOCK_DISPLAY_CONTEXT
        );
    }

    public static class PrimedSeedBombRenderState extends EntityRenderState {
        public float fuseRemainingInTicks;
        public final BlockModelRenderState blockState = new BlockModelRenderState();
    }
}
