package com.vulcanforge.mortal_retribution.common.combatengine.damage;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.registration.EffectRegistration;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.neoforge.registries.DeferredHolder;

public enum DamageTypes {





    VOID("mortal_retribution:void", 0, null, 0x0000000),
    ENDER("mortal_retribution:ender", 1, null, 0xB200FF),
    ARCANE("mortal_retribution:arcane", 2, null, 0x4169e1),
    IMPACT("mortal_retribution:impact", 3, null, 0xFFA500),
    PUNCTURE("mortal_retribution:puncture", 4,null, 0xFFA500),
    SLASH("mortal_retribution:slash", 5, EffectRegistration.BLEED, 0x0FFA500),
    HEAT("mortal_retribution:heat", 6,null , 0xF73718),
    BURN("mortal_retribution:burn", 6, null, 0xF73718),
    COLD("mortal_retribution:cold", 7, null, 0xd6ecef),
    ELECTRIC("mortal_retribution:electric", 8, null, 0xffff33),
    RADIANT("eaonspast:radiant", 9, null, 0xFFD700),
    POISON("mortal_retribution:poison", 10, null, 0x80b692),
    WITHER("mortal_retribution:wither", 11, null, 0x301934),
    ENVIRONMENTAL("mortal_retribution:environmental", 12, null, 0xFFFFFF),
    SUFFOCATE("mortal_retribution:suffocate", 13, null, 0xFFFFFF),
    DROWN("mortal_retribution:drown", 14, null, 0xFFFFFF),
    DRY_OUT("mortal_retribution:dry_out", 15, null, 0xFFFFFF),

    BLEED("mortal_retribution:bleed", 16, null, 0x660000),
    FALL("mortal_retribution:fall", 17, null, 0x660000),
    BLAST("mortal_retribution:blast", 18, null, 0x660000),
    TRUE("mortal_retribution:true", 19, null, 0xFFFFFF),
    STARVE("mortal_retribution:starve", 20, null, 0xFFFFFF);


    private final String unlocalizedName;
    private final int id;
    private final  DeferredHolder<MobEffect, MobEffect> statusEffect;

    private final int color;

    DamageTypes(String name, int id, DeferredHolder<MobEffect, MobEffect> statusEffect, int color) {


        this.unlocalizedName = name;
        this.id = id;
        this.statusEffect = statusEffect;

        this.color = color;
    }


    public String getUnlocalizedName() {
        return unlocalizedName;
    }

    public int getId() {
        return id;
    }

    public boolean isMagical() {


        return  !isAbsolute()  && this != SLASH && this != PUNCTURE && this != IMPACT && this != BLEED;
    }

    public boolean isAbsolute() {


        return this == VOID || this == TRUE || this == BLEED || this == RADIANT;
    }


    public int getColor() {
        return color;
    }


    public MobEffect getStatusEffect() {

        if (statusEffect == null ) {
            return  null;
        }
        return statusEffect.get();
    }





}








