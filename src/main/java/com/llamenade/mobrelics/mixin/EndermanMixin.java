package com.llamenade.mobrelics.mixin;

import com.llamenade.mobrelics.effect.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnderMan.class)
public class EndermanMixin {

    @Inject(method = "setTarget", at = @At("HEAD"), cancellable = true)
    private void preventAnger(LivingEntity target, CallbackInfo ci) {
        // Check if the target is a player
        if (target instanceof Player player) {
            // Check if the player has the EnderEffect
            MobEffectInstance effectInstance = player.getEffect(ModEffects.ENDER_EFFECT.get());
            if (effectInstance != null) {
                // Cancel setting the player as a target
                ci.cancel();
            }
        }
    }
}
