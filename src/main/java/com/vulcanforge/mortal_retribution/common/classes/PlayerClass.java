package com.vulcanforge.mortal_retribution.common.classes;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration;
import com.vulcanforge.mortal_retribution.common.registration.ClassRegistration;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.puffish.skillsmod.api.SkillsAPI;

import java.util.ArrayList;

import static com.vulcanforge.mortal_retribution.common.utilities.StringKeys.BASE;

public abstract class PlayerClass {


    public CastResource castResource;

    public PlayerClass(CastResource resourcein) {
        this.castResource =resourcein;
    }


public void onEquip(Player player) {

    if (player instanceof ServerPlayer serverPlayer) {
        Identifier id = ClassRegistration.CLASS_REGISTRY.getKey(this);
        ClassData data = ClassDataLoader.getById(id);
       int level = player.getData(AttachmentRegistration.ENTITY_DATA).level();

        if (data != null) {

            MortalRetribution.LOGGER.debug("Not null!");
            System.out.println("ID: " + id);


            if (SkillsAPI.getCategory(id).isPresent()) {
                SkillsAPI.getCategory(id).get().unlock(serverPlayer);

            } else {

                MortalRetribution.LOGGER.error("{} has no skill tree!", id);
            }
            for (ClassStatData statData : data.statData()) {


                String function = statData.function();

                if (function.equalsIgnoreCase(BASE)) {

                    Holder<Attribute> attributeHolder = null;


                    if (BuiltInRegistries.ATTRIBUTE.containsKey(statData.attribute())) {


                        attributeHolder = BuiltInRegistries.ATTRIBUTE.get(statData.attribute()).get().getDelegate();


                    } else {


                        MortalRetribution.LOGGER.error("{} attribute is not present!", statData.attribute());


                    }

                    double calculatedvalue = statData.value() + (statData.scaling() * level);

                    if (player.getAttribute(attributeHolder) == null) {


                        ArrayList<AttributeInstance.Packed> atts = new ArrayList<>();

                        atts.add(new AttributeInstance.Packed(attributeHolder, calculatedvalue, new ArrayList<>()));

                        if (atts.getFirst() == null) {

                            System.out.println("Null first atts of  " + attributeHolder.getRegisteredName());



                        }
                        player.getAttributes().apply(atts);


                    } else {

                        player.getAttribute(attributeHolder).setBaseValue(calculatedvalue);



                    }


                }


            }

            player.setHealth(player.getMaxHealth());
        }
    }


        
    
        


    


}

public void onDeequip(Player player) {





}










}
