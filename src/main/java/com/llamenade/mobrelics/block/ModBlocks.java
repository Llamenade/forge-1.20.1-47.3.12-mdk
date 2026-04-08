package com.llamenade.mobrelics.block;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.block.custom.*;
import com.llamenade.mobrelics.item.ModItems;
import net.minecraft.client.resources.model.Material;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BannerItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraftforge.client.model.obj.ObjMaterialLibrary;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MobRelics.MODID);

    public static final RegistryObject<Block> VILLAGERMEATBLOCK = registerBlock("villagermeatblock",
            ()-> new Block(BlockBehaviour.Properties.copy(Blocks.SCULK)));
    public static final RegistryObject<Block> BEEFBLOCK = registerBlock("beefblock",
            ()-> new Block(BlockBehaviour.Properties.copy(Blocks.SCULK)));
    public static final RegistryObject<Block> ENDERITEBLOCK = registerBlock("enderiteblock",
            ()-> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)));
    public static final RegistryObject<Block> ETHEREAL_OBSIDIAN = registerBlock("ethereal_obsidian",
            ()-> new Block(BlockBehaviour.Properties.copy(Blocks.OBSIDIAN)));
    public static final RegistryObject<Block> REESE_BLOCK = registerBlock("reese_block",
            ()-> new Block(BlockBehaviour.Properties.copy(Blocks.OBSIDIAN)));
    public static final RegistryObject<Block> MOLTENEMBERITEBRICKS = registerBlock("moltenemberitebricks",
            ()-> new MagmaBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> EMBERITEBRICKS = registerBlock("emberitebricks",
            ()-> new Block(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> EMBERITEBRICKS_PILLAR = registerBlock("emberitebricks_pillar",
            ()-> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> CHISELED_MOLTENEMBERITEBRICKS = registerBlock("chiseled_moltenemberitebricks",
            ()-> new MagmaBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> CHISELED_EMBERITEBRICKS = registerBlock("chiseled_emberitebricks",
            ()-> new Block(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> MOLTENEMBERITEBRICKS_STAIRS = registerBlock("moltenemberitebricks_stairs",
            ()-> new StairBlock(() -> ModBlocks.MOLTENEMBERITEBRICKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> EMBERITEBRICKS_STAIRS = registerBlock("emberitebricks_stairs",
            ()-> new StairBlock(() -> ModBlocks.EMBERITEBRICKS.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> MOLTENEMBERITEBRICKS_SLAB = registerBlock("moltenemberitebricks_slab",
            ()-> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> EMBERITEBRICKS_SLAB = registerBlock("emberitebricks_slab",
            ()-> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> MOLTENEMBERITEBRICKS_FENCE = registerBlock("moltenemberitebricks_fence",
            ()-> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> EMBERITEBRICKS_FENCE = registerBlock("emberitebricks_fence",
            ()-> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> MOLTENEMBERITEBRICKS_FENCE_GATE = registerBlock("moltenemberitebricks_fence_gate",
            ()-> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS), SoundEvents.NETHER_WOOD_FENCE_GATE_OPEN, SoundEvents.NETHER_WOOD_FENCE_GATE_CLOSE));
    public static final RegistryObject<Block> EMBERITEBRICKS_FENCE_GATE = registerBlock("emberitebricks_fence_gate",
            ()-> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS), SoundEvents.NETHER_WOOD_FENCE_GATE_OPEN, SoundEvents.NETHER_WOOD_FENCE_GATE_CLOSE));
    public static final RegistryObject<Block> MOLTENEMBERITEBRICKS_WALL = registerBlock("moltenemberitebricks_wall",
            ()-> new WallBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> EMBERITEBRICKS_WALL = registerBlock("emberitebricks_wall",
            ()-> new WallBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS)));
    public static final RegistryObject<Block> EMBERITE_DUNGEON_DOOR = registerBlock("emberite_dungeon_door",
            ()-> new UnlockedDoorBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS).noOcclusion(), BlockSetType.IRON));
    public static final RegistryObject<Block> LOCKED_EMBERITE_DUNGEON_DOOR = registerBlock("locked_emberite_dungeon_door",
            ()-> new LockedDoorBlock(BlockBehaviour.Properties.copy(Blocks.BRICKS).noOcclusion(), BlockSetType.IRON, ModBlocks.EMBERITE_DUNGEON_DOOR, ModItems.ENDERITEKEY));

    public static final RegistryObject<Block> ENDERITEORE = registerBlock("enderiteore",
            ()-> new DropExperienceBlock(BlockBehaviour.Properties.copy(Blocks.END_STONE)
                    .strength(2f).requiresCorrectToolForDrops(), UniformInt.of(3,6)));

    public static final RegistryObject<Block> HOVERING_BLOCK = registerBlock("hovering_block",
            () -> new HoveringBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).noOcclusion()));
    public static final RegistryObject<Block> EYE_SENSOR = registerBlock("eye_sensor",
            () -> new EyeSensorBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK).noOcclusion()));



    private static <T extends  Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, ()-> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
