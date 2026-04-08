package com.llamenade.mobrelics.item.armor;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.item.armor.client.model.PlatformSocksModel;
import com.llamenade.mobrelics.item.armor.client.renderer.ArmorRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;

public class PlatformSocksItem extends ModelArmorItem {
    private final Set<BlockPos> glassBlocks = new HashSet<>();

    public PlatformSocksItem(ArmorMaterial material, Type type, Properties properties) {
        super(material, type, properties);
    }

    @Override
    protected boolean withCustomModel() {
        return true;
    }

    @Override
    protected ArmorRenderer<?> getRenderer(LivingEntity living, ItemStack stack, EquipmentSlot slot) {
        return new ArmorRenderer<>(PlatformSocksModel::createBodyLayer, PlatformSocksModel::new);
    }

    @Override
    public @Nullable String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type) {
        return makeCustomTextureLocation(MobRelics.MODID, "platformsocks");
    }

    @Override
    public void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected) {
        if (world.isClientSide() || !(entity instanceof Player player)) {
            return;
        }

        // Check if the boots are currently equipped
        boolean bootsCurrentlyEquipped = player.getInventory().getArmor(0) == stack;

        if (bootsCurrentlyEquipped) {
            // Boots are equipped, handle platform logic
            ServerLevel serverLevel = (ServerLevel) world;
            BlockPos playerPos = player.blockPosition();
            int baseY = player.isShiftKeyDown() ? playerPos.getY() - 2 : playerPos.getY() - 1;

            // Define a 3x3 area centered on the player
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    BlockPos glassPos = new BlockPos(playerPos.getX() + x, baseY, playerPos.getZ() + z);

                    // Place glass if the block is air
                    if (serverLevel.getBlockState(glassPos).isAir()) {
                        serverLevel.setBlock(glassPos, Blocks.GLASS.defaultBlockState(), 3);
                        glassBlocks.add(glassPos);
                    }
                }
            }

            // Remove old glass blocks that are not in the current area
            glassBlocks.removeIf(pos -> {
                if (!isInCurrentArea(pos, playerPos, baseY)) {
                    if (serverLevel.getBlockState(pos).is(Blocks.GLASS)) {
                        serverLevel.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                    }
                    return true;
                }
                return false;
            });
        } else if (!glassBlocks.isEmpty()) {
            // Boots are unequipped, remove all glass blocks
            removeAllGlassBlocks(world);
        }

        super.inventoryTick(stack, world, entity, slot, selected);
    }

    private void removeAllGlassBlocks(Level world) {
        if (!(world instanceof ServerLevel serverLevel)) return;

        for (BlockPos pos : glassBlocks) {
            if (serverLevel.getBlockState(pos).is(Blocks.GLASS)) {
                serverLevel.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
            }
        }
        glassBlocks.clear(); // Clear the set to avoid memory leaks
    }



    private boolean isInCurrentArea(BlockPos pos, BlockPos center, int baseY) {
        return pos.getY() == baseY &&
                Math.abs(pos.getX() - center.getX()) <= 1 &&
                Math.abs(pos.getZ() - center.getZ()) <= 1;
    }
}
