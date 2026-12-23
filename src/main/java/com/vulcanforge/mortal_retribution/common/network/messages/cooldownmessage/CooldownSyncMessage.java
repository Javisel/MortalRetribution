package com.vulcanforge.mortal_retribution.common.network.messages.cooldownmessage;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record CooldownSyncMessage(int slot, int charges, float cooldown, float chargetime) implements CustomPacketPayload {



    public static final Type<CooldownSyncMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "cooldown_message"));




    public static final StreamCodec<ByteBuf, CooldownSyncMessage> STREAM_CODEC = StreamCodec.composite(

            ByteBufCodecs.VAR_INT,

            CooldownSyncMessage::slot,
            ByteBufCodecs.VAR_INT,

            CooldownSyncMessage::charges,
            ByteBufCodecs.FLOAT,
            CooldownSyncMessage::cooldown,
            ByteBufCodecs.FLOAT,
            CooldownSyncMessage::chargetime,

            CooldownSyncMessage::new

    );



    @Override

    public Type<? extends CustomPacketPayload> type() {

        return TYPE;

    }



}