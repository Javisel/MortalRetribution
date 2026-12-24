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
import net.minecraft.resources.Identifier;

import java.util.Optional;

public class WorldTextParticleOptions extends ScalableParticleOptionsBase {

    private final Component component;
    private final Optional<Identifier> texture;

    public static final MapCodec<WorldTextParticleOptions> CODEC = RecordCodecBuilder.mapCodec(worldTextParticleOptionsInstance ->
            worldTextParticleOptionsInstance.group(Codec.FLOAT.fieldOf("scale").forGetter(ScalableParticleOptionsBase::getScale),
                    ComponentSerialization.CODEC.fieldOf("component").forGetter(WorldTextParticleOptions::getComponent),
                    Identifier.CODEC.optionalFieldOf("texture").forGetter(WorldTextParticleOptions::getTexture))
                    .apply(worldTextParticleOptionsInstance,WorldTextParticleOptions::new)
            );


    public static final StreamCodec<? super RegistryFriendlyByteBuf, WorldTextParticleOptions> STREAM_CODEC =
        StreamCodec.composite(
                ByteBufCodecs.FLOAT,WorldTextParticleOptions::getScale,
                ComponentSerialization.STREAM_CODEC,WorldTextParticleOptions::getComponent,
                ByteBufCodecs.optional(Identifier.STREAM_CODEC),WorldTextParticleOptions::getTexture,
                WorldTextParticleOptions::new
        );

    public WorldTextParticleOptions(float scale,Component component,Optional<Identifier> texture) {

        super(scale);
        this.component = component;
        this.texture = texture;
    }

    @Override
    public ParticleType<?> getType() {
        return ParticleTypeRegistration.WORLD_TEXT.get();
    }

    public Component getComponent() {
        return component;
    }

    public Optional<Identifier> getTexture() {
        return texture;
    }
}
