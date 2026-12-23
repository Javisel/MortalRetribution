package com.vulcanforge.mortal_retribution.common.network.messages.costmessage;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record CostMessage(Identifier id, float cost) implements CustomPacketPayload {



    public static final Type<CostMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "cooldown_message"));




    public static final StreamCodec<ByteBuf, CostMessage> STREAM_CODEC = StreamCodec.composite(

            Identifier.STREAM_CODEC,
            CostMessage::id,
            ByteBufCodecs.FLOAT,
            CostMessage::cost,
            CostMessage::new

    );



    @Override

    public Type<? extends CustomPacketPayload> type() {

        return TYPE;

    }



}