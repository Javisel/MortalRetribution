package com.vulcanforge.mortal_retribution.common.network.messages.spelladdmessage;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.spells.SpellStack;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record SpellAddMessage(int slot, SpellStack stack) implements CustomPacketPayload {



    public static final Type<SpellAddMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "play_animation_message"));




    public static final StreamCodec<ByteBuf, SpellAddMessage> STREAM_CODEC = StreamCodec.composite(

            ByteBufCodecs.INT,
            SpellAddMessage::slot,
            SpellStack.STREAM_CODEC,
            SpellAddMessage::stack,

            SpellAddMessage::new

    );



    @Override

    public Type<? extends CustomPacketPayload> type() {

        return TYPE;

    }



}