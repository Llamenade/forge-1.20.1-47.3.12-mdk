package com.llamenade.mobrelics.entity.trades;

public interface IDontRenderFire {

    default boolean canRenderOnFire() {
        return false;
    }

}