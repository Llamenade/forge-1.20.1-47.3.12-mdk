package com.llamenade.mobrelics.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class ZombieCrookItem extends Item {
    private static final String[] RANDOM_NAMES = {"Walker", "Crawler", "Biter", "Rotter", "Shambler"};
    private Zombie[] currentLeashedZombies = new Zombie[1]; // Track the currently leashed zombies

    public ZombieCrookItem(Properties properties) {
        super(properties.durability(250)); // Ensure durability is set
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, net.minecraft.world.entity.Entity entity, int slot, boolean selected) {
        if (!level.isClientSide && entity instanceof Player player) {
            boolean isHoldingCrook = selected || player.getOffhandItem() == stack;
            if (isHoldingCrook) { // Only trigger when the item is in the player's main hand
                leashFiveNearestZombies(player, level);
            } else {
                unleashAllZombies(player, level);
            }
        }
        super.inventoryTick(stack, level, entity, slot, selected);
    }

    // Leash the five nearest zombies to the player
    private void leashFiveNearestZombies(Player player, Level level) {
        if (currentLeashedZombies[0] != null) {
            System.out.println("Already leashed maximum zombies!");
            return;
        }

        AABB area = player.getBoundingBox().inflate(10.0);
        List<Zombie> zombies = level.getEntitiesOfClass(Zombie.class, area);

        List<Zombie> sortedZombies = zombies.stream()
                .filter(zombie -> zombie.getLeashHolder() == null)
                .sorted((zombie1, zombie2) -> Double.compare(zombie1.distanceToSqr(player), zombie2.distanceToSqr(player)))
                .collect(Collectors.toList());

        int leashedCount = 0;
        ItemStack stack = player.getMainHandItem();

        System.out.println("Found " + sortedZombies.size() + " zombies nearby.");
        for (Zombie zombie : sortedZombies) {
            if (leashedCount >= 1) break;

            for (int i = 0; i < currentLeashedZombies.length; i++) {
                if (currentLeashedZombies[i] == null) {
                    zombie.setLeashedTo(player, true);
                    zombie.setInvulnerable(true);
                    zombie.setTarget(null);
                    giveLeatherHelmet(zombie);
                    giveWeaknessEffect(zombie);
                    assignRandomName(zombie, stack, player);
                    currentLeashedZombies[i] = zombie;
                    leashedCount++;
                    break;
                }
            }
        }
    }

    // Unleash all zombies
    private void unleashAllZombies(Player player, Level level) {
        for (int i = 0; i < currentLeashedZombies.length; i++) {
            if (currentLeashedZombies[i] != null) {
                currentLeashedZombies[i].dropLeash(true, false); // Unleash the zombie
                currentLeashedZombies[i].setInvulnerable(false);
                currentLeashedZombies[i].setTarget(player);// Remove invulnerability
                removeLeatherHelmet(currentLeashedZombies[i]);
                removeWeaknessEffect(currentLeashedZombies[i]);
                currentLeashedZombies[i] = null;  // Reset the reference to the leashed zombie
            }
        }
    }

    // Apply Weakness effect to the zombie
    private void giveWeaknessEffect(Zombie zombie) {
        zombie.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, Integer.MAX_VALUE, 255, false, false));
    }

    // Remove Weakness effect from the zombie
    private void removeWeaknessEffect(Zombie zombie) {
        zombie.removeEffect(MobEffects.WEAKNESS);
    }

    // Assign a random name to the zombie if it doesn't already have one
    private void assignRandomName(Zombie zombie, ItemStack stack, Player player) {
        if (!zombie.hasCustomName()) {
            Random random = new Random();
            String randomName = RANDOM_NAMES[random.nextInt(RANDOM_NAMES.length)];
            zombie.setCustomName(Component.literal(randomName)); // Assign a random name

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

                            // Remove the item from the player's inventory
                            stack.shrink(1); // Removes one of the items from the player's inventory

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

    // Give the zombie an unbreakable leather helmet if it doesn't already have one
    private void giveLeatherHelmet(Zombie zombie) {
        if (zombie.getItemBySlot(EquipmentSlot.HEAD).isEmpty()) {
            ItemStack helmet = new ItemStack(Items.LEATHER_HELMET);
            helmet.getOrCreateTag().putBoolean("Unbreakable", true); // Make the helmet unbreakable
            zombie.setItemSlot(EquipmentSlot.HEAD, helmet);
        }
    }

    // Remove the leather helmet from the zombie if it was added by this item
    private void removeLeatherHelmet(Zombie zombie) {
        ItemStack helmet = zombie.getItemBySlot(EquipmentSlot.HEAD);
        if (helmet.getItem() == Items.LEATHER_HELMET && helmet.getTag() != null && helmet.getTag().getBoolean("Unbreakable")) {
            zombie.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
        }
    }

    @Override// Use appendHoverText to add a tooltip when hovering over the item
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.literal("                        "));
        pTooltipComponents.add(Component.literal("When In Hand:").setStyle(Style.EMPTY.withColor(0xA9A9A9)));
        pTooltipComponents.add(Component.literal(" 1 Zombie Leashing").setStyle(Style.EMPTY.withColor(0x2E9B2B)));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }
}
