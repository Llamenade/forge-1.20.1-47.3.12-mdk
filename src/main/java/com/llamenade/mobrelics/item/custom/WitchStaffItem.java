package com.llamenade.mobrelics.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.awt.*;

public class WitchStaffItem extends Item {

    public WitchStaffItem(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public Component getName(ItemStack stack) {
        // Check if the stack has the 'witchstaff1' tag
        boolean isWitchStaff1 = stack.getTag() != null && stack.getTag().contains("WitchStaff1") && stack.getTag().getBoolean("WitchStaff1");

        // Create the translatable name for the item
        MutableComponent name = Component.translatable(getDescriptionId(stack));

        // Apply the color based on the WitchStaff1 value
        if (isWitchStaff1) {
            // Set name to green if 'witchstaff1' is true
            name.setStyle(Style.EMPTY.withColor(0x00FF00)); // Green
        } else {
            // Set name to red if 'witchstaff1' is false
            name.setStyle(Style.EMPTY.withColor(0xB01F69)); // Red
        }

        return name;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        // If player is crouching, only toggle the texture, do not apply effects
        if (player.isCrouching()) {
            if (!stack.hasTag()) {
                stack.setTag(new CompoundTag());
            }
            CompoundTag tag = stack.getTag();

            // Toggle the "WitchStaff1" value
            boolean currentValue = tag.getBoolean("WitchStaff1");
            tag.putBoolean("WitchStaff1", !currentValue);

            // Notify the client of the change (sync state)
            player.playSound(SoundEvents.BREWING_STAND_BREW, 1.0F, 1.0F);

            return InteractionResultHolder.success(player.getItemInHand(hand)); // Texture change success
        }

        // If the player is NOT crouching, apply the poison or healing effects
        if (!player.isCrouching()) {
            if (!stack.hasTag()) {
                stack.setTag(new CompoundTag());
            }
            CompoundTag tag = stack.getTag();

            // Apply effects based on WitchStaff1 value
            boolean currentValue = tag.getBoolean("WitchStaff1");
            if (currentValue) {
                applyPoisonEffect(player, level);
            } else {
                applyHealingEffect(player, level);
            }

            return InteractionResultHolder.success(player.getItemInHand(hand)); // Effect applied
        }

        return InteractionResultHolder.pass(player.getItemInHand(hand)); // Return pass if none of the conditions are met
    }






    @Override
    public void onCraftedBy(ItemStack stack, Level level, Player player) {
        if (!stack.hasTag()) {
            stack.setTag(new CompoundTag());
        }
        stack.getTag().putBoolean("WitchStaff1", false); // Default state (healing mode)
    }

    private void applyPoisonEffect(Player player, Level level) {
        // Find nearby hostile mobs (Monsters)
        level.getEntitiesOfClass(Monster.class, player.getBoundingBox().inflate(10)).forEach(hostile -> {
            // Apply poison effect for 5 seconds (100 ticks)
            hostile.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 2)); // No amplifier (0)
        });
    }

    private void applyHealingEffect(Player player, Level level) {
        // Apply Regeneration effect to the player using the staff

        // Apply Regeneration effect to nearby passive mobs (Animals) and players
        level.getEntitiesOfClass(Animal.class, player.getBoundingBox().inflate(10)).forEach(passive -> {
            passive.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1)); // Regeneration for 5 seconds (100 ticks) with amplifier 1
        });

        level.getEntitiesOfClass(Player.class, player.getBoundingBox().inflate(10)).forEach(otherPlayer -> {
            if (!otherPlayer.equals(player)) {  // Prevent healing the player who is using the staff
                float currentHealth = otherPlayer.getHealth();
                float maxHealth = otherPlayer.getMaxHealth();
                float healthToAdd = 1.0F;

                // Add health without exceeding the maximum health
                otherPlayer.setHealth(Math.min(currentHealth + healthToAdd, maxHealth));

                // Draw particles between the two players (heart particles)
                drawHealingParticles(player, otherPlayer, level);
            }
        });
    }

    private void drawHealingParticles(Player fromPlayer, Player toPlayer, Level level) {
        // Get the position of the two players
        double startX = fromPlayer.getX();
        double startY = fromPlayer.getY() + fromPlayer.getEyeHeight();
        double startZ = fromPlayer.getZ();

        double endX = toPlayer.getX();
        double endY = toPlayer.getY() + toPlayer.getEyeHeight();
        double endZ = toPlayer.getZ();

        // Calculate the direction vector between the players
        double directionX = endX - startX;
        double directionY = endY - startY;
        double directionZ = endZ - startZ;

        // The number of particles to spawn
        int particleCount = 5;

        // Spawn particles along the line from one player to the other
        for (int i = 0; i < particleCount; i++) {
            double progress = (double) i / (particleCount - 1);

            // Calculate the position along the line at this point
            double particleX = startX + directionX * progress;
            double particleY = startY + directionY * progress;
            double particleZ = startZ + directionZ * progress;

            // Add the heart particle at the calculated position
            level.addParticle(ParticleTypes.HEART, particleX, particleY, particleZ, 0, 0, 0);
        }
    }
}
