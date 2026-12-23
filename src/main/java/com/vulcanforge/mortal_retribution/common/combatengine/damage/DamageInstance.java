package com.vulcanforge.mortal_retribution.common.combatengine.damage;

import com.vulcanforge.mortal_retribution.common.spells.SpellStack;
import dev.latvian.mods.rhino.Context;
import dev.latvian.mods.rhino.ContextFactory;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

import static com.vulcanforge.mortal_retribution.common.utilities.StringKeys.*;

public class DamageInstance {

    private Object damageDevice;
    private  double baseAmount;
    private double mitigatedAmount = 0;
    private final DamageTypes DamageTypes;


    ArrayList<DamageModifier> modifiers = new ArrayList<>();

    public ArrayList<DamageFlags> flags = new ArrayList<>();




    public DamageInstance(DamageTypes type, double amount) {

        this.baseAmount =amount;
        this.DamageTypes=type;

    }

    private DamageInstance(DamageTypes type, double amount, DamageFlags...flags) {

        this.baseAmount =amount;
        this.DamageTypes=type;
        this.flags.addAll(List.of(flags));

    }

    public DamageInstance(DamageTypes type) {
        this.DamageTypes=type;
    }


    public static DamageInstance getGenericProcInstance(DamageTypes DamageTypes, double baseAmount) {

        return new DamageInstance(DamageTypes,baseAmount);


    }

    public static DamageInstance genericWeaponDamage(DamageTypes DamageTypes, double baseAmount, ItemStack weapon, boolean isMelee) {



        DamageInstance instance  =new DamageInstance(DamageTypes,baseAmount);

        instance.damageDevice=weapon;
        if (isMelee) {
            instance.flags.add(DamageFlags.IS_MELEE);

        }
        instance.setProcWeaponEffects();
        instance.setProcTrinketEffects();
        instance.setProcWeaponEffects();
        instance.setProcInventoryEffects();
        instance.setCanCritical();
        instance.setCanStatus();
        return  instance;

    }





    public boolean isMitigated() {

        return  flags.contains(DamageFlags.IS_MITIGATED);
    }

    public void setMitigateDamage(float amount) {

        mitigatedAmount=amount;
        flags.add(DamageFlags.IS_MITIGATED);
    }


    public boolean doesProcWeaponHitEffects() {

        return  flags.contains(DamageFlags.CAN_PROC_WEAPON_EFFECTS);
    }


    public Object getDamageDevice() {
        return damageDevice;
    }


    public double getBaseAmount() {
        return baseAmount;
    }

    public double getMitigatedAmount() {
        return mitigatedAmount;
    }

    public DamageTypes getDamageType() {
        return DamageTypes;
    }

    public ArrayList<DamageFlags> getFlags() {
        return flags;
    }


    public void setDamageDevice(Object damageDevice) {
        this.damageDevice = damageDevice;
    }

    public void setBaseAmount(double baseAmount) {
        this.baseAmount = baseAmount;
    }

    public void setMitigatedAmount(double mitigatedAmount) {
        this.mitigatedAmount = mitigatedAmount;
    }

    public void setFlags(ArrayList<DamageFlags> flags) {
        this.flags = flags;
    }

    public boolean isCritical() {

        return  flags.contains(DamageFlags.CRITICAL_STRIKE);
    }


    public void addCritical(DamageModifier criticalInstance){


        modifiers.add(criticalInstance);
        flags.add(DamageFlags.CRITICAL_STRIKE);
    }

    public int getCriticalInstanceCount() {


        int result = 0;


        for (DamageFlags flag : flags) {

            if (flag.equals(DamageFlags.CRITICAL_STRIKE)) {
                result++;
            }

        }


        return  result;


    }



    public boolean isStatus() {


        return  flags.contains(DamageFlags.IS_STATUS);
    }


    public void setStatus(){

        flags.add(DamageFlags.IS_STATUS);
    }



    public double getPreMitigatedValue() {


        double result;

        double flats = 0;
        double base_multipliers = 0;
        double total_multipliers = 1;

        for(DamageModifier modifier : modifiers) {



            switch (modifier.operation) {


                case ADDITION -> {
                    flats+=modifier.amount;
                }
                case MULTIPLE_BASE -> {

                    base_multipliers+=baseAmount* modifier.amount;
                }
                case MULTIPLE_TOTAL -> {

                    total_multipliers+=  modifier.amount;
                }
            }








        }





        result = (baseAmount + flats + base_multipliers) * total_multipliers;






        return  result;
    }


    public void addModifier(DamageModifier modifier) {


        modifiers.add(modifier);

    }

    public boolean isArea() {

        return  flags.contains(DamageFlags.IS_AREA);
    }


    public  boolean isMagical() {


        return  DamageTypes.isMagical();
    }

    public  boolean canCritical() {


        return  flags.contains(DamageFlags.CAN_CRITICAL);
    }

    public boolean isCancelled() {

        return  flags.contains(DamageFlags.CANCELED);
    }

    public void cancel() {

        flags.add(DamageFlags.CANCELED);
    }


    public boolean isMelee() {

        return  flags.contains(DamageFlags.IS_MELEE);
    }



    public void setProcWeaponEffects() {

        flags.add(DamageFlags.CAN_PROC_WEAPON_EFFECTS);
    }


    public void setProcSpellEffects() {


        flags.add(DamageFlags.CAN_PROC_SPELL_EFFECTS);
    }

    public void setProcTrinketEffects() {

        flags.add(DamageFlags.CAN_PROC_TRINKET_EFFECTS);
    }

    public void setProcArmorEffects() {

        flags.add(DamageFlags.CAN_PROC_ARMOR_ITEM_EFFECTS);
    }

    public void setProcInventoryEffects() {

        flags.add(DamageFlags.CAN_PROC_INVENTORY_ITEM_EFFECTS);
    }



    public void setCanCritical() {

        flags.add(DamageFlags.CAN_CRITICAL);
    }
    public void setCanStatus() {

        flags.add(DamageFlags.CAN_STATUS);
    }


    public boolean canStatus() {
        return flags.contains(DamageFlags.CAN_STATUS);
    }
}