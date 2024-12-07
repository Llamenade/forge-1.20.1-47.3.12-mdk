package com.llamenade.mobrelics.item;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.entity.ModEntities;
import com.llamenade.mobrelics.item.custom.EvokerCharmItem;
import com.llamenade.mobrelics.item.custom.AnimatedItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MobRelics.MODID);

    public static final RegistryObject<Item> STAFFOFEVOCATION = ITEMS.register("staffofevocation",
            ()-> new AnimatedItem(new Item.Properties().rarity(Rarity.EPIC).stacksTo(1)));

    public static final RegistryObject<Item> VILLAGERMEAT = ITEMS.register("villagermeat", ()-> new Item(new Item.Properties().food(ModFoods.VILLAGERMEAT)));

    public static final RegistryObject<Item> ENDERITE = ITEMS.register("enderite", ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAWENDERITE = ITEMS.register("rawenderite", ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ENDERITESCRAP = ITEMS.register("enderitescrap", ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> EVOKERCHARM = ITEMS.register("evokercharm", ()-> new EvokerCharmItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> EVOKER_PLATYPUS_SPAWN_EGG = ITEMS.register("evoker_platypus_spawn_egg",
            ()-> new ForgeSpawnEggItem(ModEntities.EVOKERPLATYPUS, 0xD67E36, 0x1D0D00, new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
