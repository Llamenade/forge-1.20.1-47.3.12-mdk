package com.llamenade.mobrelics.item;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.entity.ModEntities;
import com.llamenade.mobrelics.item.armor.PlatformSocksItem;
import com.llamenade.mobrelics.item.custom.*;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MobRelics.MODID);

    public static final RegistryObject<Item> BUBBLE = ITEMS.register("bubble",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ENDERITE_SWORD = ITEMS.register("enderite_sword",
            ()-> new SwordItem(ModToolTiers.ENDERITE, 4,-2, new Item.Properties()));
    public static final RegistryObject<Item> ENDERITE_PICKAXE = ITEMS.register("enderite_pickaxe",
            ()-> new PickaxeItem(ModToolTiers.ENDERITE, 1, -2.8f, new Item.Properties()));
    public static final RegistryObject<Item> ENDERITE_AXE = ITEMS.register("enderite_axe",
            ()-> new AxeItem(ModToolTiers.ENDERITE, 6,-3, new Item.Properties()));
    public static final RegistryObject<Item> ENDERITE_SHOVEL = ITEMS.register("enderite_shovel",
            ()-> new ShovelItem(ModToolTiers.ENDERITE, 1,-3, new Item.Properties()));
    public static final RegistryObject<Item> ENDERITE_HOE = ITEMS.register("enderite_hoe",
            ()-> new HoeItem(ModToolTiers.ENDERITE, 1,-3, new Item.Properties()));
    public static final RegistryObject<Item> ENDERITE_HELMET = ITEMS.register("enderite_helmet",
            ()-> new ModArmorItem(ModArmorMaterials.ENDERITE, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> ENDERITE_CHESTPLATE = ITEMS.register("enderite_chestplate",
            ()-> new ArmorItem(ModArmorMaterials.ENDERITE, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> ENDERITE_LEGGINGS = ITEMS.register("enderite_leggings",
            ()-> new ArmorItem(ModArmorMaterials.ENDERITE, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> ENDERITE_BOOTS = ITEMS.register("enderite_boots",
            ()-> new ArmorItem(ModArmorMaterials.ENDERITE, ArmorItem.Type.BOOTS, new Item.Properties()));
    public static final RegistryObject<Item> PLATFORMSOCKS = ITEMS.register("platformsocks",
            ()-> new PlatformSocksItem(ModArmorMaterials.PLATFORM, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> MISSINGHAND = ITEMS.register("missinghand",
            ()-> new RideEntityItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> BUBBLEGUMGUN = ITEMS.register("bubblegumgun2d",
            ()-> new BubbleGumGunItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> PINKBUBBLE = ITEMS.register("pinkbubble",
            ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> STAFFOFEVOCATION = ITEMS.register("staffofevocation",
            ()-> new AnimatedItem(new Item.Properties().rarity(Rarity.EPIC).stacksTo(1)));

    public static final RegistryObject<Item> ENDERCROOK = ITEMS.register("endercrook",
            ()-> new EnderCrook(new Item.Properties().rarity(Rarity.EPIC).stacksTo(1)));

    public static final RegistryObject<Item> VILLAGERMEAT = ITEMS.register("villagermeat", ()-> new Item(new Item.Properties().food(ModFoods.VILLAGERMEAT)));
    public static final RegistryObject<Item> VILLAGERBRAIN = ITEMS.register("villagerbrain", ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ENDERITE = ITEMS.register("enderite", ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ENDERITEKEY = ITEMS.register("enderitekey", ()-> new Item(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> EMBERITE_BAR = ITEMS.register("emberite_bar", ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> EMBERITE_NUGGET = ITEMS.register("emberite_nugget", ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> EMBERITE_SCRAP = ITEMS.register("emberite_scrap", ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> EMBERITE_UPGRADE_SMITHING_TEMPLATE = ITEMS.register("emberite_upgrade_smithing_template", ()-> new EmberiteUpgradeItem(new Item.Properties()));


    public static final RegistryObject<Item> RAWENDERITE = ITEMS.register("rawenderite", ()-> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ENDERITESCRAP = ITEMS.register("enderitescrap", ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ENDERITEUPGRADE = ITEMS.register("enderiteupgrade", ()-> new EnderiteUpgradeItem(new Item.Properties()));

    public static final RegistryObject<Item> EVOKERCHARM = ITEMS.register("evokercharm", ()-> new EvokerCharmItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> WOODENCROOK = ITEMS.register("woodencrook", ()-> new WoodenCrookItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> STONECROOK = ITEMS.register("stonecrook", ()-> new StoneCrookItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> IRONCROOK = ITEMS.register("ironcrook", ()-> new IronCrookItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> GOLDENCROOK = ITEMS.register("goldencrook", ()-> new GoldenCrookItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> DIAMONDCROOK = ITEMS.register("diamondcrook", ()-> new DiamondCrookItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> EMERALDCROOK = ITEMS.register("emeraldcrook", ()-> new EmeraldCrookItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> NETHERITECROOK = ITEMS.register("netheritecrook", ()-> new NetheriteCrookItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> ENDERITECROOK = ITEMS.register("enderitecrook", ()-> new EnderiteCrookItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> ZOMBIECROOK = ITEMS.register("zombiecrook", ()-> new ZombieCrookItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> BUBBLEGUN = ITEMS.register("bubblegun", ()-> new BubbleGunItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> INFINIPEARL = ITEMS.register("infinipearl", ()-> new InfiniPearlItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> WITCHSTAFF = ITEMS.register("witchstaff", ()-> new WitchStaffItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> FLAMEHALBERD = ITEMS.register("flamehalberd", ()-> new FlameHalberdItem(new Item.Properties().stacksTo(1).durability(500)));
    public static final RegistryObject<Item> BLAZESWORD = ITEMS.register("blazesword", ()-> new BlazeSwordItem(new Item.Properties().stacksTo(1).durability(500)));
    public static final RegistryObject<Item> EMBERITE_SWORD = ITEMS.register("emberite_sword", ()-> new EmberiteSwordItem(new Item.Properties().stacksTo(1).durability(500)));

    public static final RegistryObject<Item> EVOKERPLATYPUS_SPAWN_EGG = ITEMS.register("evokerplatypus_spawn_egg", ()-> new ForgeSpawnEggItem(ModEntities.EVOKERPLATYPUS, 0x7e9680, 0xc5d1c5, new Item.Properties()));

    public static final RegistryObject<Item> FLAMEMAN_SPAWN_EGG = ITEMS.register("flameman_spawn_egg", ()-> new ForgeSpawnEggItem(ModEntities.FLAMEMAN, 0x7e9680, 0xc5d1c5, new Item.Properties()));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
