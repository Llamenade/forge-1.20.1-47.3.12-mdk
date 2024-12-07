package com.llamenade.mobrelics.event;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.entity.ModEntities;
import com.llamenade.mobrelics.entity.custom.EvokerPlatypusEntity;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MobRelics.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents {
    public static void entityAttributeEvent(EntityAttributeCreationEvent event) {
        event.put(ModEntities.EVOKERPLATYPUS.get(), EvokerPlatypusEntity.setAttributes());
    }
}
