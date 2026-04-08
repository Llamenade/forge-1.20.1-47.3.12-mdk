package com.llamenade.mobrelics.block.entity;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.block.ModBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MobRelics.MODID);

    public static final RegistryObject<BlockEntityType<HoveringBlockEntity>> HOVERING_BLOCK_ENTITY =
            BLOCK_ENTITIES.register("hovering_block",
                    () -> BlockEntityType.Builder.of(HoveringBlockEntity::new, ModBlocks.HOVERING_BLOCK.get()).build(null));

    public static final RegistryObject<BlockEntityType<EyeSensorBlockEntity>> EYE_SENSOR_ENTITY =
            BLOCK_ENTITIES.register("eye_sensor",
                    () -> BlockEntityType.Builder.of(EyeSensorBlockEntity::new, ModBlocks.EYE_SENSOR.get()).build(null));



    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
