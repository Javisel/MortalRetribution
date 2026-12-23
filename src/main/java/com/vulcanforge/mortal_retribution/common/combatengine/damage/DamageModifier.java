package com.vulcanforge.mortal_retribution.common.combatengine.damage;

import com.vulcanforge.mortal_retribution.common.utilities.StringKeys;
import net.minecraft.nbt.CompoundTag;

import java.util.UUID;

import static com.vulcanforge.mortal_retribution.common.utilities.StringKeys.ORIGINAL_AMOUNT;
import static org.lwjgl.util.freetype.PS_Private.UNIQUE_ID;

public class DamageModifier {

    final UUID id;
    final String name;
    final Operation operation;
    final double amount;

    public DamageModifier(UUID id, String name, Operation operation, double amount) {
        this.id = id;
        this.name = name;
        this.operation = operation;
        this.amount = amount;
    }

    public DamageModifier(  String name, Operation operation, double amount) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.operation = operation;
        this.amount = amount;
    }


    public CompoundTag toCompoundTag( ) {

        CompoundTag tag = new CompoundTag();

        tag.putString(StringKeys.UNIQUE_ID, String.valueOf(id));
        tag.putString(StringKeys.NAME,name);
        tag.putDouble(ORIGINAL_AMOUNT,amount);
        tag.putString(StringKeys.OPERATION,operation.toString());
        return  tag;
    }

    public static DamageModifier fromNBT(CompoundTag tag) {



        return  new DamageModifier(UUID.fromString(tag.getString(StringKeys.UNIQUE_ID).get()),tag.getString(StringKeys.NAME).get(),Operation.valueOf(tag.getString(StringKeys.OPERATION).get()),tag.getDouble(ORIGINAL_AMOUNT).get()  );


    }




    public enum Operation {

        ADDITION,
        MULTIPLE_BASE,
        MULTIPLE_TOTAL


    }

}