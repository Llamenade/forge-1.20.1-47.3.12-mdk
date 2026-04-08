package com.llamenade.mobrelics.effect;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

public class EnderEffect extends MobEffect {
    public EnderEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x5c1e8e); // Purple color for the effect
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level().isClientSide) {
            return; // Only spawn particles client-side
        }

        // Custom particle logic
        spawnEndermanParticles(entity);
    }

    private void spawnEndermanParticles(LivingEntity entity) {
        for (int i = 0; i < 5; i++) {
            double offsetX = (entity.getRandom().nextDouble() - 0.5) * entity.getBbWidth();
            double offsetY = entity.getRandom().nextDouble() * entity.getBbHeight();
            double offsetZ = (entity.getRandom().nextDouble() - 0.5) * entity.getBbWidth();

            entity.level().addParticle(ParticleTypes.PORTAL,
                    entity.getX() + offsetX,
                    entity.getY() + offsetY,
                    entity.getZ() + offsetZ,
                    (entity.getRandom().nextDouble() - 0.5) * 2.0,
                    -entity.getRandom().nextDouble(),
                    (entity.getRandom().nextDouble() - 0.5) * 2.0
            );
        }
    }

    @Override
    public boolean isBeneficial() {
        return true; // To define it as a positive effect
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return duration % 10 == 0; // Adjust the tick interval for particles
    }
}
