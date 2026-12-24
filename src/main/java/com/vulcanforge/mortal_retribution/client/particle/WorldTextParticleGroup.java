package com.vulcanforge.mortal_retribution.client.particle;

import net.minecraft.client.Camera;
import net.minecraft.client.gui.Font;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.ParticleGroupRenderState;

import java.util.List;

public class WorldTextParticleGroup extends ParticleGroup<WorldTextParticle> {

    public WorldTextParticleGroup(ParticleEngine engine) {
        super(engine);
    }

    @Override
    public ParticleGroupRenderState extractRenderState(Frustum frustum, Camera camera, float partialTicks) {
        return new State(this.particles.stream().map(p -> p.extract(camera, partialTicks)).toList());
    }

    private record State(List<WorldTextParticle.State> letters) implements ParticleGroupRenderState {
        @Override
        public void submit(SubmitNodeCollector collector, CameraRenderState camera) {
            for (WorldTextParticle.State state : this.letters) {
                collector.submitText(state.pose(), state.x(), 0, state.text(), true, Font.DisplayMode.NORMAL,
                        state.light(), state.color(), 0, 0);
            }
        }
    }
}
