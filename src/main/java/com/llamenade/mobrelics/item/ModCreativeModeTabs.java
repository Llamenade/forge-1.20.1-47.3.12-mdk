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
                        pOutput.accept(ModItems.VILLAGERMEAT.get());
                        pOutput.accept(ModItems.VILLAGERBRAIN.get());
                        pOutput.accept(ModItems.MISSINGHAND.get());
                        pOutput.accept(ModItems.STAFFOFEVOCATION.get());
                        pOutput.accept(ModItems.ENDERCROOK.get());
                        pOutput.accept(ModItems.INFINIPEARL.get());
                        pOutput.accept(ModItems.WITCHSTAFF.get());
                        pOutput.accept(ModBlocks.VILLAGERMEATBLOCK.get());
                        pOutput.accept(ModBlocks.BEEFBLOCK.get());
                        pOutput.accept(ModBlocks.ENDERITEORE.get());
                        pOutput.accept(ModItems.ENDERITE.get());
                        pOutput.accept(ModItems.RAWENDERITE.get());
                        pOutput.accept(ModItems.ENDERITESCRAP.get());
                        pOutput.accept(ModBlocks.ENDERITEBLOCK.get());
                        pOutput.accept(ModBlocks.HOVERING_BLOCK.get());
                        pOutput.accept(ModBlocks.EYE_SENSOR.get());
                        pOutput.accept(ModItems.ENDERITEUPGRADE.get());
                        pOutput.accept(ModItems.ENDERITEKEY.get());
                        pOutput.accept(ModBlocks.ETHEREAL_OBSIDIAN.get());
                        pOutput.accept(ModItems.EVOKERPLATYPUS_SPAWN_EGG.get());
                        pOutput.accept(ModItems.FLAMEMAN_SPAWN_EGG.get());
                        pOutput.accept(ModItems.WOODENCROOK.get());
                        pOutput.accept(ModItems.STONECROOK.get());
                        pOutput.accept(ModItems.IRONCROOK.get());
                        pOutput.accept(ModItems.GOLDENCROOK.get());
                        pOutput.accept(ModItems.DIAMONDCROOK.get());
                        pOutput.accept(ModItems.EMERALDCROOK.get());
                        pOutput.accept(ModItems.NETHERITECROOK.get());
                        pOutput.accept(ModItems.ENDERITECROOK.get());
                        pOutput.accept(ModItems.ZOMBIECROOK.get());
                        pOutput.accept(ModItems.BUBBLEGUN.get());
                        pOutput.accept(ModItems.BUBBLEGUMGUN.get());
                        pOutput.accept(ModItems.ENDERITE_SWORD.get());
                        pOutput.accept(ModItems.ENDERITE_PICKAXE.get());
                        pOutput.accept(ModItems.ENDERITE_AXE.get());
                        pOutput.accept(ModItems.ENDERITE_SHOVEL.get());
                        pOutput.accept(ModItems.ENDERITE_HOE.get());
                        pOutput.accept(ModItems.ENDERITE_HELMET.get());
                        pOutput.accept(ModItems.ENDERITE_CHESTPLATE.get());
                        pOutput.accept(ModItems.ENDERITE_LEGGINGS.get());
                        pOutput.accept(ModItems.ENDERITE_BOOTS.get());
                        pOutput.accept(ModBlocks.EMBERITEBRICKS.get());
                        pOutput.accept(ModBlocks.EMBERITEBRICKS_PILLAR.get());
                        pOutput.accept(ModBlocks.CHISELED_EMBERITEBRICKS.get());
                        pOutput.accept(ModBlocks.EMBERITEBRICKS_SLAB.get());
                        pOutput.accept(ModBlocks.EMBERITEBRICKS_STAIRS.get());
                        pOutput.accept(ModBlocks.EMBERITEBRICKS_WALL.get());
                        pOutput.accept(ModBlocks.EMBERITEBRICKS_FENCE.get());
                        pOutput.accept(ModBlocks.EMBERITEBRICKS_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.EMBERITE_DUNGEON_DOOR.get());
                        pOutput.accept(ModBlocks.LOCKED_EMBERITE_DUNGEON_DOOR.get());
                        pOutput.accept(ModBlocks.MOLTENEMBERITEBRICKS.get());
                        pOutput.accept(ModBlocks.CHISELED_MOLTENEMBERITEBRICKS.get());
                        pOutput.accept(ModBlocks.MOLTENEMBERITEBRICKS_SLAB.get());
                        pOutput.accept(ModBlocks.MOLTENEMBERITEBRICKS_STAIRS.get());
                        pOutput.accept(ModBlocks.MOLTENEMBERITEBRICKS_WALL.get());
                        pOutput.accept(ModBlocks.MOLTENEMBERITEBRICKS_FENCE.get());
                        pOutput.accept(ModBlocks.MOLTENEMBERITEBRICKS_FENCE_GATE.get());
                        pOutput.accept(ModItems.BLAZESWORD.get());
                        pOutput.accept(ModItems.EMBERITE_BAR.get());
                        pOutput.accept(ModItems.EMBERITE_NUGGET.get());
                        pOutput.accept(ModItems.EMBERITE_SCRAP.get());
                        pOutput.accept(ModItems.EMBERITE_UPGRADE_SMITHING_TEMPLATE.get());
                        pOutput.accept(ModItems.EMBERITE_SWORD.get());
                        pOutput.accept(ModItems.FLAMEHALBERD.get());
                        pOutput.accept(ModBlocks.REESE_BLOCK.get());
                        pOutput.accept(ModItems.PLATFORMSOCKS.get());



                    })
                    .build());



    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
