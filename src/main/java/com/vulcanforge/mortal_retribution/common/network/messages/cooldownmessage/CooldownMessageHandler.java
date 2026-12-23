package com.vulcanforge.mortal_retribution.common.network.messages.cooldownmessage;

import com.vulcanforge.mortal_retribution.common.entities.player.PlayerData;
import com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration;
import com.vulcanforge.mortal_retribution.common.spells.SpellEngine;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.network.handling.IPayloadContext;


public class CooldownMessageHandler {

    public static void handleData(final CooldownSyncMessage data, final IPayloadContext context) {



        context.enqueueWork(() -> {



            Player player = context.player();



            SpellEngine.getStackFromSlot(player, data.slot()).setCooldown(data.cooldown());
            SpellEngine.getStackFromSlot(player, data.slot()).setCharges(data.charges());
            SpellEngine.getStackFromSlot(player, data.slot()).setRechargetimer(data.chargetime());


        });



    }
}
