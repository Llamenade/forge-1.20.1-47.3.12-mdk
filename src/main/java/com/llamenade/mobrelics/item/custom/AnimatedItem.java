package com.llamenade.mobrelics.item.custom;

import com.llamenade.mobrelics.item.client.AnimatedItemRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.EvokerFangs;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animatable.instance.SingletonAnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.Animation;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.RenderUtils;


import java.awt.*;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class AnimatedItem extends Item implements GeoItem {
    private AnimatableInstanceCache cache = new SingletonAnimatableInstanceCache(this);

    public AnimatedItem(Properties properties) {
        super(properties);
    }
    private PlayState predicate(software.bernie.geckolib.core.animation.AnimationState<AnimatedItem> animationState) {
        animationState.getController().setAnimation(RawAnimation.begin().then("spinny", Animation.LoopType.LOOP));
        return PlayState.CONTINUE;
    }
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        controllerRegistrar.add(new AnimationController(this, "controller", 0, this::predicate));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public double getTick(Object itemStack) {
        return RenderUtils.getCurrentTick();
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private AnimatedItemRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (this.renderer == null) {
                    renderer = new AnimatedItemRenderer();
                }

                return this.renderer;
            }
        });




    }
    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.translatable("tooltip.mobrelics.staffofevocation.tooltip"));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack pStack) {
        return UseAnim.NONE; // No animation when right-clicking
    }


    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (player.isShiftKeyDown()) { // Check if the player is holding shift
            if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
                if (!serverPlayer.getCooldowns().isOnCooldown(this)) {// We only want to do the spawning logic on the server side
                    spawnTamedVexes(level, player);

                        serverPlayer.getCooldowns().addCooldown(this, 600);

                }
            }
        }
        
            if (level.isClientSide) { // Ensure that particles are drawn on the client side
                // Perform a ray trace
                Entity targetEntity = getEntityPlayerIsLookingAt(player, level, 20.0); // 20-block range
                if (targetEntity != null) {
                    // Draw the line of particles towards the target entity (on the client)
                    drawLineOfParticles(level, player.position(), targetEntity.position());
                }
            }

            if (!level.isClientSide) {
                // Perform the server-side logic for handling the entity
                Entity targetEntity = getEntityPlayerIsLookingAt(player, level, 20.0); // 20-block range
                if (targetEntity != null) {
                    drawLineOfParticles(level, player.position(), targetEntity.position());
                    // Check if the targeted entity is an ItemEntity
                    if (targetEntity instanceof ItemEntity itemEntity) {
                        // Handle ItemEntity functionality
                        Vec3 targetPos = itemEntity.position();
                        BlockPos blockBelow = new BlockPos(
                                (int) Math.floor(targetPos.x),
                                (int) Math.floor(targetPos.y) - 1,
                                (int) Math.floor(targetPos.z)
                        );

                        // Check if there's an air block below the item entity
                        if (level.getBlockState(blockBelow).isAir()) {
                            player.displayClientMessage(Component.literal("Cannot summon here!"), true);
                            return InteractionResultHolder.fail(player.getItemInHand(hand));
                        }

                        // Summon evoker fangs at the item entity's position
                        EvokerFangs evokerFangs = new EvokerFangs(
                                level,
                                targetPos.x,
                                targetPos.y,
                                targetPos.z,
                                0, // Yaw, unused for EvokerFangs
                                0, // Delay in ticks before fangs activate
                                player
                        );
                        level.addFreshEntity(evokerFangs);

                        // Schedule the task to add the item to the player's inventory after 5 ticks
                        level.getServer().execute(() -> {
                            // Delay logic: runs 5 ticks later
                            level.getServer().getTickCount(); // This will get the server tick count to handle delay

                            // After 5 ticks, we add the item to the player's inventory
                            ItemStack itemStack = itemEntity.getItem();
                            boolean addedToInventory = player.getInventory().add(itemStack);

                            if (addedToInventory) {
                                // If successful, remove the item entity from the world
                                itemEntity.discard();
                                player.displayClientMessage(Component.literal("Item added to your inventory!"), true);
                            } else {
                                // If the inventory is full
                                player.displayClientMessage(Component.literal("Your inventory is full!"), true);
                            }
                        });

                        return InteractionResultHolder.success(player.getItemInHand(hand));
                    }

                    // Check if the targeted entity is an ExperienceOrb
                    if (targetEntity instanceof ExperienceOrb experienceOrb) {
                        // Get the experience from the orb
                        int experience = experienceOrb.getValue();

                        // Add the experience to the player
                        player.giveExperiencePoints(experience);

                        // Remove the experience orb from the world
                        experienceOrb.discard();

                        // Summon evoker fangs at the experience orb's position
                        Vec3 targetPos = experienceOrb.position();
                        BlockPos blockBelow = new BlockPos(
                                (int) Math.floor(targetPos.x),
                                (int) Math.floor(targetPos.y) - 1,
                                (int) Math.floor(targetPos.z)
                        );

                        // Check if there's an air block below the experience orb
                        if (level.getBlockState(blockBelow).isAir()) {
                            player.displayClientMessage(Component.literal("Cannot summon here!"), true);
                            return InteractionResultHolder.fail(player.getItemInHand(hand));
                        }

                        // Summon evoker fangs at the experience orb's position
                        EvokerFangs evokerFangs = new EvokerFangs(
                                level,
                                targetPos.x,
                                targetPos.y,
                                targetPos.z,
                                0, // Yaw, unused for EvokerFangs
                                0, // Delay in ticks before fangs activate
                                player
                        );
                        level.addFreshEntity(evokerFangs);

                        player.displayClientMessage(Component.literal("You collected " + experience + " experience points!"), true);
                        return InteractionResultHolder.success(player.getItemInHand(hand));
                    }

                    // Check if the targeted entity is a LivingEntity (e.g., a mob or player)
                    if (targetEntity instanceof LivingEntity livingEntity) {
                        // Handle LivingEntity functionality (e.g., summon evoker fangs)

                        if (livingEntity instanceof Sheep sheep) {
                            // Check if the sheep is blue
                            if (sheep.getColor() == DyeColor.BLUE) {
                                // Change the sheep's color to red
                                sheep.setColor(DyeColor.RED);

                                // Play the "Woolooloo" sound
                                level.playSound(null, sheep.getX(), sheep.getY(), sheep.getZ(),
                                        SoundEvents.EVOKER_PREPARE_WOLOLO, sheep.getSoundSource(), 1.0F, 1.0F);

                                player.displayClientMessage(Component.literal("The blue sheep has been turned red!"), true);
                                return InteractionResultHolder.success(player.getItemInHand(hand));
                            }
                        }

                        Vec3 targetPos = livingEntity.position();
                        BlockPos blockBelow = new BlockPos(
                                (int) Math.floor(targetPos.x),
                                (int) Math.floor(targetPos.y) - 1,
                                (int) Math.floor(targetPos.z)
                        );

                        // Check if there's an air block below the target entity
                        if (level.getBlockState(blockBelow).isAir()) {
                            player.displayClientMessage(Component.literal("Cannot summon here!"), true);
                            return InteractionResultHolder.fail(player.getItemInHand(hand));
                        }

                        // Summon evoker fangs at the target entity's position
                        EvokerFangs evokerFangs = new EvokerFangs(
                                level,
                                targetPos.x,
                                targetPos.y,
                                targetPos.z,
                                0, // Yaw, unused for EvokerFangs
                                0, // Delay in ticks before fangs activate
                                player
                        );
                        level.addFreshEntity(evokerFangs);

                        MobEffectInstance freezeEffect = new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, 255, false, false);
                        livingEntity.addEffect(freezeEffect);
                    }
                }
            }
            return InteractionResultHolder.success(player.getItemInHand(hand));

    }

    private void drawLineOfParticles(Level level, Vec3 startVec, Vec3 endVec) {
        // Number of particles to spawn along the line
        int numParticles = 10;

        // Create a random instance for particle variation
        Random random = new Random();

        // Vector for the direction of the line
        Vec3 direction = endVec.subtract(startVec).normalize();

        // Spawn particles along the line
        for (int i = 0; i < numParticles; i++) {
            // Calculate position for each particle along the line
            Vec3 particlePos = startVec.add(direction.scale(i * (endVec.distanceTo(startVec) / numParticles)));

            // Randomize particle motion a bit to make the line look more natural
            double offsetX = (random.nextDouble() - 0.5) * 0.1;
            double offsetY = (random.nextDouble() - 0.5) * 0.1;
            double offsetZ = (random.nextDouble() - 0.5) * 0.1;

            // Spawn the particle at the calculated position
            level.addParticle(
                    ParticleTypes.CRIT,
                    particlePos.x + offsetX,
                    particlePos.y + offsetY + 0.3,
                    particlePos.z + offsetZ,
                    0, 0, 0
            );
        }
    }

    // Helper method to get the entity the player is looking at
    private Entity getEntityPlayerIsLookingAt(Player player, Level level, double maxDistance) {
        Vec3 startVec = player.getEyePosition(1.0F);
        Vec3 lookVec = player.getViewVector(1.0F).scale(maxDistance);
        Vec3 endVec = startVec.add(lookVec);

        EntityHitResult entityHitResult = getEntityHitResult(level, player, startVec, endVec);
        return entityHitResult != null ? entityHitResult.getEntity() : null;
    }

    private EntityHitResult getEntityHitResult(Level level, Player player, Vec3 startVec, Vec3 endVec) {
        double closestDistance = Double.MAX_VALUE;
        Entity closestEntity = null;

        // Iterate over entities within the ray's AABB
        for (Entity entity : level.getEntities(player, new AABB(startVec, endVec).inflate(1.0D))) {
            // Ignore EvokerFangs entities
            if (entity instanceof EvokerFangs) {
                continue;
            }

            AABB entityBox = entity.getBoundingBox().inflate(0.3D); // Inflate slightly to improve hit detection
            Optional<Vec3> hitResult = entityBox.clip(startVec, endVec);
            if (hitResult.isPresent()) {
                double distance = startVec.distanceTo(hitResult.get());
                if (distance < closestDistance) {
                    closestDistance = distance;
                    closestEntity = entity;
                }
            }
        }

        return closestEntity == null ? null : new EntityHitResult(closestEntity);
    }

    private static class TamedVex extends Vex {
        private int spawnTime; // Time when the Vex was spawned

        public TamedVex(EntityType<? extends Vex> pEntityType, Level pLevel) {
            super(pEntityType, pLevel);
            this.spawnTime = (int) pLevel.getGameTime(); // Corrected to use the passed level
        }

        @Override
        public void tick() {
            super.tick();

            // Check if 30 seconds (600 ticks) have passed since the Vex spawned
            if (this.level().getGameTime() - spawnTime >= 600) { // Changed to `this.level`
                this.discard(); // Despawn the Vex after 30 seconds
            }
        }
    }

    private void spawnTamedVexes(Level level, Player player) {
        for (int i = 0; i < 5; i++) {
            // Spawn a Vex near the player
            TamedVex vex = new TamedVex(EntityType.VEX, level);
            vex.setPos(player.getX() + (i - 1) * 2.0, player.getY(), player.getZ());

            // Make sure the Vex won't attack the player
            vex.setTarget(null);// Remove all default AI goals
            vex.targetSelector.getAvailableGoals().clear(); // Remove default targeting behavior// Don't let it target the player

            vex.targetSelector.addGoal(0, new VexAttackGoal(vex, player)); // Adding goal to attack player targets
            vex.targetSelector.addGoal(1, new RetaliateGoal(vex, player)); // Adding goal to retaliate

            level.addFreshEntity(vex); // Add the Vex to the world



        }
    }

    // Goal to make the Vex attack entities the player attacks
    private static class VexAttackGoal extends Goal {
        private final TamedVex vex;
        private final Player player;

        public VexAttackGoal(TamedVex vex, Player player) {
            this.vex = vex;
            this.player = player;
        }

        @Override
        public boolean canUse() {
            // Check if the player is attacking an entity
            return player.getLastHurtMob() instanceof LivingEntity;
        }

        @Override
        public void start() {
            // Set the Vex's target to the same entity the player is attacking
            LivingEntity target = player.getLastHurtMob();
            if (target != null) {
                vex.setTarget(target);
            }
        }

        @Override
        public void tick() {
            // Continuously ensure the Vex targets the player's current target
            LivingEntity target = player.getLastHurtMob();
            if (target != null && vex.getTarget() != target) {
                vex.setTarget(target);
            }
        }
    }

    // Goal to make the Vex retaliate when the player is attacked
    private static class RetaliateGoal extends Goal {
        private final TamedVex vex;
        private final Player player;

        public RetaliateGoal(TamedVex vex, Player player) {
            this.vex = vex;
            this.player = player;
        }

        @Override
        public boolean canUse() {
            // Check if the player has been attacked
            return player.getLastHurtByMob() != null;
        }

        @Override
        public void tick() {
            // Make the Vex attack the entity that attacked the player
            if (player.getLastHurtByMob() != null) {
                Entity attacker = player.getLastHurtByMob();
                if (attacker instanceof LivingEntity) {
                    vex.setTarget((LivingEntity) attacker); // Retaliate against the entity that attacked the player
                }
            }
        }
    }
}


