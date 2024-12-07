package com.llamenade.mobrelics.item;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.client.CreativeModeTabSearchRegistry;
import net.minecraftforge.common.CreativeModeTabRegistry;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(modid = MobRelics.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MobRelics.MODID);
    public static final RegistryObject<CreativeModeTab> MOB_RELICS = CREATIVE_MODE_TABS.register("mobrelics_tab",
            ()-> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.EVOKERCHARM.get()))
                    .title(Component.translatable("creativetab.mobrelics_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.EVOKERCHARM.get());
                        pOutput.accept(ModItems.EVOKER_PLATYPUS_SPAWN_EGG.get());
                        pOutput.accept(ModItems.VILLAGERMEAT.get());
                        pOutput.accept(ModItems.STAFFOFEVOCATION.get());
                        pOutput.accept(ModBlocks.VILLAGERMEATBLOCK.get());
                        pOutput.accept(ModBlocks.BEEFBLOCK.get());
                        pOutput.accept(ModBlocks.ENDERITEORE.get());
                        pOutput.accept(ModItems.ENDERITE.get());
                        pOutput.accept(ModItems.RAWENDERITE.get());
                        pOutput.accept(ModItems.ENDERITESCRAP.get());
                        pOutput.accept(ModBlocks.ENDERITEBLOCK.get());
                    })
                    .build());



    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
