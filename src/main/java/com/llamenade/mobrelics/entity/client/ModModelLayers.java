package com.llamenade.mobrelics.entity.client;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.block.entity.client.HoveringBlockModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class ModModelLayers {
    public static final ModelLayerLocation EVOKERPLATYPUS_LAYER = new ModelLayerLocation(
            new ResourceLocation(MobRelics.MODID, "evokerplatypus_layer"), "main");
    public static final ModelLayerLocation FLAMEMAN_LAYER = new ModelLayerLocation(
            new ResourceLocation(MobRelics.MODID, "flameman_layer"), "main");


    public static final ModelLayerLocation HOVERING_BLOCK_ENTITY_LAYER =
            new ModelLayerLocation(new ResourceLocation("mobrelics", "hovering_block_entity"), "main");
}
