package com.llamenade.mobrelics.entity.projectiles;

import com.llamenade.mobrelics.entity.ModEntities;
import com.llamenade.mobrelics.item.ModItems;
import com.llamenade.mobrelics.sounds.ModSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.*;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

public class Bubble_Projectile extends ThrowableItemProjectile {
    private int lifespan = 200;
    public Bubble_Projectile(EntityType<? extends ThrowableItemProjectile> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.lifespan = (3 + this.random.nextInt(5)) * 20;
    }

    public Bubble_Projectile(Level pLevel) {
        super(ModEntities.BUBBLE_PROJECTILE.get(), pLevel);

    }

    public Bubble_Projectile(Level pLevel, LivingEntity livingEntity) {
        super(ModEntities.BUBBLE_PROJECTILE.get(), livingEntity, pLevel);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.BUBBLE.get();
    }

    @Override
    public void tick() {
        super.tick();

        // Decrease lifespan every tick
        if (!this.level().isClientSide()) {
            this.lifespan--;

            // Check if lifespan is over
            if (this.lifespan <= 0) {

                this.discard(); // Remove the entity
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult pResult) {
        if(!this.level().isClientSide()) {
            double chance = Math.random();

            if (chance <0.5) {
                Big_Bubble_Projectile bubbleProjectile = new Big_Bubble_Projectile(ModEntities.BIG_BUBBLE_PROJECTILE.get(), this.level());
                bubbleProjectile.setPos(this.getX(), this.getY(), this.getZ());
                bubbleProjectile.setNoGravity(true);
                bubbleProjectile.setDeltaMovement(0f, 0.5f, 0f);

                this.level().addFreshEntity(bubbleProjectile);
                this.level().playSound(null, this.getX(), this.getY(), this.getZ(),
                        ModSounds.BUBBLESOUNDS1.get(),
                        this.getSoundSource(), 0.5f, 1.0f);

                Entity hitEntity = pResult.getEntity();
                if (!hitEntity.startRiding(bubbleProjectile, true)) { // `true` forces the ride
                    System.out.println("The entity couldn't ride the bubble!");
                }
            }

            pResult.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 1.0F);


    }

        this.discard();
        super.onHitEntity(pResult);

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
}
