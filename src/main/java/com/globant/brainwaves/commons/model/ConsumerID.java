package com.globant.brainwaves.commons.model;

public enum ConsumerID{
    DEFAULT,
    CORE_ENGINE,
    BW_MATCHER,
    THINK_GEAR,
    THINK_GEAR_FX,
    ;


    @Override
    public String toString() {
        return this.name();
    }
}
