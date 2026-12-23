package com.vulcanforge.mortal_retribution.common.spells;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.MortalRetributionClient;
import com.vulcanforge.mortal_retribution.common.classes.CastResource;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.ComplexDamageSource;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.DamageInstance;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.DamageTypes;
import com.vulcanforge.mortal_retribution.common.network.messages.animationmessage.PlayAnimationMessage;
import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static com.zigythebird.playeranim.PlayerAnimLibMod.ANIMATION_LAYER_ID;

public class Thrust extends Spell{

    private float damage = 50;
    private float scaling = 0.5f;
    private float thrustRadius=0.45f;
    private float range=5;
    private float windup;
    public static final ResourceKey<DamageType> SPEAR_THRUST_DAMAGE =
            ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "spear_thrust"));



    public Thrust() {
        super(1, 3*20, 4, 2, CastResource.FOOD);
    }


    @Override
    public void cast(Player player, boolean isConsume) {
        super.cast(player, isConsume);

        System.out.println("CastING!");
        var payload = new PlayAnimationMessage(player.getUUID(), "mortal_retribution:thrust");

        PacketDistributor.sendToPlayersTrackingEntityAndSelf(player, payload);

       SpellStack stack =  SpellEngine.getOrCreateStack(player,this);

       stack.setState(SpellState.WINDUP);
        SpellEngine.updateStack(player,stack);
    }

    @Override
    public void tick(Player player) {
        super.tick(player);
        if (player.level().isClientSide()) {return;}

        SpellStack stack =  SpellEngine.getOrCreateStack(player,this);

        if (stack.getState()==SpellState.WINDUP && stack.getWindup() < 3) {

            stack.windup();
            SpellEngine.updateStack(player,stack);
            return;


        }
        else if (stack.getState() == SpellState.WINDUP && stack.getWindup() >=3) {
            stack.setState(SpellState.CAST);
            stack.resetWindup();
            SpellEngine.updateStack(player,stack);
            return;
        }

        if (stack.getState() == SpellState.CAST) {

            stack.setState(SpellState.STANDBY);
            SpellEngine.updateStack(player,stack);
            thrust(player);




        }




    }

    public void thrust(Player player) {
        Level level = player.level();
        ArrayList<Entity> targets = SpellUtilities.getEntitiesInBox(player.level(),player.getEyePosition(),player.getLookAngle(),1,5,5,true);
        DamageInstance instance = new DamageInstance(DamageTypes.PUNCTURE,damage);
        instance.setCanCritical();
        instance.setCanStatus();
        DamageSource source = new ComplexDamageSource(instance,createDamageSource((ServerLevel) level,player));
        for (Entity target : targets) {

            if (target == player || !(target instanceof LivingEntity)) {

            } else {
                target.hurtServer((ServerLevel) level, source, damage);

            }
        }



    }


    private static Holder<DamageType> createDamageSource(ServerLevel level, Player player) {

        return level.registryAccess()
                .lookupOrThrow(Registries.DAMAGE_TYPE)
                .getOrThrow(SPEAR_THRUST_DAMAGE);
    }





}
