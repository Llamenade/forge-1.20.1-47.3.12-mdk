package com.llamenade.mobrelics.block.entity;

import com.llamenade.mobrelics.block.custom.EyeSensorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class EyeSensorBlockEntity extends BlockEntity {
    private static final double DETECTION_RANGE = 100; // Range in blocks

    public EyeSensorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.EYE_SENSOR_ENTITY.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, EyeSensorBlockEntity blockEntity) {
        if (level.isClientSide) return; // Server-side only

        boolean powered = state.getValue(EyeSensorBlock.POWERED);
        boolean shouldPower = isPlayerLookingAtBlock(level, pos);

        if (powered != shouldPower) {
            level.setBlock(pos, state.setValue(EyeSensorBlock.POWERED, shouldPower), 3);
            level.updateNeighborsAt(pos, blockEntity.getBlockState().getBlock());
        }
    }

    private static boolean isPlayerLookingAtBlock(Level level, BlockPos blockPos) {
        for (Player player : level.players()) {
            if (isPlayerWithinRange(player, blockPos) && isPlayerLookingAtBlock(player, blockPos)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isPlayerWithinRange(Player player, BlockPos blockPos) {
        return player.distanceToSqr(Vec3.atCenterOf(blockPos)) <= DETECTION_RANGE * DETECTION_RANGE;
    }


    private static boolean isPlayerLookingAtBlock(Player player, BlockPos blockPos) {
        Vec3 eyePosition = player.getEyePosition(1.0F);
        Vec3 lookVector = player.getViewVector(1.0F);
        double range = 100D;
        Vec3 rayEnd = eyePosition.add(lookVector.scale(range));

        Level level = player.level();
        Vec3 currentPos = eyePosition;

        while (currentPos.distanceTo(rayEnd) > 0.1) { // Increase termination precision
            // Correctly convert Vec3 to BlockPos
            BlockPos currentBlockPos = new BlockPos(
                    (int) Math.floor(currentPos.x),
                    (int) Math.floor(currentPos.y),
                    (int) Math.floor(currentPos.z)
            );


            // Skip the block the player is standing in
            if (currentBlockPos.equals(player.blockPosition())) {
                currentPos = currentPos.add(lookVector.scale(0.1));
                continue;
            }

            // Check if the block at the current position is wool
            BlockState currentBlockState = level.getBlockState(currentBlockPos);
            if (currentBlockState.is(BlockTags.WOOL)) {
                return false; // Ray is blocked by wool
            }

            // If the ray hits the target block, return true
            if (currentBlockPos.equals(blockPos)) {
                return true; // Player is looking directly at the block
            }

            // Move further along the ray
            currentPos = currentPos.add(lookVector.scale(0.1));
        }
        return false;
    }








}
