package com.vulcanforge.mortal_retribution.common.classes;

import com.vulcanforge.mortal_retribution.MortalRetribution;
import com.vulcanforge.mortal_retribution.common.registration.ClassRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public class PlayerClassLoader {


    public static void addPlayerClass(ServerPlayer player, String id) {

        Identifier iden = Identifier.parse(id);
         PlayerClass playerClass = ClassRegistration.CLASS_REGISTRY.getValue(iden);


        if (playerClass != null) {
            playerClass.onEquip(player);
        }


    }

    public static void removePlayerClass(ServerPlayer player, String id) {

        Identifier iden = Identifier.parse(id);
        MortalRetribution.LOGGER.debug("{}  Identifier", iden.toString());
        PlayerClass playerClass = ClassRegistration.CLASS_REGISTRY.getValue(iden);


        if (playerClass != null) {
            playerClass.onDeequip(player);
        }


    }


}
