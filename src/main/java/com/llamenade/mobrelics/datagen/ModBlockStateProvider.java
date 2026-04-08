package com.llamenade.mobrelics.datagen;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.*;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MobRelics.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        stairsBlock(((StairBlock) ModBlocks.EMBERITEBRICKS_STAIRS.get()), blockTexture(ModBlocks.EMBERITEBRICKS.get()));
        stairsBlock(((StairBlock) ModBlocks.MOLTENEMBERITEBRICKS_STAIRS.get()), blockTexture(ModBlocks.MOLTENEMBERITEBRICKS.get()));

        slabBlock(((SlabBlock) ModBlocks.EMBERITEBRICKS_SLAB.get()), blockTexture(ModBlocks.EMBERITEBRICKS.get()), blockTexture(ModBlocks.EMBERITEBRICKS.get()));
        slabBlock(((SlabBlock) ModBlocks.MOLTENEMBERITEBRICKS_SLAB.get()), blockTexture(ModBlocks.MOLTENEMBERITEBRICKS.get()), blockTexture(ModBlocks.MOLTENEMBERITEBRICKS.get()));

        fenceBlock(((FenceBlock) ModBlocks.EMBERITEBRICKS_FENCE.get()), blockTexture(ModBlocks.EMBERITEBRICKS.get()));
        fenceBlock(((FenceBlock) ModBlocks.MOLTENEMBERITEBRICKS_FENCE.get()), blockTexture(ModBlocks.MOLTENEMBERITEBRICKS.get()));

        fenceGateBlock(((FenceGateBlock) ModBlocks.EMBERITEBRICKS_FENCE_GATE.get()), blockTexture(ModBlocks.EMBERITEBRICKS.get()));
        fenceGateBlock(((FenceGateBlock) ModBlocks.MOLTENEMBERITEBRICKS_FENCE_GATE.get()), blockTexture(ModBlocks.MOLTENEMBERITEBRICKS.get()));

        wallBlock(((WallBlock) ModBlocks.EMBERITEBRICKS_WALL.get()), blockTexture(ModBlocks.EMBERITEBRICKS.get()));
        wallBlock(((WallBlock) ModBlocks.MOLTENEMBERITEBRICKS_WALL.get()), blockTexture(ModBlocks.MOLTENEMBERITEBRICKS.get()));

        doorBlockWithRenderType(((DoorBlock) ModBlocks.EMBERITE_DUNGEON_DOOR.get()), modLoc("block/emberite_dungeon_door_bottom"), modLoc("block/emberite_dungeon_door_top"), "cutout");
        doorBlockWithRenderType(((DoorBlock) ModBlocks.LOCKED_EMBERITE_DUNGEON_DOOR.get()), modLoc("block/locked_emberite_dungeon_door_bottom"), modLoc("block/locked_emberite_dungeon_door_top"), "cutout");
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(),cubeAll(blockRegistryObject.get()));
    }
}
