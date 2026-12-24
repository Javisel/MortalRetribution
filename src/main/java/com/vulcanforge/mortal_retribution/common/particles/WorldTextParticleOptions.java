package com.vulcanforge.mortal_retribution.common.particles;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.vulcanforge.mortal_retribution.common.registration.ParticleTypeRegistration;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ScalableParticleOptionsBase;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public class WorldTextParticleOptions extends ScalableParticleOptionsBase {

    private final Component component;

    public static final MapCodec<WorldTextParticleOptions> CODEC = RecordCodecBuilder.mapCodec(worldTextParticleOptionsInstance ->
            worldTextParticleOptionsInstance.group(Codec.FLOAT.fieldOf("scale").forGetter(ScalableParticleOptionsBase::getScale),
                    ComponentSerialization.CODEC.fieldOf("component").forGetter(WorldTextParticleOptions::getComponent))
                    .apply(worldTextParticleOptionsInstance,WorldTextParticleOptions::new)
            );


    public static final StreamCodec<? super RegistryFriendlyByteBuf, WorldTextParticleOptions> STREAM_CODEC =
        StreamCodec.composite(
                ByteBufCodecs.FLOAT,WorldTextParticleOptions::getScale,
                ComponentSerialization.STREAM_CODEC,WorldTextParticleOptions::getComponent,
                WorldTextParticleOptions::new
        );

    public WorldTextParticleOptions(float scale,Component component) {
        super(scale);
        this.component = component;
    }

    @Override
    public ParticleType<?> getType() {
        return ParticleTypeRegistration.WORLD_TEXT.get();
    }

    public Component getComponent() {
        return component;
    }
}
