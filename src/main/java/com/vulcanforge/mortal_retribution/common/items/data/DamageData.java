package com.vulcanforge.mortal_retribution.common.items.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

public record DamageData(Identifier type, String operation, float value) {

    public static final Codec<DamageData> CODEC = RecordCodecBuilder.create(instance -> instance.group(

            Identifier.CODEC.fieldOf("type").forGetter(DamageData::type),

            Codec.STRING.fieldOf("operation").forGetter(DamageData::operation),

            Codec.FLOAT.fieldOf("value").forGetter(DamageData::value)



    ).apply(instance, DamageData::new));





    public static final StreamCodec<ByteBuf, DamageData> STREAM_CODEC = StreamCodec.composite(

            Identifier.STREAM_CODEC, DamageData::type,

            ByteBufCodecs.STRING_UTF8, DamageData::operation,

            ByteBufCodecs.FLOAT, DamageData::value,


            DamageData::new

    );
    
    
}
