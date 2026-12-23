package com.vulcanforge.mortal_retribution.common.effect;

import com.vulcanforge.mortal_retribution.common.combatengine.damage.DamageInstance;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.DamageTypes;
import net.minecraft.world.entity.LivingEntity;

public interface IDamageStatus {


    public DamageTypes getDamageType();

    public ComplexEffectInstance getDefaultDamageInstance(LivingEntity attacker, LivingEntity victim, DamageInstance procInstance);
}
