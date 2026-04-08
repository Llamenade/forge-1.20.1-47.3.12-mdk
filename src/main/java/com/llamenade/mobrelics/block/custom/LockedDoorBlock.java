package com.llamenade.mobrelics.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.registries.RegistryObject;

public class LockedDoorBlock extends DoorBlock {
    private final RegistryObject<Block> unlockedDoorBlock; // Use RegistryObject
    private final RegistryObject<Item> keyItem; // Use RegistryObject

    public LockedDoorBlock(Properties properties, BlockSetType blockSetType,
                           RegistryObject<Block> unlockedDoorBlock, RegistryObject<Item> keyItem) {
        super(properties, blockSetType);
        this.unlockedDoorBlock = unlockedDoorBlock;
        this.keyItem = keyItem;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack heldItem = player.getItemInHand(hand);

        // Check if the player is holding the correct key item
        if (heldItem.getItem() == keyItem.get()) {
            if (!level.isClientSide) {
                // Get current door properties
                DoubleBlockHalf half = state.getValue(HALF);
                BlockPos otherPos = half == DoubleBlockHalf.LOWER ? pos.above() : pos.below();

                // Ensure the other part of the door exists and is valid
                BlockState otherState = level.getBlockState(otherPos);
                if (otherState.getBlock() != this) {
                    return InteractionResult.PASS; // Abort if the other part of the door is invalid
                }

                // Prevent item drop by disabling updates temporarily
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), 35); // Remove current block
                level.setBlock(otherPos, Blocks.AIR.defaultBlockState(), 35); // Remove other block

                // Create the new states for the unlocked door
                BlockState lowerState = unlockedDoorBlock.get().defaultBlockState()
                        .setValue(HALF, DoubleBlockHalf.LOWER)
                        .setValue(FACING, state.getValue(FACING))
                        .setValue(OPEN, state.getValue(OPEN))
                        .setValue(POWERED, state.getValue(POWERED))
                        .setValue(HINGE, state.getValue(HINGE));

                BlockState upperState = lowerState.setValue(HALF, DoubleBlockHalf.UPPER);

                // Place both parts of the unlocked door
                if (half == DoubleBlockHalf.LOWER) {
                    level.setBlock(pos, lowerState, 3);
                    level.setBlock(otherPos, upperState, 3);
                } else {
                    level.setBlock(otherPos, lowerState, 3);
                    level.setBlock(pos, upperState, 3);
                }

                // Play a sound to confirm the action
                level.playSound(player, pos, SoundEvents.CHAIN_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
            }
            if (level.isClientSide) {
                level.playSound(player, pos, SoundEvents.CHAIN_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
            }


            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        return InteractionResult.PASS;
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
        // Do nothing to prevent redstone from affecting the door
    }


}
