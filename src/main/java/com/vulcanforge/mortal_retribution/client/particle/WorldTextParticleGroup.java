package com.vulcanforge.mortal_retribution.client.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.vulcanforge.mortal_retribution.MortalRetributionClient;
import net.minecraft.client.Camera;
import net.minecraft.client.gui.Font;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.ParticleGroupRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;

import java.util.ArrayList;
import java.util.List;

public class WorldTextParticleGroup extends ParticleGroup<WorldTextParticle> {

    public WorldTextParticleGroup(ParticleEngine engine) {
        super(engine);
    }

    @Override
    public ParticleGroupRenderState extractRenderState(Frustum frustum, Camera camera, float partialTicks) {
        List<WorldTextParticle.State> list = new ArrayList<>();
        for (WorldTextParticle p : this.particles) {
            WorldTextParticle.State extract = p.extract(camera, partialTicks);
            list.add(extract);
        }
        return new State(list);
    }

    private record State(List<WorldTextParticle.State> letters) implements ParticleGroupRenderState {
        @Override
        public void submit(SubmitNodeCollector collector, CameraRenderState camera) {
            for (WorldTextParticle.State state : this.letters) {
                if (state.sprite() != null) {
                    collector.submitCustomGeometry(state.poseStack2(), RenderTypes.entityCutout(MortalRetributionClient.DAMAGE_ICON_ATLAS_PNG),
                            (pose, buffer) -> {

                        float xOffset = -.5f;
                        float yOffset = -.5f;

                        vertex(buffer,pose,state.light(),0+xOffset,0+yOffset,state.sprite().getU0(),state.sprite().getV1());
                                vertex(buffer,pose,state.light(),1+xOffset,0+yOffset,state.sprite().getU1(),state.sprite().getV1());
                                vertex(buffer,pose,state.light(),1+xOffset,1+yOffset,state.sprite().getU1(),state.sprite().getV0());
                                vertex(buffer,pose,state.light(),0+xOffset,1+yOffset,state.sprite().getU0(),state.sprite().getV0());
                    });
                    collector.submitText(state.pose(), state.x(), 0, state.text(), true, Font.DisplayMode.NORMAL,
                            state.light(), state.color(), 0, 0);
                }
            }
        }

        private static void vertex(VertexConsumer builder, PoseStack.Pose pose, int lightCoords, float x, float y, float u,float v) {
            builder.addVertex(pose, x - 0.5F, y - 0.25F, 0.0F)
                    .setColor(-1)
                    .setUv(u, v)
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(lightCoords)
                    .setNormal(pose, 0.0F, 1.0F, 0.0F);
        }
    }
}
