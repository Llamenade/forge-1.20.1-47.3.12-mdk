package com.llamenade.mobrelics.datagen;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider,MobRelics.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(BlockTags.FENCES)
                .add(ModBlocks.EMBERITEBRICKS_FENCE.get(),
                    ModBlocks.MOLTENEMBERITEBRICKS_FENCE.get());
        this.tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.EMBERITEBRICKS_FENCE_GATE.get(),
                        ModBlocks.MOLTENEMBERITEBRICKS_FENCE_GATE.get());
        this.tag(BlockTags.WALLS)
                .add(ModBlocks.EMBERITEBRICKS_WALL.get(),
                        ModBlocks.MOLTENEMBERITEBRICKS_WALL.get());
        this.tag(BlockTags.STAIRS)
                .add(ModBlocks.EMBERITEBRICKS_STAIRS.get(),
                        ModBlocks.MOLTENEMBERITEBRICKS_STAIRS.get());
        this.tag(BlockTags.SLABS)
                .add(ModBlocks.EMBERITEBRICKS_SLAB.get(),
                        ModBlocks.MOLTENEMBERITEBRICKS_SLAB.get());
    }
}