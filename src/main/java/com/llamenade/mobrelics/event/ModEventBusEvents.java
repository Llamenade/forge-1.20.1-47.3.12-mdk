package com.llamenade.mobrelics.event;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.entity.ModEntities;
import com.llamenade.mobrelics.entity.custom.EvokerPlatypusEntity;

import com.llamenade.mobrelics.entity.custom.FlamemanEntity;
import com.llamenade.mobrelics.item.ModItems;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MobRelics.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.EVOKERPLATYPUS.get(), EvokerPlatypusEntity.createAttributes().build());
        event.put(ModEntities.FLAMEMAN.get(), FlamemanEntity.createAttributes().build());
    }




}
