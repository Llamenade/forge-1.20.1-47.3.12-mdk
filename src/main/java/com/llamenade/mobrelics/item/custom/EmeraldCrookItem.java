package com.llamenade.mobrelics.item.custom;

import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.awt.*;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class EmeraldCrookItem extends Item {
    private static final String[] RANDOM_NAMES = {"Rebecca", "Bethany", "Richard", "Dave", "Michael", "Arnold", "Jude", "Monica", "Paul"};
    private Villager[] currentLeashedVillagers = new Villager[7];  // Track the currently leashed villagers

    public EmeraldCrookItem(Properties properties) {
        super(properties.durability(150)); // Ensure durability is set
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, net.minecraft.world.entity.Entity entity, int slot, boolean selected) {
        if (!level.isClientSide && entity instanceof Player player) {
            boolean isHoldingCrook = selected || player.getOffhandItem() == stack;
            if (isHoldingCrook) {  // Only trigger when the item is in the player's main hand
                leashFiveNearestVillagers(player, level);
            } else {
                unleashAllVillagers(player, level);
            }
        }
        super.inventoryTick(stack, level, entity, slot, selected);
    }

    // Leash the five nearest villagers to the player
    private void leashFiveNearestVillagers(Player player, Level level) {
        if (currentLeashedVillagers[6] != null) {
            System.out.println("Already leashed maximum villagers!");
            return;
        }

        AABB area = player.getBoundingBox().inflate(10.0);
        List<Villager> villagers = level.getEntitiesOfClass(Villager.class, area);

        List<Villager> sortedVillagers = villagers.stream()
                .filter(villager -> villager.getLeashHolder() == null)
                .sorted((villager1, villager2) -> Double.compare(villager1.distanceToSqr(player), villager2.distanceToSqr(player)))
                .collect(Collectors.toList());

        int leashedCount = 0;
        ItemStack stack = player.getMainHandItem();

        System.out.println("Found " + sortedVillagers.size() + " villagers nearby.");
        for (Villager villager : sortedVillagers) {
            if (leashedCount >= 7) break;

            for (int i = 0; i < currentLeashedVillagers.length; i++) {
                if (currentLeashedVillagers[i] == null) {
                    villager.setLeashedTo(player, true);
                    villager.setInvulnerable(true);
                    assignRandomName(villager, stack, player);
                    currentLeashedVillagers[i] = villager;
                    leashedCount++;
                    break;
                }
            }
        }
    }

    // Unleash all villagers
    private void unleashAllVillagers(Player player, Level level) {
        for (int i = 0; i < currentLeashedVillagers.length; i++) {
            if (currentLeashedVillagers[i] != null) {
                currentLeashedVillagers[i].dropLeash(true, false); // Unleash the villager
                currentLeashedVillagers[i].setInvulnerable(false); // Remove invulnerability
                currentLeashedVillagers[i] = null;  // Reset the reference to the leashed villager
            }
        }
    }

    // Assign a random name to the villager if it doesn't already have one
    private void assignRandomName(Villager villager, ItemStack stack, Player player) {
        if (!villager.hasCustomName()) {
            Random random = new Random();
            String randomName = RANDOM_NAMES[random.nextInt(RANDOM_NAMES.length)];
            villager.setCustomName(Component.literal(randomName)); // Assign a random name

            // Debug message for tracking
            System.out.println("Assigning random name: " + randomName);

            if (!player.getAbilities().instabuild) {
                if (stack.isDamageableItem()) { // Ensure item is damageable
                    System.out.println("Before Durability: Damage Value = " + stack.getDamageValue());

                    if (stack.hurt(1, player.getRandom(), null)) {
                        // Check if the item is completely broken (durability is zero)
                        if (stack.getDamageValue() >= stack.getMaxDamage()) {
                            // The item is broken, so handle it breaking (remove it, replace it, etc.)

                            // Trigger the item break effect (sound, particles, etc.)
                            player.getCommandSenderWorld().playSound(null, player.getX(), player.getY(), player.getZ(),
                                    SoundEvents.ITEM_BREAK, SoundSource.PLAYERS, 1.0F, 1.0F);

                            // Create the particle effect for the item breaking
                            ItemParticleOption itemParticleOption = new ItemParticleOption(ParticleTypes.ITEM, stack);
                            player.getCommandSenderWorld().addParticle(
                                    itemParticleOption,
                                    player.getX(), player.getY(), player.getZ(),
                                    0.0, 0.0, 0.0  // Motion (no movement)
                            );

                            // Remove the item from the player's inventory
                            stack.shrink(1);  // Removes one of the items from the player's inventory

                            // Optionally: Handle item drop or any other logic when the item is destroyed
                            player.drop(stack, false); // Drop the item if it is not in creative mode
                        }
                    }

                    System.out.println("After Durability: Damage Value = " + stack.getDamageValue());
                    System.out.println("Remaining Durability: " + (stack.getMaxDamage() - stack.getDamageValue()));
                } else {
                    System.out.println("Item is not damageable!");
                }
            }
        }
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
            pTooltipComponents.add(Component.literal("                        "));
            pTooltipComponents.add(Component.literal("When In Hand:").setStyle(Style.EMPTY.withColor(0xA9A9A9)));
            pTooltipComponents.add(Component.literal(" 5 Villager Leashing").setStyle(Style.EMPTY.withColor(0x2E9B2B)));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }

}
