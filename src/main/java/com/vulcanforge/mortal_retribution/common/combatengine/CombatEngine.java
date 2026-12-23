package com.vulcanforge.mortal_retribution.common.combatengine;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.ComplexDamageSource;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.DamageInstance;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.DamageModifier;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.DamageTypes;
import com.vulcanforge.mortal_retribution.common.effect.ComplexEffect;
import com.vulcanforge.mortal_retribution.common.effect.IDamageStatus;
import com.vulcanforge.mortal_retribution.common.items.data.DamageData;
import com.vulcanforge.mortal_retribution.common.items.data.ItemData;
import com.vulcanforge.mortal_retribution.common.items.data.ItemDataLoader;
import com.vulcanforge.mortal_retribution.common.registration.AttributeRegistration;
import com.vulcanforge.mortal_retribution.common.registration.DataComponentsRegistration;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Random;
import java.util.UUID;

public class CombatEngine {

    public static void applyWeaponDamagestoEntity(LivingEntity attacker, LivingEntity victim, DamageSource source, ItemStack weapon) {

        Level level = attacker.level();

        if (level.isClientSide()) {return;}

        ItemData data = ItemDataLoader.getByKey(Identifier.fromNamespaceAndPath("minecraft","air"));
        if (data==null) {

        }

        else {

        }
        if  ( weapon.has(DataComponentsRegistration.ITEM_DATA)) {
            data = weapon.get(DataComponentsRegistration.ITEM_DATA);
        }



        for (DamageData damages : data.damageModifiers()) {

            double x = 0;

            if (damages.operation().equalsIgnoreCase("flat")) {
                x = damages.value();

            } else if (damages.operation().equalsIgnoreCase("scale")) {
                x = attacker.getAttribute(Attributes.ATTACK_DAMAGE).getValue() * damages.value();


            } else {

                MortalRetribution.LOGGER.error("{} is not a proper operation!", damages.operation());
            }

            DamageTypes type = DamageTypes.valueOf(damages.type().getPath().toUpperCase());

            DamageInstance instance = new DamageInstance(type,x);
            instance.setCanStatus();
            instance.setCanCritical();


            attemptCriticalHit(attacker,victim,instance);

             if (victim.hurtServer((ServerLevel) level, (DamageSource) new ComplexDamageSource(instance, source.typeHolder(), source.getDirectEntity(), source.getEntity()), (float) instance.getPreMitigatedValue())) {

                attemptStatusHit(attacker,victim,instance);

            }


        }



    }


    public static void attemptCriticalHit(LivingEntity attacker, LivingEntity victim, DamageInstance instance) {


        if (!instance.canCritical()) {return;}
        double chance = attacker.getAttributeValue(AttributeRegistration.CRITICAL_CHANCE);
        if (rollCriticalNumber(attacker,chance, 101)) {

            applyCriticalHits(attacker, victim, instance);


            double reRolls = chance-100;
            while (reRolls > 0) {


                if (rollCriticalNumber(attacker,reRolls,reRolls+101)) {

                    applyCriticalHits(attacker,victim,instance);
                }





                reRolls-=100;


            }






        }


    }

    public static boolean rollCriticalNumber(LivingEntity roller, double input, double bind) {

        RandomSource  random = roller.getRandom();


        double chance = random.nextDouble() * bind;


        return chance <= input;


    }

    public static void applyCriticalHits(LivingEntity attacker, LivingEntity victim, DamageInstance instance) {


        double critDamage =  instance.getBaseAmount() * ( attacker.getAttributeValue(AttributeRegistration.CRITICAL_DAMAGE));





        DamageModifier crit = new DamageModifier(UUID.fromString("a66f3903-d7db-4787-9a34-b7eded3435ab"),"aeonspast:critical_strike", DamageModifier.Operation.ADDITION,critDamage);

        instance.addCritical(crit);


    }


    public static void attemptStatusHit(LivingEntity attacker, LivingEntity victim, DamageInstance instance) {


        if (instance.getDamageType().getStatusEffect() == null || !instance.canStatus()) {
            return;
        }
        if (rollStatusHit(attacker)) {

            applyStatusHit(attacker, victim, instance);
        }


    }


    public static boolean rollStatusHit(LivingEntity applier) {

        RandomSource random = applier.getRandom();


        float attempt = random.nextFloat() * 101;

        double chance = applier.getAttributeValue(AttributeRegistration.STATUS_CHANCE);




        return attempt <= chance;
    }

    public static void applyStatusHit(LivingEntity attacker, LivingEntity victim, DamageInstance instance) {


        ComplexEffect complexEffect = (ComplexEffect) instance.getDamageType().getStatusEffect();

        IDamageStatus damageStatus = (IDamageStatus) complexEffect;


        complexEffect.addnewComplexInstance(damageStatus.getDefaultDamageInstance(attacker, victim, instance), victim);

        instance.setStatus();


    }





}
