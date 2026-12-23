package com.vulcanforge.mortal_retribution.common.effect;

import com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.swing.text.Utilities;
import java.util.*;

public class ComplexEffect extends MobEffect {
    public ComplexEffect(MobEffectCategory effectCate, int effectColour) {
        super(effectCate, effectColour);

    }

    @Override
    public boolean isInstantenous() {
        return false;
    }


    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {
        super.applyEffectTick(serverLevel, mob, amplification);


        if (mob.isDeadOrDying() || mob.isRemoved()) {
            return false;
        }

        System.out.println("EFFECT TICK!");
        List<ComplexEffectInstance> instances = getAllInstancesOnEntity(mob);

        for (ComplexEffectInstance instance : instances) {
            System.out.println("INSTANCE FOUND!");
            if (instance.getDuration() % instance.getTickRate() == 0) {

                System.out.println("APPLY IT!");
                applyTickableEffect(instance, mob);
            }

            instance.setDuration(instance.getDuration() - 1);

            recalculateInstances(mob, instances);

            if (instance.getDuration() == 0) {


                removeComplexInstance(instance.getSourceUUID(), mob);
            }




        }


        return true;
    }



    public void applyTickableEffect(ComplexEffectInstance instance, LivingEntity entity) {

    }


    public void addnewComplexInstance(ComplexEffectInstance instance, LivingEntity user) {


        List<ComplexEffectInstance> instances = getAllInstancesOnEntity(user);


        instances.add(instance);



        Identifier key = BuiltInRegistries.MOB_EFFECT.getKey(this);
        Holder<MobEffect> holder = BuiltInRegistries.MOB_EFFECT.get(key).orElse(null);

        if (user.hasEffect(holder)) {

            if (user.getEffect(holder).getDuration() < instance.getDuration()) {
                user.forceAddEffect(new MobEffectInstance(holder, (int) instance.getDuration(), 0, false, this instanceof MobEffect, this instanceof MobEffect), null);

            }


        } else {

            user.forceAddEffect(new MobEffectInstance(holder, (int) instance.getDuration(), 0, false, this instanceof MobEffect, this instanceof MobEffect), null);

        }
        recalculateInstances(user, instances);


    }


    public void removeComplexInstance(UUID ownerId, LivingEntity user) {




        List<ComplexEffectInstance> instances = getAllInstancesOnEntity(user);



        for (ComplexEffectInstance comp : instances) {

            if (comp.equals(ownerId)) {




                instances.remove(comp);

                recalculateInstances(user, instances);

            }


        }


        if (instances.isEmpty()) {
            Identifier key = BuiltInRegistries.MOB_EFFECT.getKey(this);
            Holder<MobEffect> holder = BuiltInRegistries.MOB_EFFECT.get(key).orElse(null);

            user.removeEffect(holder);
        }


        recalculateInstances(user, instances);


    }

    public List<ComplexEffectInstance> getAllInstancesOnEntity(LivingEntity entity) {


        List<ComplexEffectInstance> effectInstances = new ArrayList<>();


        Map<MobEffect, List<ComplexEffectInstance>> map  = new HashMap<>( entity.getData(AttachmentRegistration.COMPLEX_EFFECTS).effects);




        if (map.containsKey(this)) {

            effectInstances =  map.get(this);

        }


        return effectInstances;


    }


    public void recalculateInstances(LivingEntity entity,List<ComplexEffectInstance>  instances) {


        Map<MobEffect, List<ComplexEffectInstance>> map  = new HashMap<>( entity.getData(AttachmentRegistration.COMPLEX_EFFECTS).effects);


        map.put(this,instances);


        ComplexEffectMap complexEffectMap = new ComplexEffectMap();

        complexEffectMap.effects.putAll(map);


        entity.setData(AttachmentRegistration.COMPLEX_EFFECTS,complexEffectMap);









    }


    public void consumeEffect(LivingEntity holder) {




    }

    public ComplexEffectInstance getDefaultInstance() {


        return null;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return  true;
    }
}
