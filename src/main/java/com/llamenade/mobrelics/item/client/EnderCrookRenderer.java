package com.llamenade.mobrelics.item.client;

import com.llamenade.mobrelics.item.custom.EnderCrook;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class EnderCrookRenderer extends GeoItemRenderer<EnderCrook> {
    public EnderCrookRenderer() {
        super(new EnderCrookModel());
    }
}
