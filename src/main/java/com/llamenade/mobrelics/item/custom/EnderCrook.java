package com.llamenade.mobrelics.item.custom;

import com.llamenade.mobrelics.item.client.EnderCrookRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

public class EnderCrook extends Item implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final List<Endermite> leashedEndermites = new ArrayList<>(); // Track leashed Endermites
    private final Random random = new Random();

    public EnderCrook(Properties properties) {
        super(properties);
        SingletonGeoAnimatable.registerSyncedAnimatable(this); // Register to sync animation data
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "idle_controller", 0, this::idleAnimationPredicate));
    }

    private PlayState idleAnimationPredicate(AnimationState state) {
        state.getController().setAnimation(RawAnimation.begin().then("spin", Animation.LoopType.LOOP));
        return PlayState.CONTINUE;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        // Check if the player is crouching
        if (player.isCrouching()) {
            // Perform a ray trace to detect entities the player is looking at
            double maxDistance = 50.0; // Max distance to detect entities
            Vec3 eyePosition = player.getEyePosition(1.0F);
            Vec3 lookDirection = player.getLookAngle();
            Vec3 endPosition = eyePosition.add(lookDirection.scale(maxDistance));

            AABB aabb = new AABB(eyePosition, endPosition).inflate(1.0); // Detection bounding box
            List<Entity> entities = level.getEntities(player, aabb); // Get entities in range

            for (Entity entity : entities) {
                // Check if the entity is intersected by the ray trace
                if (entity.getBoundingBox().clip(eyePosition, endPosition).isPresent()) {
                    if (!level.isClientSide) {
                        // Teleport the entity to the player's position
                        Vec3 playerPosition = player.position();
                        entity.teleportTo(playerPosition.x, playerPosition.y, playerPosition.z);

                        level.playSound(
                                null, // Null means all players will hear it
                                playerPosition.x,
                                playerPosition.y,
                                playerPosition.z,
                                SoundEvents.ENDERMAN_TELEPORT, // Sound event
                                SoundSource.PLAYERS, // Sound category
                                1.0F, // Volume
                                1.0F // Pitch
                        );
                    }
                    return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide);
                }
            }
        }

        return super.use(level, player, hand);
    }



    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private EnderCrookRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (this.renderer == null)
                    this.renderer = new EnderCrookRenderer();
                return this.renderer;
            }
        });
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.literal("                        "));
        pTooltipComponents.add(Component.literal("When In Hand:").setStyle(Style.EMPTY.withColor(0xA9A9A9)));
        pTooltipComponents.add(Component.literal(" ∞ Teleport Leashing").setStyle(Style.EMPTY.withColor(0x2E9B2B)));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }


}
