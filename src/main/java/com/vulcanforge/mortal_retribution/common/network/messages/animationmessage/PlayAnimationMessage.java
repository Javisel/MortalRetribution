package com.vulcanforge.mortal_retribution.common.network.messages.animationmessage;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.spells.SpellStack;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import java.util.UUID;

public record PlayAnimationMessage(UUID playerid, String animationid) implements CustomPacketPayload {



    public static final Type<PlayAnimationMessage> TYPE = new Type<>(Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "spell_add_message"));




    public static final StreamCodec<ByteBuf, PlayAnimationMessage> STREAM_CODEC = StreamCodec.composite(

            UUIDUtil.STREAM_CODEC,
            PlayAnimationMessage::playerid,
            ByteBufCodecs.STRING_UTF8,
            PlayAnimationMessage::animationid,

            PlayAnimationMessage::new

    );



    @Override

    public Type<? extends CustomPacketPayload> type() {

        return TYPE;

    }



}