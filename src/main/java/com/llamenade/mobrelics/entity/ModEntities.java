package com.llamenade.mobrelics.entity;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.entity.custom.EvokerPlatypusEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MobRelics.MODID);

    public static final RegistryObject<EntityType<EvokerPlatypusEntity>> EVOKERPLATYPUS =
            ENTITY_TYPES.register("evokerplatypus",
                    ()-> EntityType.Builder.of(EvokerPlatypusEntity::new, MobCategory.CREATURE)
                            .sized(1.5f, 1.75f)
                            .build(new ResourceLocation(MobRelics.MODID, "evokerplatypus").toString()));

    public static void register(IEventBus eventBus){
        ENTITY_TYPES.register(eventBus);
    }
}
