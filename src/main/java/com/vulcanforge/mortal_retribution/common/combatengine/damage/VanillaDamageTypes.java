package com.vulcanforge.mortal_retribution.common.combatengine.damage;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

public class VanillaDamageTypes {

    public static final ResourceKey<DamageType> BLEED_DAMAGE =
            ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(MortalRetribution.MODID, "bleed"));
}
