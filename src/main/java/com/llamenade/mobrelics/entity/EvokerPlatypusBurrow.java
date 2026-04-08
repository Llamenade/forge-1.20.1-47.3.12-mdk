package com.llamenade.mobrelics.entity;

import com.llamenade.mobrelics.entity.custom.EvokerPlatypusEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.projectile.EvokerFangs;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class EvokerPlatypusBurrow extends Goal {
    private final EvokerPlatypusEntity entity;
    private int attackDelay = 40;
    private int ticksUntilNextAttack = 40;
    private boolean shouldCountTillNextAttack = false;

    public EvokerPlatypusBurrow(PathfinderMob pMob, double pSpeedModifier, boolean pFollowingTargetEvenIfNotSeen) {
        this.entity = (EvokerPlatypusEntity) pMob;
    }

    @Override
    public boolean canUse() {
        // This goal should be active when there is a valid target (e.g., player)
        AABB detectionBox = entity.getBoundingBox().inflate(20.0D);
        List<Player> players = entity.level().getEntitiesOfClass(Player.class, detectionBox);
        return !players.isEmpty();
    }

    @Override
    public void start() {
        super.start();
        attackDelay = 40;
        ticksUntilNextAttack = 40;
    }

    @Override
    public void tick() {
        super.tick();

        AABB detectionBox = entity.getBoundingBox().inflate(20.0D);
        List<Player> players = entity.level().getEntitiesOfClass(Player.class, detectionBox);

        if (!players.isEmpty()) {
            LivingEntity target = players.get(0); // We pick the first player in the list

            if (isEnemyWithinAttackDistance(target)) {
                shouldCountTillNextAttack = true;

                if (isTimeToStartAttackAnimation()) {
                    entity.setBurrowing(true); // You can also start an animation here if necessary
                }

                if (isTimeToAttack()) {
                    this.entity.getLookControl().setLookAt(target.getX(), target.getEyeY(), target.getZ());
                    performSpecialAttack(target); // Perform the custom attack (spawn fangs + teleport)
                }
            } else {
                resetAttackCooldown();
                shouldCountTillNextAttack = false;
                entity.setBurrowing(false);
            }
        }
    }

    private boolean isEnemyWithinAttackDistance(LivingEntity target) {
        double distanceSq = this.entity.distanceToSqr(target);
        return distanceSq <= 50.0D;
    }

    private boolean isTimeToAttack() {
        return this.ticksUntilNextAttack <= 0;
    }

    private boolean isTimeToStartAttackAnimation() {
        return this.ticksUntilNextAttack <= attackDelay;
    }

    private void resetAttackCooldown() {
        this.ticksUntilNextAttack = this.adjustedTickDelay(attackDelay * 2);
    }

    private void performSpecialAttack(LivingEntity target) {
        this.resetAttackCooldown();

        // Spawn Evoker Fangs at the target
        spawnEvokerFangs(target);

        // Teleport the Rhino to a random location within a range
        teleportToRandomLocation();
    }

    private void spawnEvokerFangs(LivingEntity target) {
        Level level = entity.level();
        if (level instanceof ServerLevel) {
            EvokerFangs fangs = EntityType.EVOKER_FANGS.create((ServerLevel) level);
            if (fangs != null) {
                fangs.moveTo(target.getX(), target.getY(), target.getZ(), 0, 0); // Positioning the fangs at the target
                fangs.setOwner(entity); // Set the Rhino as the owner of the fangs
                level.addFreshEntity(fangs); // Spawn the fangs in the world
            }
        }
    }

    private void teleportToRandomLocation() {
        RandomSource random = entity.getRandom(); // Using RandomSource from the entity
        double newX = entity.getX() + (random.nextDouble() - 0.5) * 40;
        double newZ = entity.getZ() + (random.nextDouble() - 0.5) * 40;
        double newY = entity.level().getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, new BlockPos((int) newX, (int) entity.getY(), (int) newZ)).getY();

        entity.teleportTo(newX, newY, newZ); // Teleport the entity
    }

    @Override
    public void stop() {
        entity.setBurrowing(false);
        super.stop();
    }
}
