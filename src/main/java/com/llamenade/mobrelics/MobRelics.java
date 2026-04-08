package com.llamenade.mobrelics;

import com.llamenade.mobrelics.block.ModBlocks;
import com.llamenade.mobrelics.block.entity.ModBlockEntities;
import com.llamenade.mobrelics.block.entity.client.HoveringBlockModel;
import com.llamenade.mobrelics.block.entity.client.HoveringBlockRenderer;
import com.llamenade.mobrelics.effect.ModEffects;
import com.llamenade.mobrelics.entity.ModEntities;
import com.llamenade.mobrelics.entity.client.CustomProjectileRenderer;
import com.llamenade.mobrelics.entity.client.EvokerPlatypusRenderer;
import com.llamenade.mobrelics.entity.client.FlamemanRenderer;
import com.llamenade.mobrelics.entity.client.ModModelLayers;
import com.llamenade.mobrelics.event.CustomInteractionHandler;
import com.llamenade.mobrelics.item.ModCreativeModeTabs;
import com.llamenade.mobrelics.item.ModItems;
import com.llamenade.mobrelics.item.client.ModNetworking;
import com.llamenade.mobrelics.sounds.ModSounds;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;
import software.bernie.geckolib.GeckoLib;

@Mod(MobRelics.MODID)
public class MobRelics {

    public static final String MODID = "mobrelics";
    private static final Logger LOGGER = LogUtils.getLogger();


    public MobRelics() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(CustomInteractionHandler.class);


        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModEntities.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModSounds.register(modEventBus);
        ModEffects.register(modEventBus);
        GeckoLib.initialize();


        ModCreativeModeTabs.register(modEventBus);

        modEventBus.addListener(this::addCreative);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.STAFFOFEVOCATION);
            event.accept(ModItems.EVOKERCHARM);
        }
        if(event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.VILLAGERMEAT);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(ModEntities.EVOKERPLATYPUS.get(), EvokerPlatypusRenderer::new);
            EntityRenderers.register(ModEntities.FLAMEMAN.get(), FlamemanRenderer::new);
            EntityRenderers.register(ModEntities.BUBBLE_PROJECTILE.get(), ThrownItemRenderer::new);
            EntityRenderers.register(ModEntities.PINK_BUBBLE_PROJECTILE.get(), ThrownItemRenderer::new);
            EntityRenderers.register(ModEntities.BIG_BUBBLE_PROJECTILE.get(), CustomProjectileRenderer::new);
            EntityRenderers.register(ModEntities.PINK_BIG_BUBBLE_PROJECTILE.get(), CustomProjectileRenderer::new);
            BlockEntityRenderers.register(ModBlockEntities.HOVERING_BLOCK_ENTITY.get(), HoveringBlockRenderer::new);

        }
    }
}
