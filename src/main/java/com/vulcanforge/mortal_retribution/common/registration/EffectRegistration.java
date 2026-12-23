package com.vulcanforge.mortal_retribution.common.registration;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.effect.effects.Bleed;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.vulcanforge.mortal_retribution.MortalRetribution.MODID;

public class EffectRegistration {

    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, MODID);

    //public static final DeferredHolder<MobEffect, MobEffect> PERFORATE = EFFECTS.register("perforate",()  -> new MobEffect(MobEffectCategory.NEUTRAL,1, ParticleTypes.ANGRY_VILLAGER));

    public static final DeferredHolder<MobEffect, MobEffect> BLEED = EFFECTS.register("bleed", Bleed::new);


}
