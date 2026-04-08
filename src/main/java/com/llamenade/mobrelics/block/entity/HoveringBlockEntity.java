package com.llamenade.mobrelics.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class HoveringBlockEntity extends BlockEntity {
    public static final int TRACKING_RADIUS = 8; // Radius to track players
    private float rotationYaw = 0; // Rotation angle for the hovering entity
    private float idleAnimation = 0; // For idle animation

    public HoveringBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.HOVERING_BLOCK_ENTITY.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, HoveringBlockEntity blockEntity) {
        if (level.isClientSide) {
            blockEntity.idleAnimation += 0.05F; // Update idle animation

            Player nearestPlayer = level.getNearestPlayer(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, TRACKING_RADIUS, false);
            if (nearestPlayer != null) {
                double dx = nearestPlayer.getX() - (pos.getX() + 0.5);
                double dz = nearestPlayer.getZ() - (pos.getZ() + 0.5);
                blockEntity.rotationYaw = (float) (Math.atan2(dz, dx) * (180.0 / Math.PI)) - 90F;
            }
        }

    }



    public float getRotationYaw() {
        return rotationYaw;
    }

    public float getIdleAnimation() {
        return idleAnimation;
    }
}


