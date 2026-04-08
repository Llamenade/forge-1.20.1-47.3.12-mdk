package com.llamenade.mobrelics.item.custom;

import com.llamenade.mobrelics.entity.projectiles.Bubble_Projectile;
import com.llamenade.mobrelics.entity.projectiles.Pink_Bubble_Projectile;
import com.llamenade.mobrelics.sounds.ModSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class BubbleGumGunItem extends Item {

    public BubbleGumGunItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        pLevel.playSound((Player)null, pPlayer.getX(),pPlayer.getY(),pPlayer.getZ(), ModSounds.BUBBLESOUNDS.get(), SoundSource.NEUTRAL, 0.35f, 1f);
        pPlayer.startUsingItem(pHand);


        if(!pLevel.isClientSide) {
            Pink_Bubble_Projectile bubble = new Pink_Bubble_Projectile(pLevel, pPlayer);
            bubble.setNoGravity(true);
            bubble.shootFromRotation(pPlayer, pPlayer.getXRot(), pPlayer.getYRot(), 0.0f, 1f, 1f);
            pLevel.addFreshEntity(bubble);
        }
        pPlayer.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResultHolder.sidedSuccess(itemstack, pLevel.isClientSide());
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return !ItemStack.isSameItem(oldStack, newStack);
    }


    @Override
    public UseAnim getUseAnimation(ItemStack pStack) {
        return UseAnim.BOW;
    }
}