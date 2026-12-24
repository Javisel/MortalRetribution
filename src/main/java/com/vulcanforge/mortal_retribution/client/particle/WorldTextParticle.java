package com.vulcanforge.mortal_retribution.client.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.particles.WorldTextParticleOptions;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

public class WorldTextParticle extends Particle {

    public static final ParticleRenderType GROUP = new ParticleRenderType(MortalRetribution.MODID + ":world_text");

    private final Component component;



    public WorldTextParticle(ClientLevel level, double x, double y, double z, double xa, double ya, double za,WorldTextParticleOptions options) {
        super(level, x, y, z, xa, ya, za);
        component = options.getComponent();
        lifetime=100;
    }

    @Override
    public ParticleRenderType getGroup() {
        return GROUP;
    }

    public State extract(Camera camera, float partialTicks) {
        PoseStack poseStack = new PoseStack();
        Vec3 cameraPos = camera.position();
        float particleX = (float) (Mth.lerp(partialTicks, this.xo, this.x) - cameraPos.x());
        float particleY = (float) (Mth.lerp(partialTicks, this.yo, this.y) - cameraPos.y());
        float particleZ = (float) (Mth.lerp(partialTicks, this.zo, this.z) - cameraPos.z());

        poseStack.translate(particleX, particleY, particleZ);
        poseStack.mulPose(camera.rotation());

        float scale = EntityRenderer.NAMETAG_SCALE;

        poseStack.scale(scale, -scale, scale);

        return new State(poseStack,component.getVisualOrderText(),0,0xffffffff, LightCoordsUtil.FULL_BRIGHT);
    }

    public static class Provider implements ParticleProvider<WorldTextParticleOptions> {

        public Provider() {
        }

        @Override
        public Particle createParticle(
                WorldTextParticleOptions options, ClientLevel level, double x, double y, double z, double xAux, double yAux, double zAux, RandomSource random
        ) {
            return new WorldTextParticle(level, x, y, z, xAux, yAux, zAux, options);
        }
    }
    public record State(PoseStack pose, FormattedCharSequence text, float x, int color, int light) {
    }

}
