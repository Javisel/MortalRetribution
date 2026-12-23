package com.vulcanforge.mortal_retribution.common.effect.effects;

import com.vulcanforge.mortal_retribution.common.combatengine.damage.ComplexDamageSource;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.DamageInstance;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.DamageTypes;
import com.vulcanforge.mortal_retribution.common.combatengine.damage.VanillaDamageTypes;
import com.vulcanforge.mortal_retribution.common.effect.ComplexEffect;
import com.vulcanforge.mortal_retribution.common.effect.ComplexEffectInstance;
import com.vulcanforge.mortal_retribution.common.effect.IDamageStatus;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

import java.util.UUID;

public class Bleed extends ComplexEffect implements IDamageStatus {


    public Bleed() {
        super(MobEffectCategory.HARMFUL, 0xff0000);
    }

    @Override
    public DamageTypes getDamageType() {
        return DamageTypes.BLEED;
    }


    @Override
    public void applyTickableEffect(ComplexEffectInstance instance, LivingEntity entity) {
        super.applyTickableEffect(instance, entity);

        Level level = entity.level();

        if (!level.isClientSide()) {

            System.out.println("APPLY TO ENTITY!");
            DamageInstance dmg = new DamageInstance(DamageTypes.BLEED,instance.getPower());
            ServerLevel serverLevel = (ServerLevel) level;

            ComplexDamageSource source1 = new ComplexDamageSource(dmg,level.holderLookup(Registries.DAMAGE_TYPE).getOrThrow(VanillaDamageTypes.BLEED_DAMAGE).getDelegate(),serverLevel.getEntity(instance.getSourceUUID()));

            ComplexDamageSource source2 =  new ComplexDamageSource(dmg,level.holderLookup(Registries.DAMAGE_TYPE).getOrThrow(VanillaDamageTypes.BLEED_DAMAGE).getDelegate());

            ComplexDamageSource inputsource = serverLevel.getEntity(instance.getSourceUUID()) == null ? source2 : source1;

            entity.hurt(inputsource, (float) instance.getPower());

        }
    }






    @Override
    public ComplexEffectInstance getDefaultDamageInstance(LivingEntity attacker, LivingEntity victim, DamageInstance procInstance) {

        double power = (float) (procInstance.getMitigatedAmount()  * 0.15);



        return new ComplexEffectInstance(UUID.randomUUID(),attacker,(20 * 5) +1,20,power);


    }
}
