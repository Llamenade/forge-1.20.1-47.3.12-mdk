package com.llamenade.mobrelics.item.custom;

import com.llamenade.mobrelics.MobRelics;
import com.llamenade.mobrelics.entity.projectiles.Bubble_Projectile;
import com.llamenade.mobrelics.item.ModItems;
import com.llamenade.mobrelics.sounds.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Predicate;

import static com.llamenade.mobrelics.item.ModItems.BUBBLE;

public class BubbleGunItem extends Item {

    public BubbleGunItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level pLevel, Player pPlayer, InteractionHand pHand) {
        ItemStack itemstack = pPlayer.getItemInHand(pHand);
        pLevel.playSound((Player)null, pPlayer.getX(),pPlayer.getY(),pPlayer.getZ(), ModSounds.BUBBLESOUNDS.get(), SoundSource.NEUTRAL, 0.35f, 1f);

        if(!pLevel.isClientSide) {
            if(pLevel.dimension() != Level.NETHER) {
                Bubble_Projectile bubble = new Bubble_Projectile(pLevel, pPlayer);
                bubble.setNoGravity(true);
                bubble.shootFromRotation(pPlayer, pPlayer.getXRot(), pPlayer.getYRot(), 0.0f, 1f, 1f);
                pLevel.addFreshEntity(bubble);
            } else {
                pLevel.addParticle(ParticleTypes.SMOKE, pPlayer.getX(), pPlayer.getY(), pPlayer.getZ(), 0.0D, 0.0D, 0.0D);

                // Playing the extinguish sound at the player's position
                pLevel.playSound(null, pPlayer.getX(), pPlayer.getY(), pPlayer.getZ(), SoundEvents.FIRE_EXTINGUISH, pPlayer.getSoundSource(), 1.0F, 1.0F);
            }
        }
        pPlayer.awardStat(Stats.ITEM_USED.get(this));
        return InteractionResultHolder.sidedSuccess(itemstack, pLevel.isClientSide());
    }

    @Override
    public UseAnim getUseAnimation(ItemStack pStack) {
        return UseAnim.NONE;
    }
}