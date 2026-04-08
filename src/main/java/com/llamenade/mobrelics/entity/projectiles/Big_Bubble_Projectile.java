package com.llamenade.mobrelics.entity.projectiles;

import com.llamenade.mobrelics.entity.ModEntities;
import com.llamenade.mobrelics.item.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.registries.RegistryObject;

public class Big_Bubble_Projectile extends ThrowableItemProjectile {
    private int lifespan;


    public Big_Bubble_Projectile(EntityType<? extends ThrowableItemProjectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.lifespan = (3 + this.random.nextInt(5)) * 20;
    }

    public Big_Bubble_Projectile(Level pLevel) {
        super(ModEntities.BUBBLE_PROJECTILE.get(), pLevel);
    }

    public Big_Bubble_Projectile(Level pLevel, LivingEntity livingEntity) {
        super(ModEntities.BUBBLE_PROJECTILE.get(), livingEntity, pLevel);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.BUBBLE.get();
    }

    @Override
    protected void onHitBlock(BlockHitResult pResult) {

        this.discard();
        super.onHitBlock(pResult);
    }


    @Override
    public boolean isOnFire() {
        return false;
    }
    @Override
    public void tick() {
        super.tick();

        // Decrease lifespan every tick
        if (!this.level().isClientSide()) {
            this.lifespan--;

            // Check if lifespan is over
            if (this.lifespan <= 0) {
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                        SoundEvents.BUBBLE_COLUMN_BUBBLE_POP,
                        this.getSoundSource(), 5.0f, 1.0f);

                // Spawn bubble pop particles
                if (this.level() instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.BUBBLE_POP, this.getX(), this.getY(), this.getZ(),
                            10, 0.9, 0.9, 0.9, 0.1);
                }

                this.discard(); // Remove the entity
            }
        }
    }
}
