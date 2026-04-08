package com.llamenade.mobrelics.event;

import com.llamenade.mobrelics.MobRelics;

import com.llamenade.mobrelics.block.entity.ModBlockEntities;
import com.llamenade.mobrelics.block.entity.client.HoveringBlockModel;
import com.llamenade.mobrelics.block.entity.client.HoveringBlockRenderer;
import com.llamenade.mobrelics.entity.client.EvokerpModel;
import com.llamenade.mobrelics.entity.client.FlamemanModel;
import com.llamenade.mobrelics.entity.client.ModModelLayers;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MobRelics.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.EVOKERPLATYPUS_LAYER, EvokerpModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.FLAMEMAN_LAYER, FlamemanModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.HOVERING_BLOCK_ENTITY_LAYER, HoveringBlockModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.HOVERING_BLOCK_ENTITY.get(), HoveringBlockRenderer::new);
    }


}
