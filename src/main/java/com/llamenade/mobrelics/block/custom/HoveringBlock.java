package com.llamenade.mobrelics.block.custom;

import com.llamenade.mobrelics.block.entity.HoveringBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;
import java.util.Random;

public class HoveringBlock extends Block implements EntityBlock {
    public static final VoxelShape SHAPE = Block.box(0, 0, 0, 16, 12, 16);

    public HoveringBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        super.onPlace(state, level, pos, oldState, isMoving);

        if (!level.isClientSide) {
            ServerLevel serverLevel = (ServerLevel) level;
            ChunkPos chunkPos = new ChunkPos(pos);

            // Force-load the chunk
            serverLevel.setChunkForced(chunkPos.x, chunkPos.z, true);

            System.out.println("Chunk loader placed at: " + chunkPos);

            // Notify the player
            Player nearestPlayer = level.getNearestPlayer(pos.getX(), pos.getY(), pos.getZ(), 10, false);
            if (nearestPlayer instanceof ServerPlayer serverPlayer) {
                serverPlayer.sendSystemMessage(Component.literal("The chunk at " + chunkPos + " is now being watched")
                        .withStyle(style -> style.withColor(TextColor.parseColor("#AA55FF")))); // Light purple color
            }
        }
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        super.onRemove(state, level, pos, newState, isMoving);

        if (!level.isClientSide && !state.is(newState.getBlock())) {
            ServerLevel serverLevel = (ServerLevel) level;
            ChunkPos chunkPos = new ChunkPos(pos);

            // Unload the chunk
            serverLevel.setChunkForced(chunkPos.x, chunkPos.z, false);

            System.out.println("Chunk loader removed at: " + chunkPos);

            // Notify the player
            Player nearestPlayer = level.getNearestPlayer(pos.getX(), pos.getY(), pos.getZ(), 10, false);
            if (nearestPlayer instanceof ServerPlayer serverPlayer) {
                serverPlayer.sendSystemMessage(Component.literal("The chunk at " + chunkPos + " is no longer being watched")
                        .withStyle(style -> style.withColor(TextColor.parseColor("#AA55FF")))); // Light purple color
            }
        }
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new HoveringBlockEntity(pos, state);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL; // Ensures the block has a standard appearance.
    }

    @Override
    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return SHAPE;
    }

    @Override
    public SoundType getSoundType(BlockState state, LevelReader level, BlockPos pos, @Nullable Entity entity) {
        if (state.is(this)) {
            return new SoundType(
                    1.0F,  // Volume
                    1.0F,  // Pitch
                    SoundEvents.BEACON_ACTIVATE,   // Place sound (beacon activate)
                    SoundEvents.BEACON_DEACTIVATE, // Break sound (beacon deactivate)
                    SoundEvents.BEACON_AMBIENT,    // Ambient sound
                    SoundEvents.DEEPSLATE_STEP,       // Step sound
                    SoundEvents.DEEPSLATE_FALL        // Fall sound
            );
        }
        return super.getSoundType(state, level, pos, entity);
    }

    @Override
    public void animateTick(BlockState pState, Level pLevel, BlockPos pPos, RandomSource pRandom) {
        if (pLevel.isClientSide) {
            double x = pPos.getX() + 0.5;
            double y = pPos.getY() + 0.5;
            double z = pPos.getZ() + 0.5;

            // Emit portal particles (around the block position)
            for (int i = 0; i < 3; i++) {  // Emit 10 particles (adjust as needed)
                double offsetX = (pRandom.nextDouble() - 0.5) * 0.5;
                double offsetY = (pRandom.nextDouble() - 0.5) * 0.5;
                double offsetZ = (pRandom.nextDouble() - 0.5) * 0.5;

                // This emits portal particles around the block
                pLevel.addParticle(ParticleTypes.PORTAL, x + offsetX, y + offsetY, z + offsetZ, 0, 0, 0);
            }
        }
    }

    @Override
    protected void spawnDestroyParticles(Level pLevel, Player pPlayer, BlockPos pPos, BlockState pState) {
        // Create Obsidian block break particles when the block is destroyed
        if (pLevel instanceof ServerLevel serverLevel) {
            Random random = new Random();
            BlockState obsidianState = Blocks.OBSIDIAN.defaultBlockState(); // Create block state for obsidian (or use Blocks.OBSIDIAN.defaultBlockState())
            BlockParticleOption blockParticleOption = new BlockParticleOption(ParticleTypes.BLOCK, obsidianState);

            for (int i = 0; i < 10; i++) {
                double offsetX = (random.nextFloat() - 0.5) * 0.5;
                double offsetY = (random.nextFloat() - 0.5) * 0.5;
                double offsetZ = (random.nextFloat() - 0.5) * 0.5;

                // Add Obsidian Block break particles
                serverLevel.sendParticles(blockParticleOption,
                        pPos.getX() + 0.5 + offsetX,
                        pPos.getY() + 0.5 + offsetY,
                        pPos.getZ() + 0.5 + offsetZ,
                        10,
                        0.1,
                        0.1,
                        0.1,
                        1.0);  // The last value controls the particle speed
            }
        }
    }

    public BlockParticleOption getBreakParticles(BlockState state, Level level, BlockPos pos) {
        return new BlockParticleOption(ParticleTypes.BLOCK, state);  // Use the block's texture
    }
}
