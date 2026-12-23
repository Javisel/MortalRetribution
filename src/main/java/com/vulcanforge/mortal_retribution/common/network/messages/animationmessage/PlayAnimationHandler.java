package com.vulcanforge.mortal_retribution.common.network.messages.animationmessage;

import com.vulcanforge.mortal_retribution.MortalRetributionClient;
import com.vulcanforge.mortal_retribution.common.entities.player.PlayerData;
import com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration;
import com.vulcanforge.mortal_retribution.common.spells.SpellEngine;
import com.vulcanforge.mortal_retribution.common.spells.SpellSlot;
import com.vulcanforge.mortal_retribution.common.spells.SpellStack;
import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonMode;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;


public class PlayAnimationHandler {

    public static void handleData(final PlayAnimationMessage data, final IPayloadContext context) {


        context.enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null) return;

            Player target = mc.level.getPlayerByUUID(data.playerid());
            if (target == null) return;

            var layer = PlayerAnimationAccess.getPlayerAnimationLayer(
                    target, MortalRetributionClient.ANIMATION_LAYER_ID);
            if (layer instanceof PlayerAnimationController controller) {
                if (target == mc.player) {
                    controller.setFirstPersonMode(FirstPersonMode.THIRD_PERSON_MODEL);

                    controller.triggerAnimation(Identifier.parse(data.animationid()));

                } else {
                    controller.triggerAnimation(Identifier.parse(data.animationid()));
                }
            }
        }).exceptionally(e -> {
            context.disconnect(Component.literal("Failed to play animation: " + e.getMessage()));
            return null;
        });

    }

    }




