package com.llamenade.mobrelics.item.custom;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class RideEntityItem extends Item {

    public RideEntityItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        // Check if the player is sneaking (holding shift)
        if (player.isShiftKeyDown()) {
            // If the player is sneaking and the mob is riding the player, dismount it
            if (target.getVehicle() == player) {
                System.out.println("Player is sneaking, dismounting the mob.");
                target.stopRiding();  // Makes the mob stop riding the player
                stack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(hand));  // Decrease item durability if desired
            } else {
                System.out.println("Player is sneaking, but the mob is not riding the player.");
            }
        } else {
            // If not sneaking, handle the riding interaction normally
            if (target instanceof Mob) {
                System.out.println("Player interacted with entity: " + target);

                Mob mob = (Mob) target;

                // Ensure the mob is not already riding the player
                if (mob.getVehicle() != player) {
                    System.out.println("Mob is not riding the player, making it ride now.");
                    mob.startRiding(player);  // Makes the mob ride the player
                    stack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(hand));  // Decrease item durability
                    System.out.println("Item durability decreased.");
                } else {
                    System.out.println("Mob is already riding the player, no need to do anything.");
                }
            }
        }

        return InteractionResult.sidedSuccess(player.level().isClientSide);
    }
}
