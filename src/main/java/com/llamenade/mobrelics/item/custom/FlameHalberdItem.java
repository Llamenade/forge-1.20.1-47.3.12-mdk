package com.llamenade.mobrelics.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class FlameHalberdItem extends AxeItem {
    public FlameHalberdItem(Properties pProperties) {
        super(Tiers.NETHERITE, 7, -2.8F, pProperties); // 12 attack damage and -2.8 attack speed
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!target.level().isClientSide()) {
            // Set the target on fire indefinitely
            target.setRemainingFireTicks(Integer.MAX_VALUE);

            // Reduce item durability when hitting an entity
            stack.hurtAndBreak(1, attacker, (entity) -> {
                entity.broadcastBreakEvent(attacker.getUsedItemHand());
            });
        }
        return super.hurtEnemy(stack, target, attacker);
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.translatable("tooltip.mobrelics.flamehalberd.tooltip"));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.literal("Emberite Axe").withStyle(ChatFormatting.RED, ChatFormatting.BOLD);
    }


}
