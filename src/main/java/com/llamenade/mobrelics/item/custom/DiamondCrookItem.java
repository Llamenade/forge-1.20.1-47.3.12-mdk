package com.llamenade.mobrelics.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class DiamondCrookItem extends Item {
    private static final String[] RANDOM_NAMES = {"Bessie", "Charlie", "Daisy", "MooMoo", "Fluffy", "Buddy"};
    private Animal[] currentLeashedAnimals = new Animal[5];  // Track the currently leashed animals

    public DiamondCrookItem(Properties properties) {
        super(properties.durability(150)); // Ensure durability is set
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, net.minecraft.world.entity.Entity entity, int slot, boolean selected) {
        if (!level.isClientSide && entity instanceof Player player) {
            boolean isHoldingCrook = selected || player.getOffhandItem() == stack;
            if (isHoldingCrook) {  // Only trigger when the item is in the player's main hand
                leashFiveNearestAnimals(player, level);
            } else {
                unleashAllAnimals(player, level);
            }
        }
        super.inventoryTick(stack, level, entity, slot, selected);
    }

    // Leash the five nearest animals to the player
    private void leashFiveNearestAnimals(Player player, Level level) {
        if (currentLeashedAnimals[4] != null) {
            System.out.println("Already leashed maximum animals!");
            return;
        }

        AABB area = player.getBoundingBox().inflate(10.0);
        List<Animal> animals = level.getEntitiesOfClass(Animal.class, area);

        List<Animal> sortedAnimals = animals.stream()
                .filter(animal -> animal.getLeashHolder() == null)
                .sorted((animal1, animal2) -> Double.compare(animal1.distanceToSqr(player), animal2.distanceToSqr(player)))
                .collect(Collectors.toList());

        int leashedCount = 0;
        ItemStack stack = player.getMainHandItem();

        System.out.println("Found " + sortedAnimals.size() + " animals nearby.");
        for (Animal animal : sortedAnimals) {
            if (leashedCount >= 5) break;

            for (int i = 0; i < currentLeashedAnimals.length; i++) {
                if (currentLeashedAnimals[i] == null) {
                    animal.setLeashedTo(player, true);
                    animal.setInvulnerable(true);
                    assignRandomName(animal, stack, player);
                    currentLeashedAnimals[i] = animal;
                    leashedCount++;
                    break;
                }
            }
        }
    }

    // Unleash all animals
    private void unleashAllAnimals(Player player, Level level) {
        for (int i = 0; i < currentLeashedAnimals.length; i++) {
            if (currentLeashedAnimals[i] != null) {
                currentLeashedAnimals[i].dropLeash(true, false); // Unleash the animal
                currentLeashedAnimals[i].setInvulnerable(false); // Remove invulnerability
                currentLeashedAnimals[i] = null;  // Reset the reference to the leashed animal
            }
        }
    }

    // Assign a random name to the animal if it doesn't already have one
    // Assign a random name to the animal if it doesn't already have one
    // Assign a random name to the animal if it doesn't already have one
    // Assign a random name to the animal if it doesn't already have one
    private void assignRandomName(Animal animal, ItemStack stack, Player player) {
        if (!animal.hasCustomName()) {
            Random random = new Random();
            String randomName = RANDOM_NAMES[random.nextInt(RANDOM_NAMES.length)];
            animal.setCustomName(Component.literal(randomName)); // Assign a random name

            // Debug message for tracking
            System.out.println("Assigning random name: " + randomName);

            // Reduce item durability by 1
            if (stack.isDamageableItem()) { // Ensure item is damageable
                System.out.println("Before Durability: Damage Value = " + stack.getDamageValue());

                // Decrease durability
                stack.hurt(1, player.getRandom(), null);

                System.out.println("After Durability: Damage Value = " + stack.getDamageValue());
                System.out.println("Remaining Durability: " + (stack.getMaxDamage() - stack.getDamageValue()));
            } else {
                System.out.println("Item is not damageable!");
            }
        }
    }
    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.literal("                        "));
        pTooltipComponents.add(Component.literal("When In Hand:").setStyle(Style.EMPTY.withColor(0xA9A9A9)));
        pTooltipComponents.add(Component.literal(" 5 Animal Leashing").setStyle(Style.EMPTY.withColor(0x2E9B2B)));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }

}
