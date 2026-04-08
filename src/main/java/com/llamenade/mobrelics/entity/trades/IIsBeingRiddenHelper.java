package com.llamenade.mobrelics.entity.trades;

import net.minecraft.world.entity.Entity;

public interface IIsBeingRiddenHelper {

    public default boolean isBeingRidden() {
        if(this instanceof Entity) {
            return !((Entity)this).getPassengers().isEmpty();
        }
        return false;
    }

}
