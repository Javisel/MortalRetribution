package com.vulcanforge.mortal_retribution.client.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.network.chat.Component;

public class WorldTextParticle  extends Particle {
    protected float quadSize = 0.1F * (this.random.nextFloat() * 0.5F + 0.5F) * 2.0F;

    Component component;


    public WorldTextParticle(ClientLevel level, double x, double y, double z) {
        super(level, x, y, z);
    }

    public WorldTextParticle(ClientLevel level, double x, double y, double z, double xa, double ya, double za) {
        super(level, x, y, z, xa, ya, za);
    }

    @Override
    public ParticleRenderType getGroup() {
        return ParticleRenderType.SINGLE_QUADS;
    }

    public void renderParticle(Particle particle, PoseStack pose, VertexConsumer consumer) {
        // Copy the pose snapshot, push/pop to reuse

        pose.pushPose();

        pose.popPose();



    }








}
