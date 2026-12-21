package com.vulcanforge.mortal_retribution.common.classes;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;

public enum CastResource implements StringRepresentable {
    NONE("none"),
    FOOD("food"),
    MANA("mana");

    private final String name;

    CastResource(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }

    public static final Codec<CastResource> CODEC =
            StringRepresentable.fromEnum(CastResource::values);

    public static final StreamCodec<ByteBuf, CastResource> STREAM_CODEC =
            ByteBufCodecs.idMapper(
                    id -> CastResource.values()[id],
                    CastResource::ordinal
            );
}