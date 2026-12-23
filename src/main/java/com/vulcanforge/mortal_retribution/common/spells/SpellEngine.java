package com.vulcanforge.mortal_retribution.common.spells;

import com.vulcanforge.mortal_retribution.common.entities.player.PlayerData;
import com.vulcanforge.mortal_retribution.common.network.messages.spelladdmessage.SpellAddMessage;
import com.vulcanforge.mortal_retribution.common.network.messages.spellremovemessage.SpellRemoveMessage;
import com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration;
import com.vulcanforge.mortal_retribution.common.registration.SpellRegistration;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.*;

import static com.vulcanforge.mortal_retribution.common.registration.AttachmentRegistration.PLAYER_DATA;

public class SpellEngine {


    public static SpellStack getStackFromSlot(Player player, int slot) {


        PlayerData playerData = player.getData(PLAYER_DATA);



                    return getOrCreateStack(player,getSpellFromIdentifier(playerData.loadedSpells().get(SpellSlot.BY_ID.apply(slot))));

    }





    public static void addSpellToSpellbook(Identifier spell, ServerPlayer player) {

        PlayerData old = player.getData(PLAYER_DATA);
        List<Identifier> newList = new ArrayList<>(old.spellbook());

      if (hasLearnedSpell(player,spell)) {
          return;
      }



        newList.add(spell);
        PlayerData updated = new PlayerData(old.resourceamount(),old.loadedSpells(),newList,old.spellStackMap());



        player.setData(PLAYER_DATA,updated);


        addSpelltoLoadout(player,spell,1);

    }


    public static boolean hasLearnedSpell(ServerPlayer player, Identifier spell) {



        for (Identifier id : player.getData(PLAYER_DATA).spellbook()) {
            if (id.equals(spell)) {

                return true;
            }


        }




        return false;


    }

    public static boolean isSpellInLoadout(ServerPlayer player, Identifier spell) {



        for (Identifier id : player.getData(PLAYER_DATA).loadedSpells().values()) {
            if (id.equals(spell)) {

                return true;
            }


        }




        return false;

    }

    public static void addSpelltoLoadout(ServerPlayer player, Identifier spell, int slot) {

        PlayerData old = player.getData(PLAYER_DATA);



         if (isSpellInLoadout(player,spell)) {
              return;
         }


        EnumMap<SpellSlot,Identifier> spellmap= new EnumMap<>(old.loadedSpells());

        spellmap.put(SpellSlot.BY_ID.apply(slot),spell);


        PlayerData updated = new PlayerData(old.resourceamount(),spellmap,old.spellbook(),old.spellStackMap());


        player.setData(PLAYER_DATA,updated);



             addPlayerSpellMessage(player,slot,getSpellFromIdentifier(spell));






    }

    public static Spell getSpellFromIdentifier(Identifier id) {


        return SpellRegistration.SPELL_REGISTRY.get(id)
                .map(Holder.Reference::value)
                .orElseGet(() -> {

                    return null;
                });

    }


    public static void removeSpellFromLoadout(ServerPlayer player, Identifier spell, int slot) {

        PlayerData old = player.getData(PLAYER_DATA);



        EnumMap<SpellSlot,Identifier> spellmap= new EnumMap<>(old.loadedSpells());

        spellmap.remove(SpellSlot.BY_ID.apply(slot));


        PlayerData updated = new PlayerData(old.resourceamount(),spellmap,old.spellbook(),old.spellStackMap());


        player.setData(PLAYER_DATA,updated);



        removePlayerSpellMessage(player,spell);






    }

    public static SpellStack getOrCreateStack(Map<Identifier,SpellStack> spellStackMap, Spell spell) {



        return spellStackMap.containsKey(SpellRegistration.SPELL_REGISTRY.getKey(spell)) ? spellStackMap.get(SpellRegistration.SPELL_REGISTRY.getKey(spell)) : new SpellStack(spell);




    }

    public static SpellStack getOrCreateStack(Player player, Spell spell) {

        Map<Identifier, SpellStack> m = getmutuablePlayerSpellStacks(player);


        return getOrCreateStack(m,spell);






    }


    public static void updateStack(Player player, SpellStack stack) {

        PlayerData old = player.getData(PLAYER_DATA);

        HashMap<Identifier, SpellStack> spells = getmutuablePlayerSpellStacks(player);


        Identifier id = getIDFromSpell(stack.spell);

        spells.put(id,stack);


        PlayerData newdata = new PlayerData(old.resourceamount(),old.loadedSpells(),old.spellbook(),spells);


        player.setData(PLAYER_DATA,newdata);





    }



    public static HashMap<Identifier,SpellStack> getmutuablePlayerSpellStacks(Player player) {


        PlayerData data = player.getData(AttachmentRegistration.PLAYER_DATA);
        HashMap<Identifier,SpellStack> update = new HashMap<>(data.spellStackMap());




        return update;
    }

public static Identifier getIDFromSpell(Spell spell) {



        return SpellRegistration.SPELL_REGISTRY.getKey(spell);

}

public static void addPlayerSpellMessage(ServerPlayer player, int slot, Spell spell) {

    PacketDistributor.sendToPlayer(player,new SpellAddMessage(slot,getOrCreateStack(player,spell)));




}

public static void removePlayerSpellMessage(ServerPlayer player, Identifier spell) {


        PacketDistributor.sendToPlayer(player, new SpellRemoveMessage(spell));



}

public static int getSlotFromSpell(ServerPlayer player, Identifier spell) {


        PlayerData playerdata = player.getData(PLAYER_DATA);


    for (Map.Entry<SpellSlot, Identifier> entry : playerdata.loadedSpells().entrySet()) {
        Identifier value = entry.getValue();
        if (value != null && value.toString().equalsIgnoreCase(spell.toString())) {
            return entry.getKey().ordinal();
        }
    }
    return -1;
}






    public static void removeSpellFromSpellbook(Identifier spell, ServerPlayer player) {


        PlayerData old = player.getData(PLAYER_DATA);
        List<Identifier> newList = new ArrayList<>(old.spellbook());





        newList.remove(spell);
        PlayerData updated = new PlayerData(old.resourceamount(),old.loadedSpells(),newList,old.spellStackMap());



        player.setData(PLAYER_DATA,updated);


        removeSpellFromLoadout(player,spell,1);

        removePlayerSpellMessage(player,spell);

    }
}
