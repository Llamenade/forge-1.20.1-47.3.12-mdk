package com.llamenade.mobrelics.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class EnderiteUpgradeItem extends Item {
    public EnderiteUpgradeItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.literal("Enderite Upgrade").setStyle(Style.EMPTY.withColor(0xA9A9A9)));
        pTooltipComponents.add(Component.literal("                      "));
        pTooltipComponents.add(Component.literal("Applies to:").setStyle(Style.EMPTY.withColor(0xA9A9A9)));
        pTooltipComponents.add(Component.literal(" Netherite Equipment").setStyle(Style.EMPTY.withColor(0x5555FF)));
        pTooltipComponents.add(Component.literal("Ingredients:").setStyle(Style.EMPTY.withColor(0xA9A9A9)));
        pTooltipComponents.add(Component.literal(" Enderite Ingot").setStyle(Style.EMPTY.withColor(0x5555FF)));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }
}
