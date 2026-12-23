package com.vulcanforge.mortal_retribution.common.combatengine.damage;

import net.minecraft.core.Holder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;

public class ComplexDamageSource extends DamageSource {



     public DamageInstance instance;

    public ComplexDamageSource( DamageInstance instancein, Holder<DamageType> vanillaType, @Nullable Entity directEntity, @Nullable Entity causingEntity, @Nullable Vec3 damageSourcePosition) {
        super(vanillaType, directEntity, causingEntity, damageSourcePosition);

        this.instance=instancein;




    }

    public ComplexDamageSource(DamageInstance instancein, Holder<DamageType> vanillaType, @Nullable Entity directEntity, @Nullable Entity causingEntity) {
        super(vanillaType, directEntity, causingEntity);
        this.instance=instancein;
     ;
    }

    public ComplexDamageSource( DamageInstance instancein, Holder<DamageType> vanillaType, Vec3 damageSourcePosition) {
        super(vanillaType, damageSourcePosition);
        this.instance=instancein;

    }

    public ComplexDamageSource( DamageInstance instancein, Holder<DamageType> vanillaType, @Nullable Entity causingEntity) {
        super(vanillaType, causingEntity);
        this.instance=instancein;


    }

    public ComplexDamageSource( DamageInstance instancein, Holder<DamageType> vanillaType) {
        super(vanillaType);
        this.instance=instancein;


    }









}
