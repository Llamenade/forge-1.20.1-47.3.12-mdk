package com.llamenade.mobrelics.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class EmberiteUpgradeItem extends Item {
    public EmberiteUpgradeItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.literal("Emberite Upgrade").setStyle(Style.EMPTY.withColor(0xA9A9A9)));
        pTooltipComponents.add(Component.literal("                      "));
        pTooltipComponents.add(Component.literal("Applies to:").setStyle(Style.EMPTY.withColor(0xA9A9A9)));
        pTooltipComponents.add(Component.literal(" Enderite Equipment").setStyle(Style.EMPTY.withColor(0x5555FF)));
        pTooltipComponents.add(Component.literal("Ingredients:").setStyle(Style.EMPTY.withColor(0xA9A9A9)));
        pTooltipComponents.add(Component.literal(" Emberite Bar").setStyle(Style.EMPTY.withColor(0x5555FF)));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }
}
