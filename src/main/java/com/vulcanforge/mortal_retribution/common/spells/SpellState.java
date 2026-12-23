package com.vulcanforge.mortal_retribution.common.spells;

public enum SpellState {


    STANDBY(0),
    WINDUP(1),
    CAST(2),
    RECOVERY(3),
    CHANNELING(4);

    public final int id;

    SpellState(int id) {
        this.id = id;
    }


    public static SpellState fromId(int id) {
        for (SpellState state : values()) {
            if (state.id == id) {
                return state;
            }
        }
        return STANDBY;
    }
}
