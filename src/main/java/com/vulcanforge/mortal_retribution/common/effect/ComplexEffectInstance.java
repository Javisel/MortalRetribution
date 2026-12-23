package com.vulcanforge.mortal_retribution.common.effect;

import com.vulcanforge.mortal_retribution.common.utilities.StringKeys;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.common.util.ValueIOSerializable;

import java.util.UUID;

import static com.vulcanforge.mortal_retribution.common.utilities.StringKeys.*;

public class ComplexEffectInstance implements ValueIOSerializable {

    private CompoundTag data = new CompoundTag();
    private UUID sourceUUID;
    private UUID instanceID;

    public ComplexEffectInstance (UUID instanceID,LivingEntity applier, int durationIn) {

        this.instanceID=instanceID;
        sourceUUID=applier.getUUID();
        data.putInt(DURATION,durationIn);




    }

    public ComplexEffectInstance (UUID instanceID,LivingEntity applier, int durationIn, int tickrate) {

        this.instanceID=instanceID;
        sourceUUID=applier.getUUID();
        data.putInt(DURATION,durationIn);
        data.putInt(TICK_RATE,tickrate);



    }
    public ComplexEffectInstance (UUID instanceID,LivingEntity applier, int durationIn, int tickrate, double power) {

        this.instanceID=instanceID;
        sourceUUID=applier.getUUID();
        data.putInt(DURATION,durationIn);
        data.putInt(TICK_RATE,tickrate);
        data.putDouble(POWER,power);


    }







    @Override
    public void serialize(ValueOutput output) {
        output.store("data", CompoundTag.CODEC, data);
        if (sourceUUID != null) {
            output.putString(StringKeys.SOURCE_UUID, sourceUUID.toString());
            output.putString(StringKeys.INSTANCE_ID,instanceID.toString());
        }
    }

    @Override
    public void deserialize(ValueInput input) {
        this.data = input.read("data", CompoundTag.CODEC).orElse(new CompoundTag());
        this.sourceUUID = input.getString(StringKeys.SOURCE_UUID)
                .map(UUID::fromString)
                .orElse(null);
        this.instanceID = input.getString(StringKeys.INSTANCE_ID)
                .map(UUID::fromString)
                .orElse(null);


    }

    public int getDuration() {







        return data.getInt(DURATION).get();
    }

    public void setDuration(int durationIn) {



        data.putInt(DURATION,durationIn);




    }

    public UUID getSourceUUID() {


        return sourceUUID;
    }

    public int getTickRate() {



        return data.getIntOr("tick_rate",20);
    }

    public double getPower(){


        return data.getDoubleOr(StringKeys.POWER,0);
    }

    public void setPower(double power) {

        data.putDouble(StringKeys.POWER,power);
    }

    public UUID getInstanceID() {


        return instanceID;
    }





}
