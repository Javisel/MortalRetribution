package com.vulcanforge.mortal_retribution.common.effect;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.registration.EffectRegistration;
import com.vulcanforge.mortal_retribution.common.utilities.StringKeys;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.ValueIOSerializable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.vulcanforge.mortal_retribution.common.utilities.StringKeys.EFFECT_ID;

public class ComplexEffectMap implements ValueIOSerializable {
     public final Map<MobEffect, List<ComplexEffectInstance>> effects = new HashMap<>();

    @Override
    public void serialize(ValueOutput output) {
         ValueOutput.ValueOutputList list = output.childrenList(StringKeys.EFFECTS);

        for (Map.Entry<MobEffect, List<ComplexEffectInstance>> entry : effects.entrySet()) {
            ValueOutput child = list.addChild();

            Identifier key = BuiltInRegistries.MOB_EFFECT.getKey(entry.getKey());
            if (key != null) {
                child.store(EFFECT_ID, Identifier.CODEC, key);
            } else {

                MortalRetribution.LOGGER.error("Null mob effect!");

            }


            ValueOutput.ValueOutputList instanceList = child.childrenList("instances");
            for (ComplexEffectInstance instance : entry.getValue()) {
                ValueOutput instChild = instanceList.addChild();
                instance.serialize(instChild);
            }
        }
    }

    @Override
    public void deserialize(ValueInput input) {
        effects.clear();
        for (ValueInput child : input.childrenListOrEmpty(StringKeys.EFFECTS)) {
            Identifier id = child.read(EFFECT_ID, Identifier.CODEC).orElse(null);
            MobEffect effect = BuiltInRegistries.MOB_EFFECT.getValue(id);

            List<ComplexEffectInstance> instances = new ArrayList<>();
            for (ValueInput instInput : child.childrenListOrEmpty("instances")) {
                ComplexEffectInstance instance = new ComplexEffectInstance(null,null, 0);
                instance.deserialize(instInput);
                instances.add(instance);
            }

            if (effect != null) {
                effects.put(effect, instances);
            }
        }
    }
}