package com.vulcanforge.mortal_retribution.common.registration;

import com.mojang.serialization.MapCodec;
import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.particles.WorldTextParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ParticleTypeRegistration {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, MortalRetribution.MODID);

    public static final DeferredHolder<ParticleType<?>,ParticleType<WorldTextParticleOptions>> WORLD_TEXT = PARTICLE_TYPES.register("world_text",() ->
            create(
            false, _ -> WorldTextParticleOptions.CODEC,
                    _ -> WorldTextParticleOptions.STREAM_CODEC
    ));


    private static <T extends ParticleOptions> ParticleType<T> create(
            boolean overrideLimiter,
            Function<ParticleType<T>, MapCodec<T>> codec,
            Function<ParticleType<T>, StreamCodec<? super RegistryFriendlyByteBuf, T>> streamCodec
    ) {
        return new ParticleType<T>(overrideLimiter) {
            @Override
            public MapCodec<T> codec() {
                return codec.apply(this);
            }

            @Override
            public StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec() {
                return streamCodec.apply(this);
            }
        };
    }
}
