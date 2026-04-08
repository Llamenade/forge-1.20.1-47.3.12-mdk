package com.llamenade.mobrelics.datagen.loot;

import com.llamenade.mobrelics.block.ModBlocks;
import com.llamenade.mobrelics.item.ModItems;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        this.dropSelf(ModBlocks.ENDERITEBLOCK.get());
        this.dropSelf(ModBlocks.VILLAGERMEATBLOCK.get());
        this.dropSelf(ModBlocks.BEEFBLOCK.get());
        this.dropSelf(ModBlocks.MOLTENEMBERITEBRICKS.get());
        this.dropSelf(ModBlocks.EMBERITEBRICKS.get());
        this.dropSelf(ModBlocks.CHISELED_EMBERITEBRICKS.get());
        this.dropSelf(ModBlocks.CHISELED_MOLTENEMBERITEBRICKS.get());
        this.dropSelf(ModBlocks.EMBERITEBRICKS_PILLAR.get());
        this.dropSelf(ModBlocks.HOVERING_BLOCK.get());
        this.dropSelf(ModBlocks.EYE_SENSOR.get());
        this.dropSelf(ModBlocks.ETHEREAL_OBSIDIAN.get());
        this.dropSelf(ModBlocks.REESE_BLOCK.get());

        this.add(ModBlocks.ENDERITEORE.get(),
                block -> createCopperLikeOreDrops(ModBlocks.ENDERITEORE.get(), ModItems.RAWENDERITE.get()));

        this.dropSelf(ModBlocks.EMBERITEBRICKS_STAIRS.get());
        this.dropSelf(ModBlocks.EMBERITEBRICKS_FENCE.get());
        this.dropSelf(ModBlocks.EMBERITEBRICKS_FENCE_GATE.get());
        this.dropSelf(ModBlocks.EMBERITEBRICKS_WALL.get());
        this.dropSelf(ModBlocks.MOLTENEMBERITEBRICKS_STAIRS.get());
        this.dropSelf(ModBlocks.MOLTENEMBERITEBRICKS_FENCE.get());
        this.dropSelf(ModBlocks.MOLTENEMBERITEBRICKS_FENCE_GATE.get());
        this.dropSelf(ModBlocks.MOLTENEMBERITEBRICKS_WALL.get());

        this.add(ModBlocks.EMBERITEBRICKS_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.EMBERITEBRICKS_SLAB.get()));
        this.add(ModBlocks.MOLTENEMBERITEBRICKS_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.MOLTENEMBERITEBRICKS_SLAB.get()));
        this.add(ModBlocks.EMBERITE_DUNGEON_DOOR.get(),
                block -> createDoorTable(ModBlocks.EMBERITE_DUNGEON_DOOR.get()));
        this.add(ModBlocks.LOCKED_EMBERITE_DUNGEON_DOOR.get(),
                block -> createDoorTable(ModBlocks.LOCKED_EMBERITE_DUNGEON_DOOR.get()));


    }

    protected LootTable.Builder createCopperLikeOreDrops(Block pBlock, Item item) {
        return createSilkTouchDispatchTable(pBlock,
                this.applyExplosionDecay(pBlock,
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 1.0F)))
                                .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}
