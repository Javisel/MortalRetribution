package com.vulcanforge.mortal_retribution.common.spells;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.MortalRetributionClient;
import com.vulcanforge.mortal_retribution.common.classes.CastResource;
import com.vulcanforge.mortal_retribution.common.network.messages.animationmessage.PlayAnimationMessage;
import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import static com.zigythebird.playeranim.PlayerAnimLibMod.ANIMATION_LAYER_ID;

public class Thrust extends Spell{

    private float damage = 20;
    private float scaling = 0.5f;
    private float thrustRadius=2.5f;
    private float range=5;
    private float windup;




    public Thrust() {
        super(1, 9*20, 1, 2, CastResource.FOOD);
    }


    @Override
    public void cast(Player player, boolean isConsume) {
        super.cast(player, isConsume);

        System.out.println("Casting Thrust!!");
        Vec3 start = player.getEyePosition();
        Vec3 look = player.getLookAngle().normalize();
        Vec3 end = start.add(look.scale(range));
        var payload = new PlayAnimationMessage(player.getUUID(), "mortal_retribution:thrust");

        PacketDistributor.sendToPlayersTrackingEntityAndSelf(player, payload);



    }
}
