package com.llamenade.mobrelics.sounds;

import com.llamenade.mobrelics.MobRelics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, MobRelics.MODID);

    public static final RegistryObject<SoundEvent> PLATYPUSCLICKS = registerSoundEvents("platypusclicks");
    public static final RegistryObject<SoundEvent> BUBBLESOUNDS = registerSoundEvents("bubblesounds");
    public static final RegistryObject<SoundEvent> BUBBLESOUNDS1 = registerSoundEvents("bubblesounds1");


    private static RegistryObject<SoundEvent> registerSoundEvents(String name) {
        return SOUND_EVENTS.register(name, ()-> SoundEvent.createVariableRangeEvent(new ResourceLocation(MobRelics.MODID, name)));
    }

    public static void register(IEventBus eventBus) {
        SOUND_EVENTS.register(eventBus);
    }

}
