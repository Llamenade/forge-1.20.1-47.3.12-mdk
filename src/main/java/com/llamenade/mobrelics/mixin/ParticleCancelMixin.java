package com.llamenade.mobrelics.mixin;

import com.llamenade.mobrelics.effect.ModEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobEffectInstance.class)
public class ParticleCancelMixin {

    @Shadow
    private MobEffect effect;

    @Shadow
    private boolean visible; // Shadow the private field that controls visibility

    @Inject(method = "isVisible", at = @At("HEAD"), cancellable = true)
    private void overrideIsVisible(CallbackInfoReturnable<Boolean> cir) {
        if (effect == ModEffects.ENDER_EFFECT.get()) {
            cir.setReturnValue(false); // Disable particles for your custom effect
        }
    }
}