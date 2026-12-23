package com.vulcanforge.mortal_retribution.common.network.messages.costmessage;

import com.vulcanforge.mortal_retribution.common.spells.SpellEngine;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;


public class CostMessageHandler {

    public static void handleData(final CostMessage data, final IPayloadContext context) {



        context.enqueueWork(() -> {



            Player player = context.player();



        });



    }
}
